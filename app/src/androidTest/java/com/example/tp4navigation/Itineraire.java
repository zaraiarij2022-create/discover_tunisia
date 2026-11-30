package com.example.tp4navigation;

import java.util.ArrayList;
import java.util.List;

public class Itineraire {

    private String id;
    private String nom;
    private String description;
    private List<String> sitesIds;

    public Itineraire() {
        sitesIds = new ArrayList<>();
    }

    public Itineraire(String id, String nom, String description) {
        this.id = id;
        this.nom = nom;
        this.description = description;
        this.sitesIds = new ArrayList<>();
    }

    public String getId() { return id; }
    public String getNom() { return nom; }
    public String getDescription() { return description; }
    public List<String> getSitesIds() { return sitesIds; }

    public void setId(String id) { this.id = id; }
    public void setNom(String nom) { this.nom = nom; }
    public void setDescription(String description) { this.description = description; }
    public void setSitesIds(List<String> sitesIds) {
        this.sitesIds = sitesIds;
    }
}