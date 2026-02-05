package com.lunacattus.glacien.ui.base;

import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

public abstract class BaseDialogFragment extends DialogFragment {

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        applyWindowConfiguration();
    }

    protected DialogConfig provideDialogConfig() {
        return new DialogConfig.Builder().build();
    }

    private void applyWindowConfiguration() {
        DialogConfig config = provideDialogConfig();
        if (getDialog() == null || getDialog().getWindow() == null) return;

        Window window = getDialog().getWindow();
        WindowManager.LayoutParams params = window.getAttributes();

        // 1. 尺寸计算
        if (config.width == WindowManager.LayoutParams.MATCH_PARENT) {
            int horizontalMarginInPx = dpToPx(config.marginX) * 2;
            params.width = getScreenWidth() - horizontalMarginInPx;
            params.x = 0;
        } else {
            params.width = (config.width < 0) ? config.width : dpToPx(config.width);
            params.x = dpToPx(config.marginX);
        }

        params.height = (config.height < 0) ? config.height : dpToPx(config.height);
        params.y = dpToPx(config.marginY);
        params.gravity = config.gravity;

        // 2. 视觉配置
        if (config.hasCustomBackground) {
            window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        }

        if (config.dimAmount != null) {
            window.addFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);
            params.dimAmount = config.dimAmount;
        }

        if (config.windowAnimations != null) {
            window.setWindowAnimations(config.windowAnimations);
        }

        window.setAttributes(params);
        setCancelable(config.outCancelable);
    }

    private int dpToPx(int dp) {
        return (int) (dp * Resources.getSystem().getDisplayMetrics().density);
    }

    private int getScreenWidth() {
        return Resources.getSystem().getDisplayMetrics().widthPixels;
    }
}