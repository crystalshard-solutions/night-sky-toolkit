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
import com.crystalshard.nightskytoolkit.data.BinaryStarSearchResult;
import com.crystalshard.utils.Utility;

import java.util.ArrayList;

public class BinaryStarsSearchAdapter extends RecyclerView.Adapter<BinaryStarsSearchAdapter.MyViewHolder> {

    ArrayList<BinaryStarSearchResult> dm;
    Activity activity;
    private final double DOUBLE_NULL = -99999.0d;

    public BinaryStarsSearchAdapter(Activity activity, ArrayList<BinaryStarSearchResult> dados) {
        this.dm = dados;
        this.activity = activity;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_binary_star_result, parent, false);
        return new MyViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        BinaryStarSearchResult event = dm.get(position);

        holder.txtName.setText(event.getName());

        String details = event.getOtherDesignations();

        if (event.getMagnitudeA() != DOUBLE_NULL) {
            String magStr = " • MAG: " + Utility.decimalShortFormat.format(event.getMagnitudeA());
            if (event.getMagnitudeB() != DOUBLE_NULL) {
                magStr += ", " + Utility.decimalShortFormat.format(event.getMagnitudeB());
            }
            details += magStr;
        }

        holder.txtDetails.setText(details);

        holder.itemView.setOnClickListener(v -> {
            activity.getSharedPreferences("user_info", MODE_PRIVATE)
                    .edit()
                    .putString("BinaryStarID", event.getId())
                    .apply();

            NavController navController = Navigation.findNavController(v);
            navController.navigate(R.id.nav_binary_stars_details);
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