package com.lunacattus.glacien.ui.main;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.lunacattus.glacien.domain.MyRepository;
import com.lunacattus.glacien.util.Logger;

import javax.inject.Inject;

import kotlinx.coroutines.flow.MutableStateFlow;

public class MainViewModel extends ViewModel {

    private static final String TAG = "MainViewModel";
    private final MyRepository mRepository;

    private final MutableLiveData<InfoDialogData> _dialogData = new MutableLiveData<>();
    public LiveData<InfoDialogData> dialogData = _dialogData;

    @Inject
    public MainViewModel(MyRepository repository) {
        mRepository = repository;
        Logger.d(TAG, "init, repository: " + mRepository);
    }

    public void showInfoDialog(String title, String message) {
        _dialogData.setValue(new InfoDialogData(title, message));
    }

    @Override
    protected void onCleared() {
        Logger.d(TAG, "onCleared");
        super.onCleared();
    }
}
