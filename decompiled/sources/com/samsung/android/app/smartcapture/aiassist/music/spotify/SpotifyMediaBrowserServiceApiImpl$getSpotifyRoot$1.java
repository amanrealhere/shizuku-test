package com.samsung.android.app.smartcapture.aiassist.music.spotify;

import kotlin.Metadata;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.music.spotify.SpotifyMediaBrowserServiceApiImpl", m18691f = "SpotifyMediaBrowserServiceApiImpl.kt", m18692l = {76}, m18693m = "getSpotifyRoot", m18694v = 1)
final class SpotifyMediaBrowserServiceApiImpl$getSpotifyRoot$1 extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f12131e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ SpotifyMediaBrowserServiceApiImpl f12132f;

    /* JADX INFO: renamed from: s */
    public int f12133s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpotifyMediaBrowserServiceApiImpl$getSpotifyRoot$1(SpotifyMediaBrowserServiceApiImpl spotifyMediaBrowserServiceApiImpl, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f12132f = spotifyMediaBrowserServiceApiImpl;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f12131e = obj;
        this.f12133s |= Integer.MIN_VALUE;
        return SpotifyMediaBrowserServiceApiImpl.m6010c(this.f12132f, null, this);
    }
}
