package com.example.tp4navigation;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import org.json.JSONArray;
import org.json.JSONObject;

public class ProfilFragment extends Fragment {

    private ItineraireManager manager;
    private ItineraireAdapter adapter;

    private EditText inputNom;
    private EditText inputDescription;
    private ListView listItineraires;

    public ProfilFragment() {
        super(R.layout.fragment_profil);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        manager = new ItineraireManager(requireContext());

        inputNom = view.findViewById(R.id.inputNomItineraire);
        inputDescription =
                view.findViewById(R.id.inputDescriptionItineraire);

        listItineraires = view.findViewById(R.id.listItineraires);

        adapter = new ItineraireAdapter(
                requireContext(), manager.getAll());

        listItineraires.setAdapter(adapter);

        Button ajouter = view.findViewById(R.id.btnAjouterItineraire);

        ajouter.setOnClickListener(v -> ajouterItineraire());

        listItineraires.setOnItemClickListener(
                (parent, itemView, position, id) -> {

                    JSONObject objet =
                            manager.getAll().optJSONObject(position);

                    if (objet != null) {
                        afficherDetails(objet);
                    }
                });

        listItineraires.setOnItemLongClickListener(
                (parent, itemView, position, id) -> {

                    JSONObject objet =
                            manager.getAll().optJSONObject(position);

                    if (objet != null) {
                        confirmerSuppression(objet.optString("id"));
                    }

                    return true;
                });
    }

    private void ajouterItineraire() {

        String nom = inputNom.getText().toString().trim();
        String description =
                inputDescription.getText().toString().trim();

        if (nom.isEmpty()) {
            inputNom.setError("Entrez un nom");
            return;
        }

        manager.ajouterItineraire(nom, description);

        inputNom.setText("");
        inputDescription.setText("");

        actualiserListe();

        Toast.makeText(requireContext(),
                "Itinéraire créé avec succès",
                Toast.LENGTH_SHORT).show();
    }

    private void actualiserListe() {
        adapter.updateData(manager.getAll());
    }

    private void confirmerSuppression(String id) {

        new AlertDialog.Builder(requireContext())
                .setTitle("Supprimer l'itinéraire")
                .setMessage("Voulez-vous vraiment supprimer cet itinéraire ?")
                .setPositiveButton("Oui", (dialog, which) -> {
                    manager.supprimerItineraire(id);
                    actualiserListe();
                })
                .setNegativeButton("Non", null)
                .show();
    }

    private void afficherDetails(JSONObject objet) {

        String id = objet.optString("id");
        JSONArray sites = objet.optJSONArray("sites");

        int nombre = sites == null ? 0 : sites.length();

        StringBuilder contenu = new StringBuilder();

        contenu.append("Nom : ")
                .append(objet.optString("nom"))
                .append("\nDescription : ")
                .append(objet.optString("description"))
                .append("\n\nIdentifiants des sites :\n");

        if (sites != null) {
            for (int i = 0; i < sites.length(); i++) {
                contenu.append(i + 1)
                        .append(". ")
                        .append(sites.optString(i))
                        .append("\n");
            }
        }

        EditText inputSite = new EditText(requireContext());
        inputSite.setHint("Identifiant du site à ajouter");

        new AlertDialog.Builder(requireContext())
                .setTitle("Détails de l'itinéraire")
                .setMessage(contenu.toString())
                .setView(inputSite)
                .setPositiveButton("Ajouter un site", (dialog, which) -> {

                    String siteId =
                            inputSite.getText().toString().trim();

                    if (!siteId.isEmpty()) {
                        manager.ajouterSite(id, siteId);
                        actualiserListe();
                        Toast.makeText(requireContext(),
                                "Site ajouté",
                                Toast.LENGTH_SHORT).show();
                    }
                })
                .setNeutralButton("Fermer", null)
                .show();
    }

    @Override
    public void onResume() {
        super.onResume();

        if (adapter != null) {
            actualiserListe();
        }
    }
}