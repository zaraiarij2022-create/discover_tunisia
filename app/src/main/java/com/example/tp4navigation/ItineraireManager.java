package com.example.tp4navigation;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONObject;

public class ItineraireManager {

    private SharedPreferences preferences;

    public ItineraireManager(Context context) {
        preferences = context.getSharedPreferences(
                "DiscoverItineraires",
                Context.MODE_PRIVATE
        );
    }

    public JSONArray getAll() {
        String json = preferences.getString("itineraires", "[]");

        try {
            return new JSONArray(json);
        } catch (Exception e) {
            return new JSONArray();
        }
    }

    private void sauvegarder(JSONArray itineraires) {
        preferences.edit()
                .putString("itineraires", itineraires.toString())
                .apply();
    }

    public void ajouterItineraire(String nom, String description) {
        JSONArray itineraires = getAll();

        try {
            JSONObject nouvelItineraire = new JSONObject();

            nouvelItineraire.put("id", String.valueOf(System.currentTimeMillis()));
            nouvelItineraire.put("nom", nom);
            nouvelItineraire.put("description", description);
            nouvelItineraire.put("sites", new JSONArray());

            itineraires.put(nouvelItineraire);

            sauvegarder(itineraires);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void supprimerItineraire(String id) {
        JSONArray anciens = getAll();
        JSONArray nouveaux = new JSONArray();

        for (int i = 0; i < anciens.length(); i++) {
            JSONObject itineraire = anciens.optJSONObject(i);

            if (itineraire != null &&
                    !itineraire.optString("id").equals(id)) {
                nouveaux.put(itineraire);
            }
        }

        sauvegarder(nouveaux);
    }

    public void ajouterSite(String itineraireId, String siteId) {
        JSONArray itineraires = getAll();

        for (int i = 0; i < itineraires.length(); i++) {
            JSONObject itineraire = itineraires.optJSONObject(i);

            if (itineraire != null &&
                    itineraire.optString("id").equals(itineraireId)) {

                JSONArray sites = itineraire.optJSONArray("sites");

                if (sites == null) {
                    sites = new JSONArray();
                }

                // منع إضافة نفس الموقع مرتين
                for (int j = 0; j < sites.length(); j++) {
                    if (sites.optString(j).equals(siteId)) {
                        return;
                    }
                }

                sites.put(siteId);

                try {
                    itineraire.put("sites", sites);
                } catch (Exception e) {
                    e.printStackTrace();
                }

                break;
            }
        }

        sauvegarder(itineraires);
    }

    public void supprimerSite(String itineraireId, int position) {
        JSONArray itineraires = getAll();

        for (int i = 0; i < itineraires.length(); i++) {
            JSONObject itineraire = itineraires.optJSONObject(i);

            if (itineraire != null &&
                    itineraire.optString("id").equals(itineraireId)) {

                JSONArray anciens = itineraire.optJSONArray("sites");

                if (anciens == null || position < 0 ||
                        position >= anciens.length()) {
                    return;
                }

                JSONArray nouveaux = new JSONArray();

                for (int j = 0; j < anciens.length(); j++) {
                    if (j != position) {
                        nouveaux.put(anciens.optString(j));
                    }
                }

                try {
                    itineraire.put("sites", nouveaux);
                } catch (Exception e) {
                    e.printStackTrace();
                }

                break;
            }
        }

        sauvegarder(itineraires);
    }

    public void deplacerSite(String itineraireId, int from, int to) {
        JSONArray itineraires = getAll();

        for (int i = 0; i < itineraires.length(); i++) {
            JSONObject itineraire = itineraires.optJSONObject(i);

            if (itineraire != null &&
                    itineraire.optString("id").equals(itineraireId)) {

                JSONArray sites = itineraire.optJSONArray("sites");

                if (sites == null || from < 0 || to < 0 ||
                        from >= sites.length() || to >= sites.length()) {
                    return;
                }

                String site = sites.optString(from);
                JSONArray nouveaux = new JSONArray();

                for (int j = 0; j < sites.length(); j++) {
                    if (j != from) {
                        nouveaux.put(sites.optString(j));
                    }
                }

                JSONArray resultat = new JSONArray();

                for (int j = 0; j < nouveaux.length() + 1; j++) {
                    if (j == to) {
                        resultat.put(site);
                    }

                    if (j < nouveaux.length()) {
                        resultat.put(nouveaux.optString(j));
                    }
                }

                try {
                    itineraire.put("sites", resultat);
                } catch (Exception e) {
                    e.printStackTrace();
                }

                break;
            }
        }

        sauvegarder(itineraires);
    }
}
