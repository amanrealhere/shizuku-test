package com.samsung.android.app.smartcapture.aiassist.music.spotify;

import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.C0436e0;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import cy.C3583d;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0899k0;
import p139f5.C4604s;
import p203hy.AbstractC5528m;
import p252jy.C6237f;
import p522w9.AbstractC11267qe;
import q00.AbstractC8471a;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.music.spotify.SpotifyApi$searchAndPlay$1", m18691f = "SpotifyApi.kt", m18692l = {Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER, Configuration.ScreenAiEngineConfiguration.TABLESOLUTION_FIELD_NUMBER}, m18693m = "invokeSuspend", m18694v = 1)
final class SpotifyApi$searchAndPlay$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f12112e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ SpotifyApi f12113f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ String f12114s;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.aiassist.music.spotify.SpotifyApi$searchAndPlay$1$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.music.spotify.SpotifyApi$searchAndPlay$1$1", m18691f = "SpotifyApi.kt", m18692l = {73}, m18693m = "invokeSuspend", m18694v = 1)
    final class C23031 extends AbstractC9534h implements Function2 {

        /* JADX INFO: renamed from: e */
        public int f12115e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ SpotifyApi f12116f;

        /* JADX INFO: renamed from: s */
        public final /* synthetic */ String f12117s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23031(SpotifyApi spotifyApi, String str, Continuation continuation) {
            super(2, continuation);
            this.f12116f = spotifyApi;
            this.f12117s = str;
        }

        @Override // su.AbstractC9527a
        public final Continuation create(Object obj, Continuation continuation) {
            return new C23031(this.f12116f, this.f12117s, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C23031) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i11 = this.f12115e;
            SpotifyApi spotifyApi = this.f12116f;
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                QueryParameters queryParameters = new QueryParameters(this.f12117s);
                this.f12115e = 1;
                if (SpotifyApi.m6007b(spotifyApi, queryParameters, this) == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
            }
            C4604s c4604s = spotifyApi.f12104e.f12125d;
            if (c4604s == null) {
                AbstractC6405j.m14283k("mediaBrowser");
                throw null;
            }
            c4604s.m12056b();
            spotifyApi.f12102c = SpotifyConnectionState.DISCONNECTED;
            spotifyApi.f12101b.m6514d("Disconnected from Spotify", new Object[0]);
            return Unit.f28134a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpotifyApi$searchAndPlay$1(SpotifyApi spotifyApi, String str, Continuation continuation) {
        super(2, continuation);
        this.f12113f = spotifyApi;
        this.f12114s = str;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new SpotifyApi$searchAndPlay$1(this.f12113f, this.f12114s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SpotifyApi$searchAndPlay$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x005e, code lost:
    
        if (p021ay.AbstractC0878d0.m2355M(r9, r3, r8) == r2) goto L19;
     */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.Iterable, java.lang.Object, java.util.List] */
    @Override // su.AbstractC9527a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        SpotifyApi spotifyApi = this.f12113f;
        LoggerBase loggerBase = spotifyApi.f12101b;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f12112e;
        Unit unit = Unit.f28134a;
        Object obj2 = null;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            this.f12112e = 1;
            if (SpotifyApi.m6006a(spotifyApi, this) != enumC9174a) {
            }
            return enumC9174a;
        }
        if (i11 == 1) {
            AbstractC11267qe.m20542b(obj);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        SpotifyResolveResult spotifyResolveResult = spotifyApi.f12103d;
        if (!(spotifyResolveResult instanceof SpotifyResolveResult.Success)) {
            if (spotifyResolveResult instanceof SpotifyResolveResult.Error) {
                loggerBase.mo6510b(AbstractC8471a.m17545f(((SpotifyResolveResult.Error) spotifyResolveResult).f12143a, "Spotify search failed: "), new Object[0]);
                spotifyApi.m6008c(null);
                return unit;
            }
            if (spotifyResolveResult != null) {
                throw new C0436e0(7);
            }
            loggerBase.mo6510b("Spotify search failed: null", new Object[0]);
            spotifyApi.m6008c(null);
            return unit;
        }
        loggerBase.mo6511c(String.valueOf(spotifyResolveResult), new Object[0]);
        SpotifyResolveResult spotifyResolveResult2 = spotifyApi.f12103d;
        AbstractC6405j.m14276d(spotifyResolveResult2, "null cannot be cast to non-null type com.samsung.android.app.smartcapture.aiassist.music.spotify.SpotifyResolveResult.Success");
        ?? r11 = ((SpotifyResolveResult.Success) spotifyResolveResult2).f12144a;
        Iterator it = r11.iterator();
        while (it.hasNext()) {
            loggerBase.m6514d(String.valueOf((SpotifyResultItem) it.next()), new Object[0]);
        }
        if (r11.isEmpty()) {
            loggerBase.mo6510b("Spotify search result error: do not have search result", new Object[0]);
            spotifyApi.m6008c(null);
            return unit;
        }
        for (Object obj3 : r11) {
            if (((SpotifyResultItem) obj3).f12150f != null) {
                obj2 = obj3;
                break;
            }
        }
        SpotifyResultItem spotifyResultItem = (SpotifyResultItem) obj2;
        if (spotifyResultItem != null) {
            loggerBase.mo6511c("first item with deeplink: " + spotifyResultItem, new Object[0]);
            spotifyApi.m6008c(spotifyResultItem.f12150f);
        }
        return unit;
        if (spotifyApi.f12102c != SpotifyConnectionState.CONNECTED) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=com.spotify.music"));
            intent.addFlags(268435456);
            spotifyApi.f12100a.startActivity(intent);
            return unit;
        }
        C6237f c6237f = AbstractC0899k0.f3948a;
        C3583d c3583d = AbstractC5528m.f25392a;
        C23031 c23031 = new C23031(spotifyApi, this.f12114s, null);
        this.f12112e = 2;
    }
}
