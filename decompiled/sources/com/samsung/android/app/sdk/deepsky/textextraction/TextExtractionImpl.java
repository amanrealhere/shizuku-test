package com.samsung.android.app.sdk.deepsky.textextraction;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Looper;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LogUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.ocrwrapper.OcrWrapper;
import com.samsung.android.app.sdk.deepsky.textextraction.onboarding.TranslationOnboarding;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrResult;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelperImpl;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelperImpl;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.SamsungAccountLauncher;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.TranslationOnboardingRequest;
import com.samsung.android.app.sdk.deepsky.textextraction.util.Rune;
import com.samsung.android.sdk.ocr.OCRType;
import com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.Job;
import lu.InterfaceC6854c;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p203hy.AbstractC5528m;
import p234j5.C6099a;
import p252jy.C6237f;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 (2\u00020\u0001:\u0001(B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJW\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00060\u00142\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00060\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H\u0017¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'¨\u0006)"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/TextExtractionImpl;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/TextExtraction;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "checkThread", "()V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper;", "getTextExtractionDrawHelper", "(Landroid/content/Context;)Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageOverlayHelper;", "getImageOverlayHelper", "(Landroid/content/Context;)Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageOverlayHelper;", "", "samsungAccountClientId", "appName", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/SamsungAccountLauncher;", "launcher", "Lkotlin/Function1;", "", "onWaiting", "onResult", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TranslationOnboardingRequest;", "requestTranslationOnboardingWithoutDefaultCapsule", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/SamsungAccountLauncher;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TranslationOnboardingRequest;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/Recognizer;", "getRecognizer", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/Recognizer;", "Lcom/samsung/android/sdk/ocr/OCRType;", "ocrType", "isSupported", "(Lcom/samsung/android/sdk/ocr/OCRType;)Z", "Landroid/graphics/Bitmap;", "bitmap", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult;", "extractVisionText", "(Landroid/graphics/Bitmap;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult;", "Landroid/content/Context;", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class TextExtractionImpl implements TextExtraction {
    private final Context context;

    public TextExtractionImpl(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.context = context;
        LibLogger.m5344i("TextExtractionImpl", "TextExtraction initialized at " + context.getPackageName());
    }

    private final void checkThread() {
        if (AbstractC6405j.m14274b(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            throw new IllegalStateException("Should be called on worker thread");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestTranslationOnboardingWithoutDefaultCapsule$lambda$0(Job job) {
        LibLogger.m5344i("TextExtractionImpl", "translation onboarding requested by the application is cancelled");
        job.mo2419e(null);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.TextExtraction
    @InterfaceC6854c
    public OcrResult extractVisionText(Bitmap bitmap) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        LibLogger.m5344i("TextExtractionImpl", "extractVisionText with " + LogUtil.INSTANCE.logString(bitmap));
        checkThread();
        return OcrWrapper.INSTANCE.extractText(this.context, bitmap);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.TextExtraction
    public ImageOverlayHelper getImageOverlayHelper(Context context) {
        AbstractC6405j.m14278f(context, "context");
        return new ImageOverlayHelperImpl(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.samsung.android.app.sdk.deepsky.textextraction.TextExtraction
    public Recognizer getRecognizer() {
        int i11 = 2;
        VexFwkImageOcrV2 vexFwkImageOcrV2 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (!Rune.INSTANCE.getSUPPORT_VEX()) {
            return new RecognizerImpl(this.context, objArr2 == true ? 1 : 0, i11, objArr == true ? 1 : 0);
        }
        LibLogger.m5344i("TextExtractionImpl", "initialize VexRecognizer");
        return new VexRecognizerImpl(this.context, vexFwkImageOcrV2, i11, objArr3 == true ? 1 : 0);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.TextExtraction
    public TextExtractionDrawHelper getTextExtractionDrawHelper(Context context) {
        AbstractC6405j.m14278f(context, "context");
        return new TextExtractionDrawHelperImpl(context);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.TextExtraction
    public boolean isSupported(OCRType ocrType) {
        AbstractC6405j.m14278f(ocrType, "ocrType");
        boolean z9 = Rune.INSTANCE.getSUPPORT_VEX() || OcrWrapper.INSTANCE.isSupported(this.context, ocrType);
        LibLogger.m5344i("TextExtractionImpl", "isSupported " + ocrType.name() + ":" + z9);
        return z9;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.TextExtraction
    public TranslationOnboardingRequest requestTranslationOnboardingWithoutDefaultCapsule(Context context, String samsungAccountClientId, String appName, SamsungAccountLauncher launcher, Function1 onWaiting, Function1 onResult) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(samsungAccountClientId, "samsungAccountClientId");
        AbstractC6405j.m14278f(appName, "appName");
        AbstractC6405j.m14278f(launcher, "launcher");
        AbstractC6405j.m14278f(onWaiting, "onWaiting");
        AbstractC6405j.m14278f(onResult, "onResult");
        boolean zIsRequired = TranslationOnboarding.INSTANCE.isRequired();
        C6237f c6237f = AbstractC0899k0.f3948a;
        return new C6099a(23, AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC5528m.f25392a.f19415f), null, null, new C2163x49ef020d(zIsRequired, context, samsungAccountClientId, appName, launcher, onWaiting, onResult, null), 3));
    }
}
