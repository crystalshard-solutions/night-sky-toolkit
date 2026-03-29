package com.crystalshard.nightskytoolkit.ui.observation_log;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.data.LogEntryModel;
import com.crystalshard.nightskytoolkit.data.SpinnerElement;
import com.crystalshard.tables.DateTime;
import com.crystalshard.utils.Utility;

import java.util.List;

public class LogEntriesAdapter extends RecyclerView.Adapter<LogEntriesAdapter.LogViewHolder> {

    private final List<LogEntryModel> items;
    private final OnLogClickListener listener;
    private final double timezone;
    private final List<SpinnerElement> locations;
    private final Context context;

    public interface OnLogClickListener {
        void onEdit(String id);
        void onDelete(LogEntryModel item, int position);
    }

    public LogEntriesAdapter(Context context, List<LogEntryModel> items, double timezone,
                             List<SpinnerElement> locations, OnLogClickListener listener) {
        this.context = context;
        this.items = items;
        this.timezone = timezone;
        this.locations = locations;
        this.listener = listener;
    }

    @NonNull
    @Override
    public LogViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_log_entry, parent, false);
        return new LogViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LogViewHolder holder, int position) {
        LogEntryModel item = items.get(position);

        holder.txtTarget.setText(item.getTarget());

        // Formata a data (JD -> String Localizada)
        String formattedDate = Utility.dateTimeFormat.format(
                DateTime.getZoneTime(DateTime.getDateFromJD(item.getBeginDateJD()), timezone).getTime()
        );
        holder.txtDate.setText(formattedDate);

        // Busca o nome da localização na lista carregada
        String locationName = context.getString(R.string.none);
        for (SpinnerElement loc : locations) {
            if (loc.getId() == item.getLocationId()) {
                locationName = loc.getmText();
                break;
            }
        }
        holder.txtLocation.setText(locationName);

        holder.itemView.setOnClickListener(v -> listener.onEdit(item.getId()));
        holder.btnDelete.setOnClickListener(v -> listener.onDelete(item, position));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class LogViewHolder extends RecyclerView.ViewHolder {
        TextView txtTarget, txtDate, txtLocation;
        ImageButton btnDelete;

        LogViewHolder(@NonNull View itemView) {
            super(itemView);
            txtTarget = itemView.findViewById(R.id.txtTarget);
            txtDate = itemView.findViewById(R.id.txtDate);
            txtLocation = itemView.findViewById(R.id.txtLocation);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}