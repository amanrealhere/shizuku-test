package com.samsung.android.app.sdk.deepsky.textextraction.translate.engine;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.fragment.app.C0436e0;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.TextTranslator;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.vexfwk.imagetranslation.VexFwkLanguagePackInfo;
import com.samsung.android.vexfwk.param.VexFwkOcrResultV2;
import com.samsung.android.vexfwk.sdk.common.VexFwkSdkBase;
import com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslator;
import gy.C5199a;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.function.BiFunction;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import ng.C7551d;
import p008a7.C0158t0;
import p021ay.C0904m;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11698d8;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJD\u0010\u000f\u001a\u00020\u00102\u0010\u0010\u0011\u001a\f0\u0012R\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0018\u001a\u00020\u0019H\u0094@¢\u0006\u0002\u0010\u001aJ\u001e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00022\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0014J\f\u0010!\u001a\u00020\u0010*\u00020\"H\u0002R!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\n8TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006#"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexV1ImageTranslationEngine;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslationEngine;", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslator;", "context", "Landroid/content/Context;", "textTranslator", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TextTranslator;", "<init>", "(Landroid/content/Context;Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TextTranslator;)V", "translatorPool", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslatorPool;", "getTranslatorPool", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslatorPool;", "translatorPool$delegate", "Lkotlin/Lazy;", ExtensionConst.VALUE_SCS_OP_TRANSLATE, "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslationEngine$VexTranslationResult;", "lease", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslatorPool$Lease;", "bitmap", "Landroid/graphics/Bitmap;", "from", "", "to", "vexFwkOcrResult", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2;", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslatorPool$Lease;Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showInstallPopup", "", "translator", "requiredLanguages", "", "Lcom/samsung/android/vexfwk/imagetranslation/VexFwkLanguagePackInfo;", "toVexTranslationResult", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslator$TranslationResult;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class VexV1ImageTranslationEngine extends VexImageTranslationEngine<VexFwkImageTranslator> {

    /* JADX INFO: renamed from: translatorPool$delegate, reason: from kotlin metadata */
    private final Lazy translatorPool;

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexV1ImageTranslationEngine$translate$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexV1ImageTranslationEngine", m18691f = "VexV1ImageTranslationEngine.kt", m18692l = {30}, m18693m = ExtensionConst.VALUE_SCS_OP_TRANSLATE)
    public static final class C22151 extends AbstractC9529c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C22151(Continuation<? super C22151> continuation) {
            super(continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VexV1ImageTranslationEngine.this.translate(null, null, null, null, null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VexV1ImageTranslationEngine(Context context, TextTranslator textTranslator) {
        super(context, textTranslator);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(textTranslator, "textTranslator");
        this.translatorPool = AbstractC11248pe.m20529b(new C7551d(context, 1));
    }

    private final VexImageTranslationEngine.VexTranslationResult toVexTranslationResult(VexFwkImageTranslator.TranslationResult translationResult) {
        if (translationResult instanceof VexFwkImageTranslator.TranslationResult.Success) {
            VexFwkImageTranslator.TranslationResult.Success success = (VexFwkImageTranslator.TranslationResult.Success) translationResult;
            return new VexImageTranslationEngine.VexTranslationResult.Success(success.getImage(), success.getVexFwkOcrResult(), success.getTranslatedDirections());
        }
        if (translationResult instanceof VexFwkImageTranslator.TranslationResult.Error.LanguagePackRequired) {
            return new VexImageTranslationEngine.VexTranslationResult.LanguagePackRequired(((VexFwkImageTranslator.TranslationResult.Error.LanguagePackRequired) translationResult).getRequiredLanguages());
        }
        if (translationResult instanceof VexFwkImageTranslator.TranslationResult.Error.InvalidDirection) {
            return new VexImageTranslationEngine.VexTranslationResult.Unsupported(((VexFwkImageTranslator.TranslationResult.Error.InvalidDirection) translationResult).getMessage());
        }
        if (translationResult instanceof VexFwkImageTranslator.TranslationResult.Error.UnsupportedImageSize) {
            return new VexImageTranslationEngine.VexTranslationResult.Unsupported(((VexFwkImageTranslator.TranslationResult.Error.UnsupportedImageSize) translationResult).getMessage());
        }
        if (translationResult instanceof VexFwkImageTranslator.TranslationResult.Error.Others) {
            return new VexImageTranslationEngine.VexTranslationResult.Unsupported(((VexFwkImageTranslator.TranslationResult.Error.Others) translationResult).getMessage());
        }
        throw new C0436e0(7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VexImageTranslatorPool translatorPool_delegate$lambda$0(Context context) {
        return VexImageTranslatorPool.INSTANCE.getV1Instance(context);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexImageTranslationEngine
    public VexImageTranslatorPool<VexFwkImageTranslator> getTranslatorPool() {
        return (VexImageTranslatorPool) this.translatorPool.getValue();
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexImageTranslationEngine
    public /* bridge */ /* synthetic */ void showInstallPopup(AutoCloseable autoCloseable, List list) {
        showInstallPopup((VexFwkImageTranslator) autoCloseable, (List<VexFwkLanguagePackInfo>) list);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexImageTranslationEngine
    public Object translate(VexImageTranslatorPool<VexFwkImageTranslator>.Lease lease, Bitmap bitmap, String str, String str2, VexFwkOcrResultV2 vexFwkOcrResultV2, Continuation<? super VexImageTranslationEngine.VexTranslationResult> continuation) throws Throwable {
        C22151 c22151;
        Object objM2458o;
        if (continuation instanceof C22151) {
            c22151 = (C22151) continuation;
            int i11 = c22151.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c22151.label = i11 - Integer.MIN_VALUE;
            } else {
                c22151 = new C22151(continuation);
            }
        } else {
            c22151 = new C22151(continuation);
        }
        Object obj = c22151.result;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c22151.label;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            VexFwkImageTranslator vexFwkImageTranslator = (VexFwkImageTranslator) lease.getTranslator();
            vexFwkImageTranslator.configure().awaitConfiguration();
            if (vexFwkImageTranslator.getState() == VexFwkSdkBase.State.CONFIGURE_SUCCEEDED) {
                lease.markConfigured();
            }
            CompletableFuture<VexFwkImageTranslator.TranslationResult> completableFutureTranslate = vexFwkImageTranslator.translate(bitmap, str, str2, vexFwkOcrResultV2);
            c22151.L$0 = this;
            c22151.label = 1;
            CompletableFuture<VexFwkImageTranslator.TranslationResult> completableFuture = completableFutureTranslate.toCompletableFuture();
            if (completableFuture.isDone()) {
                try {
                    objM2458o = completableFuture.get();
                } catch (ExecutionException e2) {
                    Throwable cause = e2.getCause();
                    if (cause == null) {
                        throw e2;
                    }
                    throw cause;
                }
            } else {
                C0904m c0904m = new C0904m(1, AbstractC11698d8.m20977b(c22151));
                c0904m.m2459p();
                C5199a c5199a = new C5199a();
                c5199a.cont = c0904m;
                completableFutureTranslate.handle((BiFunction<? super VexFwkImageTranslator.TranslationResult, Throwable, ? extends U>) c5199a);
                c0904m.m2461s(new C0158t0(1, completableFuture, c5199a));
                objM2458o = c0904m.m2458o();
            }
            obj = objM2458o;
            if (obj == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (VexV1ImageTranslationEngine) c22151.L$0;
            AbstractC11267qe.m20542b(obj);
        }
        AbstractC6405j.m14277e(obj, "await(...)");
        return this.toVexTranslationResult((VexFwkImageTranslator.TranslationResult) obj);
    }

    public void showInstallPopup(VexFwkImageTranslator translator, List<VexFwkLanguagePackInfo> requiredLanguages) {
        AbstractC6405j.m14278f(translator, "translator");
        AbstractC6405j.m14278f(requiredLanguages, "requiredLanguages");
        translator.showInstallPopup(getContext(), requiredLanguages);
    }
}
