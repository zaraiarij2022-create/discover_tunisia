package com.example.tp4navigation;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public class ItineraireManager {

    private static final String PREFS = "DiscoverItineraires";
    private static final String KEY = "itineraires";

    private SharedPreferences preferences;

    public ItineraireManager(Context context) {
        preferences = context.getSharedPreferences(
                PREFS, Context.MODE_PRIVATE);
    }

    public JSONArray getAll() {
        String data = preferences.getString(KEY, "[]");

        try {
            return new JSONArray(data);
        } catch (Exception e) {
            return new JSONArray();
        }
    }

    private void save(JSONArray itineraires) {
        preferences.edit()
                .putString(KEY, itineraires.toString())
                .apply();
    }

    public void ajouterItineraire(String nom, String description) {

        JSONArray liste = getAll();

        try {
            JSONObject objet = new JSONObject();

            objet.put("id", String.valueOf(System.currentTimeMillis()));
            objet.put("nom", nom);
            objet.put("description", description);
            objet.put("sites", new JSONArray());

            liste.put(objet);
            save(liste);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void supprimerItineraire(String id) {

        JSONArray liste = getAll();
        JSONArray nouvelleListe = new JSONArray();

        for (int i = 0; i < liste.length(); i++) {
            JSONObject objet = liste.optJSONObject(i);

            if (objet != null &&
                    !objet.optString("id").equals(id)) {
                nouvelleListe.put(objet);
            }
        }

        save(nouvelleListe);
    }

    public void ajouterSite(String id, String siteId) {

        JSONArray liste = getAll();

        for (int i = 0; i < liste.length(); i++) {

            JSONObject objet = liste.optJSONObject(i);

            if (objet != null &&
                    objet.optString("id").equals(id)) {

                JSONArray sites = objet.optJSONArray("sites");

                if (sites == null) {
                    sites = new JSONArray();
                }

                boolean existe = false;

                for (int j = 0; j < sites.length(); j++) {
                    if (sites.optString(j).equals(siteId)) {
                        existe = true;
                        break;
                    }
                }

                if (!existe) {
                    sites.put(siteId);
                }

                try {
                    objet.put("sites", sites);
                } catch (Exception e) {
                    e.printStackTrace();
                }

                break;
            }
        }

        save(liste);
    }

    public void supprimerSite(String id, int position) {

        JSONArray liste = getAll();

        for (int i = 0; i < liste.length(); i++) {

            JSONObject objet = liste.optJSONObject(i);

            if (objet != null &&
                    objet.optString("id").equals(id)) {

                JSONArray sites = objet.optJSONArray("sites");

                if (sites != null &&
                        position >= 0 &&
                        position < sites.length()) {

                    JSONArray nouvelleListe = new JSONArray();

                    for (int j = 0; j < sites.length(); j++) {
                        if (j != position) {
                            nouvelleListe.put(sites.optString(j));
                        }
                    }

                    try {
                        objet.put("sites", nouvelleListe);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                break;
            }
        }

        save(liste);
    }

    public void deplacerSite(String id, int anciennePosition,
                             int nouvellePosition) {

        JSONArray liste = getAll();

        for (int i = 0; i < liste.length(); i++) {

            JSONObject objet = liste.optJSONObject(i);

            if (objet != null &&
                    objet.optString("id").equals(id)) {

                JSONArray sites = objet.optJSONArray("sites");

                if (sites == null ||
                        anciennePosition < 0 ||
                        nouvellePosition < 0 ||
                        anciennePosition >= sites.length() ||
                        nouvellePosition >= sites.length()) {
                    return;
                }

                ArrayList<String> elements = new ArrayList<>();

                for (int j = 0; j < sites.length(); j++) {
                    elements.add(sites.optString(j));
                }

                String element = elements.remove(anciennePosition);
                elements.add(nouvellePosition, element);

                JSONArray nouveauTableau = new JSONArray(elements);

                try {
                    objet.put("sites", nouveauTableau);
                } catch (Exception e) {
                    e.printStackTrace();
                }

                break;
            }
        }

        save(liste);
    }
}