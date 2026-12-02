package com.example.tp4navigation;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.HashSet;
import java.util.Set;

public class FavoriteManager {

    private SharedPreferences preferences;

    public FavoriteManager(Context context) {
        preferences = context.getSharedPreferences(
                "DiscoverTunisiaFavorites",
                Context.MODE_PRIVATE
        );
    }

    public void ajouterFavori(String siteId) {
        Set<String> favoris = getFavoris();
        favoris.add(siteId);

        preferences.edit()
                .putStringSet("favoris", favoris)
                .apply();
    }

    public void supprimerFavori(String siteId) {
        Set<String> favoris = getFavoris();
        favoris.remove(siteId);

        preferences.edit()
                .putStringSet("favoris", favoris)
                .apply();
    }

    public Set<String> getFavoris() {
        Set<String> favoris = preferences.getStringSet(
                "favoris", new HashSet<>()
        );

        return new HashSet<>(favoris);
    }

    public boolean estFavori(String siteId) {
        return getFavoris().contains(siteId);
    }
}