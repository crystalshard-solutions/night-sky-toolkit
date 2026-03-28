package com.crystalshard.nightskytoolkit.ui.deep_sky;

import static android.content.Context.MODE_PRIVATE;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;

import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.data.NGCICSearchResult;

import java.util.ArrayList;

public class NgcIcSearchAdapter extends RecyclerView.Adapter<NgcIcSearchAdapter.MyViewHolder> {

    ArrayList<NGCICSearchResult> dm;
    Activity activity;

    public NgcIcSearchAdapter(Activity activity, ArrayList<NGCICSearchResult> dados) {
        this.dm = dados;
        this.activity = activity;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Apontando para o layout específico do NGC/IC que criamos
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_ngc_ic_result, parent, false);
        return new MyViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        NGCICSearchResult event = dm.get(position);

        // Seta o nome formatado (ex: "NGC 1976")
        holder.txtName.setText(event.getName());

        // Puxa o tipo já traduzido e junta com as outras designações, se existirem
        String details = event.getTypeDescription(activity);
        if (event.getOtherDesignations() != null && !event.getOtherDesignations().isEmpty()) {
            details += " • " + event.getOtherDesignations();
        }
        holder.txtDetails.setText(details);

        // Ação de clique e navegação
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Salva o ID do objeto para a tela de detalhes ler
                activity.getSharedPreferences("user_info", MODE_PRIVATE)
                        .edit()
                        .putString("NGCICID", event.getId())
                        .apply();

                NavController navController = Navigation.findNavController(v);
                // Ajuste este R.id se a sua action no nav_graph tiver outro nome
                navController.navigate(R.id.nav_ngc_ic_catalog_details);
            }
        });
    }

    @Override
    public int getItemCount() {
        return dm.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        TextView txtName, txtDetails;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            txtName = itemView.findViewById(R.id.txtName);
            txtDetails = itemView.findViewById(R.id.txtDetails);
        }
    }
}