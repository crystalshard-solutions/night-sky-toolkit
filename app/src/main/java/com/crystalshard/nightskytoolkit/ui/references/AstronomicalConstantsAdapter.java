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

public class AstronomicalConstantsAdapter extends RecyclerView.Adapter<AstronomicalConstantsAdapter.ConstantViewHolder> {

    private final List<ConstantModel> items;

    public static class ConstantModel {
        String name;
        String symbolHtml;
        String valueHtml;

        public ConstantModel(String name, String symbolHtml, String valueHtml) {
            this.name = name;
            this.symbolHtml = symbolHtml;
            this.valueHtml = valueHtml;
        }
    }

    public AstronomicalConstantsAdapter(List<ConstantModel> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public ConstantViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_astronomical_constant, parent, false);
        return new ConstantViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ConstantViewHolder holder, int position) {
        ConstantModel item = items.get(position);

        holder.txtName.setText(item.name);
        holder.txtSymbol.setText(HtmlCompat.fromHtml(item.symbolHtml, HtmlCompat.FROM_HTML_MODE_LEGACY));
        holder.txtValue.setText(HtmlCompat.fromHtml(item.valueHtml, HtmlCompat.FROM_HTML_MODE_LEGACY));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ConstantViewHolder extends RecyclerView.ViewHolder {
        TextView txtName, txtSymbol, txtValue;

        ConstantViewHolder(@NonNull View itemView) {
            super(itemView);
            txtName = itemView.findViewById(R.id.txtName);
            txtSymbol = itemView.findViewById(R.id.txtSymbol);
            txtValue = itemView.findViewById(R.id.txtValue);
        }
    }
}