package com.samsung.android.app.smartcapture.aiassist.music.spotify;

import ac.AbstractC0220f;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import mu.AbstractC7333p;
import mu.C7339v;
import p028b5.C1010c0;
import p028b5.C1019f0;
import p139f5.C4593m0;
import p139f5.C4596o;
import p139f5.C4604s;
import p139f5.InterfaceC4602r;
import p474u9.AbstractC10155j0;
import p522w9.AbstractC11267qe;
import p578y9.AbstractC12741ye;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "Lcom/samsung/android/app/smartcapture/aiassist/music/spotify/SpotifyResolveResult;", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.music.spotify.SpotifyMediaBrowserServiceApiImpl$resolveIntent$2", m18691f = "SpotifyMediaBrowserServiceApiImpl.kt", m18692l = {116}, m18693m = "invokeSuspend", m18694v = 1)
final class SpotifyMediaBrowserServiceApiImpl$resolveIntent$2 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ Bundle f12139H;

    /* JADX INFO: renamed from: e */
    public int f12140e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ SpotifyMediaBrowserServiceApiImpl f12141f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Query f12142s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpotifyMediaBrowserServiceApiImpl$resolveIntent$2(SpotifyMediaBrowserServiceApiImpl spotifyMediaBrowserServiceApiImpl, Query query, Bundle bundle, Continuation continuation) {
        super(2, continuation);
        this.f12141f = spotifyMediaBrowserServiceApiImpl;
        this.f12142s = query;
        this.f12139H = bundle;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new SpotifyMediaBrowserServiceApiImpl$resolveIntent$2(this.f12141f, this.f12142s, this.f12139H, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SpotifyMediaBrowserServiceApiImpl$resolveIntent$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [mu.v] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList] */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        ListenableFuture listenableFutureM19408b;
        ?? arrayList;
        MediaType mediaType;
        Uri uri;
        String string;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f12140e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            C4604s c4604s = this.f12141f.f12125d;
            if (c4604s == null) {
                AbstractC6405j.m14283k("mediaBrowser");
                throw null;
            }
            String str = this.f12142s.f12093a;
            Bundle bundle = Bundle.EMPTY;
            C4593m0 c4593m0 = new C4593m0(this.f12139H, false, false, false);
            if (!(Looper.myLooper() == c4604s.f22676d.getLooper())) {
                throw new IllegalStateException("MediaBrowser method is called from a wrong thread. See javadoc of MediaController for details.");
            }
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("query must not be empty");
            }
            if (c4604s.f22674b.mo12064a()) {
                InterfaceC4602r interfaceC4602r = c4604s.f22680h;
                interfaceC4602r.getClass();
                listenableFutureM19408b = interfaceC4602r.mo12053f(str, c4593m0);
            } else {
                listenableFutureM19408b = AbstractC10155j0.m19408b(C4596o.m12045b(-100));
            }
            this.f12140e = 1;
            obj = AbstractC12741ye.m22251a(listenableFutureM19408b, this);
            if (obj == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        AbstractC6405j.m14277e(obj, "await(...)");
        C4596o c4596o = (C4596o) obj;
        int i12 = c4596o.f22597a;
        if (i12 != 0) {
            return new SpotifyResolveResult.Error(i12);
        }
        AbstractC0220f<C1010c0> abstractC0220f = (AbstractC0220f) c4596o.f22598b;
        if (abstractC0220f != null) {
            arrayList = new ArrayList(AbstractC7333p.m15774d(abstractC0220f, 10));
            for (C1010c0 c1010c0 : abstractC0220f) {
                C1019f0 c1019f0 = c1010c0.f4263d;
                String strValueOf = String.valueOf(c1019f0.f4433a);
                String strValueOf2 = String.valueOf(c1019f0.f4438f);
                Uri uri2 = c1019f0.f4445m;
                String mediaId = c1010c0.f4260a;
                AbstractC6405j.m14277e(mediaId, "mediaId");
                Integer num = c1019f0.f4430G;
                if (num != null && num.intValue() == 1) {
                    mediaType = MediaType.TRACK;
                } else if (num != null && num.intValue() == 11) {
                    mediaType = MediaType.ARTIST;
                } else if (num != null && num.intValue() == 10) {
                    mediaType = MediaType.ALBUM;
                } else if (num != null && num.intValue() == 13) {
                    mediaType = MediaType.PLAYLIST;
                } else if (num != null && num.intValue() == 16) {
                    mediaType = MediaType.PODCAST;
                } else if (num != null && num.intValue() == 3) {
                    mediaType = MediaType.EPISODE;
                } else if (num != null && num.intValue() == 4) {
                    mediaType = MediaType.STATION;
                } else if (num != null && num.intValue() == 15) {
                    mediaType = MediaType.AUDIOBOOK;
                } else {
                    mediaType = (num != null && num.intValue() == 2) ? MediaType.CHAPTER : MediaType.UNKNOWN;
                }
                Bundle bundle2 = c1019f0.f4431H;
                if (bundle2 == null || (string = bundle2.getString("com.spotify.music.extra.CONTEXT_SHARE_URL")) == null || (uri = Uri.parse(string)) == null) {
                    uri = Uri.EMPTY;
                }
                arrayList.add(new SpotifyResultItem(strValueOf, strValueOf2, uri2, mediaId, mediaType, uri));
            }
        } else {
            arrayList = C7339v.f30921a;
        }
        return new SpotifyResolveResult.Success(arrayList);
    }
}
