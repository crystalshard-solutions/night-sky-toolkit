package com.crystalshard.nightskytoolkit.ui.references;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.data.GlossaryItem;
import java.util.List;

public class GlossaryAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int TYPE_HEADER = 0;
    private static final int TYPE_ENTRY = 1;

    private final List<Object> items;

    public GlossaryAdapter(List<Object> items) {
        this.items = items;
    }

    @Override
    public int getItemViewType(int position) {
        if (items.get(position) instanceof String) {
            return TYPE_HEADER;
        }
        return TYPE_ENTRY;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == TYPE_HEADER) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_glossary_header, parent, false);
            return new HeaderViewHolder(view);
        } else {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_glossary_entry, parent, false);
            return new EntryViewHolder(view);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if (holder.getItemViewType() == TYPE_HEADER) {
            String letter = (String) items.get(position);
            ((HeaderViewHolder) holder).txtHeaderLetter.setText(letter);
        } else {
            GlossaryItem entry = (GlossaryItem) items.get(position);
            EntryViewHolder entryHolder = (EntryViewHolder) holder;

            entryHolder.txtTerm.setText(entry.name);
            entryHolder.txtDefinition.setText(entry.entry);

            // Controle de expansão
            boolean isExpanded = entryHolder.txtDefinition.getVisibility() == View.VISIBLE;

            entryHolder.itemView.setOnClickListener(v -> {
                boolean currentlyExpanded = entryHolder.txtDefinition.getVisibility() == View.VISIBLE;
                entryHolder.txtDefinition.setVisibility(currentlyExpanded ? View.GONE : View.VISIBLE);
                entryHolder.imgExpand.setRotation(currentlyExpanded ? 0 : 180);
            });
        }
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class HeaderViewHolder extends RecyclerView.ViewHolder {
        TextView txtHeaderLetter;
        HeaderViewHolder(@NonNull View itemView) {
            super(itemView);
            txtHeaderLetter = itemView.findViewById(R.id.txtHeaderLetter);
        }
    }

    static class EntryViewHolder extends RecyclerView.ViewHolder {
        TextView txtTerm, txtDefinition;
        ImageView imgExpand;

        EntryViewHolder(@NonNull View itemView) {
            super(itemView);
            txtTerm = itemView.findViewById(R.id.txtTerm);
            txtDefinition = itemView.findViewById(R.id.txtDefinition);
            imgExpand = itemView.findViewById(R.id.imgExpand);
        }
    }
}