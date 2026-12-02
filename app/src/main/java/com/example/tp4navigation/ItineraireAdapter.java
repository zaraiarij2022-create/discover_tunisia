package com.example.tp4navigation;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import org.json.JSONArray;
import org.json.JSONObject;

public class ItineraireAdapter extends BaseAdapter {

    private Context context;
    private JSONArray itineraires;

    public ItineraireAdapter(Context context, JSONArray itineraires) {
        this.context = context;
        this.itineraires = itineraires;
    }

    public void updateData(JSONArray nouvellesDonnees) {
        itineraires = nouvellesDonnees;
        notifyDataSetChanged();
    }

    @Override
    public int getCount() {
        return itineraires.length();
    }

    @Override
    public Object getItem(int position) {
        return itineraires.optJSONObject(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_itineraire, parent, false);
        }

        TextView nom = convertView.findViewById(R.id.txtNomItineraire);
        TextView description = convertView.findViewById(R.id.txtDescriptionItineraire);
        TextView nombreSites = convertView.findViewById(R.id.txtNombreSites);

        JSONObject itineraire = itineraires.optJSONObject(position);

        if (itineraire != null) {
            nom.setText(itineraire.optString("nom"));
            description.setText(itineraire.optString("description"));

            JSONArray sites = itineraire.optJSONArray("sites");
            int nombre = sites == null ? 0 : sites.length();

            nombreSites.setText(nombre + " site(s) touristique(s)");
        }

        return convertView;
    }
}
