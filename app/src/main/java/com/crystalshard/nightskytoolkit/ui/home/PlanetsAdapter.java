package com.crystalshard.nightskytoolkit.ui.home;

import static android.content.Context.MODE_PRIVATE;
import android.app.Activity;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;
import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.databinding.ItemPlanetHorizontalBinding;
import java.util.List;

public class PlanetsAdapter extends RecyclerView.Adapter<PlanetsAdapter.PlanetViewHolder> {

    private final List<PlanetModel> planetList;
    private final Activity activity;

    public PlanetsAdapter(Activity activity, List<PlanetModel> planetList) {
        this.activity = activity;
        this.planetList = planetList;
    }

    @NonNull
    @Override
    public PlanetViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemPlanetHorizontalBinding binding = ItemPlanetHorizontalBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new PlanetViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull PlanetViewHolder holder, int position) {
        PlanetModel planet = planetList.get(position);
        holder.bind(planet, activity);
    }

    @Override
    public int getItemCount() {
        return planetList.size();
    }

    public static class PlanetModel {
        public String name;
        public double magnitude;
        public double altitude;
        public int iconRes;

        public PlanetModel(String name, double magnitude, double altitude, int iconRes) {
            this.name = name;
            this.magnitude = magnitude;
            this.altitude = altitude;
            this.iconRes = iconRes;
        }
    }

    static class PlanetViewHolder extends RecyclerView.ViewHolder {
        private final ItemPlanetHorizontalBinding binding;

        public PlanetViewHolder(ItemPlanetHorizontalBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(PlanetModel planet, Activity activity) {
            binding.txtPlanetName.setText(planet.name);
            binding.txtPlanetMag.setText(String.format("MAG %.1f", planet.magnitude));
            binding.txtPlanetAlt.setText(String.format("Alt: %.0f°", planet.altitude));
            binding.imgPlanetIcon.setImageResource(planet.iconRes);

            // Cores baseadas na posição no horizonte
            if (planet.altitude > 30) {
                binding.txtPlanetAlt.setTextColor(Color.parseColor("#4CAF50")); // Verde: Longe da turbulência
            } else if (planet.altitude > 10) {
                binding.txtPlanetAlt.setTextColor(Color.parseColor("#FF9800")); // Laranja: Atmosfera densa
            } else {
                binding.txtPlanetAlt.setTextColor(Color.parseColor("#F44336")); // Vermelho: Quase invisível
            }

            // Ação de Clique: Salva e Navega
            itemView.setOnClickListener(v -> {
                // Prepara o sistema para abrir o planeta correto
                activity.getSharedPreferences("Ephemerides", MODE_PRIVATE)
                        .edit()
                        .putString("object", planet.name)
                        .apply();

                // Dispara a viagem para os detalhes
                Navigation.findNavController(v).navigate(R.id.nav_ephemerides);
            });
        }
    }
}