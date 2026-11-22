package com.example.a19spinnerdefutbol;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class SpinnerAdapter extends ArrayAdapter<Team>{

    ArrayList<Team> list;

    //constructor
    public SpinnerAdapter(Context context, ArrayList<Team> list) {
        super(context, 0, list);
        this.list = list;
    }

    //metodos que crea cada vista del spinner
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        return createItemView(position, convertView, parent);
    }

    //metodo para descolgar el dropdown del spinner
    @Override
    public View getDropDownView(int position, View convertView, ViewGroup parent) {
        return createItemView(position, convertView, parent);
    }

    private View createItemView(int position, View convertView, ViewGroup parent) {
        View view = convertView;
        if (view == null) {
            view = View.inflate(getContext(), R.layout.elemento, null);
        }

        Team team = list.get(position);

        TextView name = view.findViewById(R.id.name);
        name.setText(team.getName());
        TextView year = view.findViewById(R.id.year);
        year.setText(String.valueOf(team.getYear()));
        TextView country = view.findViewById(R.id.country);
        country.setText(team.getCountry());
        TextView city = view.findViewById(R.id.city);
        city.setText(team.getCity());
        ImageView crest = view.findViewById(R.id.escudo);
        crest.setImageResource(team.getCrest());

        return view;
    }

}
