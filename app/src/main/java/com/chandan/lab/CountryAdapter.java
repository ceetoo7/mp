package com.chandan.lab;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;

public class CountryAdapter extends BaseAdapter {

    private Context context;
    private ArrayList<Country> countries;

    public CountryAdapter(Context context, ArrayList<Country> countries) {
        this.context = context;
        this.countries = countries;
    }

    @Override
    public int getCount() { return countries.size(); }

    @Override
    public Object getItem(int position) { return countries.get(position); }

    @Override
    public long getItemId(int position) { return position; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.grid_item, parent, false);
        }

        ImageView flagImage = convertView.findViewById(R.id.flagImage);
        TextView countryName = convertView.findViewById(R.id.countryName);

        Country country = countries.get(position);

        flagImage.setImageResource(country.getFlagResId());
        countryName.setText(country.getName());

        return convertView;
    }
}
