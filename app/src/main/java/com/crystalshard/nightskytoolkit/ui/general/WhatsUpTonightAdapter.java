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

public class WhatsUpTonightAdapter extends RecyclerView.Adapter<WhatsUpTonightAdapter.MyViewHolder> {
    ArrayList<WhatsUpResult> dm;
    Activity activity;

    public WhatsUpTonightAdapter(Activity activity, ArrayList<WhatsUpResult> dados) {
        this.dm = dados;
        this.activity = activity;

    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.eventrow_resizeble, parent, false);
        return new MyViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        WhatsUpResult event = dm.get(position);
        String[] partes = event.getDescription().split("<br/>");
        if(partes.length == 5) {
            holder.row2.setVisibility(View.VISIBLE);
            holder.row3.setVisibility(View.VISIBLE);
            holder.row4.setVisibility(View.VISIBLE);
            holder.row5.setVisibility(View.VISIBLE);
            holder.row1.setText(partes[0]);
            holder.row2.setText(partes[1]);
            holder.row3.setText(partes[2]);
            holder.row4.setText(partes[3]);
            holder.row5.setText(partes[4]);
        } else if(partes.length == 4){
            holder.row2.setVisibility(View.VISIBLE);
            holder.row3.setVisibility(View.VISIBLE);
            holder.row4.setVisibility(View.VISIBLE);
            holder.row1.setText(partes[0]);
            holder.row2.setText(partes[1]);
            holder.row3.setText(partes[2]);
            holder.row4.setText(partes[3]);
            holder.row5.setVisibility(View.GONE);
        } else if(partes.length == 3){
            holder.row2.setVisibility(View.VISIBLE);
            holder.row3.setVisibility(View.VISIBLE);
            holder.row1.setText(partes[0]);
            holder.row2.setText(partes[1]);
            holder.row3.setText(partes[2]);
            holder.row4.setVisibility(View.GONE);
            holder.row5.setVisibility(View.GONE);
        } else if(partes.length == 2){
            holder.row2.setVisibility(View.VISIBLE);
            holder.row1.setText(partes[0]);
            holder.row2.setText(partes[1]);
            holder.row3.setVisibility(View.GONE);
            holder.row4.setVisibility(View.GONE);
            holder.row5.setVisibility(View.GONE);
        } else if(partes.length == 1){
            holder.row1.setText(partes[0]);
            holder.row2.setVisibility(View.GONE);
            holder.row3.setVisibility(View.GONE);
            holder.row4.setVisibility(View.GONE);
            holder.row5.setVisibility(View.GONE);
        }

        holder.eventLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(event.getEventType().contains("Ephemerides-")){
                    String object = event.getEventType().replace("Ephemerides-", "");
                    activity.getSharedPreferences("Ephemerides", MODE_PRIVATE).edit().putString("object", object).apply();
                    NavController navController = Navigation.findNavController(v);
                    navController.navigate(R.id.action_nav_whats_up_tonight_to_nav_ephemerides);
                }

            }
        });

    }

    @Override
    public int getItemCount() {
        return dm.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder{
        TextView row1, row2, row3, row4, row5;
        LinearLayout eventLayout;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            row1 = itemView.findViewById(R.id.row1);
            row2 = itemView.findViewById(R.id.row2);
            row3 = itemView.findViewById(R.id.row3);
            row4 = itemView.findViewById(R.id.row4);
            row5 = itemView.findViewById(R.id.row5);
            eventLayout = itemView.findViewById(R.id.eventLayout);

        }
    }

}
