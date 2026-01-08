package com.example.myapplication.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.models.Country;

import java.util.List;

public class CountryAdapter extends RecyclerView.Adapter<CountryAdapter.CountryViewHolder> {

    public interface OnCountryListener {
        void onCountryClick(Country country);
    }

    private List<Country> countries;
    private final LayoutInflater inflater;
    private final OnCountryListener onCountryListener;

    public CountryAdapter(Context context, OnCountryListener listener) {
        this.inflater = LayoutInflater.from(context);
        this.onCountryListener = listener;
    }

    public void setCountries(List<Country> countries) {
        this.countries = countries;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CountryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = inflater.inflate(R.layout.item_country, parent, false);
        return new CountryViewHolder(itemView, onCountryListener, countries);
    }

    @Override
    public void onBindViewHolder(@NonNull CountryViewHolder holder, int position) {
        if (countries != null) {
            Country current = countries.get(position);
            holder.countryNameView.setText(current.getCommonName());
        } else {
            holder.countryNameView.setText("No Country");
        }
    }

    @Override
    public int getItemCount() {
        return countries != null ? countries.size() : 0;
    }

    public static class CountryViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        public final TextView countryNameView;
        private final OnCountryListener listener;
        private final List<Country> countries;

        public CountryViewHolder(View itemView, OnCountryListener listener, List<Country> countries) {
            super(itemView);
            countryNameView = itemView.findViewById(R.id.tv_country_name_item);
            this.listener = listener;
            this.countries = countries;
            itemView.setOnClickListener(this);
        }

        @Override
        public void onClick(View v) {
            int position = getAdapterPosition();
            if (position != RecyclerView.NO_POSITION && countries != null) {
                listener.onCountryClick(countries.get(position));
            }
        }
    }
}
