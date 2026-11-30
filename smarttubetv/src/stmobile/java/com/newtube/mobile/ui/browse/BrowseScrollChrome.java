package com.newtube.mobile.ui.browse;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/**
 * Scroll-reactive chrome for Browse: scrolling down smoothly tucks the header + category pills
 * above the top edge and the floating bottom pill below the bottom edge so cards fill the screen;
 * scrolling up (or returning to the top) brings both back.
 */
final class BrowseScrollChrome extends RecyclerView.OnScrollListener {
    private static final long SNAP_DURATION_MS = 180L;

    private final View mHeader;
    private final View mBottomPill;
    private final View mTopScrim;
    private final RecyclerView mGrid;
    private boolean mEnabled = true;
    private float mHideFraction;
    private ValueAnimator mSnapAnimator;

    BrowseScrollChrome(View header, View bottomPill, View topScrim, RecyclerView grid) {
        mHeader = header;
        mBottomPill = bottomPill;
        mTopScrim = topScrim;
        mGrid = grid;

        mHeader.addOnLayoutChangeListener((v, left, top, right, bottom, oldLeft, oldTop, oldRight, oldBottom) -> {
            int height = bottom - top;
            if (height >= 0 && mGrid.getPaddingTop() != height) {
                mGrid.setPaddingRelative(
                        mGrid.getPaddingStart(),
                        height,
                        mGrid.getPaddingEnd(),
                        mGrid.getPaddingBottom());
                // Keep the top card aligned when the chip strip toggles at rest.
                if (mHideFraction == 0f && !mGrid.canScrollVertically(-1)) {
                    mGrid.scrollToPosition(0);
                }
            }
            applyFraction(mHideFraction);
        });
        mBottomPill.addOnLayoutChangeListener((v, left, top, right, bottom, oldLeft, oldTop, oldRight, oldBottom) ->
                applyFraction(mHideFraction));

        mGrid.addOnScrollListener(this);
    }

    void setEnabled(boolean enabled) {
        mEnabled = enabled;
        if (!enabled) {
            show();
        }
    }

    void show() {
        animateTo(0f);
    }

    @Override
    public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
        if (!mEnabled) {
            return;
        }
        if (!recyclerView.canScrollVertically(-1)) {
            if (mHideFraction != 0f) {
                cancelSnap();
                applyFraction(0f);
            }
            return;
        }
        if (dy == 0) {
            return;
        }
        int range = Math.max(1, mHeader.getHeight());
        cancelSnap();
        float next = Math.max(0f, Math.min(1f, mHideFraction + (dy / (float) range)));
        applyFraction(next);
    }

    @Override
    public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
        if (!mEnabled || newState != RecyclerView.SCROLL_STATE_IDLE) {
            return;
        }
        if (!recyclerView.canScrollVertically(-1) || mHideFraction < 0.45f) {
            animateTo(0f);
        } else {
            animateTo(1f);
        }
    }

    private void animateTo(float target) {
        if (Math.abs(mHideFraction - target) < 0.01f) {
            cancelSnap();
            applyFraction(target);
            return;
        }
        cancelSnap();
        mSnapAnimator = ValueAnimator.ofFloat(mHideFraction, target);
        mSnapAnimator.setDuration(SNAP_DURATION_MS);
        mSnapAnimator.setInterpolator(new DecelerateInterpolator());
        mSnapAnimator.addUpdateListener(anim -> applyFraction((float) anim.getAnimatedValue()));
        mSnapAnimator.start();
    }

    private void cancelSnap() {
        if (mSnapAnimator != null) {
            mSnapAnimator.cancel();
            mSnapAnimator = null;
        }
    }

    private void applyFraction(float fraction) {
        mHideFraction = fraction;
        int headerH = mHeader.getHeight();
        mHeader.setTranslationY(-headerH * fraction);
        mHeader.setAlpha(1f - (0.35f * fraction));

        int bottomMargin = 0;
        ViewGroup.LayoutParams lp = mBottomPill.getLayoutParams();
        if (lp instanceof ViewGroup.MarginLayoutParams) {
            bottomMargin = ((ViewGroup.MarginLayoutParams) lp).bottomMargin;
        }
        int bottomTravel = mBottomPill.getHeight() + bottomMargin;
        mBottomPill.setTranslationY(bottomTravel * fraction);
        mBottomPill.setAlpha(1f - (0.2f * fraction));

        if (mTopScrim != null) {
            mTopScrim.setAlpha(fraction);
        }
    }
}
