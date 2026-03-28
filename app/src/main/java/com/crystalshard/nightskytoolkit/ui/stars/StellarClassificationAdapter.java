package com.crystalshard.nightskytoolkit.ui.stars;

import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.crystalshard.nightskytoolkit.R;
import java.util.List;

public class StellarClassificationAdapter extends RecyclerView.Adapter<StellarClassificationAdapter.ViewHolder> {

    private final List<StellarClassModel> data;

    public static class StellarClassModel {
        String starClass, color, temp, mass, radius, luminosity, hydrogen;

        public StellarClassModel(String starClass, String color, String temp, String mass, String radius, String luminosity, String hydrogen) {
            this.starClass = starClass;
            this.color = color;
            this.temp = temp;
            this.mass = mass;
            this.radius = radius;
            this.luminosity = luminosity;
            this.hydrogen = hydrogen;
        }
    }

    public StellarClassificationAdapter(List<StellarClassModel> data) {
        this.data = data;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_stellar_class_card, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        StellarClassModel item = data.get(position);

        holder.txtClass.setText(item.starClass);
        holder.txtColor.setText(item.color);
        holder.txtTemp.setText(Html.fromHtml(item.temp));
        holder.txtHydrogen.setText(item.hydrogen);

        // Os valores de massa, raio e luminosidade no legado possuíam tags HTML para formatação de subscrito
        holder.txtMass.setText(Html.fromHtml(item.mass));
        holder.txtRadius.setText(Html.fromHtml(item.radius));
        holder.txtLuminosity.setText(Html.fromHtml(item.luminosity));
    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtClass, txtColor, txtTemp, txtMass, txtRadius, txtLuminosity, txtHydrogen;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtClass = itemView.findViewById(R.id.txtClass);
            txtColor = itemView.findViewById(R.id.txtColor);
            txtTemp = itemView.findViewById(R.id.txtTemp);
            txtMass = itemView.findViewById(R.id.txtMass);
            txtRadius = itemView.findViewById(R.id.txtRadius);
            txtLuminosity = itemView.findViewById(R.id.txtLuminosity);
            txtHydrogen = itemView.findViewById(R.id.txtHydrogen);
        }
    }
}
