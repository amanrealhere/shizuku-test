package com.samsung.android.app.smartcapture.aiassist.music.spotify;

import kotlin.Metadata;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.music.spotify.SpotifyApi", m18691f = "SpotifyApi.kt", m18692l = {31}, m18693m = "connect", m18694v = 1)
final class SpotifyApi$connect$1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f12105H;

    /* JADX INFO: renamed from: e */
    public SpotifyApi f12106e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f12107f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ SpotifyApi f12108s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpotifyApi$connect$1(SpotifyApi spotifyApi, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f12108s = spotifyApi;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f12107f = obj;
        this.f12105H |= Integer.MIN_VALUE;
        return SpotifyApi.m6006a(this.f12108s, this);
    }
}
