package com.newtube.mobile.ui.browse;

import android.app.Activity;
import android.view.View;
import android.widget.TextView;

import com.liskovsoft.smartyoutubetv2.tv.R;

/**
 * ITUBE(you-subscreen): Browse's top bar. On a bottom-nav tab it shows the YouTube-style
 * {@code [i]Tube} brand lockup; a section opened from a You row (History, Downloads, Music, ...)
 * is a sub-screen of You, so it shows a back arrow and the section's title.
 */
final class BrowseTopBar {
    private final View mBrandLockup;
    private final TextView mTitle;
    private final View mBack;

    BrowseTopBar(Activity activity, Runnable onBack) {
        mBrandLockup = activity.findViewById(R.id.mobile_brand_lockup);
        mTitle = activity.findViewById(R.id.mobile_title_bar);
        mBack = activity.findViewById(R.id.mobile_title_back);
        mBack.setOnClickListener(v -> onBack.run());
    }

    /**
     * A tab shows the {@code [i]Tube} lockup; a sub-screen shows the back arrow and {@code title}.
     */
    void show(boolean subScreen, CharSequence title) {
        mBack.setVisibility(subScreen ? View.VISIBLE : View.GONE);
        mBrandLockup.setVisibility(subScreen ? View.GONE : View.VISIBLE);
        mTitle.setVisibility(subScreen ? View.VISIBLE : View.GONE);
        if (subScreen) {
            mTitle.setText(title != null && title.length() > 0
                    ? title : mTitle.getContext().getString(R.string.app_name));
        }
    }
}
