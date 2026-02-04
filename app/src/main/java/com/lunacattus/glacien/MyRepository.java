package com.lunacattus.glacien;

import android.content.Context;

import androidx.annotation.NonNull;

public class MyRepository {
    private final Context mContext;

    public MyRepository(@NonNull Context context) {
        mContext = context.getApplicationContext();
    }
}