package com.samsung.android.app.smartcapture.aiassist.music.spotify;

import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/music/spotify/SpotifyResultItem;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class SpotifyResultItem {

    /* JADX INFO: renamed from: a */
    public final String f12145a;

    /* JADX INFO: renamed from: b */
    public final String f12146b;

    /* JADX INFO: renamed from: c */
    public final Uri f12147c;

    /* JADX INFO: renamed from: d */
    public final String f12148d;

    /* JADX INFO: renamed from: e */
    public final MediaType f12149e;

    /* JADX INFO: renamed from: f */
    public final Uri f12150f;

    public SpotifyResultItem(String str, String str2, Uri uri, String uri2, MediaType mediaType, Uri uri3) {
        AbstractC6405j.m14278f(uri2, "uri");
        AbstractC6405j.m14278f(mediaType, "mediaType");
        this.f12145a = str;
        this.f12146b = str2;
        this.f12147c = uri;
        this.f12148d = uri2;
        this.f12149e = mediaType;
        this.f12150f = uri3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpotifyResultItem)) {
            return false;
        }
        SpotifyResultItem spotifyResultItem = (SpotifyResultItem) obj;
        return AbstractC6405j.m14274b(this.f12145a, spotifyResultItem.f12145a) && AbstractC6405j.m14274b(this.f12146b, spotifyResultItem.f12146b) && AbstractC6405j.m14274b(this.f12147c, spotifyResultItem.f12147c) && AbstractC6405j.m14274b(this.f12148d, spotifyResultItem.f12148d) && this.f12149e == spotifyResultItem.f12149e && AbstractC6405j.m14274b(this.f12150f, spotifyResultItem.f12150f);
    }

    public final int hashCode() {
        int iM14159c = AbstractC6317a.m14159c(this.f12145a.hashCode() * 31, 31, this.f12146b);
        Uri uri = this.f12147c;
        int iHashCode = (this.f12149e.hashCode() + AbstractC6317a.m14159c((iM14159c + (uri == null ? 0 : uri.hashCode())) * 31, 31, this.f12148d)) * 31;
        Uri uri2 = this.f12150f;
        return iHashCode + (uri2 != null ? uri2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM17555p = AbstractC8471a.m17555p("SpotifyResultItem(title=", this.f12145a, ", subtitle=", this.f12146b, ", imageUrl=");
        sbM17555p.append(this.f12147c);
        sbM17555p.append(", uri=");
        sbM17555p.append(this.f12148d);
        sbM17555p.append(", mediaType=");
        sbM17555p.append(this.f12149e);
        sbM17555p.append(", deeplinkUri=");
        sbM17555p.append(this.f12150f);
        sbM17555p.append(")");
        return sbM17555p.toString();
    }
}
