package com.crystalshard.nightskytoolkit.ui.general;

import static android.content.Context.MODE_PRIVATE;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;
import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.data.WhatsUpResult;
import java.util.ArrayList;

public class WhatsUpNowAdapter extends RecyclerView.Adapter<WhatsUpNowAdapter.MyViewHolder> {
    ArrayList<WhatsUpResult> dm;
    Activity activity;

    public WhatsUpNowAdapter(Activity activity, ArrayList<WhatsUpResult> dados) {
        this.dm = dados;
        this.activity = activity;

    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.eventrow_expanded, parent, false);
        return new MyViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        WhatsUpResult event = dm.get(position);
        String[] partes = event.getDescription().split("<br/>");
        if(partes.length == 2){
            holder.row2.setVisibility(View.GONE);
            holder.row1.setText(partes[0]);
            holder.row3.setText(partes[1]);
        } else{
            holder.row2.setVisibility(View.VISIBLE);
            holder.row1.setText(partes[0]);
            holder.row2.setText(partes[1]);
            holder.row3.setText(partes[2]);
        }

        holder.eventLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(event.getEventType().contains("Ephemerides-")){
                    String object = event.getEventType().replace("Ephemerides-", "");
                    activity.getSharedPreferences("Ephemerides", MODE_PRIVATE).edit().putString("object", object).apply();
                    NavController navController = Navigation.findNavController(v);
                    navController.navigate(R.id.action_nav_whats_up_now_to_nav_ephemerides);
                } else if (event.getEventType().contains("Caldwell-")) {
                    String id = event.getEventType().replace("Caldwell-C", "");
                    activity.getSharedPreferences("caldwell_info", MODE_PRIVATE).edit().putString("id", id).apply();
                    NavController navController = Navigation.findNavController(v);
                    navController.navigate(R.id.action_nav_whats_up_now_to_nav_caldwell_details);
                } else if (event.getEventType().contains("Messier-")) {
                    String id = event.getEventType().replace("Messier-M", "");
                    activity.getSharedPreferences("messier_info", MODE_PRIVATE).edit().putString("id", id).apply();
                    NavController navController = Navigation.findNavController(v);
                    navController.navigate(R.id.action_nav_whats_up_now_to_nav_messier_details);
                }

            }
        });

    }

    @Override
    public int getItemCount() {
        return dm.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder{
        TextView row1, row2, row3;
        LinearLayout eventLayout;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            row1 = itemView.findViewById(R.id.row1);
            row2 = itemView.findViewById(R.id.row2);
            row3 = itemView.findViewById(R.id.row3);
            eventLayout = itemView.findViewById(R.id.eventLayout);

        }
    }

}
