package com.crystalshard.nightskytoolkit.ui.deep_sky;
import static android.content.Context.MODE_PRIVATE;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;
import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.data.CaldwellSearchResult;
import com.google.android.material.card.MaterialCardView;

import java.util.ArrayList;

public class CaldwellCatalogAdapter extends RecyclerView.Adapter<CaldwellCatalogAdapter.MyViewHolder>{
    ArrayList<CaldwellSearchResult> dm;
    Activity activity;

    public CaldwellCatalogAdapter(Activity activity, ArrayList<CaldwellSearchResult> dados) {
        this.dm = dados;
        this.activity = activity;

    }

    @NonNull
    @Override
    public CaldwellCatalogAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.eventrow_caldwell, parent, false);
        return new CaldwellCatalogAdapter.MyViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull CaldwellCatalogAdapter.MyViewHolder holder, int position) {

        CaldwellSearchResult event = dm.get(position);
        holder.row1.setText(event.getName());
        holder.row2.setText(event.getType());
        holder.row3.setText(event.getOtherDesignations());
        String imageName = "c" + event.getId();
        int resID = holder.itemView.getResources().getIdentifier(imageName, "drawable", activity.getPackageName());
        holder.image.setImageResource(resID);

        holder.eventLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                activity.getSharedPreferences("caldwell_info", MODE_PRIVATE).edit().putString("id", event.getId()).apply();
                NavController navController = Navigation.findNavController(v);
                navController.navigate(R.id.action_nav_caldwell_catalog_to_nav_caldwell_details);
            }
        });

    }

    @Override
    public int getItemCount() {
        return dm.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder{
        TextView row1, row2, row3;
        ImageView image;
        MaterialCardView eventLayout;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            row1 = itemView.findViewById(R.id.row1);
            row2 = itemView.findViewById(R.id.row2);
            row3 = itemView.findViewById(R.id.row3);
            image = itemView.findViewById(R.id.image);
            eventLayout = itemView.findViewById(R.id.eventLayout);

        }
    }

}


