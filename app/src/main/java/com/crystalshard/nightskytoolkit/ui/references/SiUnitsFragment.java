package com.crystalshard.nightskytoolkit.ui.references;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.databinding.FragmentSiUnitsBinding;

import java.util.ArrayList;
import java.util.List;

public class SiUnitsFragment extends Fragment {

    private FragmentSiUnitsBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentSiUnitsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        List<SiUnitsAdapter.SiRowModel> items = new ArrayList<>();

        // Unidades Base
        items.add(new SiUnitsAdapter.SiRowModel(getString(R.string.base_unit), getString(R.string.symbol), getString(R.string.quantity), "", true));
        items.add(new SiUnitsAdapter.SiRowModel("metre", "m", getString(R.string.length_lower), "", false));
        items.add(new SiUnitsAdapter.SiRowModel("kilogram", "kg", getString(R.string.mass_lower), "", false));
        items.add(new SiUnitsAdapter.SiRowModel("second", "s", getString(R.string.time), "", false));
        items.add(new SiUnitsAdapter.SiRowModel("ampere", "A", getString(R.string.electric_current_lower), "", false));
        items.add(new SiUnitsAdapter.SiRowModel("kelvin", "K", getString(R.string.temperature_lower), "", false));
        items.add(new SiUnitsAdapter.SiRowModel("mole", "mol", getString(R.string.quantity_substance_lower), "", false));
        items.add(new SiUnitsAdapter.SiRowModel("candela", "cd", getString(R.string.luminous_intensity_lower), "", false));

        // Unidades Derivadas
        items.add(new SiUnitsAdapter.SiRowModel(getString(R.string.derived_unit), getString(R.string.symbol), getString(R.string.quantity), getString(R.string.derivation), true));
        items.add(new SiUnitsAdapter.SiRowModel("hertz", "Hz", getString(R.string.frequency_lower), "s<sup><small>-1</small></sup>", false));
        items.add(new SiUnitsAdapter.SiRowModel("newton", "N", getString(R.string.force_lower), "kg m s<sup><small>-2</small></sup>", false));
        items.add(new SiUnitsAdapter.SiRowModel("pascal", "Pa", getString(R.string.pressure_lower), "N m<sup><small>-2</small></sup>", false));
        items.add(new SiUnitsAdapter.SiRowModel("joule", "J", getString(R.string.energy_lower), "J/s", false));
        items.add(new SiUnitsAdapter.SiRowModel("watt", "W", getString(R.string.power_lower), "W/A", false));
        items.add(new SiUnitsAdapter.SiRowModel("coulomb", "C", getString(R.string.electric_charge_lower), "s A", false));
        items.add(new SiUnitsAdapter.SiRowModel("volt", "V", getString(R.string.voltage_lower), "W/A", false));
        items.add(new SiUnitsAdapter.SiRowModel("farad", "F", getString(R.string.electrical_capacitance_lower), "C/V", false));
        items.add(new SiUnitsAdapter.SiRowModel("ohm", "Ω", getString(R.string.electrical_resistance_lower), "V/A", false));
        items.add(new SiUnitsAdapter.SiRowModel("siemens", "S", getString(R.string.electrical_resistance_lower), "A/V", false));
        items.add(new SiUnitsAdapter.SiRowModel("weber", "Wb", getString(R.string.magnetic_flux_lower), "V s", false));
        items.add(new SiUnitsAdapter.SiRowModel("tesla", "T", getString(R.string.magnetic_field_strength_lower), "Wb m<sup><small>-2</small></sup>", false));
        items.add(new SiUnitsAdapter.SiRowModel("henry", "H", getString(R.string.inductance_lower), "Wb/A", false));
        items.add(new SiUnitsAdapter.SiRowModel("lumen", "lm", getString(R.string.luminous_flux_lower), "cd", false));
        items.add(new SiUnitsAdapter.SiRowModel("lux", "lx", getString(R.string.illuminance_lower), "lm m<sup><small>-2</small></sup>", false));
        items.add(new SiUnitsAdapter.SiRowModel("becquerel", "Bq", getString(R.string.radioactivity_lower), "s<sup><small>-1</small></sup>", false));

        // Prefixos
        items.add(new SiUnitsAdapter.SiRowModel(getString(R.string.prefix), getString(R.string.symbol), getString(R.string.factor), "", true));
        items.add(new SiUnitsAdapter.SiRowModel("yotta-", "Y", "10<sup><small>24</small></sup>", "", false));
        items.add(new SiUnitsAdapter.SiRowModel("zetta-", "Z", "10<sup><small>21</small></sup>", "", false));
        items.add(new SiUnitsAdapter.SiRowModel("exa-", "E", "10<sup><small>18</small></sup>", "", false));
        items.add(new SiUnitsAdapter.SiRowModel("peta-", "P", "10<sup><small>15</small></sup>", "", false));
        items.add(new SiUnitsAdapter.SiRowModel("tera-", "T", "10<sup><small>12</small></sup>", "", false));
        items.add(new SiUnitsAdapter.SiRowModel("giga-", "G", "10<sup><small>9</small></sup>", "", false));
        items.add(new SiUnitsAdapter.SiRowModel("mega-", "M", "10<sup><small>6</small></sup>", "", false));
        items.add(new SiUnitsAdapter.SiRowModel("kilo-", "k", "10<sup><small>3</small></sup>", "", false));
        items.add(new SiUnitsAdapter.SiRowModel("hecto-", "h", "10<sup><small>2</small></sup>", "", false));
        items.add(new SiUnitsAdapter.SiRowModel("deca-", "de", "10<sup><small>1</small></sup>", "", false));
        items.add(new SiUnitsAdapter.SiRowModel("deci-", "d", "10<sup><small>-1</small></sup>", "", false));
        items.add(new SiUnitsAdapter.SiRowModel("centi-", "c", "10<sup><small>-2</small></sup>", "", false));
        items.add(new SiUnitsAdapter.SiRowModel("milli-", "m", "10<sup><small>-3</small></sup>", "", false));
        items.add(new SiUnitsAdapter.SiRowModel("micro-", "μ", "10<sup><small>-6</small></sup>", "", false));
        items.add(new SiUnitsAdapter.SiRowModel("nano-", "n", "10<sup><small>-9</small></sup>", "", false));
        items.add(new SiUnitsAdapter.SiRowModel("pico-", "p", "10<sup><small>-12</small></sup>", "", false));
        items.add(new SiUnitsAdapter.SiRowModel("femto-", "f", "10<sup><small>-15</small></sup>", "", false));
        items.add(new SiUnitsAdapter.SiRowModel("atto-", "a", "10<sup><small>-18</small></sup>", "", false));
        items.add(new SiUnitsAdapter.SiRowModel("zepto-", "z", "10<sup><small>-21</small></sup>", "", false));
        items.add(new SiUnitsAdapter.SiRowModel("yocto-", "y", "10<sup><small>-24</small></sup>", "", false));

        SiUnitsAdapter adapter = new SiUnitsAdapter(items);
        binding.recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.recyclerView.setAdapter(adapter);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}