package com.samsung.android.app.sdk.deepsky.textextraction.translate.engine;

import android.graphics.Bitmap;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslationEngine$VexTranslationResult;", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexImageTranslationEngine$translateImage$attempt$2", m18691f = "VexImageTranslationEngine.kt", m18692l = {442}, m18693m = "invokeSuspend")
public final class VexImageTranslationEngine$translateImage$attempt$2 extends AbstractC9534h implements Function2 {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ VexImageTranslatorPool<T>.Lease $lease;
    final /* synthetic */ OcrData $ocrData;
    int label;
    final /* synthetic */ VexImageTranslationEngine<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VexImageTranslationEngine$translateImage$attempt$2(VexImageTranslationEngine<T> vexImageTranslationEngine, OcrData ocrData, Bitmap bitmap, VexImageTranslatorPool<T>.Lease lease, Continuation<? super VexImageTranslationEngine$translateImage$attempt$2> continuation) {
        super(2, continuation);
        this.this$0 = vexImageTranslationEngine;
        this.$ocrData = ocrData;
        this.$bitmap = bitmap;
        this.$lease = lease;
    }

    @Override // su.AbstractC9527a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VexImageTranslationEngine$translateImage$attempt$2(this.this$0, this.$ocrData, this.$bitmap, this.$lease, continuation);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.Continuation to com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexImageTranslationEngine$translateImage$attempt$2 for r10v3 'this'  kotlin.coroutines.Continuation
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // su.AbstractC9527a
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            ru.a r0 = ru.EnumC9174a.COROUTINE_SUSPENDED
            int r1 = r10.label
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p522w9.AbstractC11267qe.m20542b(r11)
            return r11
        Ld:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L15:
            p522w9.AbstractC11267qe.m20542b(r11)
            com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexImageTranslationEngine<T> r11 = r10.this$0
            boolean r11 = r11.isAutoTranslationMode()
            r1 = 0
            if (r11 != 0) goto L2d
            com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexImageTranslationEngine<T> r11 = r10.this$0
            com.samsung.android.app.sdk.deepsky.textextraction.translate.TextTranslator r11 = r11.getTextTranslator()
            java.lang.String r11 = r11.getSourceLanguage()
            r6 = r11
            goto L2e
        L2d:
            r6 = r1
        L2e:
            com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexImageTranslationEngine<T> r11 = r10.this$0
            boolean r11 = com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexImageTranslationEngine.access$isTargetLanguageModified(r11)
            if (r11 == 0) goto L40
            com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexImageTranslationEngine<T> r11 = r10.this$0
            com.samsung.android.app.sdk.deepsky.textextraction.translate.TextTranslator r11 = r11.getTextTranslator()
            java.lang.String r1 = r11.getTargetLanguage()
        L40:
            r7 = r1
            com.samsung.android.app.sdk.deepsky.textextraction.ocrwrapper.OcrDataConverter r11 = com.samsung.android.app.sdk.deepsky.textextraction.ocrwrapper.OcrDataConverter.INSTANCE
            com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData r1 = r10.$ocrData
            com.samsung.android.vexfwk.param.VexFwkOcrResultV2 r8 = r11.toVexFwkOcrResultV2(r1)
            java.util.List r11 = r8.getBlockInfoList()
            int r11 = r11.size()
            com.samsung.android.app.sdk.deepsky.textextraction.logger.LogUtil r1 = com.samsung.android.app.sdk.deepsky.textextraction.logger.LogUtil.INSTANCE
            android.graphics.Bitmap r3 = r10.$bitmap
            java.lang.String r1 = r1.logString(r3)
            java.lang.String r3 = " from:"
            java.lang.String r4 = " to:"
            java.lang.String r5 = "translate with "
            java.lang.StringBuilder r1 = q00.AbstractC8471a.m17555p(r5, r1, r3, r6, r4)
            r1.append(r7)
            java.lang.String r3 = " "
            r1.append(r3)
            r1.append(r11)
            java.lang.String r11 = " blocks"
            r1.append(r11)
            java.lang.String r11 = r1.toString()
            java.lang.String r1 = "VexImageTranslationEngine"
            com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger.m5344i(r1, r11)
            com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexImageTranslationEngine<T> r3 = r10.this$0
            com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexImageTranslatorPool<T>$Lease r4 = r10.$lease
            android.graphics.Bitmap r5 = r10.$bitmap
            r10.label = r2
            r9 = r10
            java.lang.Object r10 = r3.translate(r4, r5, r6, r7, r8, r9)
            if (r10 != r0) goto L8c
            return r0
        L8c:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexImageTranslationEngine$translateImage$attempt$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super VexImageTranslationEngine.VexTranslationResult> continuation) {
        return ((VexImageTranslationEngine$translateImage$attempt$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }
}
