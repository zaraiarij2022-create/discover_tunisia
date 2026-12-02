
package com.example.tp4navigation;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;
import android.widget.ImageView;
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

        // Récupération des composants
        ImageView image = findViewById(R.id.detailImage);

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

        String nomSite = getIntent().getStringExtra("nom");
        String gouvernoratSite = getIntent().getStringExtra("gouvernorat");
        String categorieSite = getIntent().getStringExtra("categorie");
        String descriptionSite = getIntent().getStringExtra("description");

        nom.setText(nomSite);
        gouvernorat.setText("📍 " + gouvernoratSite);
        categorie.setText("Catégorie : " + categorieSite);
        description.setText(descriptionSite);

        // Récupération des coordonnées
        double latitude = getIntent().getDoubleExtra("latitude", 0);
        double longitude = getIntent().getDoubleExtra("longitude", 0);

        coordonnees.setText(
                "Latitude : " + latitude
                        + "\nLongitude : " + longitude
        );

        // Affichage de l'image du site
        String imageUrl = getIntent().getStringExtra("imageUrl");

        if (imageUrl != null && !imageUrl.isEmpty()) {

            int imageRes = getResources().getIdentifier(
                    imageUrl,
                    "drawable",
                    getPackageName()
            );

            if (imageRes != 0) {
                image.setImageResource(imageRes);
            }
        }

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
