package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier;

import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.minilm.MiniLmTextEncoder;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p021ay.C0884f0;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0014\n\u0002\u0018\u0002\u0010\u0000\u001a.\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0018\u00010\u0002\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00010\u0001*\u00020\u0004H\n"}, m14256d2 = {"<anonymous>", "Lkotlin/Pair;", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.TinyVitMiniLmClassifier$classify$1$1$1", m18691f = "TinyVitMiniLmClassifier.kt", m18692l = {139, 139}, m18693m = "invokeSuspend", m18694v = 1)
final class TinyVitMiniLmClassifier$classify$1$1$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f17264H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ TinyVitMiniLmClassifier f17265L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ MiniLmTextEncoder f17266M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ String f17267Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ Bitmap f17268X;

    /* JADX INFO: renamed from: e */
    public C0884f0 f17269e;

    /* JADX INFO: renamed from: f */
    public Object f17270f;

    /* JADX INFO: renamed from: s */
    public int f17271s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TinyVitMiniLmClassifier$classify$1$1$1(TinyVitMiniLmClassifier tinyVitMiniLmClassifier, MiniLmTextEncoder miniLmTextEncoder, String str, Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.f17265L = tinyVitMiniLmClassifier;
        this.f17266M = miniLmTextEncoder;
        this.f17267Q = str;
        this.f17268X = bitmap;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        TinyVitMiniLmClassifier$classify$1$1$1 tinyVitMiniLmClassifier$classify$1$1$1 = new TinyVitMiniLmClassifier$classify$1$1$1(this.f17265L, this.f17266M, this.f17267Q, this.f17268X, continuation);
        tinyVitMiniLmClassifier$classify$1$1$1.f17264H = obj;
        return tinyVitMiniLmClassifier$classify$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TinyVitMiniLmClassifier$classify$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        C0884f0 c0884f0M2365g;
        Object obj2;
        CoroutineScope coroutineScope = (CoroutineScope) this.f17264H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f17271s;
        if (i11 != 0) {
            if (i11 == 1) {
                c0884f0M2365g = this.f17269e;
                AbstractC11267qe.m20542b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.f17270f;
                AbstractC11267qe.m20542b(obj);
            }
            return new Pair(obj2, obj);
        }
        AbstractC11267qe.m20542b(obj);
        MiniLmTextEncoder miniLmTextEncoder = this.f17266M;
        String str = this.f17267Q;
        TinyVitMiniLmClassifier tinyVitMiniLmClassifier = this.f17265L;
        C0884f0 c0884f0M2365g2 = AbstractC0878d0.m2365g(coroutineScope, null, null, new TinyVitMiniLmClassifier$classify$1$1$1$textFeaturesDeferred$1(tinyVitMiniLmClassifier, miniLmTextEncoder, str, null), 3);
        c0884f0M2365g = AbstractC0878d0.m2365g(coroutineScope, null, null, new TinyVitMiniLmClassifier$classify$1$1$1$visionFeaturesDeferred$1(tinyVitMiniLmClassifier, this.f17268X, null), 3);
        this.f17264H = null;
        this.f17269e = c0884f0M2365g;
        this.f17271s = 1;
        obj = c0884f0M2365g2.m2433u(this);
        if (obj != enumC9174a) {
        }
        return enumC9174a;
        this.f17264H = null;
        this.f17269e = null;
        this.f17270f = obj;
        this.f17271s = 2;
        Object objMo2387x = c0884f0M2365g.mo2387x(this);
        if (objMo2387x != enumC9174a) {
            Object obj3 = obj;
            obj = objMo2387x;
            obj2 = obj3;
            return new Pair(obj2, obj);
        }
        return enumC9174a;
    }
}
