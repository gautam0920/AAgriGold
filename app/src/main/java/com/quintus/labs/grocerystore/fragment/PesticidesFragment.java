package com.quintus.labs.grocerystore.activity;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.fragment.app.Fragment;

import com.quintus.labs.grocerystore.R;
import com.quintus.labs.grocerystore.model.Pesticide;
import com.quintus.labs.grocerystore.util.JsonUtils;

import java.util.List;

public class PesticidesFragment extends Fragment {
    private ListView lvPesticides;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_pesticides, container, false);

        lvPesticides = view.findViewById(R.id.lv_pesticides);
        List<Pesticide> pesticides = JsonUtils.loadPesticides(requireContext());

        if (pesticides != null) {
            String[] pesticideList = new String[pesticides.size()];
            for (int i = 0; i < pesticides.size(); i++) {
                Pesticide p = pesticides.get(i);
                pesticideList[i] = p.getPesticide() + " - " + p.getUse();
            }
            ArrayAdapter<String> adapter = new ArrayAdapter<>(
                    requireContext(), android.R.layout.simple_list_item_1, pesticideList);
            lvPesticides.setAdapter(adapter);
        }

        return view;
    }
}