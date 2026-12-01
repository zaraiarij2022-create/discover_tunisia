package com.example.tp4navigation;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;

public class MapHelper {

    public static void ouvrirCarte(Context context,
                                   double latitude,
                                   double longitude,
                                   String nom) {

        Uri uri = Uri.parse(
                "geo:" + latitude + "," + longitude
                        + "?q=" + latitude + "," + longitude
                        + "(" + Uri.encode(nom) + ")"
        );

        Intent intent = new Intent(
                Intent.ACTION_VIEW, uri);

        intent.setPackage("com.google.android.apps.maps");

        try {
            context.startActivity(intent);

        } catch (Exception e) {

            try {
                Intent autreIntent = new Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse("https://www.google.com/maps/search/?api=1&query="
                                + latitude + "," + longitude));

                context.startActivity(autreIntent);

            } catch (Exception erreur) {
                Toast.makeText(context,
                        "Impossible d'ouvrir la carte",
                        Toast.LENGTH_SHORT).show();
            }
        }
    }
}