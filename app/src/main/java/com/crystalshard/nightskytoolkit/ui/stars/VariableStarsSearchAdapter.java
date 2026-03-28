package com.crystalshard.nightskytoolkit.ui.stars;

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
import com.crystalshard.nightskytoolkit.data.VariableStarSearchResult;

import java.util.ArrayList;

public class VariableStarsSearchAdapter extends RecyclerView.Adapter<VariableStarsSearchAdapter.MyViewHolder> {

    ArrayList<VariableStarSearchResult> dm;
    Activity activity;

    public VariableStarsSearchAdapter(Activity activity, ArrayList<VariableStarSearchResult> dados) {
        this.dm = dados;
        this.activity = activity;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_variable_star_result, parent, false);
        return new MyViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        VariableStarSearchResult event = dm.get(position);

        holder.txtName.setText(event.getName());

        // Constrói "Mira Ceti • Mag: 5.8-15.2" usando a lógica embutida na classe de dados
        String details = event.getVariableType() + " • MAG: " + event.getCombinedMagnitude();
        holder.txtDetails.setText(details);

        holder.itemView.setOnClickListener(v -> {
            activity.getSharedPreferences("user_info", MODE_PRIVATE)
                    .edit()
                    .putString("VariableStarID", event.getId())
                    .apply();

            NavController navController = Navigation.findNavController(v);
            // Crie esta rota no seu nav_graph: nav_variable_stars_search -> nav_variable_stars_details
            navController.navigate(R.id.nav_variable_stars_details);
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