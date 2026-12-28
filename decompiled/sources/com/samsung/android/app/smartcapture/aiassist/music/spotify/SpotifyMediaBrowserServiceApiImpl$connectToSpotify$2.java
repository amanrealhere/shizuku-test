package com.samsung.android.app.smartcapture.aiassist.music.spotify;

import android.content.ComponentName;
import androidx.fragment.app.C0436e0;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p139f5.C4619z0;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "Lcom/samsung/android/app/smartcapture/aiassist/music/spotify/SpotifyConnectionState;", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.music.spotify.SpotifyMediaBrowserServiceApiImpl$connectToSpotify$2", m18691f = "SpotifyMediaBrowserServiceApiImpl.kt", m18692l = {33, 37}, m18693m = "invokeSuspend", m18694v = 1)
final class SpotifyMediaBrowserServiceApiImpl$connectToSpotify$2 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f12129e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ SpotifyMediaBrowserServiceApiImpl f12130f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpotifyMediaBrowserServiceApiImpl$connectToSpotify$2(SpotifyMediaBrowserServiceApiImpl spotifyMediaBrowserServiceApiImpl, Continuation continuation) {
        super(2, continuation);
        this.f12130f = spotifyMediaBrowserServiceApiImpl;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new SpotifyMediaBrowserServiceApiImpl$connectToSpotify$2(this.f12130f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SpotifyMediaBrowserServiceApiImpl$connectToSpotify$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0075, code lost:
    
        if (r9 == r0) goto L17;
     */
    @Override // su.AbstractC9527a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f12129e;
        SpotifyMediaBrowserServiceApiImpl spotifyMediaBrowserServiceApiImpl = this.f12130f;
        if (i11 != 0) {
            if (i11 == 1) {
                AbstractC11267qe.m20542b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
            }
            return (SpotifyConnectionState) obj;
        }
        AbstractC11267qe.m20542b(obj);
        spotifyMediaBrowserServiceApiImpl.f12124c.m6514d("Connect to Spotify", new Object[0]);
        SpotifyFinder spotifyFinder = spotifyMediaBrowserServiceApiImpl.f12123b;
        this.f12129e = 1;
        C6237f c6237f = AbstractC0899k0.f3948a;
        obj = AbstractC0878d0.m2355M(ExecutorC6236e.f27668c, new SpotifyFinder$lookForSpotifyMBS$2(spotifyFinder, null), this);
        if (obj != enumC9174a) {
        }
        return enumC9174a;
        SpotifyFinder.ComponentProvider componentProvider = (SpotifyFinder.ComponentProvider) obj;
        if (!(componentProvider instanceof SpotifyFinder.ComponentProvider.FoundPackage)) {
            if (!(componentProvider instanceof SpotifyFinder.ComponentProvider.NotFound)) {
                throw new C0436e0(7);
            }
            spotifyMediaBrowserServiceApiImpl.f12124c.mo6509a("Spotify MediaBrowserService not found", new Object[0]);
            return SpotifyConnectionState.NOT_FOUND;
        }
        LoggerBase loggerBase = spotifyMediaBrowserServiceApiImpl.f12124c;
        ComponentName componentName = ((SpotifyFinder.ComponentProvider.FoundPackage) componentProvider).f12119a;
        loggerBase.m6514d("Found Spotify MediaBrowserService: " + componentName, new Object[0]);
        C4619z0 c4619z0 = new C4619z0(spotifyMediaBrowserServiceApiImpl.f12122a, componentName);
        this.f12129e = 2;
        C6237f c6237f2 = AbstractC0899k0.f3948a;
        obj = AbstractC0878d0.m2355M(ExecutorC6236e.f27668c, new SpotifyMediaBrowserServiceApiImpl$connectToMediaBrowser$2(spotifyMediaBrowserServiceApiImpl, c4619z0, null), this);
    }
}
