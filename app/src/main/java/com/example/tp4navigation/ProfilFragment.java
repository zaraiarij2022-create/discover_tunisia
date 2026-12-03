package com.example.tp4navigation;

import android.app.AlertDialog;
import android.os.Bundle;
import android.text.InputType;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import org.json.JSONArray;
import org.json.JSONObject;

public class ProfilFragment extends Fragment {

    private EditText inputNom, inputDescription;
    private Button btnAjouter;
    private ListView listItineraires;

    private ItineraireManager manager;
    private ItineraireAdapter adapter;

    public ProfilFragment() {
        // Constructeur vide nécessaire
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_profil,
                container,
                false
        );

        inputNom = view.findViewById(R.id.inputNomItineraire);
        inputDescription = view.findViewById(R.id.inputDescriptionItineraire);
        btnAjouter = view.findViewById(R.id.btnAjouterItineraire);
        listItineraires = view.findViewById(R.id.listItineraires);

        manager = new ItineraireManager(requireContext());

        adapter = new ItineraireAdapter(
                requireContext(),
                manager.getAll()
        );

        listItineraires.setAdapter(adapter);

        btnAjouter.setOnClickListener(v -> ajouterItineraire());

        listItineraires.setOnItemClickListener((parent, v, position, id) -> {
            JSONObject itineraire =
                    manager.getAll().optJSONObject(position);

            if (itineraire != null) {
                afficherDetails(itineraire);
            }
        });

        listItineraires.setOnItemLongClickListener(
                (parent, v, position, id) -> {

                    JSONObject itineraire =
                            manager.getAll().optJSONObject(position);

                    if (itineraire != null) {
                        confirmerSuppression(
                                itineraire.optString("id"),
                                itineraire.optString("nom")
                        );
                    }

                    return true;
                }
        );

