package com.english1000.app;

import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;

public class PageTurnAnimator {

    private PageTurnAnimator() {
    }

    public static void animate(
            final View page,
            final Runnable onFinished) {

        if (page == null) return;

        ScaleAnimation animation = new ScaleAnimation(
                1.0f, 0.92f,
                1.0f, 1.0f,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f
        );

        animation.setDuration(180);
        animation.setInterpolator(
                new AccelerateDecelerateInterpolator()
        );

        animation.setAnimationListener(
                new Animation.AnimationListener() {

                    @Override
                    public void onAnimationStart(Animation a) {
                    }

                    @Override
                    public void onAnimationEnd(Animation a) {
                        page.setScaleX(1.0f);

                        if (onFinished != null) {
                            onFinished.run();
                        }
                    }

                    @Override
                    public void onAnimationRepeat(Animation a) {
                    }
                }
        );

        page.startAnimation(animation);
    }
}
