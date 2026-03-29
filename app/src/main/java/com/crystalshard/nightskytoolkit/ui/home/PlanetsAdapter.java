package com.crystalshard.nightskytoolkit.ui.home;

import static android.content.Context.MODE_PRIVATE;
import static com.crystalshard.tables.PlanetEnum.Jupiter;
import static com.crystalshard.tables.PlanetEnum.Saturn;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;
import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.databinding.ItemPlanetHorizontalBinding;
import com.crystalshard.tables.PlanetEnum;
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

    // --- MODELO ATUALIZADO ---
    public static class PlanetModel {
        public String name;
        public double magnitude;
        public double altitude;
        public int iconRes;
        public PlanetEnum planetEnum;
        public boolean drawPhase;
        public double phase;
        public boolean darkLeft;

        public PlanetModel(String name, double magnitude, double altitude, int iconRes,
                           PlanetEnum planetEnum, boolean drawPhase, double phase, boolean darkLeft) {
            this.name = name;
            this.magnitude = magnitude;
            this.altitude = altitude;
            this.iconRes = iconRes;
            this.planetEnum = planetEnum;
            this.drawPhase = drawPhase;
            this.phase = phase;
            this.darkLeft = darkLeft;
        }
    }

    // --- VIEWHOLDER ATUALIZADO ---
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

            Context context = itemView.getContext();
            // Cores do horizonte
            if (planet.altitude > 30) {
                binding.txtPlanetAlt.setTextColor(ContextCompat.getColor(context, R.color.difficulty_easy));
            } else if (planet.altitude > 10) {
                binding.txtPlanetAlt.setTextColor(ContextCompat.getColor(context, R.color.difficulty_medium));
            } else {
                binding.txtPlanetAlt.setTextColor(ContextCompat.getColor(context, R.color.difficulty_hard));
            }

            // --- LÓGICA DE DESENHO DA FASE ---
            if (planet.drawPhase) {
                binding.imgPlanetIcon.drawPhase = true;
                binding.imgPlanetIcon.phase = planet.phase;
                binding.imgPlanetIcon.darkLeft = planet.darkLeft;

                // Usa .post() para garantir que a View já tem dimensões (height/width) carregadas
                binding.imgPlanetIcon.post(() -> {
                    double sizeRatio = binding.imgPlanetIcon.getHeight() / 200.0d;
                    // Define o raio específico de ajuste para Vênus (97) ou Mercúrio (95)
                    double radiusBase = (planet.planetEnum == PlanetEnum.Venus) ? 97.0d : 95.0d;

                    binding.imgPlanetIcon.radius = (int) Math.round(radiusBase * sizeRatio);
                    binding.imgPlanetIcon.centreX = (binding.imgPlanetIcon.getWidth() / 2) + ((int) Math.round(1.0d * sizeRatio));
                    binding.imgPlanetIcon.centreY = binding.imgPlanetIcon.getHeight() / 2;
                    binding.imgPlanetIcon.invalidate();
                });
            } else {
                // Para os outros planetas, garante que o canvas de sombra fique desativado
                binding.imgPlanetIcon.drawPhase = false;
                binding.imgPlanetIcon.invalidate();
            }

            // Ação de Clique
            itemView.setOnClickListener(v -> {
                if (planet.planetEnum.equals(Jupiter)){
                    Navigation.findNavController(v).navigate(R.id.nav_jupiter_moons);
                } else if (planet.planetEnum.equals(Saturn)) {
                    Navigation.findNavController(v).navigate(R.id.nav_saturn_moons);
                } else {
                    activity.getSharedPreferences("Ephemerides", MODE_PRIVATE)
                            .edit()
                            .putString("object", planet.name)
                            .apply();
                    Navigation.findNavController(v).navigate(R.id.nav_ephemerides);
                }
            });
        }
    }
}