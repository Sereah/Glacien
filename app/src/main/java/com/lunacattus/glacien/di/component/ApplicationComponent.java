package com.lunacattus.glacien.di.component;

import android.content.Context;

import com.lunacattus.glacien.di.annotation.ApplicationContext;
import com.lunacattus.glacien.di.module.ViewModelModule;
import com.lunacattus.glacien.ui.main.InfoDialogFragment;
import com.lunacattus.glacien.ui.main.MainFragment;

import javax.inject.Singleton;

import dagger.BindsInstance;
import dagger.Component;

@Singleton
@Component(modules = {ViewModelModule.class})
public interface ApplicationComponent {

    @Component.Builder
    interface Builder {

        @BindsInstance
        Builder applicationContext(@ApplicationContext Context context);

        ApplicationComponent build();
    }

    void inject(MainFragment fragment);
    void inject(InfoDialogFragment fragment);
}