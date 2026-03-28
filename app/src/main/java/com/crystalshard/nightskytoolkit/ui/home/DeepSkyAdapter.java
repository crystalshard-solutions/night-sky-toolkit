package com.crystalshard.nightskytoolkit.ui.home;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.databinding.ItemDeepSkyCardBinding;
import java.util.List;

public class DeepSkyAdapter extends RecyclerView.Adapter<DeepSkyAdapter.DeepSkyViewHolder> {

    private final List<DeepSkyModel> objectList;
    private static Activity activity;

    public DeepSkyAdapter(Activity activity, List<DeepSkyModel> objectList) {
        this.activity = activity;
        this.objectList = objectList;
    }

    @NonNull
    @Override
    public DeepSkyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemDeepSkyCardBinding binding = ItemDeepSkyCardBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new DeepSkyViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull DeepSkyViewHolder holder, int position) {
        holder.bind(objectList.get(position), activity);
    }

    @Override
    public int getItemCount() {
        return objectList.size();
    }

    public static class DeepSkyModel {
        public String id;
        public String name;
        public String type;
        public double magnitude;
        public double altitude;
        public int imageRes;

        public DeepSkyModel(String id, String name, String type, double magnitude, double altitude, int imageRes) {
            this.id = id;
            this.name = name;
            this.type = type;
            this.magnitude = magnitude;
            this.altitude = altitude;
            this.imageRes = imageRes;
        }
    }

    static class DeepSkyViewHolder extends RecyclerView.ViewHolder {
        private final ItemDeepSkyCardBinding binding;

        public DeepSkyViewHolder(ItemDeepSkyCardBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(DeepSkyModel object, Activity activity) {
            // Textos principais
            binding.txtObjectName.setText(String.format("%s - %s", object.id, object.name));
            binding.txtObjectType.setText(object.type);
            binding.txtObjectMag.setText(String.format("MAG %.1f", object.magnitude));

            // Agora preenchendo a altitude que existe no seu XML
            binding.txtObjectAlt.setText(String.format("Alt: %.0f°", object.altitude));

            // O Glide agora vai brilhar sem a máscara de tinta
            com.bumptech.glide.Glide.with(activity)
                    .load(object.imageRes)
                    .placeholder(android.R.drawable.ic_menu_gallery)
                    .error(android.R.drawable.ic_menu_report_image)
                    .centerCrop()
                    .into(binding.imgObjectThumbnail);

            setDifficultyChip(object.magnitude);

            // Clique para Detalhes
            itemView.setOnClickListener(v -> {
                androidx.navigation.NavController navController = androidx.navigation.Navigation.findNavController(v);
                String cleanId = object.id.replaceAll("[^0-9]", "");

                if (object.id.startsWith("M")) {
                    activity.getSharedPreferences("messier_info", android.content.Context.MODE_PRIVATE)
                            .edit().putString("id", cleanId).apply();
                    navController.navigate(R.id.nav_messier_details);
                } else if (object.id.startsWith("C")) {
                    activity.getSharedPreferences("caldwell_info", android.content.Context.MODE_PRIVATE)
                            .edit().putString("id", cleanId).apply();
                    navController.navigate(R.id.nav_caldwell_details);
                }
            });
        }

        private void setDifficultyChip(double mag) {
            if (mag < 5.0) {
                binding.chipDifficulty.setText(activity.getString(R.string.telescope_easy));
                binding.chipDifficulty.setChipBackgroundColorResource(android.R.color.holo_green_dark);
            } else if (mag < 9.0) {
                binding.chipDifficulty.setText(activity.getString(R.string.telescope_medium));
                binding.chipDifficulty.setChipBackgroundColorResource(android.R.color.holo_orange_dark);
            } else {
                binding.chipDifficulty.setText(activity.getString(R.string.telescope_hard));
                binding.chipDifficulty.setChipBackgroundColorResource(android.R.color.holo_red_dark);
            }
        }
    }
}