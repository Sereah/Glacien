package com.lunacattus.glacien.di.module;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.lunacattus.glacien.ui.main.MainViewModel;
import com.lunacattus.glacien.di.DaggerViewModelFactory;
import com.lunacattus.glacien.di.annotation.ViewModelKey;

import dagger.Binds;
import dagger.Module;
import dagger.multibindings.IntoMap;

@Module
public abstract class ViewModelModule {
    @Binds
    abstract ViewModelProvider.Factory bindFactory(DaggerViewModelFactory factory);

    @Binds
    @IntoMap
    @ViewModelKey(MainViewModel.class)
    abstract ViewModel bindUserViewModel(MainViewModel viewModel);
}
