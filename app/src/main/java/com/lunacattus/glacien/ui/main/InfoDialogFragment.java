package com.lunacattus.glacien.ui.main;

import android.content.Context;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;

import com.lunacattus.glacien.R;
import com.lunacattus.glacien.di.Injector;
import com.lunacattus.glacien.ui.base.BaseDialogFragment;
import com.lunacattus.glacien.ui.base.DialogConfig;
import com.lunacattus.glacien.util.Logger;

import javax.inject.Inject;

public class InfoDialogFragment extends BaseDialogFragment {

    private final static String TAG = "InfoDialogFragment";

    @Inject
    ViewModelProvider.Factory mFactory;
    private MainViewModel mViewModel;

    private TextView mTitleView;
    private TextView mMessageView;

    @Override
    public void onAttach(@NonNull Context context) {
        Injector.get(context).inject(this);
        super.onAttach(context);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.dialog_info, container, false);
        mTitleView = v.findViewById(R.id.tv_title);
        mMessageView = v.findViewById(R.id.tv_message);
        return v;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initViewModel();
        observe();
    }

    @Override
    protected DialogConfig provideDialogConfig() {
        return new DialogConfig.Builder()
                .setWidth(WindowManager.LayoutParams.MATCH_PARENT)
                .setMarginX(40)
                .setGravity(Gravity.CENTER)
                .setHasCustomBackground(true)
                .setWindowAnimations(R.style.AnimationScaleFade)
                .build();
    }

    private void initViewModel() {
        NavController navController = NavHostFragment.findNavController(this);
        NavBackStackEntry backStackEntry = navController.getBackStackEntry(R.id.global);
        mViewModel = new ViewModelProvider(backStackEntry, mFactory).get(MainViewModel.class);
    }

    private void observe() {
        mViewModel.dialogData.observe(getViewLifecycleOwner(), infoDialogData -> {
            Logger.d(TAG, "InfoDialogData onChange: " + infoDialogData);
            mTitleView.setText(infoDialogData.getTitle());
            mMessageView.setText(infoDialogData.getMessage());
        });
    }
}
