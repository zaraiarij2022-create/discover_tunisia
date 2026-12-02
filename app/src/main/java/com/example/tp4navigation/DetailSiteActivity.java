
package com.example.tp4navigation;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DetailSiteActivity extends AppCompatActivity {

    private FavoriteManager favoriteManager;
    private String siteId;
    private Button btnAjouterFavori;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_site);

        TextView nom = findViewById(R.id.detailNom);
        TextView gouvernorat = findViewById(R.id.detailGouvernorat);
        TextView categorie = findViewById(R.id.detailCategorie);
        TextView description = findViewById(R.id.detailDescription);
        TextView coordonnees = findViewById(R.id.detailCoordonnees);

        btnAjouterFavori = findViewById(R.id.btnAjouterFavori);

        // Initialisation du gestionnaire des favoris
        favoriteManager = new FavoriteManager(this);

        // Récupération des informations du site
        siteId = getIntent().getStringExtra("siteId");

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

        // Vérification de l'identifiant du site
        if (siteId == null || siteId.isEmpty()) {
            btnAjouterFavori.setEnabled(false);
            Toast.makeText(this,
                    "Identifiant du site introuvable",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        // Affichage de l'état du favori
        actualiserBoutonFavori();

        // Ajouter ou supprimer le favori
        btnAjouterFavori.setOnClickListener(v -> {

            if (favoriteManager.estFavori(siteId)) {
                favoriteManager.supprimerFavori(siteId);

                Toast.makeText(this,
                        "Site supprimé des favoris",
                        Toast.LENGTH_SHORT).show();

            } else {
                favoriteManager.ajouterFavori(siteId);

                Toast.makeText(this,
                        "Site ajouté aux favoris",
                        Toast.LENGTH_SHORT).show();
            }

            actualiserBoutonFavori();
        });
    }

    private void actualiserBoutonFavori() {

        if (favoriteManager.estFavori(siteId)) {
            btnAjouterFavori.setText("♥ Supprimer des favoris");
        } else {
            btnAjouterFavori.setText("♡ Ajouter aux favoris");
        }
    }
}
