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
import com.crystalshard.nightskytoolkit.data.UpcomingEventResult;
import com.crystalshard.utils.Utility;
import java.util.ArrayList;

public class UpcomingAdapter extends RecyclerView.Adapter<UpcomingAdapter.MyViewHolder> {
    ArrayList<UpcomingEventResult> dm;
    Activity activity;

    public UpcomingAdapter(Activity activity, ArrayList<UpcomingEventResult> dados) {
        this.dm = dados;
        this.activity = activity;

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
        String dt = Utility.dateTimeFormat.format(event.getDate().getTime());
        holder.datetext.setText(dt);
        holder.descriptiontext.setText(event.getDescription());

        holder.eventLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(event.getEventType().contains("Ephemerides-")){
                    String object = event.getEventType().replace("Ephemerides-", "");
                    activity.getSharedPreferences("Ephemerides", MODE_PRIVATE).edit().putString("object", object).apply();
                    NavController navController = Navigation.findNavController(v);
                    navController.navigate(R.id.action_nav_upcoming_events_to_nav_ephemerides);
                } else if (event.getEventType().contains("Conjunction")) {
                    NavController navController = Navigation.findNavController(v);
                    navController.navigate(R.id.action_nav_upcoming_events_to_nav_conjunction_opposition);
                } else if (event.getEventType().contains("Equinox")) {
                    NavController navController = Navigation.findNavController(v);
                    navController.navigate(R.id.action_nav_upcoming_events_to_nav_equinoxes);
                } else if (event.getEventType().contains("Eclipse")) {
                    NavController navController = Navigation.findNavController(v);
                    navController.navigate(R.id.action_nav_upcoming_events_to_nav_eclipses);
                } else if (event.getEventType().contains("Meteor Shower")) {
                    NavController navController = Navigation.findNavController(v);
                    navController.navigate(R.id.action_nav_upcoming_events_to_nav_meteor_showers);
                } else if(event.getEventType().contains("Comet-")){
                    String object = event.getEventType().replace("Comet-", "");
                    activity.getSharedPreferences("comet_info", MODE_PRIVATE).edit().putString("cometName", object).apply();
                    NavController navController = Navigation.findNavController(v);
                    navController.navigate(R.id.action_nav_upcoming_events_to_nav_comet_details);
                }

            }
        });

    }

    @Override
    public int getItemCount() {
        return dm.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder{
        TextView datetext, descriptiontext;
        LinearLayout eventLayout;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            datetext = itemView.findViewById(R.id.date);
            descriptiontext = itemView.findViewById(R.id.description);
            eventLayout = itemView.findViewById(R.id.eventLayout);

        }
    }

}
