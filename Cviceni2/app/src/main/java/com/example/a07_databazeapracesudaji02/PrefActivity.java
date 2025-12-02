package com.example.a07_databazeapracesudaji02;

import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;
import androidx.preference.PreferenceManager;

public class PrefActivity extends AppCompatActivity {

    private static final String NICKNAME = "nickname";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Zobrazení fragmentu
        getSupportFragmentManager()
                .beginTransaction()
                .replace(android.R.id.content, new MujPreferenceFragment())
                .commit();
    }

    public static class MujPreferenceFragment extends PreferenceFragmentCompat {
        
        protected static final String TAG = "MojPrefsFragment";
        private SharedPreferences.OnSharedPreferenceChangeListener listener;
        private Preference preference;

        @Override
        public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
            setPreferencesFromResource(R.xml.nick_prefs, rootKey);
            
            preference = findPreference(NICKNAME);
            
            listener = new SharedPreferences.OnSharedPreferenceChangeListener() {
                @Override
                public void onSharedPreferenceChanged(SharedPreferences sp, String key) {
                    if (preference != null) {
                        preference.setSummary(sp.getString(NICKNAME, "---"));
                    }
                }
            };
            
            SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(requireContext());
            prefs.registerOnSharedPreferenceChangeListener(listener);
            listener.onSharedPreferenceChanged(prefs, NICKNAME);
        }

        @Override
        public void onDestroy() {
            super.onDestroy();
            if (listener != null) {
                SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(requireContext());
                prefs.unregisterOnSharedPreferenceChangeListener(listener);
            }
        }
    }
}

