/*
 * Copyright (C) 2026 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.android.settings.fuelgauge;

import android.content.Context;
import android.os.UserHandle;
import android.provider.Settings;

import androidx.preference.ListPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;

import com.android.settings.core.BasePreferenceController;

/**
 * Controls the list that picks the charging animation style.
 */
public class ChargingAnimationStylePreferenceController extends BasePreferenceController
        implements Preference.OnPreferenceChangeListener {

    private static final int DEFAULT_STYLE = 0;

    public ChargingAnimationStylePreferenceController(Context context, String key) {
        super(context, key);
    }

    @Override
    public int getAvailabilityStatus() {
        return AVAILABLE;
    }

    @Override
    public void displayPreference(PreferenceScreen screen) {
        super.displayPreference(screen);
        final Preference preference = screen.findPreference(getPreferenceKey());
        if (preference != null) {
            preference.setOnPreferenceChangeListener(this);
        }
    }

    @Override
    public void updateState(Preference preference) {
        final ListPreference listPreference = (ListPreference) preference;
        final int style = Settings.System.getIntForUser(mContext.getContentResolver(),
                Settings.System.CHARGING_ANIMATION_STYLE, DEFAULT_STYLE,
                UserHandle.USER_CURRENT);
        listPreference.setValue(String.valueOf(style));
        listPreference.setSummary(listPreference.getEntry());
    }

    @Override
    public boolean onPreferenceChange(Preference preference, Object newValue) {
        Settings.System.putIntForUser(mContext.getContentResolver(),
                Settings.System.CHARGING_ANIMATION_STYLE,
                Integer.parseInt((String) newValue), UserHandle.USER_CURRENT);
        updateState(preference);
        return true;
    }
}
