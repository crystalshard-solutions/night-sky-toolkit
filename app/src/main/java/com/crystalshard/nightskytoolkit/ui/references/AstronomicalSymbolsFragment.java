package com.crystalshard.nightskytoolkit.ui.references;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;

import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.databinding.FragmentAstronomicalSymbolsBinding;

import java.util.ArrayList;
import java.util.List;

public class AstronomicalSymbolsFragment extends Fragment {

    private FragmentAstronomicalSymbolsBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentAstronomicalSymbolsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        List<AstronomicalSymbolsAdapter.SymbolModel> items = new ArrayList<>();

        // Sistema Solar
        items.add(new AstronomicalSymbolsAdapter.SymbolModel(getString(R.string.solar_system), true));
        items.add(new AstronomicalSymbolsAdapter.SymbolModel(getString(R.string.sun), "☉"));
        items.add(new AstronomicalSymbolsAdapter.SymbolModel(getString(R.string.moon), "⚪"));
        items.add(new AstronomicalSymbolsAdapter.SymbolModel(getString(R.string.mercury), "☿"));
        items.add(new AstronomicalSymbolsAdapter.SymbolModel(getString(R.string.venus), "♀"));
        items.add(new AstronomicalSymbolsAdapter.SymbolModel(getString(R.string.earth), "♁"));
        items.add(new AstronomicalSymbolsAdapter.SymbolModel(getString(R.string.mars), "♂"));
        items.add(new AstronomicalSymbolsAdapter.SymbolModel(getString(R.string.jupiter), "♃"));
        items.add(new AstronomicalSymbolsAdapter.SymbolModel(getString(R.string.saturn), "♄"));
        items.add(new AstronomicalSymbolsAdapter.SymbolModel(getString(R.string.uranus), "⛢"));
        items.add(new AstronomicalSymbolsAdapter.SymbolModel(getString(R.string.neptune), "♆"));

        // Zodíaco
        items.add(new AstronomicalSymbolsAdapter.SymbolModel(getString(R.string.zodiac), true));
        items.add(new AstronomicalSymbolsAdapter.SymbolModel(getString(R.string.aries), "♈"));
        items.add(new AstronomicalSymbolsAdapter.SymbolModel(getString(R.string.taurus), "♉"));
        items.add(new AstronomicalSymbolsAdapter.SymbolModel(getString(R.string.gemini), "♊"));
        items.add(new AstronomicalSymbolsAdapter.SymbolModel(getString(R.string.cancer), "♋"));
        items.add(new AstronomicalSymbolsAdapter.SymbolModel(getString(R.string.leo), "♌"));
        items.add(new AstronomicalSymbolsAdapter.SymbolModel(getString(R.string.virgo), "♍"));
        items.add(new AstronomicalSymbolsAdapter.SymbolModel(getString(R.string.libra), "♎"));
        items.add(new AstronomicalSymbolsAdapter.SymbolModel(getString(R.string.scorpius), "♏"));
        items.add(new AstronomicalSymbolsAdapter.SymbolModel(getString(R.string.sagittarius), "♐"));
        items.add(new AstronomicalSymbolsAdapter.SymbolModel(getString(R.string.capricornicus), "♑"));
        items.add(new AstronomicalSymbolsAdapter.SymbolModel(getString(R.string.aquarius), "♒"));
        items.add(new AstronomicalSymbolsAdapter.SymbolModel(getString(R.string.piscis), "♓"));

        // Outros
        items.add(new AstronomicalSymbolsAdapter.SymbolModel(getString(R.string.other), true));
        items.add(new AstronomicalSymbolsAdapter.SymbolModel(getString(R.string.ascending_node), "☊"));
        items.add(new AstronomicalSymbolsAdapter.SymbolModel(getString(R.string.descending_node), "☋"));
        items.add(new AstronomicalSymbolsAdapter.SymbolModel(getString(R.string.conjunction), "☌"));
        items.add(new AstronomicalSymbolsAdapter.SymbolModel(getString(R.string.opposition), "☍"));
        items.add(new AstronomicalSymbolsAdapter.SymbolModel(getString(R.string.quadrature), "□"));
        items.add(new AstronomicalSymbolsAdapter.SymbolModel(getString(R.string.comet), "☄"));
        items.add(new AstronomicalSymbolsAdapter.SymbolModel(getString(R.string.star), "★"));

        AstronomicalSymbolsAdapter adapter = new AstronomicalSymbolsAdapter(requireContext(), items);

        // Grid com 3 colunas
        GridLayoutManager layoutManager = new GridLayoutManager(getContext(), 3);
        layoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() {
            @Override
            public int getSpanSize(int position) {
                // Se for cabeçalho, ocupa as 3 colunas. Se for símbolo, ocupa 1.
                return adapter.getItemViewType(position) == AstronomicalSymbolsAdapter.TYPE_HEADER ? 3 : 1;
            }
        });

        binding.recyclerView.setLayoutManager(layoutManager);
        binding.recyclerView.setAdapter(adapter);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}