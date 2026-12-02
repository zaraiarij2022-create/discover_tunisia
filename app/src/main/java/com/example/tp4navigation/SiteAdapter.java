
package com.example.tp4navigation;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class SiteAdapter extends BaseAdapter {

    private Context context;
    private ArrayList<Site> sites;

    public SiteAdapter(Context context, ArrayList<Site> sites) {
        this.context = context;
        this.sites = sites;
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
                    .inflate(R.layout.item_site, parent, false);
        }

        TextView nom = convertView.findViewById(R.id.txtNomSite);

        TextView gouvernorat =
                convertView.findViewById(R.id.txtGouvernorat);

        TextView categorie =
                convertView.findViewById(R.id.txtCategorie);

        Site site = sites.get(position);

        nom.setText(site.getNom());

        gouvernorat.setText("📍 " + site.getGouvernorat());

        categorie.setText("Catégorie : " + site.getCategorie());

        return convertView;
    }

    public void updateData(ArrayList<Site> nouvelleListe) {
        sites.clear();
        sites.addAll(nouvelleListe);
        notifyDataSetChanged();
    }
}
