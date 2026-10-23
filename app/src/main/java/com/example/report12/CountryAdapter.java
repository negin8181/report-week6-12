
package com.example.report12;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CountryAdapter
        extends RecyclerView.Adapter<CountryAdapter.CountryViewHolder> {

    private final Context context;
    private final List<String> countries;

    public CountryAdapter(Context context, List<String> countries) {
        this.context = context;
        this.countries = countries;
    }

    @NonNull
    @Override
    public CountryViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_country, parent, false);

        return new CountryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull CountryViewHolder holder, int position) {

        String country = countries.get(position);
        holder.txtCountry.setText(country);

        holder.itemView.setOnClickListener(v ->
                Toast.makeText(
                        context,
                        country + "에 대하여 알아보자",
                        Toast.LENGTH_SHORT
                ).show()
        );
    }

    @Override
    public int getItemCount() {
        return countries.size();
    }

    public static class CountryViewHolder
            extends RecyclerView.ViewHolder {

        TextView txtCountry;

        public CountryViewHolder(@NonNull View itemView) {
            super(itemView);
            txtCountry = itemView.findViewById(R.id.txtCountry);
        }
    }
}
