package com.example.tp4navigation;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;

import java.util.ArrayList;

public class FavoriAdapter extends BaseAdapter {

    public interface FavoriListener {
        void onSupprimer(Site site);
        void onCarte(Site site);
    }

    private Context context;
    private ArrayList<Site> sites;
    private FavoriListener listener;

    public FavoriAdapter(Context context,
                         ArrayList<Site> sites,
                         FavoriListener listener) {

        this.context = context;
        this.sites = sites;
        this.listener = listener;
    }

    public void updateData(ArrayList<Site> nouvelleListe) {
        sites.clear();
        sites.addAll(nouvelleListe);
        notifyDataSetChanged();
    }

    @Override
    public int getCount() {
        return sites.size();
    }

    @Override
    public Object getItem(int position) {
        return sites.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView,
                        ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_favori, parent, false);
        }

        TextView nom = convertView.findViewById(R.id.txtNomFavori);
        TextView gouvernorat =
                convertView.findViewById(R.id.txtGouvernoratFavori);

        Button supprimer =
                convertView.findViewById(R.id.btnSupprimerFavori);

        Button carte =
                convertView.findViewById(R.id.btnCarteFavori);

        Site site = sites.get(position);

        nom.setText(site.getNom());

        gouvernorat.setText(
                site.getGouvernorat() + " - " + site.getCategorie());

        supprimer.setOnClickListener(v ->
                listener.onSupprimer(site));

        carte.setOnClickListener(v ->
                listener.onCarte(site));

        return convertView;
    }
}