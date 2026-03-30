package com.crystalshard.nightskytoolkit.ui.home;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;
import com.crystalshard.nightskytoolkit.databinding.ItemToolCardBinding;
import java.util.List;

public class ConceptsAdapter extends RecyclerView.Adapter<ConceptsAdapter.ToolViewHolder> {

    private final List<ToolModel> toolList;

    public ConceptsAdapter(List<ToolModel> toolList) {
        this.toolList = toolList;
    }

    public static class ToolModel {
        public String name;
        public int iconRes;
        public int destinationId;
        public Runnable onClickAction;

        public ToolModel(String name, int iconRes, int destinationId) {
            this.name = name;
            this.iconRes = iconRes;
            this.destinationId = destinationId;
            this.onClickAction = null;
        }

        public ToolModel(String name, int iconRes, int destinationId, Runnable onClickAction) {
            this.name = name;
            this.iconRes = iconRes;
            this.destinationId = destinationId;
            this.onClickAction = onClickAction;
        }
    }

    @NonNull
    @Override
    public ToolViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemToolCardBinding binding = ItemToolCardBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new ToolViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ToolViewHolder holder, int position) {
        holder.bind(toolList.get(position));
    }

    @Override
    public int getItemCount() {
        return toolList.size();
    }

    static class ToolViewHolder extends RecyclerView.ViewHolder {
        private final ItemToolCardBinding binding;

        public ToolViewHolder(ItemToolCardBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(ToolModel tool) {
            binding.txtToolName.setText(tool.name);
            binding.imgToolIcon.setImageResource(tool.iconRes);

            itemView.setOnClickListener(v -> {
                if (tool.onClickAction != null) {
                    tool.onClickAction.run();
                }

                if (tool.destinationId != 0) {
                    Navigation.findNavController(v).navigate(tool.destinationId);
                }
            });
        }
    }
}