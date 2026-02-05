package com.lunacattus.glacien;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import androidx.core.view.WindowCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;

import com.lunacattus.glacien.di.Injector;

import javax.inject.Inject;

public class MainActivity extends FragmentActivity {

    @Inject
    ViewModelProvider.Factory factory;
    private MainViewModel mViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Injector.get(this).inject(this);
        applyEdgeToEdge();
        initViewModel();
        setupView();
    }

    private void applyEdgeToEdge() {
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        final Window window = getWindow();
        int color = Color.TRANSPARENT;
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
        window.setStatusBarColor(color);
        window.setNavigationBarColor(color);
    }

    private void initViewModel() {
        mViewModel = new ViewModelProvider(this, factory).get(MainViewModel.class);
    }

    private void setupView() {
        findViewById(R.id.text_welcome).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mViewModel.onClick();
            }
        });
    }

}