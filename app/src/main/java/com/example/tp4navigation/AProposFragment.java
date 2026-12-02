package com.example.tp4navigation;

import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.ArrayList;
import java.util.Set;

public class AProposFragment extends Fragment {

    private FavoriteManager favoriteManager;
    private FavoriAdapter adapter;

    private ArrayList<Site> tousLesSites;
    private ArrayList<Site> favoris;

    private TextView nombreFavoris;
    private TextView aucunFavori;

    public AProposFragment() {
        super(R.layout.fragment_apropos);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        favoriteManager = new FavoriteManager(requireContext());

        nombreFavoris = view.findViewById(R.id.txtNombreFavoris);
        aucunFavori = view.findViewById(R.id.txtAucunFavori);

        ListView listView = view.findViewById(R.id.listFavoris);

        chargerExemples();

        favoris = new ArrayList<>();

        adapter = new FavoriAdapter(
                requireContext(),
                favoris,
                new FavoriAdapter.FavoriListener() {

                    @Override
                    public void onSupprimer(Site site) {
                        favoriteManager.supprimerFavori(site.getId());
                        actualiserFavoris();

                        Toast.makeText(requireContext(),
                                "Favori supprimé",
                                Toast.LENGTH_SHORT).show();
                    }

                    @Override
                    public void onCarte(Site site) {
                        MapHelper.ouvrirCarte(
                                requireContext(),
                                site.getLatitude(),
                                site.getLongitude(),
                                site.getNom());
                    }
                });

        listView.setAdapter(adapter);

        actualiserFavoris();
    }

    private void chargerExemples() {

        tousLesSites = new ArrayList<>();

        tousLesSites.add(new Site(
                "1", "Amphithéâtre d'El Jem",
                "Monument historique romain.",
                "Mahdia", "Patrimoine", "",
                35.2964, 10.7069));

        tousLesSites.add(new Site(
                "2", "Parc national de l'Ichkeul",
                "Parc naturel et réserve de biosphère.",
                "Bizerte", "Nature", "",
                37.1636, 9.6742));

        tousLesSites.add(new Site(
                "3", "Sidi Bou Saïd",
                "Village touristique célèbre.",
                "Tunis", "Culture", "",
                36.8700, 10.3470));

        tousLesSites.add(new Site(
                "4", "Plage de Hammamet",
                "Destination balnéaire.",
                "Nabeul", "Plage", "",
                36.4000, 10.6167));

        tousLesSites.add(new Site(
                "5", "Médina de Tunis",
                "Site historique et culturel.",
                "Tunis", "Patrimoine", "",
                36.7980, 10.1710));
    }

    private void actualiserFavoris() {

        favoris.clear();

        Set<String> ids = favoriteManager.getFavoris();

        for (Site site : tousLesSites) {
            if (ids.contains(site.getId())) {
                favoris.add(site);
            }
        }

        adapter.updateData(favoris);

        nombreFavoris.setText(
                favoris.size() + " site(s) favori(s)");

        if (favoris.isEmpty()) {
            aucunFavori.setVisibility(View.VISIBLE);
        } else {
            aucunFavori.setVisibility(View.GONE);
        }
    }

    @Override
    public void onResume() {
        super.onResume();

        if (adapter != null) {
            actualiserFavoris();
        }
    }
}