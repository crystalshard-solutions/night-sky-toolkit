package com.crystalshard.nightskytoolkit.ui.stars;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.crystalshard.nightskytoolkit.R;
import java.util.List;

public class BrightStarsAdapter extends RecyclerView.Adapter<BrightStarsAdapter.ViewHolder> {

    private final List<BrightStarModel> stars;

    public static class BrightStarModel {
        String commonName, catalogName, magApparent, magAbsolute, distance, ra, dec, spectrum;

        public BrightStarModel(String commonName, String catalogName, String magApparent, String magAbsolute, String distance, String ra, String dec, String spectrum) {
            this.commonName = commonName;
            this.catalogName = catalogName;
            this.magApparent = magApparent;
            this.magAbsolute = magAbsolute;
            this.distance = distance;
            this.ra = ra;
            this.dec = dec;
            this.spectrum = spectrum;
        }
    }

    public BrightStarsAdapter(List<BrightStarModel> stars) {
        this.stars = stars;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_bright_star_card, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        BrightStarModel star = stars.get(position);

        holder.commonName.setText(star.commonName.isEmpty() ? star.catalogName : star.commonName);
        holder.catalogName.setText(star.commonName.isEmpty() ? "" : star.catalogName);

        holder.magApparent.setText(star.magApparent);
        holder.magAbsolute.setText(star.magAbsolute);
        holder.distance.setText(star.distance);
        holder.spectrum.setText(star.spectrum);
        holder.ra.setText(star.ra);
        holder.dec.setText(star.dec);
    }

    @Override
    public int getItemCount() {
        return stars.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView commonName, catalogName, magApparent, magAbsolute, distance, spectrum, ra, dec;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            commonName = itemView.findViewById(R.id.commonName);
            catalogName = itemView.findViewById(R.id.catalogName);
            magApparent = itemView.findViewById(R.id.magApparent);
            magAbsolute = itemView.findViewById(R.id.magAbsolute);
            distance = itemView.findViewById(R.id.distance);
            spectrum = itemView.findViewById(R.id.spectrum);
            ra = itemView.findViewById(R.id.ra);
            dec = itemView.findViewById(R.id.dec);
        }
    }
}