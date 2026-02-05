package com.lunacattus.glacien;

import android.app.Application;

import com.lunacattus.glacien.di.component.ApplicationComponent;
import com.lunacattus.glacien.di.component.DaggerApplicationComponent;

public class App extends Application {

    private ApplicationComponent mApplicationComponent;

    @Override
    public void onCreate() {
        super.onCreate();
        mApplicationComponent = DaggerApplicationComponent.builder()
                .applicationContext(this)
                .build();
    }

    public ApplicationComponent getApplicationComponent() {
        return mApplicationComponent;
    }
}
