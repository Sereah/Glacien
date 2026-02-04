package com.lunacattus.glacien;

import android.util.Log;

import androidx.lifecycle.ViewModel;

public class MainViewModel extends ViewModel {

    private static final String TAG = "MainViewModel";
    private final MyRepository mSomeParam;

    public MainViewModel(MyRepository someParam) {
        mSomeParam = someParam;
        Log.d(TAG, "init, param: " + mSomeParam);
    }

    public void onClick() {
        Log.d(TAG, "onClick, " + mSomeParam);
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        Log.d(TAG, "onCleared");
    }
}
