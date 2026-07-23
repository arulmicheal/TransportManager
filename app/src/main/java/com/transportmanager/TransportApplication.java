package com.transportmanager;

import android.app.Application;
import com.google.android.material.color.DynamicColors;

public class TransportApplication extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        // Apply dynamic colors if supported
        DynamicColors.applyToActivitiesIfAvailable(this);
    }
}
