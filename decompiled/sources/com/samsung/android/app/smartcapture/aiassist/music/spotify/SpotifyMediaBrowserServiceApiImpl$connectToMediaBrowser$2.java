package com.samsung.android.app.smartcapture.aiassist.music.spotify;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.google.common.util.concurrent.InterfaceExecutorServiceC1743r;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p084d5.AbstractC3933g;
import p112e5.C4194b;
import p139f5.C4567a0;
import p139f5.C4596o;
import p139f5.C4604s;
import p139f5.C4619z0;
import p139f5.RunnableC4598p;
import p457t9.C9781v;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "Lcom/samsung/android/app/smartcapture/aiassist/music/spotify/SpotifyConnectionState;", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.music.spotify.SpotifyMediaBrowserServiceApiImpl$connectToMediaBrowser$2", m18691f = "SpotifyMediaBrowserServiceApiImpl.kt", m18692l = {59}, m18693m = "invokeSuspend", m18694v = 1)
final class SpotifyMediaBrowserServiceApiImpl$connectToMediaBrowser$2 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f12126e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ SpotifyMediaBrowserServiceApiImpl f12127f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C4619z0 f12128s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpotifyMediaBrowserServiceApiImpl$connectToMediaBrowser$2(SpotifyMediaBrowserServiceApiImpl spotifyMediaBrowserServiceApiImpl, C4619z0 c4619z0, Continuation continuation) {
        super(2, continuation);
        this.f12127f = spotifyMediaBrowserServiceApiImpl;
        this.f12128s = c4619z0;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new SpotifyMediaBrowserServiceApiImpl$connectToMediaBrowser$2(this.f12127f, this.f12128s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SpotifyMediaBrowserServiceApiImpl$connectToMediaBrowser$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        C9781v c9781v;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f12126e;
        SpotifyMediaBrowserServiceApiImpl spotifyMediaBrowserServiceApiImpl = this.f12127f;
        try {
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                spotifyMediaBrowserServiceApiImpl.f12124c.m6514d("Connecting to Spotify MediaBrowserService", new Object[0]);
                Context context = spotifyMediaBrowserServiceApiImpl.f12122a;
                C4619z0 c4619z0 = this.f12128s;
                c4619z0.getClass();
                Bundle bundle = Bundle.EMPTY;
                int i12 = AbstractC3933g.f20530a;
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper == null) {
                    looperMyLooper = Looper.getMainLooper();
                }
                Looper looper = looperMyLooper;
                C4567a0 c4567a0 = new C4567a0(looper);
                if (!c4619z0.f22775a.mo12004e()) {
                    c9781v = null;
                } else {
                    if (((InterfaceExecutorServiceC1743r) C4194b.f21304a.get()) == null) {
                        throw new IllegalStateException();
                    }
                    new HashMap();
                    context.getApplicationContext();
                    c9781v = new C9781v();
                }
                AbstractC3933g.m11369d(new Handler(looper), new RunnableC4598p(c4567a0, new C4604s(context, c4619z0, spotifyMediaBrowserServiceApiImpl, looper, c4567a0, c9781v), 0));
                Object obj2 = c4567a0.get();
                AbstractC6405j.m14277e(obj2, "get(...)");
                C4604s c4604s = (C4604s) obj2;
                spotifyMediaBrowserServiceApiImpl.f12125d = c4604s;
                this.f12126e = 1;
                obj = SpotifyMediaBrowserServiceApiImpl.m6010c(spotifyMediaBrowserServiceApiImpl, c4604s, this);
                if (obj == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
            }
            if (((C4596o) obj).f22597a != 0) {
                spotifyMediaBrowserServiceApiImpl.f12124c.mo6510b("Failed to get root media item", new Object[0]);
                return SpotifyConnectionState.ERROR;
            }
            spotifyMediaBrowserServiceApiImpl.f12124c.m6514d("Connected to Spotify MediaBrowserService", new Object[0]);
            return SpotifyConnectionState.CONNECTED;
        } catch (Exception e2) {
            spotifyMediaBrowserServiceApiImpl.f12124c.mo6510b("Failed to connect to Spotify MediaBrowserService", e2);
            e2.printStackTrace();
            return SpotifyConnectionState.ERROR;
        }
    }
}
