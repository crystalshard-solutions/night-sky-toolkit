package com.crystalshard.nightskytoolkit.ui.home;

import static android.content.Context.MODE_PRIVATE;
import android.app.Activity;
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

        // Lógica de Cores Alternadas (Stellar Palette)
        // @color/stellar_bg_panel (Dark Navy) e @color/stroke (Deep Navy)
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

            // 1. Lógica de Tempo (Hoje / Em X dias)
            Calendar now = Calendar.getInstance();
            now.set(Calendar.HOUR_OF_DAY, 0);
            now.set(Calendar.MINUTE, 0);
            now.set(Calendar.SECOND, 0);
            now.set(Calendar.MILLISECOND, 0);

            Calendar eventDate = (Calendar) event.date.clone();
            eventDate.set(Calendar.HOUR_OF_DAY, 0);
            eventDate.set(Calendar.MINUTE, 0);
            eventDate.set(Calendar.SECOND, 0);
            eventDate.set(Calendar.MILLISECOND, 0);

            long diff = eventDate.getTimeInMillis() - now.getTimeInMillis();
            long daysLeft = diff / (1000 * 60 * 60 * 24);

            String timing;
            if (daysLeft <= 0) {
                timing = activity.getString(R.string.today) + "!";
            } else {
                timing = activity.getString(R.string.in) + " " + daysLeft + " " + activity.getString(R.string.days_not_capital);
            }
            binding.txtEventDescription.setText(timing + " • " + event.description);

            // 2. Seleção de Ícones Genéricos do Sistema Android
            String tag = event.eventTag;
            int iconRes;

            if (tag.startsWith("Comet|")) {
                iconRes = android.R.drawable.ic_menu_send;
            } else if (tag.equals("Meteor Shower")) {
                iconRes = android.R.drawable.star_on;
            } else if (tag.equals("Eclipse")) {
                iconRes = android.R.drawable.presence_invisible;
            } else if (tag.startsWith("Planetary|") || tag.equals("Conjunction")) {
                iconRes = android.R.drawable.presence_online;
            } else if (tag.startsWith("Ephemerides|")) {
                iconRes = android.R.drawable.ic_menu_month;
            } else {
                iconRes = android.R.drawable.ic_menu_my_calendar;
            }

            binding.imgEventIcon.setImageResource(iconRes);

            // 3. Lógica de Clique e Navegação
            itemView.setOnClickListener(v -> {
                NavController navController = Navigation.findNavController(v);

                if (tag.startsWith("Comet|")) {
                    String cometName = tag.replace("Comet|", "");
                    activity.getSharedPreferences("comet_info", MODE_PRIVATE)
                            .edit().putString("cometName", cometName).apply();
                    navController.navigate(R.id.nav_comet_details);

                } else if (tag.startsWith("Ephemerides|")) {
                    // Agora 'object' possui a string exatamente como o seu strings.xml a define
                    String object = tag.replace("Ephemerides|", "");
                    activity.getSharedPreferences("Ephemerides", MODE_PRIVATE)
                            .edit().putString("object", object).apply();
                    navController.navigate(R.id.nav_ephemerides);

                } else if (tag.startsWith("Planetary|")) {
                    String planetEnumStr = tag.replace("Planetary|", "");
                    // Passa o Enum em string caso a próxima tela precise focar no planeta clicado
                    activity.getSharedPreferences("PlanetaryEvents", MODE_PRIVATE)
                            .edit().putString("selected_planet", planetEnumStr).apply();
                    navController.navigate(event.destinationId);

                } else {
                    navController.navigate(event.destinationId);
                }
            });
        }
    }
}