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

    public void updateData(JSONArray nouvelleListe) {
        itineraires = nouvelleListe;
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
    public View getView(int position, View convertView,
                        ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_itineraire, parent, false);
        }

        TextView nom = convertView.findViewById(R.id.txtNomItineraire);
        TextView description =
                convertView.findViewById(R.id.txtDescriptionItineraire);
        TextView nombre =
                convertView.findViewById(R.id.txtNombreSites);

        JSONObject objet = itineraires.optJSONObject(position);

        if (objet != null) {
            nom.setText(objet.optString("nom"));
            description.setText(objet.optString("description"));

            JSONArray sites = objet.optJSONArray("sites");

            int total = sites == null ? 0 : sites.length();

            nombre.setText(total + " site(s) dans cette excursion");
        }

        return convertView;
    }
}