package com.samsung.android.app.smartcapture.aiassist.music.spotify;

import android.os.Bundle;
import android.os.Looper;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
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
@Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\t\u0012\u00070\u0002¢\u0006\u0002\b\u00030\u0001¢\u0006\u0002\b\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m14256d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lf5/o;", "Lb5/c0;", "Lkotlin/jvm/internal/EnhancedNullability;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lf5/o;"}, m14257k = 3, m14258mv = {2, 2, 0})
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.music.spotify.SpotifyMediaBrowserServiceApiImpl$getSpotifyRoot$2", m18691f = "SpotifyMediaBrowserServiceApiImpl.kt", m18692l = {77}, m18693m = "invokeSuspend", m18694v = 1)
final class SpotifyMediaBrowserServiceApiImpl$getSpotifyRoot$2 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f12134e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C4604s f12135f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpotifyMediaBrowserServiceApiImpl$getSpotifyRoot$2(C4604s c4604s, Continuation continuation) {
        super(2, continuation);
        this.f12135f = c4604s;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new SpotifyMediaBrowserServiceApiImpl$getSpotifyRoot$2(this.f12135f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SpotifyMediaBrowserServiceApiImpl$getSpotifyRoot$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        ListenableFuture listenableFutureM19408b;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f12134e;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return obj;
        }
        AbstractC11267qe.m20542b(obj);
        C4593m0 c4593m0 = new C4593m0(Bundle.EMPTY, false, false, false);
        C4604s c4604s = this.f12135f;
        c4604s.getClass();
        if (!(Looper.myLooper() == c4604s.f22676d.getLooper())) {
            throw new IllegalStateException("MediaBrowser method is called from a wrong thread. See javadoc of MediaController for details.");
        }
        if (c4604s.f22674b.mo12064a()) {
            InterfaceC4602r interfaceC4602r = c4604s.f22680h;
            interfaceC4602r.getClass();
            listenableFutureM19408b = interfaceC4602r.mo12052e(c4593m0);
        } else {
            listenableFutureM19408b = AbstractC10155j0.m19408b(C4596o.m12045b(-100));
        }
        this.f12134e = 1;
        Object objM22251a = AbstractC12741ye.m22251a(listenableFutureM19408b, this);
        return objM22251a == enumC9174a ? enumC9174a : objM22251a;
    }
}
