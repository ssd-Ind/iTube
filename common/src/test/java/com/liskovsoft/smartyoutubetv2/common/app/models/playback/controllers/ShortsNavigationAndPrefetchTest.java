package com.liskovsoft.smartyoutubetv2.common.app.models.playback.controllers;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import android.app.Application;
import android.content.Context;

import com.liskovsoft.mediaserviceinterfaces.data.MediaGroup;
import com.liskovsoft.mediaserviceinterfaces.data.MediaItem;
import com.liskovsoft.smartyoutubetv2.common.app.models.data.Playlist;
import com.liskovsoft.smartyoutubetv2.common.app.models.data.Video;
import com.liskovsoft.smartyoutubetv2.common.app.models.data.VideoGroup;
import com.liskovsoft.smartyoutubetv2.common.app.models.playback.listener.PlayerEventListener;
import com.liskovsoft.smartyoutubetv2.common.app.models.playback.manager.PlayerConstants;
import com.liskovsoft.smartyoutubetv2.common.app.views.PlaybackView;
import com.liskovsoft.smartyoutubetv2.common.misc.MediaServiceManager;
import com.liskovsoft.smartyoutubetv2.common.prefs.PlayerData;
import com.liskovsoft.smartyoutubetv2.common.prefs.PlayerTweaksData;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.annotation.Config;
import org.robolectric.annotation.ConscryptMode;

import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Shorts navigation in {@link SuggestionsController}, {@link VideoStateController}, and immediate
 * next-Short prefetch in {@link VideoLoaderController}.
 */
@RunWith(RobolectricTestRunner.class)
@Config(sdk = 28, manifest = Config.NONE, application = Application.class)
@ConscryptMode(ConscryptMode.Mode.OFF)
public class ShortsNavigationAndPrefetchTest {
    private Context context;

    @Before
    public void setUp() {
        context = RuntimeEnvironment.getApplication();
        Playlist.instance().clear();
    }

    @After
    public void tearDown() {
        Playlist.instance().clear();
    }

    @Test
    public void nextAndPreviousNavigateWithinShortsGroupWithoutPlaylistId() {
        Video s0 = shortVideo("s0");
        Video s1 = shortVideo("s1");
        Video s2 = shortVideo("s2");
        VideoGroup group = VideoGroup.from(Arrays.asList(s0, s1, s2));
        group.setType(MediaGroup.TYPE_SHORTS);
        for (Video v : group.getVideos()) {
            v.setGroup(group);
        }
        // Simulate a non-Short nextMediaItem from /next, which must never displace the Shorts group.
        s1.nextMediaItem = mediaItem("regular_video", false);

        final Video[] current = {s1};
        PlaybackView player = fakePlayer(() -> current[0], true, 15_000, 1_000);
        SuggestionsController suggestions = new SuggestionsController() {
            @Override public PlaybackView getPlayer() { return player; }
            @Override public Video getVideo() { return current[0]; }
            @Override public Context getContext() { return context; }
        };

        assertFalse(s1.isSectionPlaylistEnabled(context));
        assertTrue(suggestions.hasNext());
        assertTrue(suggestions.hasPrevious());
        assertSame(s2, suggestions.getNext());
        assertSame(s0, suggestions.getPrevious());

        current[0] = s0;
        assertFalse(suggestions.hasPrevious());
        assertNull(suggestions.getPrevious());
        assertSame(s1, suggestions.getNext());

        current[0] = s2;
        assertFalse(suggestions.hasNext());
        assertNull(suggestions.getNext());
        assertSame(s1, suggestions.getPrevious());
    }

    @Test
    public void nextDoesNotFallBackToNonShortNextMediaItem() {
        Video s0 = shortVideo("s0");
        s0.nextMediaItem = mediaItem("regular_video", false);
        PlaybackView player = fakePlayer(() -> s0, true, 15_000, 1_000);
        SuggestionsController suggestions = new SuggestionsController() {
            @Override public PlaybackView getPlayer() { return player; }
            @Override public Video getVideo() { return s0; }
            @Override public Context getContext() { return context; }
        };

        assertFalse(suggestions.hasNext());
        assertNull(suggestions.getNext());
    }

