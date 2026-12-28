package com.samsung.android.app.sdk.deepsky.textextraction.translate.engine;

import android.graphics.Bitmap;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageTranslateListener;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\f\b\u0000\u0010\u0002*\u00060\u0003j\u0002`\u00042\u0010\u0010\u0005\u001a\f0\u0006R\b\u0012\u0004\u0012\u0002H\u00020\u0007H\n"}, m14256d2 = {"<anonymous>", "", "T", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "lease", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslatorPool$Lease;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslatorPool;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexImageTranslationEngine$doImageTranslation$1$1$1", m18691f = "VexImageTranslationEngine.kt", m18692l = {139}, m18693m = "invokeSuspend")
public final class VexImageTranslationEngine$doImageTranslation$1$1$1 extends AbstractC9534h implements Function2 {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ ImageTranslateListener $listener;
    final /* synthetic */ OcrData $ocrData;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ VexImageTranslationEngine<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VexImageTranslationEngine$doImageTranslation$1$1$1(VexImageTranslationEngine<T> vexImageTranslationEngine, Bitmap bitmap, OcrData ocrData, ImageTranslateListener imageTranslateListener, Continuation<? super VexImageTranslationEngine$doImageTranslation$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = vexImageTranslationEngine;
        this.$bitmap = bitmap;
        this.$ocrData = ocrData;
        this.$listener = imageTranslateListener;
    }

    @Override // su.AbstractC9527a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VexImageTranslationEngine$doImageTranslation$1$1$1 vexImageTranslationEngine$doImageTranslation$1$1$1 = new VexImageTranslationEngine$doImageTranslation$1$1$1(this.this$0, this.$bitmap, this.$ocrData, this.$listener, continuation);
        vexImageTranslationEngine$doImageTranslation$1$1$1.L$0 = obj;
        return vexImageTranslationEngine$doImageTranslation$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(VexImageTranslatorPool<T>.Lease lease, Continuation<? super Unit> continuation) {
        return ((VexImageTranslationEngine$doImageTranslation$1$1$1) create(lease, continuation)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.label;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            VexImageTranslatorPool.Lease lease = (VexImageTranslatorPool.Lease) this.L$0;
            VexImageTranslationEngine<T> vexImageTranslationEngine = this.this$0;
            Bitmap bitmap = this.$bitmap;
            OcrData ocrData = this.$ocrData;
            ImageTranslateListener imageTranslateListener = this.$listener;
            this.label = 1;
            if (vexImageTranslationEngine.doImageTranslationInternal(lease, bitmap, ocrData, imageTranslateListener, this) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        return Unit.f28134a;
    }
}
