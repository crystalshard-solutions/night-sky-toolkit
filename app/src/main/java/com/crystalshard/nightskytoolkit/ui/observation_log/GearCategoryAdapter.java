package com.crystalshard.nightskytoolkit.ui.observation_log;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.data.EquipmentCategory;
import com.crystalshard.nightskytoolkit.data.EquipmentItem;
import com.crystalshard.nightskytoolkit.database.OLLogItemTable;

import java.util.List;

public class GearCategoryAdapter extends RecyclerView.Adapter<GearCategoryAdapter.CategoryViewHolder> {

    // 1. Criamos uma interface para comunicar o clique
    public interface OnGearItemClickListener {
        void onGearItemClick(String itemType, int itemId);
        void onGearItemDelete(String itemType, int itemId, String itemName);
    }

    private final List<EquipmentCategory> categories;
    private final Context context;
    private final OnGearItemClickListener listener; // Adicionamos o listener

    // 2. Atualizamos o construtor para receber o listener
    public GearCategoryAdapter(Context context, List<EquipmentCategory> categories, OnGearItemClickListener listener) {
        this.context = context;
        this.categories = categories;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CategoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_gear_category_card, parent, false);
        return new CategoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CategoryViewHolder holder, int position) {
        EquipmentCategory category = categories.get(position);

        holder.txtCategoryName.setText(category.title);
        holder.imgCategoryIcon.setImageResource(getIconForCategory(category.type));
        holder.txtItemCount.setText(String.valueOf(category.items.size()));

        holder.itemsContainer.removeAllViews();

        // Dentro do for (EquipmentItem item : category.items) no onBindViewHolder:

        for (EquipmentItem item : category.items) {
            View childView = LayoutInflater.from(context).inflate(R.layout.item_gear_child, holder.itemsContainer, false);

            TextView txtName = childView.findViewById(R.id.txtItemName);
            ImageView btnEdit = childView.findViewById(R.id.btnEdit);
            ImageView btnDelete = childView.findViewById(R.id.btnDelete);

            txtName.setText(item.name);

            // Clique no nome ou no lápis abre a edição
            View.OnClickListener editListener = v -> {
                if (listener != null) listener.onGearItemClick(item.itemType, item.id);
            };
            txtName.setOnClickListener(editListener);
            btnEdit.setOnClickListener(editListener);

            // Clique na lixeira dispara a exclusão
            btnDelete.setOnClickListener(v -> {
                if (listener != null) listener.onGearItemDelete(item.itemType, item.id, item.name);
            });

            holder.itemsContainer.addView(childView);
        }

        // 4. Dispara o listener ao clicar em Adicionar Novo (ID 0)
        holder.btnAddNew.setOnClickListener(v -> {
            if (listener != null) listener.onGearItemClick(category.type, 0);
        });

        boolean isExpanded = category.isExpanded;
        holder.expandedContent.setVisibility(isExpanded ? View.VISIBLE : View.GONE);
        holder.imgChevron.setRotation(isExpanded ? 180f : 0f);

        holder.headerLayout.setOnClickListener(v -> {
            category.isExpanded = !category.isExpanded;
            notifyItemChanged(position);
        });
    }

    @Override
    public int getItemCount() {
        return categories.size();
    }

    // A classe ViewHolder e o método getIconForCategory continuam iguais...
    public static class CategoryViewHolder extends RecyclerView.ViewHolder {
        LinearLayout headerLayout, expandedContent, itemsContainer;
        TextView txtCategoryName, txtItemCount, btnAddNew;
        ImageView imgChevron, imgCategoryIcon;

        public CategoryViewHolder(@NonNull View itemView) {
            super(itemView);
            headerLayout = itemView.findViewById(R.id.headerLayout);
            expandedContent = itemView.findViewById(R.id.expandedContent);
            itemsContainer = itemView.findViewById(R.id.itemsContainer);
            txtCategoryName = itemView.findViewById(R.id.txtCategoryName);
            txtItemCount = itemView.findViewById(R.id.txtItemCount);
            btnAddNew = itemView.findViewById(R.id.btnAddNew);
            imgChevron = itemView.findViewById(R.id.imgChevron);
            imgCategoryIcon = itemView.findViewById(R.id.imgCategoryIcon);
        }
    }

    private int getIconForCategory(String itemType) {
        switch (itemType) {
            case OLLogItemTable.COLUMN_TELESCOPE: return android.R.drawable.ic_menu_zoom;
            case OLLogItemTable.COLUMN_MOUNT: return android.R.drawable.ic_menu_compass;
            case OLLogItemTable.COLUMN_EYEPIECE: return android.R.drawable.ic_menu_view;
            case OLLogItemTable.COLUMN_CAMERA: return android.R.drawable.ic_menu_camera;
            case OLLogItemTable.COLUMN_LOCATION: return android.R.drawable.ic_menu_mylocation;
            default: return android.R.drawable.ic_menu_manage;
        }
    }
}