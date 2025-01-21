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
import com.crystalshard.tables.DateTime;
import com.crystalshard.tables.EclipseData;
import com.crystalshard.utils.Utility;

import java.util.List;

public class EclipsesAdapter extends RecyclerView.Adapter<EclipsesAdapter.MyViewHolder> {
    private final Context context;
    List<EclipseData> dm;
    boolean solar;

    public EclipsesAdapter(Context context , List<EclipseData> dados, boolean solar) {
        this.context = context;
        this.dm = dados;
        this.solar = solar;

    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v;
        if(solar){
            v = LayoutInflater.from(parent.getContext()).inflate(R.layout.eventrow_eclipse_solar, parent, false);
        } else{
            v = LayoutInflater.from(parent.getContext()).inflate(R.layout.eventrow_eclipse_lunar, parent, false);
        }
        return new MyViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        EclipseData event = dm.get(position);
        if(solar){
            holder.row1.setText(Utility.dateTimeFormat.format(DateTime.getCurrentTimefromUTC(event.maximumEclipse).getTime()));
            holder.row2.setText(event.totality);
        } else{
            holder.row1.setText(Utility.dateTimeFormat.format(DateTime.getCurrentTimefromUTC(event.firstContactPenumbra).getTime()));
            holder.row2.setText(Utility.dateTimeFormat.format(DateTime.getCurrentTimefromUTC(event.lastContactPenumbra).getTime()));
            holder.row3.setText(event.type);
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
