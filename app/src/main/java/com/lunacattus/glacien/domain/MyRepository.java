package com.lunacattus.glacien.domain;

import android.content.Context;

import com.lunacattus.glacien.di.annotation.ApplicationContext;

import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
public class MyRepository {
    private final Context mContext;

    @Inject
    public MyRepository(@ApplicationContext Context context) {
        mContext = context;
    }
}