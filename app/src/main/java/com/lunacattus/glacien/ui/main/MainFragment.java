package com.lunacattus.glacien.ui.main;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;

import com.lunacattus.glacien.R;
import com.lunacattus.glacien.di.Injector;
import com.lunacattus.glacien.util.Logger;

import javax.inject.Inject;

public class MainFragment extends Fragment {

    private final static String TAG = "MainFragment";

    @Inject
    ViewModelProvider.Factory mFactory;
    private MainViewModel mViewModel;
    private NavController mNavController;

    private Button mDialogBtn;

    @Override
    public void onAttach(@NonNull Context context) {
        Injector.get(context).inject(this);
        super.onAttach(context);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_main, container, false);
        mDialogBtn = v.findViewById(R.id.btn_show_dialog);
        return v;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        initViewModel();
        setupView();
    }

    private void initViewModel() {
        mNavController = NavHostFragment.findNavController(this);
        NavBackStackEntry backStackEntry = mNavController.getBackStackEntry(R.id.global);
        mViewModel = new ViewModelProvider(backStackEntry, mFactory).get(MainViewModel.class);
    }

    private void setupView() {
        mDialogBtn.setOnClickListener(view -> {
            mViewModel.showInfoDialog("title", "hello, this is from MainFragment.");
            mNavController.navigate(R.id.dest_info_dialog);
        });
    }
}
