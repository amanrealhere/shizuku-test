package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier;

import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.clip.ClipImageEncoder;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0002\u0018\u0002\u0010\u0000\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0001*\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.TinyVitMiniLmClassifier$classify$1$1$1$visionFeaturesDeferred$1", m18691f = "TinyVitMiniLmClassifier.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class TinyVitMiniLmClassifier$classify$1$1$1$visionFeaturesDeferred$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ TinyVitMiniLmClassifier f17275e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Bitmap f17276f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TinyVitMiniLmClassifier$classify$1$1$1$visionFeaturesDeferred$1(TinyVitMiniLmClassifier tinyVitMiniLmClassifier, Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.f17275e = tinyVitMiniLmClassifier;
        this.f17276f = bitmap;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new TinyVitMiniLmClassifier$classify$1$1$1$visionFeaturesDeferred$1(this.f17275e, this.f17276f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TinyVitMiniLmClassifier$classify$1$1$1$visionFeaturesDeferred$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        LoggerBase loggerBase = this.f17275e.f17246b;
        loggerBase.mo6511c("Image part started", new Object[0]);
        ClipImageEncoder clipImageEncoder = TinyVitMiniLmClassifier.f17242g;
        Pair pairM8091e = clipImageEncoder != null ? clipImageEncoder.m8091e(this.f17276f) : null;
        loggerBase.mo6511c("Image part completed", new Object[0]);
        return pairM8091e;
    }
}
