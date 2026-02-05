package com.lunacattus.glacien;

import android.util.Log;

import androidx.lifecycle.ViewModel;

import javax.inject.Inject;

public class MainViewModel extends ViewModel {

    private static final String TAG = "MainViewModel";
    private final MyRepository mRepository;

    @Inject
    public MainViewModel(MyRepository repository) {
        mRepository = repository;
        Log.d(TAG, "init, param: " + mRepository);
    }

    public void onClick() {
        Log.d(TAG, "onClick, " + mRepository);
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        Log.d(TAG, "onCleared");
    }
}
