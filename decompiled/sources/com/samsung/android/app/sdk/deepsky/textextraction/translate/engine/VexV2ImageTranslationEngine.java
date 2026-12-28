package com.samsung.android.app.sdk.deepsky.textextraction.translate.engine;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.fragment.app.C0436e0;
import com.google.common.util.concurrent.ListenableFuture;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.TextTranslator;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.data.ImageTranslationResult;
import com.samsung.android.app.sdk.deepsky.textextraction.util.Rune;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.vexfwk.imagetranslation.VexFwkLanguagePackInfo;
import com.samsung.android.vexfwk.param.VexFwkOcrResultV2;
import com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import ng.C7551d;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJD\u0010\u000f\u001a\u00020\u00102\u0010\u0010\u0011\u001a\f0\u0012R\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0018\u001a\u00020\u0019H\u0094@¢\u0006\u0002\u0010\u001aJ\u001e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00022\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0014J\f\u0010!\u001a\u00020\u0010*\u00020\"H\u0002R!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\n8TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006#"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexV2ImageTranslationEngine;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslationEngine;", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2;", "context", "Landroid/content/Context;", "textTranslator", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TextTranslator;", "<init>", "(Landroid/content/Context;Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TextTranslator;)V", "translatorPool", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslatorPool;", "getTranslatorPool", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslatorPool;", "translatorPool$delegate", "Lkotlin/Lazy;", ExtensionConst.VALUE_SCS_OP_TRANSLATE, "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslationEngine$VexTranslationResult;", "lease", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslatorPool$Lease;", "bitmap", "Landroid/graphics/Bitmap;", "from", "", "to", "vexFwkOcrResult", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2;", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslatorPool$Lease;Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showInstallPopup", "", "translator", "requiredLanguages", "", "Lcom/samsung/android/vexfwk/imagetranslation/VexFwkLanguagePackInfo;", "toVexTranslationResult", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2$TranslationResult;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class VexV2ImageTranslationEngine extends VexImageTranslationEngine<VexFwkImageTranslatorV2> {

    /* JADX INFO: renamed from: translatorPool$delegate, reason: from kotlin metadata */
    private final Lazy translatorPool;

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexV2ImageTranslationEngine$translate$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexV2ImageTranslationEngine", m18691f = "VexV2ImageTranslationEngine.kt", m18692l = {MOCRLang.RUSSIAN, 58}, m18693m = ExtensionConst.VALUE_SCS_OP_TRANSLATE)
    public static final class C22161 extends AbstractC9529c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C22161(Continuation<? super C22161> continuation) {
            super(continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VexV2ImageTranslationEngine.this.translate(null, null, null, null, null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VexV2ImageTranslationEngine(Context context, TextTranslator textTranslator) {
        super(context, textTranslator);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(textTranslator, "textTranslator");
        this.translatorPool = AbstractC11248pe.m20529b(new C7551d(context, 2));
    }

    private final VexImageTranslationEngine.VexTranslationResult toVexTranslationResult(VexFwkImageTranslatorV2.TranslationResult translationResult) {
        if (translationResult instanceof VexFwkImageTranslatorV2.TranslationResult.Success) {
            VexFwkImageTranslatorV2.TranslationResult.Success success = (VexFwkImageTranslatorV2.TranslationResult.Success) translationResult;
            return new VexImageTranslationEngine.VexTranslationResult.Success(success.getImage(), success.getVexFwkOcrResult(), success.getTranslatedDirections());
        }
        if (translationResult instanceof VexFwkImageTranslatorV2.TranslationResult.Error.LanguagePackRequired) {
            return new VexImageTranslationEngine.VexTranslationResult.LanguagePackRequired(((VexFwkImageTranslatorV2.TranslationResult.Error.LanguagePackRequired) translationResult).getRequiredLanguages());
        }
        if (translationResult instanceof VexFwkImageTranslatorV2.TranslationResult.Error.InvalidDirection) {
            return new VexImageTranslationEngine.VexTranslationResult.Unsupported(((VexFwkImageTranslatorV2.TranslationResult.Error.InvalidDirection) translationResult).getMessage());
        }
        if (translationResult instanceof VexFwkImageTranslatorV2.TranslationResult.Error.UnsupportedImageSize) {
            return new VexImageTranslationEngine.VexTranslationResult.Unsupported(((VexFwkImageTranslatorV2.TranslationResult.Error.UnsupportedImageSize) translationResult).getMessage());
        }
        if (translationResult instanceof VexFwkImageTranslatorV2.TranslationResult.Error.Others) {
            return new VexImageTranslationEngine.VexTranslationResult.Unsupported(((VexFwkImageTranslatorV2.TranslationResult.Error.Others) translationResult).getMessage());
        }
        if (translationResult instanceof VexFwkImageTranslatorV2.TranslationResult.Error.SafetyFilterError) {
            return new VexImageTranslationEngine.VexTranslationResult.Failed(new ImageTranslationResult.Error.SafetyFilterError(0, 1, null), ((VexFwkImageTranslatorV2.TranslationResult.Error.SafetyFilterError) translationResult).getMessage());
        }
        if (translationResult instanceof VexFwkImageTranslatorV2.TranslationResult.Error.SafetyFilterNetworkError) {
            return new VexImageTranslationEngine.VexTranslationResult.Failed(new ImageTranslationResult.Error.SafetyFilterNetworkError(0, 1, null), ((VexFwkImageTranslatorV2.TranslationResult.Error.SafetyFilterNetworkError) translationResult).getMessage());
        }
        if (translationResult instanceof VexFwkImageTranslatorV2.TranslationResult.Error.SafetyFilterSATokenError) {
            return new VexImageTranslationEngine.VexTranslationResult.Failed(new ImageTranslationResult.Error.SafetyFilterSATokenError(0, 1, null), ((VexFwkImageTranslatorV2.TranslationResult.Error.SafetyFilterSATokenError) translationResult).getMessage());
        }
        throw new C0436e0(7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VexImageTranslatorPool translatorPool_delegate$lambda$0(Context context) {
        return VexImageTranslatorPool.INSTANCE.getInstance(context);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexImageTranslationEngine
    public VexImageTranslatorPool<VexFwkImageTranslatorV2> getTranslatorPool() {
        return (VexImageTranslatorPool) this.translatorPool.getValue();
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexImageTranslationEngine
    public /* bridge */ /* synthetic */ void showInstallPopup(AutoCloseable autoCloseable, List list) {
        showInstallPopup((VexFwkImageTranslatorV2) autoCloseable, (List<VexFwkLanguagePackInfo>) list);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexImageTranslationEngine
    public Object translate(VexImageTranslatorPool<VexFwkImageTranslatorV2>.Lease lease, Bitmap bitmap, String str, String str2, VexFwkOcrResultV2 vexFwkOcrResultV2, Continuation<? super VexImageTranslationEngine.VexTranslationResult> continuation) {
        C22161 c22161;
        VexFwkImageTranslatorV2 vexFwkImageTranslatorV2;
        String str3;
        VexFwkOcrResultV2 vexFwkOcrResultV3;
        String str4;
        Bitmap bitmap2;
        String str5;
        VexImageTranslatorPool<VexFwkImageTranslatorV2>.Lease lease2;
        VexV2ImageTranslationEngine vexV2ImageTranslationEngine;
        if (continuation instanceof C22161) {
            c22161 = (C22161) continuation;
            int i11 = c22161.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c22161.label = i11 - Integer.MIN_VALUE;
            } else {
                c22161 = new C22161(continuation);
            }
        } else {
            c22161 = new C22161(continuation);
        }
        Object objAwait = c22161.result;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c22161.label;
        if (i12 != 0) {
            if (i12 == 1) {
                vexFwkImageTranslatorV2 = (VexFwkImageTranslatorV2) c22161.L$5;
                VexFwkOcrResultV2 vexFwkOcrResultV4 = (VexFwkOcrResultV2) c22161.L$4;
                str5 = (String) c22161.L$3;
                str4 = (String) c22161.L$2;
                bitmap2 = (Bitmap) c22161.L$1;
                lease2 = (VexImageTranslatorPool.Lease) c22161.L$0;
                AbstractC11267qe.m20542b(objAwait);
                vexFwkOcrResultV3 = vexFwkOcrResultV4;
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                vexV2ImageTranslationEngine = (VexV2ImageTranslationEngine) c22161.L$0;
                AbstractC11267qe.m20542b(objAwait);
            }
            return vexV2ImageTranslationEngine.toVexTranslationResult((VexFwkImageTranslatorV2.TranslationResult) objAwait);
        }
        AbstractC11267qe.m20542b(objAwait);
        vexFwkImageTranslatorV2 = (VexFwkImageTranslatorV2) lease.getTranslator();
        if (lease.getIsConfigured()) {
            str3 = str2;
            vexFwkOcrResultV3 = vexFwkOcrResultV2;
            str4 = str;
            bitmap2 = bitmap;
            Bitmap bitmap3 = bitmap2;
            ListenableFuture listenableFutureTranslate = vexFwkImageTranslatorV2.translate(bitmap3, str4, str3, vexFwkOcrResultV3, Rune.INSTANCE.getSUPPORT_AFTER_ONE_UI_9_5());
            c22161.L$0 = this;
            c22161.L$1 = null;
            c22161.L$2 = null;
            c22161.L$3 = null;
            c22161.L$4 = null;
            c22161.L$5 = null;
            c22161.label = 2;
            objAwait = VexV2ImageTranslationEngineKt.await(listenableFutureTranslate, c22161);
            if (objAwait != enumC9174a) {
                vexV2ImageTranslationEngine = this;
                return vexV2ImageTranslationEngine.toVexTranslationResult((VexFwkImageTranslatorV2.TranslationResult) objAwait);
            }
        } else {
            ListenableFuture listenableFutureConfigure = vexFwkImageTranslatorV2.configure();
            c22161.L$0 = lease;
            c22161.L$1 = bitmap;
            c22161.L$2 = str;
            c22161.L$3 = str2;
            vexFwkOcrResultV3 = vexFwkOcrResultV2;
            c22161.L$4 = vexFwkOcrResultV3;
            c22161.L$5 = vexFwkImageTranslatorV2;
            c22161.label = 1;
            if (VexV2ImageTranslationEngineKt.await(listenableFutureConfigure, c22161) != enumC9174a) {
                str4 = str;
                str5 = str2;
                lease2 = lease;
                bitmap2 = bitmap;
            }
        }
        return enumC9174a;
        lease2.markConfigured();
        str3 = str5;
        Bitmap bitmap4 = bitmap2;
        ListenableFuture listenableFutureTranslate2 = vexFwkImageTranslatorV2.translate(bitmap4, str4, str3, vexFwkOcrResultV3, Rune.INSTANCE.getSUPPORT_AFTER_ONE_UI_9_5());
        c22161.L$0 = this;
        c22161.L$1 = null;
        c22161.L$2 = null;
        c22161.L$3 = null;
        c22161.L$4 = null;
        c22161.L$5 = null;
        c22161.label = 2;
        objAwait = VexV2ImageTranslationEngineKt.await(listenableFutureTranslate2, c22161);
        if (objAwait != enumC9174a) {
            vexV2ImageTranslationEngine = this;
            return vexV2ImageTranslationEngine.toVexTranslationResult((VexFwkImageTranslatorV2.TranslationResult) objAwait);
        }
        return enumC9174a;
    }

    public void showInstallPopup(VexFwkImageTranslatorV2 translator, List<VexFwkLanguagePackInfo> requiredLanguages) {
        AbstractC6405j.m14278f(translator, "translator");
        AbstractC6405j.m14278f(requiredLanguages, "requiredLanguages");
        translator.showInstallPopup(getContext(), requiredLanguages);
    }
}
