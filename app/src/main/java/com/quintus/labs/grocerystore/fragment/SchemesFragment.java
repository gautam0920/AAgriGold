package com.quintus.labs.grocerystore.activity;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.fragment.app.Fragment;

import com.quintus.labs.grocerystore.R;
import com.quintus.labs.grocerystore.model.Scheme;
import com.quintus.labs.grocerystore.util.JsonUtils;

import java.util.List;

public class SchemesFragment extends Fragment {
    private ListView lvSchemes;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_schemes, container, false);

        lvSchemes = view.findViewById(R.id.lv_schemes);
        List<Scheme> schemes = JsonUtils.loadSchemes(requireContext());

        if (schemes != null) {
            String[] schemeList = new String[schemes.size()];
            for (int i = 0; i < schemes.size(); i++) {
                schemeList[i] = schemes.get(i).getName();
            }
            ArrayAdapter<String> adapter = new ArrayAdapter<>(
                    requireContext(), android.R.layout.simple_list_item_1, schemeList);
            lvSchemes.setAdapter(adapter);
        }

        return view;
    }
}