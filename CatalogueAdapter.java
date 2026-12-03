package com.example.thirdapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class CatalogueAdapter extends RecyclerView.Adapter<CatalogueAdapter.CatalogueViewHolder> {


    private final List<Instrument> instrumentList;

    public CatalogueAdapter(List<Instrument> instrumentList) {
        this.instrumentList = instrumentList;
    }


    static class CatalogueViewHolder extends RecyclerView.ViewHolder {
        TextView title;
        ImageView image;
        TextView description;

        public CatalogueViewHolder(@NonNull View itemView) {
            super(itemView);

            title = itemView.findViewById(R.id.pageTitle);
            image = itemView.findViewById(R.id.pageImage);
            description = itemView.findViewById(R.id.pageDescription);
        }
    }


    @NonNull
    @Override
    public CatalogueViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.catalogue_page_item, parent, false);
        return new CatalogueViewHolder(view);
    }


    @Override
    public void onBindViewHolder(@NonNull CatalogueViewHolder holder, int position) {
        Instrument currentInstrument = instrumentList.get(position);

        holder.title.setText(currentInstrument.getTitle());
        holder.image.setImageResource(currentInstrument.getImageResourceId());
        holder.description.setText(currentInstrument.getDescription());
    }


    @Override
    public int getItemCount() {
        return instrumentList.size();
    }
}