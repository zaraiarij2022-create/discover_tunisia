package com.example.tp4navigation;

public class Site {

    private String id;
    private String nom;
    private String description;
    private String gouvernorat;
    private String categorie;
    private String imageUrl;
    private double latitude;
    private double longitude;

    public Site() {
    }

    public Site(String id, String nom, String description,
                String gouvernorat, String categorie,
                String imageUrl, double latitude,
                double longitude) {
        this.id = id;
        this.nom = nom;
        this.description = description;
        this.gouvernorat = gouvernorat;
        this.categorie = categorie;
        this.imageUrl = imageUrl;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public String getId() { return id; }
    public String getNom() { return nom; }
    public String getDescription() { return description; }
    public String getGouvernorat() { return gouvernorat; }
    public String getCategorie() { return categorie; }
    public String getImageUrl() { return imageUrl; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }

    public void setId(String id) { this.id = id; }
    public void setNom(String nom) { this.nom = nom; }
    public void setDescription(String description) { this.description = description; }
    public void setGouvernorat(String gouvernorat) { this.gouvernorat = gouvernorat; }
    public void setCategorie(String categorie) { this.categorie = categorie; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public void setLatitude(double latitude) { this.latitude = latitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }
}
