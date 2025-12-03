package com.crystalshard.nightskytoolkit.ui.earth_and_moon;
import static android.content.Context.MODE_PRIVATE;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.databinding.FragmentAtmosphericRefractionBinding;
import com.crystalshard.tables.DMS;
import com.crystalshard.tables.General;
import com.crystalshard.utils.Utility;

public class AtmosphericRefractionFragment extends Fragment {

    public AtmosphericRefractionFragment() {}
    private FragmentAtmosphericRefractionBinding binding;

    boolean useDMS;
    boolean useMetric;

    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentAtmosphericRefractionBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        useDMS = requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE).getBoolean("use_dms", true);
        useMetric = requireActivity().getSharedPreferences("app_preferences", MODE_PRIVATE).getBoolean("use_metric", true);
        if (useDMS) {
            binding.degreesOnlyLayout.setVisibility(View.GONE);
            binding.dmsLayout.setVisibility(View.VISIBLE);
        } else {
            binding.dmsLayout.setVisibility(View.GONE);
            binding.degreesOnlyLayout.setVisibility(View.VISIBLE);
        }

        String[] experience = new String[] {getString(R.string.true_height), getString(R.string.apparent_height)};
        ArrayAdapter<String> sadapter = new ArrayAdapter<String>(requireActivity(), R.layout.spinner_item, experience);
        sadapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.findSpinner.setAdapter(sadapter);

        binding.calculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculate();
            }
        });
        }

    public void calculate() {
        int calcType = (int) binding.findSpinner.getSelectedItemId();
        double inputValue;
        if (useDMS) {
            int valueDeg = Integer.parseInt(binding.degrees.getText().toString());
            if (valueDeg < 0) {
                valueDeg = 0;
                binding.degrees.setText("0");
            } else if (valueDeg > 359) {
                valueDeg = 359;
                binding.degrees.setText("360");
            }
            int valueMin = Integer.parseInt(binding.minutes.getText().toString());
            if (valueMin < 0) {
                valueMin = 0;
                binding.minutes.setText("0");
            } else if (valueMin > 59) {
                valueMin = 59;
                binding.minutes.setText("60");
            }
            double valueSec = Double.parseDouble(binding.seconds.getText().toString());
            if (valueSec < 0) {
                valueSec = 0;
                binding.seconds.setText("0");
                } else if (valueSec > 59) {
                valueSec = 59;
                binding.seconds.setText("60");
            }
            DMS dms = new DMS(valueDeg, valueMin, valueSec);
            inputValue = dms.getDecFormat();
        } else {
            inputValue = Double.parseDouble(binding.degreesOnly.getText().toString());
            if (inputValue < 0) {
                inputValue = 0;
                binding.degreesOnly.setText("0");
            } else if (inputValue > 360) {
                inputValue = 360;
                binding.degreesOnly.setText("360");
            }
        }
        if (calcType == 0){
            double refraction = General.getTrueHeightRefraction(inputValue);
            double outputValue = inputValue - refraction;
            if (useDMS) {
                binding.heightResult.setText(new DMS(outputValue).getString(2));
                binding.refractionResult.setText(new DMS(refraction).getString(2));
            } else {
                binding.heightResult.setText(Utility.decimalLongFormat.format(outputValue) + "°");
                binding.refractionResult.setText(Utility.decimalLongFormat.format(refraction) + "°");
            }
        } else {
            double refractionApparent = General.getApparentHeightRefraction(inputValue);
            double outputValueApparent = inputValue + refractionApparent;
            if (useDMS) {
                binding.heightResult.setText(new DMS(outputValueApparent).getString(2));
                binding.refractionResult.setText(new DMS(refractionApparent).getString(2));
            } else {
                binding.heightResult.setText(Utility.decimalLongFormat.format(outputValueApparent) + "°");
                binding.refractionResult.setText(Utility.decimalLongFormat.format(refractionApparent) + "°");
            }
        }

    }

}