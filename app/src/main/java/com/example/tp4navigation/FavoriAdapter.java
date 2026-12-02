package com.example.tp4navigation;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;

import java.util.List;

public class FavoriAdapter extends BaseAdapter {

    public interface FavoriListener {
        void onSupprimer(Site site);
        void onOuvrirCarte(Site site);
    }

    private Context context;
    private List<Site> sites;
    private FavoriListener listener;

    public FavoriAdapter(
            Context context,
            List<Site> sites,
            FavoriListener listener
    ) {
        this.context = context;
        this.sites = sites;
        this.listener = listener;
    }

    public void updateData(List<Site> nouveauxSites) {
        sites = nouveauxSites;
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
    public View getView(
            int position,
            View convertView,
            ViewGroup parent
    ) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(
                    R.layout.item_favori,
                    parent,
                    false
            );
        }

        TextView nom = convertView.findViewById(R.id.txtNomFavori);
        TextView gouvernorat =
                convertView.findViewById(R.id.txtGouvernoratFavori);
        TextView categorie =
                convertView.findViewById(R.id.txtCategorieFavori);

        Button btnCarte =
                convertView.findViewById(R.id.btnCarteFavori);
        Button btnSupprimer =
                convertView.findViewById(R.id.btnSupprimerFavori);

        Site site = sites.get(position);

        nom.setText(site.getNom());
        gouvernorat.setText(site.getGouvernorat());
        categorie.setText(site.getCategorie());

        btnCarte.setOnClickListener(v -> {
            if (listener != null) {
                listener.onOuvrirCarte(site);
            }
        });

        btnSupprimer.setOnClickListener(v -> {
            if (listener != null) {
                listener.onSupprimer(site);
            }
        });

        return convertView;
    }
}