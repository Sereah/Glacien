package com.lunacattus.glacien;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

public class MainViewModelFactory implements ViewModelProvider.Factory {
    private final MyRepository mSomeParam;

    public MainViewModelFactory(MyRepository param) {
        mSomeParam = param;
    }

    @NonNull
    @Override
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
        if (modelClass.isAssignableFrom(MainViewModel.class)) {
            return (T) new MainViewModel(mSomeParam);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}