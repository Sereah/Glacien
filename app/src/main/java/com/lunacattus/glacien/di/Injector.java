package com.lunacattus.glacien.di;

import android.content.Context;

import androidx.annotation.NonNull;

import com.lunacattus.glacien.App;
import com.lunacattus.glacien.di.component.ApplicationComponent;

public class Injector {
    public static ApplicationComponent get(@NonNull Context context) {

        return ((App) context.getApplicationContext()).getApplicationComponent();
    }
}