package com.crystalshard.nightskytoolkit.ui.earth_and_moon;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.data.SolarListData;
import com.crystalshard.nightskytoolkit.data.WhatsUpResult;

import java.util.ArrayList;
import java.util.List;

public class SolarCalendarAdapter extends RecyclerView.Adapter<SolarCalendarAdapter.MyViewHolder> {
    private final Context context;
    List<SolarListData> dm;

    public SolarCalendarAdapter(Context context , List<SolarListData> dados) {
        this.context = context;
        this.dm = dados;

    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.eventrow_solar, parent, false);
        return new MyViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        SolarListData event = dm.get(position);

        if(position < 9){
            holder.day.setText("0" + (position + 1));
        } else{
            holder.day.setText(String.valueOf(position + 1));
        }
        holder.row1.setText(context.getResources().getString(R.string.rise) + ": " + event.sunRise + " " + context.getResources().getString(R.string.set) + ": " + event.sunSet);
        holder.row2.setText(context.getResources().getString(R.string.twilight_start_full) + ": " + event.civilTwilightStarts + " " + event.nauticalTwilightStarts + " " + event.astroTwilightStarts);
        holder.row3.setText(context.getResources().getString(R.string.twilight_end_full) + ": " + event.astroTwilightEnds + " " + event.nauticalTwilightEnds + " " + event.civilTwilightEnds);

    }

    @Override
    public int getItemCount() {
        return dm.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder{
        TextView day, row1, row2, row3;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            day = itemView.findViewById(R.id.day);
            row1 = itemView.findViewById(R.id.row1);
            row2 = itemView.findViewById(R.id.row2);
            row3 = itemView.findViewById(R.id.row3);

        }
    }

}
