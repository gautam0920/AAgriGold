package com.quintus.labs.grocerystore.activity;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.quintus.labs.grocerystore.R;
import com.quintus.labs.grocerystore.model.Crop;
import com.quintus.labs.grocerystore.util.JsonUtils;

import java.util.List;

public class CropsFragment extends Fragment {
    private Spinner spinnerSeason, spinnerSoil;
    private TextView tvSuggestedCrop;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_crops, container, false);

        spinnerSeason = view.findViewById(R.id.spinner_season);
        spinnerSoil = view.findViewById(R.id.spinner_soil);
        tvSuggestedCrop = view.findViewById(R.id.tv_suggested_crop);

        // Set up spinners with adapters (using arrays.xml as before)
        ArrayAdapter<CharSequence> seasonAdapter = ArrayAdapter.createFromResource(
                requireContext(), R.array.seasons, android.R.layout.simple_spinner_item);
        seasonAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSeason.setAdapter(seasonAdapter);

        ArrayAdapter<CharSequence> soilAdapter = ArrayAdapter.createFromResource(
                requireContext(), R.array.soil_types, android.R.layout.simple_spinner_item);
        soilAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSoil.setAdapter(soilAdapter);

        // Set up listener
        spinnerSeason.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                updateSuggestedCrop();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        spinnerSoil.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                updateSuggestedCrop();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        return view;
    }

    private void updateSuggestedCrop() {
        String season = spinnerSeason.getSelectedItem().toString();
        String soil = spinnerSoil.getSelectedItem().toString();
        List<Crop> crops = JsonUtils.loadCrops(requireContext());
        if (crops != null) {
            for (Crop crop : crops) {
                if (crop.getSeason().equals(season) && crop.getSoilType().equals(soil)) {
                    tvSuggestedCrop.setText("Suggested Crop: " + crop.getCrop());
                    return;
                }
            }
        }
        tvSuggestedCrop.setText("Suggested Crop: Not Available");
    }
}