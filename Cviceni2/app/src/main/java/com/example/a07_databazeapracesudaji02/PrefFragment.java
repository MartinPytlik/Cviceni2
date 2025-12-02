package com.example.a07_databazeapracesudaji02;

import android.os.Bundle;

import androidx.preference.PreferenceFragmentCompat;

public class PrefFragment extends PreferenceFragmentCompat {

    @Override
    public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
        setPreferencesFromResource(R.xml.nick_prefs, rootKey);
    }
}

