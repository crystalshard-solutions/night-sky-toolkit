package com.crystalshard.nightskytoolkit.ui.home;

import static android.content.Context.MODE_PRIVATE;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;
import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.databinding.ItemFeaturedEventCardBinding;
import java.util.Calendar;
import java.util.List;

public class FeaturedEventsAdapter extends RecyclerView.Adapter<FeaturedEventsAdapter.EventViewHolder> {

    private final List<HomeFragment.FeaturedEventModel> eventList;
    private final Activity activity;

    public FeaturedEventsAdapter(Activity activity, List<HomeFragment.FeaturedEventModel> eventList) {
        this.activity = activity;
        this.eventList = eventList;
    }

    @NonNull
    @Override
    public EventViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemFeaturedEventCardBinding binding = ItemFeaturedEventCardBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new EventViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull EventViewHolder holder, int position) {
        HomeFragment.FeaturedEventModel event = eventList.get(position);
        int color = (position % 2 == 0) ? 0xFF111421 : 0xFF1E2235;
        holder.binding.getRoot().setCardBackgroundColor(color);
        holder.bind(event, activity);
    }

    @Override
    public int getItemCount() {
        return eventList.size();
    }

    static class EventViewHolder extends RecyclerView.ViewHolder {
        private final ItemFeaturedEventCardBinding binding;

        public EventViewHolder(ItemFeaturedEventCardBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(HomeFragment.FeaturedEventModel event, Activity activity) {
            binding.txtEventTitle.setText(event.title);

            Calendar now = Calendar.getInstance();
            long daysLeft = (event.date.getTimeInMillis() - now.getTimeInMillis()) / (1000 * 60 * 60 * 24);
            String timing = (daysLeft <= 0) ? activity.getString(R.string.today) + "!" : activity.getString(R.string.in) + " " + daysLeft + " " + activity.getString(R.string.days_not_capital);
            binding.txtEventDescription.setText(timing + " • " + event.description);

            // Ícone dinâmico
            binding.imgEventIcon.setImageResource(event.eventTag.contains("Comet-") ?
                    android.R.drawable.btn_star_big_on : android.R.drawable.ic_menu_my_calendar);

            // Lógica de clique idêntica ao seu UpcomingAdapter
            itemView.setOnClickListener(v -> {
                NavController navController = Navigation.findNavController(v);
                String tag = event.eventTag;

                if (tag.contains("Comet-")) {
                    String cometName = tag.replace("Comet-", "");
                    activity.getSharedPreferences("comet_info", MODE_PRIVATE)
                            .edit().putString("cometName", cometName).apply();
                    navController.navigate(R.id.nav_comet_details);

                } else if (tag.contains("Ephemerides-")) {
                    String object = tag.replace("Ephemerides-", "");
                    activity.getSharedPreferences("Ephemerides", MODE_PRIVATE)
                            .edit().putString("object", object).apply();
                    navController.navigate(R.id.nav_ephemerides);

                } else {
                    // Navegação padrão para Meteoros, Eclipses, etc.
                    navController.navigate(event.destinationId);
                }
            });
        }
    }

}