package com.crystalshard.nightskytoolkit.ui.references;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.text.HtmlCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.crystalshard.nightskytoolkit.R;
import java.util.List;

public class SiUnitsAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int TYPE_HEADER = 0;
    private static final int TYPE_ROW = 1;

    private final List<SiRowModel> items;

    public static class SiRowModel {
        String col1, col2, col3, col4;
        boolean isHeader;

        public SiRowModel(String col1, String col2, String col3, String col4, boolean isHeader) {
            this.col1 = col1;
            this.col2 = col2;
            this.col3 = col3;
            this.col4 = col4;
            this.isHeader = isHeader;
        }
    }

    public SiUnitsAdapter(List<SiRowModel> items) {
        this.items = items;
    }

    @Override
    public int getItemViewType(int position) {
        return items.get(position).isHeader ? TYPE_HEADER : TYPE_ROW;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == TYPE_HEADER) {
            View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_si_header, parent, false);
            return new RowViewHolder(v);
        } else {
            View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_si_row, parent, false);
            return new RowViewHolder(v);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        SiRowModel item = items.get(position);
        RowViewHolder rowHolder = (RowViewHolder) holder;

        rowHolder.col1.setText(item.col1 != null ? HtmlCompat.fromHtml(item.col1, HtmlCompat.FROM_HTML_MODE_LEGACY) : "");
        rowHolder.col2.setText(item.col2 != null ? HtmlCompat.fromHtml(item.col2, HtmlCompat.FROM_HTML_MODE_LEGACY) : "");
        rowHolder.col3.setText(item.col3 != null ? HtmlCompat.fromHtml(item.col3, HtmlCompat.FROM_HTML_MODE_LEGACY) : "");
        rowHolder.col4.setText(item.col4 != null ? HtmlCompat.fromHtml(item.col4, HtmlCompat.FROM_HTML_MODE_LEGACY) : "");

        // Zebrado para as linhas normais (ignora cabeçalho)
        if (!item.isHeader) {
            if (position % 2 == 0) {
                rowHolder.itemView.setBackgroundResource(R.color.surface_card);
            } else {
                // Uma cor levemente diferente para criar o efeito "Zebra"
                rowHolder.itemView.setBackgroundResource(R.color.stellar_bg_panel);
            }
        } else {
            // Fundo distinto para o cabeçalho se destacar do zebrado
            rowHolder.itemView.setBackgroundResource(R.color.deep_space_background);
        }
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class RowViewHolder extends RecyclerView.ViewHolder {
        TextView col1, col2, col3, col4;

        RowViewHolder(@NonNull View itemView) {
            super(itemView);
            col1 = itemView.findViewById(R.id.col1);
            col2 = itemView.findViewById(R.id.col2);
            col3 = itemView.findViewById(R.id.col3);
            col4 = itemView.findViewById(R.id.col4);
        }
    }
}