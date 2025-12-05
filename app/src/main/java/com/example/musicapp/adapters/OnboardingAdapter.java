package com.example.musicapp.adapters;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.example.musicapp.OnboardingFragment;
import com.example.musicapp.R;

import java.util.ArrayList;
import java.util.List;

public class OnboardingAdapter extends FragmentStateAdapter {

    private final List<Fragment> fragments = new ArrayList<>();

    public OnboardingAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        fragments.add(OnboardingFragment.newInstance(
                R.drawable.ic_music_discover,
                R.string.onboarding_title_1,
                R.string.onboarding_desc_1
        ));
        fragments.add(OnboardingFragment.newInstance(
                R.drawable.ic_playlist,
                R.string.onboarding_title_2,
                R.string.onboarding_desc_2
        ));
        fragments.add(OnboardingFragment.newInstance(
                R.drawable.ic_headphones,
                R.string.onboarding_title_3,
                R.string.onboarding_desc_3
        ));
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        return fragments.get(position);
    }

    @Override
    public int getItemCount() {
        return fragments.size();
    }
}