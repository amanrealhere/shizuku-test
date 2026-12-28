package com.samsung.android.app.smartcapture.aiassist.music.spotify;

import android.content.ComponentName;
import android.content.pm.PackageManager;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/music/spotify/SpotifyFinder;", "", "ComponentProvider", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SpotifyFinder {

    /* JADX INFO: renamed from: a */
    public final PackageManager f12118a;

    @Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/music/spotify/SpotifyFinder$ComponentProvider;", "", "FoundPackage", "NotFound", "Lcom/samsung/android/app/smartcapture/aiassist/music/spotify/SpotifyFinder$ComponentProvider$FoundPackage;", "Lcom/samsung/android/app/smartcapture/aiassist/music/spotify/SpotifyFinder$ComponentProvider$NotFound;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public interface ComponentProvider {

        @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/music/spotify/SpotifyFinder$ComponentProvider$FoundPackage;", "Lcom/samsung/android/app/smartcapture/aiassist/music/spotify/SpotifyFinder$ComponentProvider;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
        public static final /* data */ class FoundPackage implements ComponentProvider {

            /* JADX INFO: renamed from: a */
            public final ComponentName f12119a;

            public FoundPackage(ComponentName componentName) {
                this.f12119a = componentName;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof FoundPackage) && AbstractC6405j.m14274b(this.f12119a, ((FoundPackage) obj).f12119a);
            }

            public final int hashCode() {
                return this.f12119a.hashCode();
            }

            public final String toString() {
                return "FoundPackage(componentName=" + this.f12119a + ")";
            }
        }

        @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/music/spotify/SpotifyFinder$ComponentProvider$NotFound;", "Lcom/samsung/android/app/smartcapture/aiassist/music/spotify/SpotifyFinder$ComponentProvider;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
        public static final class NotFound implements ComponentProvider {

            /* JADX INFO: renamed from: a */
            public static final NotFound f12120a = new NotFound();

            private NotFound() {
            }
        }
    }

    public SpotifyFinder(PackageManager packageManager) {
        this.f12118a = packageManager;
    }
}
