package com.newtube.mobile.ui.playback;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import android.app.Application;
import android.content.Context;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.annotation.Config;
import org.robolectric.annotation.ConscryptMode;

/** Verifies default player swipe gesture preferences. */
@RunWith(RobolectricTestRunner.class)
@Config(sdk = 28, manifest = Config.NONE, application = Application.class)
@ConscryptMode(ConscryptMode.Mode.OFF)
public class PlayerGesturePrefsTest {
    private Context mContext;

    @Before
    public void setUp() {
        mContext = RuntimeEnvironment.getApplication();
        mContext.getSharedPreferences("itube_gestures", Context.MODE_PRIVATE).edit().clear().commit();
    }

    @Test
    public void levelSwipesDefaultOffAndCanBeEnabled() {
        assertFalse(PlayerGesturePrefs.isLevelSwipesOn(mContext));
        PlayerGesturePrefs.setLevelSwipesOn(mContext, true);
        assertTrue(PlayerGesturePrefs.isLevelSwipesOn(mContext));
    }

    @Test
    public void seekSwipeDefaultsOn() {
        assertTrue(PlayerGesturePrefs.isSeekSwipeOn(mContext));
    }
}
