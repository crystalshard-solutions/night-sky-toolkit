package com.crystalshard.nightskytoolkit.ui.references;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.crystalshard.nightskytoolkit.R;
import java.util.List;

public class AstronomicalSymbolsAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    public static final int TYPE_HEADER = 0;
    public static final int TYPE_SYMBOL = 1;

    private final List<SymbolModel> items;
    private final Typeface symbolFont;

    public static class SymbolModel {
        String name;
        String symbol;
        boolean isHeader;

        public SymbolModel(String name, boolean isHeader) {
            this.name = name;
            this.isHeader = isHeader;
            this.symbol = "";
        }

        public SymbolModel(String name, String symbol) {
            this.name = name;
            this.symbol = symbol;
            this.isHeader = false;
        }
    }

    public AstronomicalSymbolsAdapter(Context context, List<SymbolModel> items) {
        this.items = items;
        // Carrega a fonte
        this.symbolFont = androidx.core.content.res.ResourcesCompat.getFont(context, R.font.seguisym);
    }

    @Override
    public int getItemViewType(int position) {
        return items.get(position).isHeader ? TYPE_HEADER : TYPE_SYMBOL;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == TYPE_HEADER) {
            View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_symbol_header, parent, false);
            return new HeaderViewHolder(v);
        } else {
            View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_symbol_card, parent, false);
            return new SymbolViewHolder(v);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        SymbolModel item = items.get(position);

        if (holder.getItemViewType() == TYPE_HEADER) {
            ((HeaderViewHolder) holder).txtHeader.setText(item.name);
        } else {
            SymbolViewHolder symHolder = (SymbolViewHolder) holder;
            symHolder.txtName.setText(item.name);
            symHolder.txtSymbol.setText(item.symbol);
            symHolder.txtSymbol.setTypeface(symbolFont);
        }
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class HeaderViewHolder extends RecyclerView.ViewHolder {
        TextView txtHeader;
        HeaderViewHolder(@NonNull View itemView) {
            super(itemView);
            txtHeader = itemView.findViewById(R.id.txtHeader);
        }
    }

    static class SymbolViewHolder extends RecyclerView.ViewHolder {
        TextView txtSymbol, txtName;
        SymbolViewHolder(@NonNull View itemView) {
            super(itemView);
            txtSymbol = itemView.findViewById(R.id.txtSymbol);
            txtName = itemView.findViewById(R.id.txtName);
        }
    }
}