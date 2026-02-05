package com.lunacattus.glacien;

import android.app.Application;

import com.lunacattus.glacien.di.component.ApplicationComponent;
import com.lunacattus.glacien.di.component.DaggerApplicationComponent;
import com.lunacattus.glacien.util.Logger;

public class App extends Application {

    private ApplicationComponent mApplicationComponent;

    @Override
    public void onCreate() {
        super.onCreate();
        Logger.initBaseTag("GlacienApp", false);
        mApplicationComponent = DaggerApplicationComponent.builder()
                .applicationContext(this)
                .build();
    }

    public ApplicationComponent getApplicationComponent() {
        return mApplicationComponent;
    }
}
