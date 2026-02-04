package com.lunacattus.glacien;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import androidx.core.view.WindowCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;

public class MainActivity extends FragmentActivity {

    private MainViewModel mViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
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

    private void initViewModel()  {
        MainViewModelFactory factory = Injector.provideViewModelFactory(this);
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