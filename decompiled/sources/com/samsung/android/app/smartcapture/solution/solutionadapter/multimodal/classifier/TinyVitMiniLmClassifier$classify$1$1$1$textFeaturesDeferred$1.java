package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier;

import android.system.ErrnoException;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.minilm.MiniLmTextEncoder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0014\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0018\u00010\u0001*\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.TinyVitMiniLmClassifier$classify$1$1$1$textFeaturesDeferred$1", m18691f = "TinyVitMiniLmClassifier.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class TinyVitMiniLmClassifier$classify$1$1$1$textFeaturesDeferred$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ TinyVitMiniLmClassifier f17272e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ MiniLmTextEncoder f17273f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ String f17274s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TinyVitMiniLmClassifier$classify$1$1$1$textFeaturesDeferred$1(TinyVitMiniLmClassifier tinyVitMiniLmClassifier, MiniLmTextEncoder miniLmTextEncoder, String str, Continuation continuation) {
        super(2, continuation);
        this.f17272e = tinyVitMiniLmClassifier;
        this.f17273f = miniLmTextEncoder;
        this.f17274s = str;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new TinyVitMiniLmClassifier$classify$1$1$1$textFeaturesDeferred$1(this.f17272e, this.f17273f, this.f17274s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TinyVitMiniLmClassifier$classify$1$1$1$textFeaturesDeferred$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws ErrnoException {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        LoggerBase loggerBase = this.f17272e.f17246b;
        loggerBase.mo6511c("Text part started", new Object[0]);
        float[] fArrMo8094b = this.f17273f.mo8094b(this.f17274s);
        if (fArrMo8094b.length == 0) {
            return null;
        }
        float[][] fArr = new float[512][];
        for (int i11 = 0; i11 < 512; i11++) {
            fArr[i11] = new float[384];
        }
        float[][][] fArr2 = {fArr};
        int i12 = 0;
        for (int i13 = 0; i13 < 512; i13++) {
            for (int i14 = 0; i14 < 384; i14++) {
                fArr2[0][i13][i14] = fArrMo8094b[i12];
                i12++;
            }
        }
        loggerBase.mo6511c("Text part completed", new Object[0]);
        return fArr2;
    }
}
