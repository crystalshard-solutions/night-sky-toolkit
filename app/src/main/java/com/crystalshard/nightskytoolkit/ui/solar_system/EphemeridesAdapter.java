package com.crystalshard.nightskytoolkit.ui.solar_system;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.data.TableItem;
import java.util.ArrayList;
import java.util.List;

public class EphemeridesAdapter extends RecyclerView.Adapter<EphemeridesAdapter.MyViewHolder> {
    List<TableItem> dm;

    public EphemeridesAdapter(List<TableItem> dados) {
        this.dm = dados;

    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.eventrow_ephemeride, parent, false);
        return new MyViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        TableItem event = dm.get(position);
        if (event.isHeader()){
            holder.header.setVisibility(View.VISIBLE);
            holder.header.setText(event.getLabel());
            holder.column1.setVisibility(View.GONE);
            holder.column2.setVisibility(View.GONE);
        }
        else{
            holder.header.setVisibility(View.GONE);
            holder.column1.setText(event.getLabel());
            holder.column2.setText(event.getText());
        }

    }

    @Override
    public int getItemCount() {
        return dm.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder{
        TextView header, column1, column2;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            header = itemView.findViewById(R.id.header);
            column1 = itemView.findViewById(R.id.column1);
            column2 = itemView.findViewById(R.id.column2);

        }
    }

}
