package com.samsung.android.app.smartcapture.aiassist.music.spotify;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0915p1;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/music/spotify/SpotifyApi;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SpotifyApi {

    /* JADX INFO: renamed from: a */
    public final Context f12100a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f12101b;

    /* JADX INFO: renamed from: c */
    public SpotifyConnectionState f12102c;

    /* JADX INFO: renamed from: d */
    public SpotifyResolveResult f12103d;

    /* JADX INFO: renamed from: e */
    public final SpotifyMediaBrowserServiceApiImpl f12104e;

    public SpotifyApi(Context context) {
        this.f12100a = context;
        Logger.f13199a.getClass();
        this.f12101b = Logger.Companion.m6513b("SpotifyApi");
        this.f12102c = SpotifyConnectionState.NOT_FOUND;
        PackageManager packageManager = context.getPackageManager();
        AbstractC6405j.m14277e(packageManager, "getPackageManager(...)");
        this.f12104e = new SpotifyMediaBrowserServiceApiImpl(context, new SpotifyFinder(packageManager));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m6006a(SpotifyApi spotifyApi, AbstractC9529c abstractC9529c) throws Throwable {
        SpotifyApi$connect$1 spotifyApi$connect$1;
        SpotifyApi spotifyApi2;
        if (abstractC9529c instanceof SpotifyApi$connect$1) {
            spotifyApi$connect$1 = (SpotifyApi$connect$1) abstractC9529c;
            int i11 = spotifyApi$connect$1.f12105H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                spotifyApi$connect$1.f12105H = i11 - Integer.MIN_VALUE;
            } else {
                spotifyApi$connect$1 = new SpotifyApi$connect$1(spotifyApi, abstractC9529c);
            }
        } else {
            spotifyApi$connect$1 = new SpotifyApi$connect$1(spotifyApi, abstractC9529c);
        }
        Object objM2355M = spotifyApi$connect$1.f12107f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = spotifyApi$connect$1.f12105H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM2355M);
            SpotifyMediaBrowserServiceApiImpl spotifyMediaBrowserServiceApiImpl = spotifyApi.f12104e;
            spotifyApi$connect$1.f12106e = spotifyApi;
            spotifyApi$connect$1.f12105H = 1;
            spotifyMediaBrowserServiceApiImpl.getClass();
            C6237f c6237f = AbstractC0899k0.f3948a;
            objM2355M = AbstractC0878d0.m2355M(ExecutorC6236e.f27668c, new SpotifyMediaBrowserServiceApiImpl$connectToSpotify$2(spotifyMediaBrowserServiceApiImpl, null), spotifyApi$connect$1);
            if (objM2355M == enumC9174a) {
                return enumC9174a;
            }
            spotifyApi2 = spotifyApi;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            spotifyApi2 = spotifyApi$connect$1.f12106e;
            AbstractC11267qe.m20542b(objM2355M);
        }
        spotifyApi2.f12102c = (SpotifyConnectionState) objM2355M;
        spotifyApi.f12101b.m6514d("New connection state: " + spotifyApi.f12102c, new Object[0]);
        return Unit.f28134a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final Object m6007b(SpotifyApi spotifyApi, QueryParameters queryParameters, AbstractC9529c abstractC9529c) throws Throwable {
        SpotifyApi$search$1 spotifyApi$search$1;
        if (abstractC9529c instanceof SpotifyApi$search$1) {
            spotifyApi$search$1 = (SpotifyApi$search$1) abstractC9529c;
            int i11 = spotifyApi$search$1.f12111s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                spotifyApi$search$1.f12111s = i11 - Integer.MIN_VALUE;
            } else {
                spotifyApi$search$1 = new SpotifyApi$search$1(spotifyApi, abstractC9529c);
            }
        } else {
            spotifyApi$search$1 = new SpotifyApi$search$1(spotifyApi, abstractC9529c);
        }
        Object objM6011d = spotifyApi$search$1.f12109e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = spotifyApi$search$1.f12111s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM6011d);
            spotifyApi.f12103d = null;
            SpotifyMediaBrowserServiceApiImpl spotifyMediaBrowserServiceApiImpl = spotifyApi.f12104e;
            String str = queryParameters.f12096a;
            QueryType queryType = queryParameters.f12097b ? QueryType.EXPLICIT : QueryType.IMPLICIT;
            String languageTag = Locale.getDefault().toLanguageTag();
            AbstractC6405j.m14277e(languageTag, "toLanguageTag(...)");
            Query query = new Query(str, queryType, languageTag);
            spotifyApi$search$1.f12111s = 1;
            objM6011d = spotifyMediaBrowserServiceApiImpl.m6011d(query, spotifyApi$search$1);
            if (objM6011d == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM6011d);
        }
        SpotifyResolveResult spotifyResolveResult = (SpotifyResolveResult) objM6011d;
        spotifyApi.f12101b.m6514d("Result: " + spotifyResolveResult, new Object[0]);
        spotifyApi.f12103d = spotifyResolveResult;
        return Unit.f28134a;
    }

    /* JADX INFO: renamed from: c */
    public final void m6008c(Uri uri) {
        Context context = this.f12100a;
        Intent intent = new Intent("android.intent.action.VIEW");
        if (uri == null) {
            intent.setData(Uri.parse("https://open.spotify.com/"));
        } else {
            intent.setData(uri);
        }
        intent.addFlags(268435456);
        try {
            context.startActivity(new Intent(intent).setPackage("com.spotify.music"));
        } catch (ActivityNotFoundException unused) {
            this.f12101b.mo6509a("Spotify app cannot handle " + intent, new Object[0]);
            context.startActivity(intent);
        }
    }

    /* JADX INFO: renamed from: d */
    public final C0915p1 m6009d(String str) {
        C6237f c6237f = AbstractC0899k0.f3948a;
        return AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new SpotifyApi$searchAndPlay$1(this, str, null), 3);
    }
}
