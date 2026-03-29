package com.crystalshard.nightskytoolkit.ui.earth_and_moon;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.crystalshard.nightskytoolkit.R;

import java.util.Calendar;
import java.util.List;

public class MeteorShowersAdapter extends RecyclerView.Adapter<MeteorShowersAdapter.ViewHolder> {

    private final List<MeteorShowerModel> showers;

    public MeteorShowersAdapter(List<MeteorShowerModel> showers) {
        this.showers = showers;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_meteor_shower_card, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        MeteorShowerModel shower = showers.get(position);

        holder.txtName.setText(shower.name);
        holder.txtPeak.setText("PICO: " + shower.peakDate);
        holder.txtMoon.setText(shower.moonPhase + "%");
        holder.txtPeriod.setText(shower.startDate + " — " + shower.endDate);
        holder.txtZhr.setText(shower.zhr + " /h");
        holder.txtRadiant.setText(shower.ra + " / " + shower.declination);
        holder.txtVelocity.setText(shower.velocity);

        // Destaque visual: Se a lua estiver muito cheia (>75%), fica vermelho. Senão, branco.
        if (shower.moonPhase > 75) {
            holder.txtMoon.setTextColor(android.graphics.Color.parseColor(String.valueOf(R.color.difficulty_hard)));
        } else {
            holder.txtMoon.setTextColor(android.graphics.Color.WHITE);
        }
    }

    @Override
    public int getItemCount() {
        return showers.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtName, txtPeak, txtMoon, txtPeriod, txtZhr, txtRadiant, txtVelocity;

        public ViewHolder(View view) {
            super(view);
            txtName = view.findViewById(R.id.txtShowerName);
            txtPeak = view.findViewById(R.id.txtPeakDate);
            txtMoon = view.findViewById(R.id.txtMoonInterference);
            txtPeriod = view.findViewById(R.id.txtPeriod);
            txtZhr = view.findViewById(R.id.txtZHR);
            txtRadiant = view.findViewById(R.id.txtRadiant);
            txtVelocity = view.findViewById(R.id.txtVelocity);
        }
    }

    // Modelo interno para manter os dados limpos
    // Substitua apenas o bloco do modelo no final do seu Adapter atual
    public static class MeteorShowerModel {
        String name, startDate, endDate, peakDate, ra, declination, zhr, velocity;
        int moonPhase;
        Calendar peakCalendar; // Nova variável para ordenação matemática

        public MeteorShowerModel(String name, String startDate, String endDate, String peakDate, String ra, String declination, String zhr, String velocity, int moonPhase, Calendar peakCalendar) {
            this.name = name; this.startDate = startDate; this.endDate = endDate; this.peakDate = peakDate;
            this.ra = ra; this.declination = declination; this.zhr = zhr; this.velocity = velocity;
            this.moonPhase = moonPhase;
            this.peakCalendar = peakCalendar;
        }
    }
}