package com.example.tp4navigation;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetailSiteActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_site);

        TextView nom = findViewById(R.id.detailNom);
        TextView gouvernorat =
                findViewById(R.id.detailGouvernorat);
        TextView categorie =
                findViewById(R.id.detailCategorie);
        TextView description =
                findViewById(R.id.detailDescription);
        TextView coordonnees =
                findViewById(R.id.detailCoordonnees);

        nom.setText(getIntent().getStringExtra("nom"));

        gouvernorat.setText(
                "📍 " + getIntent().getStringExtra("gouvernorat"));

        categorie.setText(
                "Catégorie : " + getIntent().getStringExtra("categorie"));

        description.setText(
                getIntent().getStringExtra("description"));

        double latitude = getIntent().getDoubleExtra("latitude", 0);
        double longitude = getIntent().getDoubleExtra("longitude", 0);

        coordonnees.setText(
                "Latitude : " + latitude
                        + "\nLongitude : " + longitude);
    }
}