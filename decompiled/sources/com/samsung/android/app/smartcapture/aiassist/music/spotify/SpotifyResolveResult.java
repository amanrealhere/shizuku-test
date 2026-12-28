package com.samsung.android.app.smartcapture.aiassist.music.spotify;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/music/spotify/SpotifyResolveResult;", "", "<init>", "()V", "Success", "Error", "Lcom/samsung/android/app/smartcapture/aiassist/music/spotify/SpotifyResolveResult$Error;", "Lcom/samsung/android/app/smartcapture/aiassist/music/spotify/SpotifyResolveResult$Success;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class SpotifyResolveResult {

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/music/spotify/SpotifyResolveResult$Error;", "Lcom/samsung/android/app/smartcapture/aiassist/music/spotify/SpotifyResolveResult;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class Error extends SpotifyResolveResult {

        /* JADX INFO: renamed from: a */
        public final int f12143a;

        public Error(int i11) {
            super(0);
            this.f12143a = i11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Error) && this.f12143a == ((Error) obj).f12143a;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f12143a);
        }

        public final String toString() {
            return AbstractC8471a.m17546g(this.f12143a, "Error(errorCode=", ")");
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/music/spotify/SpotifyResolveResult$Success;", "Lcom/samsung/android/app/smartcapture/aiassist/music/spotify/SpotifyResolveResult;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class Success extends SpotifyResolveResult {

        /* JADX INFO: renamed from: a */
        public final Object f12144a;

        public Success(List list) {
            super(0);
            this.f12144a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Success) && AbstractC6405j.m14274b(this.f12144a, ((Success) obj).f12144a);
        }

        public final int hashCode() {
            return this.f12144a.hashCode();
        }

        public final String toString() {
            return "Success(items=" + this.f12144a + ")";
        }
    }

    public /* synthetic */ SpotifyResolveResult(int i11) {
        this();
    }

    private SpotifyResolveResult() {
    }
}