    @Test
    public void previousShortPassesThroughInsteadOfRestartingAfterFiveSeconds() {
        Video s0 = shortVideo("s0");
        Video s1 = shortVideo("s1");
        VideoGroup group = VideoGroup.from(Arrays.asList(s0, s1));
        group.setType(MediaGroup.TYPE_SHORTS);
        for (Video v : group.getVideos()) {
            v.setGroup(group);
        }

        PlaybackView player = fakePlayer(() -> s1, true, 20_000, 12_000);
        VideoStateController stateController = new VideoStateController() {
            @Override public PlaybackView getPlayer() { return player; }
            @Override public Video getVideo() { return s1; }
            @Override public Context getContext() { return context; }
            @Override protected boolean hasPrevious() { return true; }
            @Override protected long nowMs() { return 12_000L; }
        };

        assertFalse(stateController.onPreviousClicked());
    }

    @Test
    public void nextShortIsPrefetchedImmediatelyEvenWhenLoopShortsIsEnabled() {
        PlayerData.instance(context).setPlaybackMode(PlayerConstants.PLAYBACK_MODE_ALL);
        PlayerTweaksData.instance(context).setLoopShortsEnabled(true);

        Video s0 = shortVideo("s0");
        Video s1 = shortVideo("s1");
        VideoGroup group = VideoGroup.from(Arrays.asList(s0, s1));
        group.setType(MediaGroup.TYPE_SHORTS);
        for (Video v : group.getVideos()) {
            v.setGroup(group);
        }

        List<String> prefetched = new ArrayList<>();
        PlaybackView player = fakePlayer(() -> s0, true, 15_000, 100);
        SuggestionsController suggestions = new SuggestionsController() {
            @Override public PlaybackView getPlayer() { return player; }
            @Override public Video getVideo() { return s0; }
            @Override public Context getContext() { return context; }
        };
        VideoLoaderController loader = new VideoLoaderController() {
            @Override public PlaybackView getPlayer() { return player; }
            @Override public Video getVideo() { return s0; }
            @Override public Context getContext() { return context; }
            @Override protected <T extends PlayerEventListener> T getController(Class<T> type) {
                return type == SuggestionsController.class ? type.cast(suggestions) : null;
            }
            @Override protected void loadNextFormatInfo(Video next,
                    MediaServiceManager.OnFormatInfo onFormatInfo, MediaServiceManager.OnError onError) {
                prefetched.add(next.videoId);
            }
        };
        loader.onInit();
        loader.onPlay();

        assertEquals(1, prefetched.size());
        assertEquals("s1", prefetched.get(0));
    }

    private static Video shortVideo(String id) {
        Video v = new Video();
        v.videoId = id;
        v.isShorts = true;
        return v;
    }

    private static MediaItem mediaItem(String id, boolean isShorts) {
        return (MediaItem) Proxy.newProxyInstance(MediaItem.class.getClassLoader(),
                new Class<?>[] {MediaItem.class}, (proxy, method, args) -> {
                    switch (method.getName()) {
                        case "getVideoId": return id;
                        case "isShorts": return isShorts;
                        default:
                            Class<?> type = method.getReturnType();
                            if (type == boolean.class) return false;
                            if (type == int.class) return 0;
                            if (type == long.class) return 0L;
                            if (type == float.class) return 0f;
                            return null;
                    }
                });
    }

    private interface VideoSupplier {
        Video get();
    }

    private static PlaybackView fakePlayer(VideoSupplier video, boolean playing, long durationMs, long positionMs) {
        return (PlaybackView) Proxy.newProxyInstance(PlaybackView.class.getClassLoader(),
                new Class<?>[] {PlaybackView.class}, (proxy, method, args) -> {
                    switch (method.getName()) {
                        case "getVideo": return video.get();
                        case "isEmbed": return false;
                        case "isPlaying": return playing;
                        case "getDurationMs": return durationMs;
                        case "getPositionMs": return positionMs;
                        case "getSpeed": return 1f;
                        default:
                            Class<?> type = method.getReturnType();
                            if (type == boolean.class) return false;
                            if (type == int.class) return 0;
                            if (type == long.class) return 0L;
                            if (type == float.class) return 0f;
                            return null;
                    }
                });
    }
}
