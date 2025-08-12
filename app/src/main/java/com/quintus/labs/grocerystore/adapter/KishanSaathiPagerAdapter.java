package com.quintus.labs.grocerystore.activity;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class KishanSaathiPagerAdapter extends FragmentStateAdapter {
    private static final int NUM_TABS = 4;

    public KishanSaathiPagerAdapter(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return new WeatherFragment();
            case 1:
                return new CropsFragment();
            case 2:
                return new PesticidesFragment();
            case 3:
                return new SchemesFragment();
            default:
                return new WeatherFragment();
        }
    }

    @Override
    public int getItemCount() {
        return NUM_TABS;
    }
}