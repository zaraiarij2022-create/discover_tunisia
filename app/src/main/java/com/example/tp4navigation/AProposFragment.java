package com.example.tp4navigation;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class AProposFragment extends Fragment {

    private TextView txtNombreFavoris;
    private TextView txtAucunFavori;
    private ListView listFavoris;

    private FavoriteManager favoriteManager;
    private FavoriAdapter adapter;

    private List<Site> tousLesSites = new ArrayList<>();
    private List<Site> sitesFavoris = new ArrayList<>();

    public AProposFragment() {
        // Constructeur vide
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {
        View view = inflater.inflate(
                R.layout.fragment_apropos,
                container,
                false
        );

        txtNombreFavoris =
                view.findViewById(R.id.txtNombreFavoris);

        txtAucunFavori =
                view.findViewById(R.id.txtAucunFavori);

        listFavoris =
                view.findViewById(R.id.listFavoris);

        favoriteManager = new FavoriteManager(requireContext());

        chargerSites();

        adapter = new FavoriAdapter(
                requireContext(),
                sitesFavoris,
                new FavoriAdapter.FavoriListener() {

                    @Override
                    public void onSupprimer(Site site) {
                        favoriteManager.supprimerFavori(site.getId());
                        actualiserFavoris();

                        Toast.makeText(
                                requireContext(),
                                "Site supprimé des favoris",
                                Toast.LENGTH_SHORT
                        ).show();
                    }

                    @Override
                    public void onOuvrirCarte(Site site) {
                        MapHelper.ouvrirCarte(
                                requireContext(),
                                site.getLatitude(),
                                site.getLongitude(),
                                site.getNom()
                        );
                    }
                }
        );

        listFavoris.setAdapter(adapter);

        actualiserFavoris();

        return view;
    }

    private void chargerSites() {

        tousLesSites.clear();

        tousLesSites.add(new Site(
                "1",
                "El Jem",
                "Amphithéâtre romain célèbre en Tunisie.",
                "Mahdia",
                "Patrimoine",
                "",
                35.2964,
                10.7069
        ));

        tousLesSites.add(new Site(
                "2",
                "Ichkeul",
                "Parc national connu pour sa biodiversité.",
                "Bizerte",
                "Nature",
                "",
                37.1636,
                9.6742
        ));

        tousLesSites.add(new Site(
                "3",
                "Sidi Bou Said",
                "Village célèbre pour ses maisons blanches et bleues.",
                "Tunis",
                "Culture",
                "",
                36.8700,
                10.3470
        ));

        tousLesSites.add(new Site(
                "4",
                "Hammamet",
                "Destination touristique connue pour ses plages.",
                "Nabeul",
                "Plage",
                "",
                36.4000,
                10.6167
        ));

        tousLesSites.add(new Site(
                "5",
                "Medina de Tunis",
                "Centre historique de la ville de Tunis.",
                "Tunis",
                "Patrimoine",
                "",
                36.7980,
                10.1710
        ));
    }

    private void actualiserFavoris() {

        if (favoriteManager == null || adapter == null) {
            return;
        }

        sitesFavoris.clear();

        Set<String> idsFavoris = favoriteManager.getFavoris();

        for (Site site : tousLesSites) {
            if (idsFavoris.contains(site.getId())) {
                sitesFavoris.add(site);
            }
        }

        adapter.updateData(new ArrayList<>(sitesFavoris));

        txtNombreFavoris.setText(
                "Nombre de favoris : " + sitesFavoris.size()
        );

        if (sitesFavoris.isEmpty()) {
            txtAucunFavori.setVisibility(View.VISIBLE);
            listFavoris.setVisibility(View.GONE);
        } else {
            txtAucunFavori.setVisibility(View.GONE);
            listFavoris.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public void onResume() {
        super.onResume();

        if (favoriteManager != null && adapter != null) {
            actualiserFavoris();
        }
    }
}