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
import com.crystalshard.nightskytoolkit.databinding.FragmentAstronomicalConstantsBinding;

import java.util.ArrayList;
import java.util.List;

public class AstronomicalConstantsFragment extends Fragment {

    private FragmentAstronomicalConstantsBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentAstronomicalConstantsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        List<AstronomicalConstantsAdapter.ConstantModel> items = new ArrayList<>();

        // Constantes Físicas
        items.add(new AstronomicalConstantsAdapter.ConstantModel(getString(R.string.speed_of_light), "<em>c</em>", "2.99792458x10<sup><small>8</small></sup> m s<sup><small>-1</small></sup>"));
        items.add(new AstronomicalConstantsAdapter.ConstantModel(getString(R.string.gravitational_constant), "<em>G</em>", "6.67384x10<sup><small>-11</small></sup> m<sup><small>3</small></sup> kg<sup><small>-1</small></sup> s<sup><small>-2</small></sup>"));
        items.add(new AstronomicalConstantsAdapter.ConstantModel(getString(R.string.planck_constant), "<em>h</em>", "6.6260755x10<sup><small>-34</small></sup> J s"));
        items.add(new AstronomicalConstantsAdapter.ConstantModel(getString(R.string.electron_charge), "<em>e</em>", "1.60217733x10<sup><small>-19</small></sup> C"));
        items.add(new AstronomicalConstantsAdapter.ConstantModel(getString(R.string.mass_of_electron), "<em>m<sub><small>e</small></sub></em>", "9.1093897x10<sup><small>-31</small></sup> kg"));
        items.add(new AstronomicalConstantsAdapter.ConstantModel(getString(R.string.mass_of_proton), "<em>m<sub><small>p</small></sub></em>", "1.6726231x10<sup><small>-27</small></sup> kg"));
        items.add(new AstronomicalConstantsAdapter.ConstantModel(getString(R.string.mass_of_neutron), "<em>m<sub><small>n</small></sub></em>", "1.6749286x10<sup><small>-27</small></sup> kg"));
        items.add(new AstronomicalConstantsAdapter.ConstantModel(getString(R.string.mass_of_hydrogen), "<em>m<sub><small>H</small></sub></em>", "1.6733x10<sup><small>-27</small></sup> kg"));
        items.add(new AstronomicalConstantsAdapter.ConstantModel(getString(R.string.amu), "amu", "1.6605402x10<sup><small>-27</small></sup> kg"));
        items.add(new AstronomicalConstantsAdapter.ConstantModel(getString(R.string.avogadros_number), "<em>N<sub><small>A</small></sub></em>", "6.0221367x10<sup><small>23</small></sup>"));
        items.add(new AstronomicalConstantsAdapter.ConstantModel(getString(R.string.boltzmann_constant), "<em>k</em>", "1.380658x10<sup><small>-23</small></sup> J K<sup><small>-1</small></sup>"));
        items.add(new AstronomicalConstantsAdapter.ConstantModel(getString(R.string.electron_volt), "<em>eV</em>", "1.6021772x10<sup><small>-19</small></sup> J"));
        items.add(new AstronomicalConstantsAdapter.ConstantModel(getString(R.string.radiation_density_constant), "<em>a</em>", "7.5646x10<sup><small>-16</small></sup> J m<sup><small>-3</small></sup> s<sup><small>-2</small></sup>"));
        items.add(new AstronomicalConstantsAdapter.ConstantModel(getString(R.string.stefanboltzmann_constant), "<em>σ</em>", "5.670x10<sup><small>-8</small></sup> W m<sup><small>-2</small></sup> K<sup><small>-4</small></sup>"));
        items.add(new AstronomicalConstantsAdapter.ConstantModel(getString(R.string.fine_structure_constant), "<em>α</em>", "7.29735308x10<sup><small>-3</small></sup>"));
        items.add(new AstronomicalConstantsAdapter.ConstantModel(getString(R.string.rydberg_constant), "<em>R<sub><small>inf</small></sub></em>", "2.1798741x10<sup><small>-18</small></sup> J"));

        // Distâncias e Constantes Solares
        items.add(new AstronomicalConstantsAdapter.ConstantModel(getString(R.string.astronomical_unit), "AU", "1.49597871x10<sup><small>11</small></sup> m"));
        items.add(new AstronomicalConstantsAdapter.ConstantModel(getString(R.string.light_year), "ly", "9.4607304725808x10<sup><small>15</small></sup> m"));
        items.add(new AstronomicalConstantsAdapter.ConstantModel(getString(R.string.parsec), "pc", "3.08567758128x10<sup><small>16</small></sup> m"));
        items.add(new AstronomicalConstantsAdapter.ConstantModel(getString(R.string.hubble_constant), "<em>H<sub><small>0</small></sub></em>", "70.1 km s<sup><small>-1</small></sup> Mpc<sup><small>-1</small></sup>"));
        items.add(new AstronomicalConstantsAdapter.ConstantModel(getString(R.string.solar_luminosity), "<em>L<sub><small>☉</small></sub></em>", "3.939x10<sup><small>26</small></sup> W"));
        items.add(new AstronomicalConstantsAdapter.ConstantModel(getString(R.string.solar_mass), "<em>M<sub><small>☉</small></sub></em>", "1.98892x10<sup><small>30</small></sup> kg"));
        items.add(new AstronomicalConstantsAdapter.ConstantModel(getString(R.string.solar_radius), "<em>R<sub><small>☉</small></sub></em>", "6.9599x10<sup><small>8</small></sup> m"));
        items.add(new AstronomicalConstantsAdapter.ConstantModel(getString(R.string.solar_effective_temp), "<em>T<sub><small>eff☉</small></sub></em>", "5777 K"));

        AstronomicalConstantsAdapter adapter = new AstronomicalConstantsAdapter(items);
        binding.recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.recyclerView.setAdapter(adapter);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}