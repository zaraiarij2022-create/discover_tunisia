package com.example.tp4navigation;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.ArrayAdapter;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.ArrayList;
import java.util.Locale;

public class CoursFragment extends Fragment {

    private ArrayList<Site> tousLesSites;
    private ArrayList<Site> sitesFiltres;
    private SiteAdapter adapter;

    private EditText recherche;
    private Spinner spinnerGouvernorat;
    private Spinner spinnerCategorie;

    public CoursFragment() {
        super(R.layout.fragment_cours);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recherche = view.findViewById(R.id.searchSite);
        spinnerGouvernorat =
                view.findViewById(R.id.spinnerGouvernorat);
        spinnerCategorie =
                view.findViewById(R.id.spinnerCategorie);

        ListView listSites = view.findViewById(R.id.listSites);

        tousLesSites = new ArrayList<>();
        sitesFiltres = new ArrayList<>();

        ajouterExemples();

        adapter = new SiteAdapter(requireContext(), sitesFiltres);
        listSites.setAdapter(adapter);

        configurerFiltres();

        recherche.addTextChangedListener(
                new android.text.TextWatcher() {

                    @Override
                    public void beforeTextChanged(
                            CharSequence s, int start, int count, int after) {
                    }

                    @Override
                    public void onTextChanged(
                            CharSequence s, int start, int before, int count) {
                        filtrerSites();
                    }

                    @Override
                    public void afterTextChanged(
                            android.text.Editable s) {
                    }
                });

        listSites.setOnItemClickListener((parent, v, position, id) -> {

            Site site = sitesFiltres.get(position);

            Intent intent = new Intent(
                    requireContext(), DetailSiteActivity.class);

            intent.putExtra("id", site.getId());
            intent.putExtra("nom", site.getNom());
            intent.putExtra("description", site.getDescription());
            intent.putExtra("gouvernorat", site.getGouvernorat());
            intent.putExtra("categorie", site.getCategorie());
            intent.putExtra("imageUrl", site.getImageUrl());
            intent.putExtra("latitude", site.getLatitude());
            intent.putExtra("longitude", site.getLongitude());

            startActivity(intent);
        });
    }

    private void ajouterExemples() {

        tousLesSites.add(new Site(
                "1", "Amphithéâtre d'El Jem",
                "Un monument romain célèbre et historique.",
                "Mahdia", "Patrimoine", "",
                35.2964, 10.7069));

        tousLesSites.add(new Site(
                "2", "Parc national de l'Ichkeul",
                "Un parc naturel connu pour ses paysages et ses oiseaux.",
                "Bizerte", "Nature", "",
                37.1636, 9.6742));

        tousLesSites.add(new Site(
                "3", "Sidi Bou Saïd",
                "Un village célèbre par ses maisons blanches et bleues.",
                "Tunis", "Culture", "",
                36.8700, 10.3470));

        tousLesSites.add(new Site(
                "4", "Plage de Hammamet",
                "Une destination balnéaire appréciée des visiteurs.",
                "Nabeul", "Plage", "",
                36.4000, 10.6167));

        tousLesSites.add(new Site(
                "5", "Médina de Tunis",
                "Un lieu historique riche en patrimoine et architecture.",
                "Tunis", "Patrimoine", "",
                36.7980, 10.1710));

        sitesFiltres.addAll(tousLesSites);
    }

    private void configurerFiltres() {

        String[] gouvernorats = {
                "Tous les gouvernorats",
                "Tunis", "Mahdia", "Bizerte", "Nabeul"
        };

        String[] categories = {
                "Toutes les catégories",
                "Culture", "Nature", "Plage", "Patrimoine"
        };

        ArrayAdapter<String> adapterGov =
                new ArrayAdapter<>(requireContext(),
                        android.R.layout.simple_spinner_item,
                        gouvernorats);

        adapterGov.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        spinnerGouvernorat.setAdapter(adapterGov);

        ArrayAdapter<String> adapterCat =
                new ArrayAdapter<>(requireContext(),
                        android.R.layout.simple_spinner_item,
                        categories);

        adapterCat.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        spinnerCategorie.setAdapter(adapterCat);

        AdapterView.OnItemSelectedListener listener =
                new AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(AdapterView<?> parent,
                                               View view, int position, long id) {
                        filtrerSites();
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                    }
                };

        spinnerGouvernorat.setOnItemSelectedListener(listener);
        spinnerCategorie.setOnItemSelectedListener(listener);
    }


    private void filtrerSites() {

        String mot = recherche.getText().toString()
                .toLowerCase(Locale.ROOT).trim();

        String gov = spinnerGouvernorat.getSelectedItem().toString();
        String cat = spinnerCategorie.getSelectedItem().toString();

        ArrayList<Site> resultat = new ArrayList<>();

        for (Site site : tousLesSites) {

            boolean nomCorrespond =
                    site.getNom().toLowerCase(Locale.ROOT)
                            .contains(mot);

            boolean govCorrespond =
                    gov.equals("Tous les gouvernorats")
                            || site.getGouvernorat().equalsIgnoreCase(gov);

            boolean catCorrespond =
                    cat.equals("Toutes les catégories")
                            || site.getCategorie().equalsIgnoreCase(cat);

            if (nomCorrespond && govCorrespond && catCorrespond) {
                resultat.add(site);
            }
        }


        sitesFiltres.clear();
        sitesFiltres.addAll(resultat);


        adapter.notifyDataSetChanged();
    }
}
