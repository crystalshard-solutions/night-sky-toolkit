package com.crystalshard.nightskytoolkit.ui.general;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.data.UpcomingEventResult;

import java.text.SimpleDateFormat;
import java.util.ArrayList;

public class UpcomingAdapter extends RecyclerView.Adapter<UpcomingAdapter.MyViewHolder> {
    ArrayList<UpcomingEventResult> dm;

    public UpcomingAdapter(ArrayList<UpcomingEventResult> dados) {
        this.dm = dados;

    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.eventrow_normal, parent, false);
        return new MyViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        UpcomingEventResult event = dm.get(position);
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        String dt = dateFormat.format(event.getDate().getTime());
        holder.datetext.setText(dt + " (UTC)");
        holder.descriptiontext.setText(event.getDescription());

    }

    @Override
    public int getItemCount() {
        return dm.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder{
        TextView datetext, descriptiontext;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            datetext = itemView.findViewById(R.id.date);
            descriptiontext = itemView.findViewById(R.id.description);

        }
    }

}
