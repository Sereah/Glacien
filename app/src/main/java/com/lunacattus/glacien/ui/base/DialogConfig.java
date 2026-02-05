package com.lunacattus.glacien.ui.base;

import android.view.Gravity;
import android.view.WindowManager;

import androidx.annotation.NonNull;
import androidx.annotation.StyleRes;

public class DialogConfig {
    final int width;
    final int height;
    final int gravity;
    final int marginX;
    final int marginY;
    final boolean outCancelable;
    final Float dimAmount;
    final boolean hasCustomBackground;
    @StyleRes
    final Integer windowAnimations;

    private DialogConfig(@NonNull Builder builder) {
        this.width = builder.width;
        this.height = builder.height;
        this.gravity = builder.gravity;
        this.marginX = builder.marginX;
        this.marginY = builder.marginY;
        this.outCancelable = builder.outCancelable;
        this.dimAmount = builder.dimAmount;
        this.hasCustomBackground = builder.hasCustomBackground;
        this.windowAnimations = builder.windowAnimations;
    }

    public static class Builder {
        private int width = WindowManager.LayoutParams.WRAP_CONTENT;
        private int height = WindowManager.LayoutParams.WRAP_CONTENT;
        private int gravity = Gravity.CENTER;
        private int marginX = 0;
        private int marginY = 0;
        private boolean outCancelable = true;
        private Float dimAmount = 0.2f;
        private boolean hasCustomBackground = false;
        private Integer windowAnimations = null;

        public Builder setWidth(int width) {
            this.width = width;
            return this;
        }

        public Builder setHeight(int height) {
            this.height = height;
            return this;
        }

        public Builder setGravity(int gravity) {
            this.gravity = gravity;
            return this;
        }

        public Builder setMarginX(int marginX) {
            this.marginX = marginX;
            return this;
        }

        public Builder setMarginY(int marginY) {
            this.marginY = marginY;
            return this;
        }

        public Builder setOutCancelable(boolean cancelable) {
            this.outCancelable = cancelable;
            return this;
        }

        public Builder setDimAmount(Float dimAmount) {
            this.dimAmount = dimAmount;
            return this;
        }

        public Builder setHasCustomBackground(boolean has) {
            this.hasCustomBackground = has;
            return this;
        }

        public Builder setWindowAnimations(@StyleRes Integer anim) {
            this.windowAnimations = anim;
            return this;
        }

        public DialogConfig build() {
            return new DialogConfig(this);
        }
    }
}