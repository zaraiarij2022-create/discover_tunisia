package com.example.tp4navigation;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.Locale;

public class AccueilFragment extends Fragment {

    public AccueilFragment() {
        super(R.layout.fragment_accueil);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        EditText search = view.findViewById(R.id.searchAccueil);

        TextView site1 = view.findViewById(R.id.site1);
        TextView site2 = view.findViewById(R.id.site2);
        TextView site3 = view.findViewById(R.id.site3);

        Button toutes = view.findViewById(R.id.catToutes);
        Button culture = view.findViewById(R.id.catCulture);
        Button nature = view.findViewById(R.id.catNature);
        Button plage = view.findViewById(R.id.catPlage);
        Button patrimoine = view.findViewById(R.id.catPatrimoine);

        TextView[] sites = {site1, site2, site3};

        String[] categories = {
                "patrimoine",
                "nature",
                "culture"
        };

        String[] noms = {
                "el jem mahdia",
                "ichkeul bizerte",
                "sidi bou said tunis"
        };

        toutes.setOnClickListener(v -> filtrer(
                "", search.getText().toString(),
                sites, categories, noms));

        culture.setOnClickListener(v -> filtrer(
                "culture", search.getText().toString(),
                sites, categories, noms));

        nature.setOnClickListener(v -> filtrer(
                "nature", search.getText().toString(),
                sites, categories, noms));

        plage.setOnClickListener(v -> filtrer(
                "plage", search.getText().toString(),
                sites, categories, noms));

        patrimoine.setOnClickListener(v -> filtrer(
                "patrimoine", search.getText().toString(),
                sites, categories, noms));

        search.addTextChangedListener(new android.text.TextWatcher() {
            @Override
            public void beforeTextChanged(
                    CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(
                    CharSequence s, int start, int before, int count) {

                filtrer("", s.toString(), sites, categories, noms);
            }

            @Override
            public void afterTextChanged(android.text.Editable s) {
            }
        });
    }

    private void filtrer(String categorie,
                         String recherche,
                         TextView[] sites,
                         String[] categories,
                         String[] noms) {

        String mot = recherche.toLowerCase(Locale.ROOT).trim();

        for (int i = 0; i < sites.length; i++) {

            boolean correspondCategorie =
                    categorie.isEmpty()
                            || categories[i].equals(categorie);

            boolean correspondRecherche =
                    noms[i].contains(mot);

            if (mot.isEmpty()) {
                correspondRecherche = true;
            }

            if (correspondCategorie && correspondRecherche) {
                sites[i].setVisibility(View.VISIBLE);
            } else {
                sites[i].setVisibility(View.GONE);
            }
        }
    }
}