        return view;
    }

    private void ajouterItineraire() {

        String nom = inputNom.getText().toString().trim();
        String description = inputDescription.getText().toString().trim();

        if (nom.isEmpty()) {
            inputNom.setError("Entrez le nom de l'itinéraire");
            return;
        }

        manager.ajouterItineraire(nom, description);

        inputNom.setText("");
        inputDescription.setText("");

        actualiserListe();

        Toast.makeText(
                requireContext(),
                "Itinéraire ajouté avec succès",
                Toast.LENGTH_SHORT
        ).show();
    }

    private void actualiserListe() {
        if (adapter != null) {
            adapter.updateData(manager.getAll());
        }
    }

    private void afficherDetails(JSONObject itineraire) {

        String id = itineraire.optString("id");
        String nom = itineraire.optString("nom");

        LinearLayout layout = new LinearLayout(requireContext());
        layout.setOrientation(LinearLayout.VERTICAL);
        int marge = (int) (16 * getResources().getDisplayMetrics().density);
        layout.setPadding(marge, marge, marge, marge);

        TextView titre = new TextView(requireContext());
        titre.setText("Sites de : " + nom);
        titre.setTextSize(18);
        layout.addView(titre);

        Button btnAjouterSite = new Button(requireContext());
        btnAjouterSite.setText("Ajouter un site");
        layout.addView(btnAjouterSite);

        LinearLayout listeSites = new LinearLayout(requireContext());
        listeSites.setOrientation(LinearLayout.VERTICAL);
        layout.addView(listeSites);

        AlertDialog dialog = new AlertDialog.Builder(requireContext())
                .setTitle("Gestion de l'itinéraire")
                .setView(layout)
                .setNegativeButton("Fermer", null)
                .create();

        btnAjouterSite.setOnClickListener(v -> {
            afficherDialogueAjoutSite(id, dialog);
        });

        remplirListeSites(id, listeSites, dialog);

        dialog.show();
    }

    private void remplirListeSites(String itineraireId,
                                   LinearLayout listeSites,
                                   AlertDialog dialog) {

        listeSites.removeAllViews();

        JSONObject itineraire = trouverItineraire(itineraireId);

        if (itineraire == null) {
            return;
        }

        JSONArray sites = itineraire.optJSONArray("sites");

        if (sites == null || sites.length() == 0) {
            TextView vide = new TextView(requireContext());
            vide.setText("Aucun site ajouté pour le moment.");
            listeSites.addView(vide);
            return;
        }

        for (int i = 0; i < sites.length(); i++) {

            final int position = i;
            String siteId = sites.optString(i);

            LinearLayout ligne = new LinearLayout(requireContext());
            ligne.setOrientation(LinearLayout.VERTICAL);

            TextView texte = new TextView(requireContext());
            texte.setText("Site ID : " + siteId);
            texte.setTextSize(16);
            ligne.addView(texte);

            LinearLayout boutons = new LinearLayout(requireContext());
            boutons.setOrientation(LinearLayout.HORIZONTAL);

            Button monter = new Button(requireContext());
            monter.setText("↑");

            Button descendre = new Button(requireContext());
            descendre.setText("↓");

            Button supprimer = new Button(requireContext());
            supprimer.setText("Supprimer");

            boutons.addView(monter);
            boutons.addView(descendre);
            boutons.addView(supprimer);

            ligne.addView(boutons);
            listeSites.addView(ligne);

            monter.setOnClickListener(v -> {
                if (position > 0) {
                    manager.deplacerSite(
                            itineraireId,
                            position,
                            position - 1
                    );

                    remplirListeSites(itineraireId, listeSites, dialog);
                    actualiserListe();
                }
            });

            descendre.setOnClickListener(v -> {
                JSONObject actuel = trouverItineraire(itineraireId);
                JSONArray tableau = actuel == null ? null :
                        actuel.optJSONArray("sites");

                if (tableau != null && position < tableau.length() - 1) {
                    manager.deplacerSite(
                            itineraireId,
                            position,
                            position + 1
                    );

                    remplirListeSites(itineraireId, listeSites, dialog);
                    actualiserListe();
                }
            });

            supprimer.setOnClickListener(v -> {
                manager.supprimerSite(itineraireId, position);

                remplirListeSites(itineraireId, listeSites, dialog);
                actualiserListe();

                Toast.makeText(
                        requireContext(),
                        "Site supprimé",
                        Toast.LENGTH_SHORT
                ).show();
            });
        }
    }

    private void afficherDialogueAjoutSite(String itineraireId,
                                           AlertDialog ancienDialog) {

        EditText input = new EditText(requireContext());
        input.setHint("Entrez l'ID du site (exemple : 1)");
        input.setInputType(InputType.TYPE_CLASS_TEXT);

        new AlertDialog.Builder(requireContext())
                .setTitle("Ajouter un site")
                .setView(input)
                .setNegativeButton("Annuler", null)
                .setPositiveButton("Ajouter", (dialog, which) -> {

                    String siteId = input.getText().toString().trim();

                    if (siteId.isEmpty()) {
                        Toast.makeText(
                                requireContext(),
                                "Entrez un ID valide",
                                Toast.LENGTH_SHORT
                        ).show();
                        return;
                    }

                    manager.ajouterSite(itineraireId, siteId);

                    actualiserListe();

                    ancienDialog.dismiss();

                    JSONObject itineraire = trouverItineraire(itineraireId);

                    if (itineraire != null) {
                        afficherDetails(itineraire);
                    }
                })
                .show();
    }

    private JSONObject trouverItineraire(String id) {

        JSONArray itineraires = manager.getAll();

        for (int i = 0; i < itineraires.length(); i++) {
            JSONObject objet = itineraires.optJSONObject(i);

            if (objet != null && objet.optString("id").equals(id)) {
                return objet;
            }
        }

        return null;
    }

    private void confirmerSuppression(String id, String nom) {

        new AlertDialog.Builder(requireContext())
                .setTitle("Supprimer l'itinéraire")
                .setMessage("Voulez-vous supprimer : " + nom + " ?")
                .setNegativeButton("Annuler", null)
                .setPositiveButton("Supprimer", (dialog, which) -> {

                    manager.supprimerItineraire(id);
                    actualiserListe();

                    Toast.makeText(
                            requireContext(),
                            "Itinéraire supprimé",
                            Toast.LENGTH_SHORT
                    ).show();
                })
                .show();
    }

    @Override
    public void onResume() {
        super.onResume();
        actualiserListe();
    }
}
