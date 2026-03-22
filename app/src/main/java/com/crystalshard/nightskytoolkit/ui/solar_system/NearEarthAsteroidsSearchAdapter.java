package com.crystalshard.nightskytoolkit.ui.solar_system;

import static android.content.Context.MODE_PRIVATE;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;

import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.data.NEASearchResult;
import com.google.android.material.card.MaterialCardView;

import java.util.ArrayList;

public class NearEarthAsteroidsSearchAdapter extends RecyclerView.Adapter<NearEarthAsteroidsSearchAdapter.MyViewHolder> {
    private ArrayList<NEASearchResult> dm;
    private Activity activity;

    public NearEarthAsteroidsSearchAdapter(Activity activity, ArrayList<NEASearchResult> dados) {
        this.dm = dados;
        this.activity = activity;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Mantido o layout do seu template
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.eventrow_satellite, parent, false);
        return new MyViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        NEASearchResult event = dm.get(position);
        String name = event.getName();
        String id = event.getId();

        holder.name.setText(name);
        // Utilizando o ID do asteroide no espaço que era do tipo do cometa
        holder.noradId.setText("ID: " + id);

        holder.satellite.setOnClickListener(v -> {
            // Salva o ID do asteroide para o Fragment de detalhes consumir
            activity.getSharedPreferences("nea_info", MODE_PRIVATE).edit().putString("neaId", id).apply();

            NavController navController = Navigation.findNavController(v);
            navController.navigate(R.id.action_nav_nea_search_to_nav_nea_details);
        });
    }

    @Override
    public int getItemCount() {
        return dm.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        TextView name, noradId;
        MaterialCardView satellite;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.name);
            noradId = itemView.findViewById(R.id.noradId);
            satellite = itemView.findViewById(R.id.satellite);
        }
    }
}