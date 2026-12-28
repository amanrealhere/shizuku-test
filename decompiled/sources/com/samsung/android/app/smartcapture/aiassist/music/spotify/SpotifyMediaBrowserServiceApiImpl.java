package com.samsung.android.app.smartcapture.aiassist.music.spotify;

import android.content.Context;
import android.os.Bundle;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import cy.C3583d;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0930u1;
import p139f5.C4604s;
import p139f5.InterfaceC4600q;
import p203hy.AbstractC5528m;
import p252jy.C6237f;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/music/spotify/SpotifyMediaBrowserServiceApiImpl;", "", "Lf5/q;", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SpotifyMediaBrowserServiceApiImpl implements InterfaceC4600q {

    /* JADX INFO: renamed from: a */
    public final Context f12122a;

    /* JADX INFO: renamed from: b */
    public final SpotifyFinder f12123b;

    /* JADX INFO: renamed from: c */
    public final LoggerBase f12124c;

    /* JADX INFO: renamed from: d */
    public C4604s f12125d;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/music/spotify/SpotifyMediaBrowserServiceApiImpl$Companion;", "", "<init>", "()V", "SEARCH_TIMEOUT_MS", "", "RESTRICTION_FILTER_18_PLUS", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public SpotifyMediaBrowserServiceApiImpl(Context context, SpotifyFinder spotifyFinder) {
        this.f12122a = context;
        this.f12123b = spotifyFinder;
        Logger.f13199a.getClass();
        this.f12124c = Logger.Companion.m6513b("SpotifyMediaBrowserServiceApiImpl");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: c */
    public static final Object m6010c(SpotifyMediaBrowserServiceApiImpl spotifyMediaBrowserServiceApiImpl, C4604s c4604s, AbstractC9529c abstractC9529c) throws Throwable {
        SpotifyMediaBrowserServiceApiImpl$getSpotifyRoot$1 spotifyMediaBrowserServiceApiImpl$getSpotifyRoot$1;
        spotifyMediaBrowserServiceApiImpl.getClass();
        if (abstractC9529c instanceof SpotifyMediaBrowserServiceApiImpl$getSpotifyRoot$1) {
            spotifyMediaBrowserServiceApiImpl$getSpotifyRoot$1 = (SpotifyMediaBrowserServiceApiImpl$getSpotifyRoot$1) abstractC9529c;
            int i11 = spotifyMediaBrowserServiceApiImpl$getSpotifyRoot$1.f12133s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                spotifyMediaBrowserServiceApiImpl$getSpotifyRoot$1.f12133s = i11 - Integer.MIN_VALUE;
            } else {
                spotifyMediaBrowserServiceApiImpl$getSpotifyRoot$1 = new SpotifyMediaBrowserServiceApiImpl$getSpotifyRoot$1(spotifyMediaBrowserServiceApiImpl, abstractC9529c);
            }
        } else {
            spotifyMediaBrowserServiceApiImpl$getSpotifyRoot$1 = new SpotifyMediaBrowserServiceApiImpl$getSpotifyRoot$1(spotifyMediaBrowserServiceApiImpl, abstractC9529c);
        }
        Object objM2355M = spotifyMediaBrowserServiceApiImpl$getSpotifyRoot$1.f12131e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = spotifyMediaBrowserServiceApiImpl$getSpotifyRoot$1.f12133s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM2355M);
            C6237f c6237f = AbstractC0899k0.f3948a;
            C3583d c3583d = AbstractC5528m.f25392a;
            SpotifyMediaBrowserServiceApiImpl$getSpotifyRoot$2 spotifyMediaBrowserServiceApiImpl$getSpotifyRoot$2 = new SpotifyMediaBrowserServiceApiImpl$getSpotifyRoot$2(c4604s, null);
            spotifyMediaBrowserServiceApiImpl$getSpotifyRoot$1.f12133s = 1;
            objM2355M = AbstractC0878d0.m2355M(c3583d, spotifyMediaBrowserServiceApiImpl$getSpotifyRoot$2, spotifyMediaBrowserServiceApiImpl$getSpotifyRoot$1);
            if (objM2355M == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM2355M);
        }
        AbstractC6405j.m14277e(objM2355M, "withContext(...)");
        return objM2355M;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m6011d(Query query, AbstractC9529c abstractC9529c) throws Throwable {
        SpotifyMediaBrowserServiceApiImpl$resolveIntent$1 spotifyMediaBrowserServiceApiImpl$resolveIntent$1;
        if (abstractC9529c instanceof SpotifyMediaBrowserServiceApiImpl$resolveIntent$1) {
            spotifyMediaBrowserServiceApiImpl$resolveIntent$1 = (SpotifyMediaBrowserServiceApiImpl$resolveIntent$1) abstractC9529c;
            int i11 = spotifyMediaBrowserServiceApiImpl$resolveIntent$1.f12138s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                spotifyMediaBrowserServiceApiImpl$resolveIntent$1.f12138s = i11 - Integer.MIN_VALUE;
            } else {
                spotifyMediaBrowserServiceApiImpl$resolveIntent$1 = new SpotifyMediaBrowserServiceApiImpl$resolveIntent$1(this, abstractC9529c);
            }
        } else {
            spotifyMediaBrowserServiceApiImpl$resolveIntent$1 = new SpotifyMediaBrowserServiceApiImpl$resolveIntent$1(this, abstractC9529c);
        }
        Object objM2356N = spotifyMediaBrowserServiceApiImpl$resolveIntent$1.f12136e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = spotifyMediaBrowserServiceApiImpl$resolveIntent$1.f12138s;
        LoggerBase loggerBase = this.f12124c;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(objM2356N);
                ArrayList<String> arrayList = new ArrayList<>();
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                Bundle bundle = new Bundle();
                bundle.putString("com.spotify.music.extras.SEARCH_INTEGRATION", this.f12122a.getPackageName());
                bundle.putInt("com.spotify.music.extras.EXTRA_QUERY_TYPE", query.f12094b.getParameterCode());
                bundle.putString("com.spotify.music.extras.QUERY_LANGUAGE", query.f12095c);
                if (arrayList != null) {
                    bundle.putStringArrayList("com.spotify.music.extras.QUERY_RESTRICTIONS", arrayList);
                }
                loggerBase.m6514d("Searching for: " + query.f12093a + ", params: " + bundle, new Object[0]);
                SpotifyMediaBrowserServiceApiImpl$resolveIntent$2 spotifyMediaBrowserServiceApiImpl$resolveIntent$2 = new SpotifyMediaBrowserServiceApiImpl$resolveIntent$2(this, query, bundle, null);
                spotifyMediaBrowserServiceApiImpl$resolveIntent$1.f12138s = 1;
                objM2356N = AbstractC0878d0.m2356N(5000L, spotifyMediaBrowserServiceApiImpl$resolveIntent$2, spotifyMediaBrowserServiceApiImpl$resolveIntent$1);
                if (objM2356N == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(objM2356N);
            }
            return (SpotifyResolveResult) objM2356N;
        } catch (C0930u1 unused) {
            loggerBase.mo6509a("Search timed out!", new Object[0]);
            return new SpotifyResolveResult.Error(-1);
        } catch (Exception e2) {
            loggerBase.mo6510b(AbstractC10177l0.m19440f(e2, "Search failed: "), e2);
            return new SpotifyResolveResult.Error(-1);
        }
    }
}
