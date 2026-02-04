package com.lunacattus.glacien;

import android.content.Context;

public class Injector {
    private static MyRepository sRepository;

    private static MyRepository getRepository(Context context) {
        synchronized (Injector.class) {
            if (sRepository == null) {
                Context appContext = context.getApplicationContext();
                sRepository = new MyRepository(appContext);
            }
            return sRepository;
        }
    }

    public static MainViewModelFactory provideViewModelFactory(Context context) {
        return new MainViewModelFactory(getRepository(context));
    }
}