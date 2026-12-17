package com.newtube.mobile.ui.browse;

import android.app.Activity;
import android.view.View;
import android.widget.TextView;

import com.liskovsoft.smartyoutubetv2.tv.R;

/**
 * ITUBE(you-subscreen): Browse's top bar. On a normal bottom-nav tab it shows the
 * {@code [i]Tube} brand lockup; on the You tab it shows the {@code Accounts} selector pill on the
 * left and the Settings gear in the top-right corner (official YouTube app layout); a section
 * opened from a You row shows a back arrow and the section's title.
 */
final class BrowseTopBar {
    private final View mBrandLockup;
    private final View mAccountsPill;
    private final TextView mTitle;
    private final View mBack;
    private final View mSettingsButton;

    BrowseTopBar(Activity activity, Runnable onBack) {
        mBrandLockup = activity.findViewById(R.id.mobile_brand_lockup);
        mAccountsPill = activity.findViewById(R.id.mobile_you_accounts_pill);
        mTitle = activity.findViewById(R.id.mobile_title_bar);
        mBack = activity.findViewById(R.id.mobile_title_back);
        mSettingsButton = activity.findViewById(R.id.mobile_settings_button);
        mBack.setOnClickListener(v -> onBack.run());
    }

    void show(boolean subScreen, CharSequence title) {
        show(subScreen, false, title);
    }

    void show(boolean subScreen, boolean youTab, CharSequence title) {
        mBack.setVisibility(subScreen ? View.VISIBLE : View.GONE);
        mTitle.setVisibility(subScreen ? View.VISIBLE : View.GONE);
        mBrandLockup.setVisibility(!subScreen && !youTab ? View.VISIBLE : View.GONE);
        if (mAccountsPill != null) {
            mAccountsPill.setVisibility(!subScreen && youTab ? View.VISIBLE : View.GONE);
        }
        if (mSettingsButton != null) {
            mSettingsButton.setVisibility(!subScreen && youTab ? View.VISIBLE : View.GONE);
        }
        if (subScreen) {
            mTitle.setText(title != null && title.length() > 0
                    ? title : mTitle.getContext().getString(R.string.app_name));
        }
    }
}
