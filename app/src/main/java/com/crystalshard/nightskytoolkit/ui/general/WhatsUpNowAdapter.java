package com.crystalshard.nightskytoolkit.ui.general;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.data.UpcomingEventResult;
import com.crystalshard.nightskytoolkit.data.WhatsUpResult;

import java.text.SimpleDateFormat;
import java.util.ArrayList;

public class WhatsUpNowAdapter extends RecyclerView.Adapter<WhatsUpNowAdapter.MyViewHolder> {
    ArrayList<WhatsUpResult> dm;

    public WhatsUpNowAdapter(ArrayList<WhatsUpResult> dados) {
        this.dm = dados;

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


    }

    @Override
    public int getItemCount() {
        return dm.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder{
        TextView row1, row2, row3;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            row1 = itemView.findViewById(R.id.row1);
            row2 = itemView.findViewById(R.id.row2);
            row3 = itemView.findViewById(R.id.row3);

        }
    }

}
