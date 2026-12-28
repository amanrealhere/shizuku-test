package com.samsung.android.app.sdk.deepsky.textextraction;

import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrResult;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.SamsungAccountLauncher;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.TranslationOnboardingRequest;
import com.samsung.android.sdk.ocr.OCRType;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import lu.InterfaceC6854c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJW\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH&¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\u00102\b\b\u0002\u0010\u001b\u001a\u00020\u001aH&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH'¢\u0006\u0004\b!\u0010\"¨\u0006#À\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/TextExtraction;", "", "Landroid/content/Context;", "context", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper;", "getTextExtractionDrawHelper", "(Landroid/content/Context;)Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageOverlayHelper;", "getImageOverlayHelper", "(Landroid/content/Context;)Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageOverlayHelper;", "", "samsungAccountClientId", "appName", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/SamsungAccountLauncher;", "launcher", "Lkotlin/Function1;", "", "", "onWaiting", "onResult", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TranslationOnboardingRequest;", "requestTranslationOnboardingWithoutDefaultCapsule", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/SamsungAccountLauncher;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TranslationOnboardingRequest;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/Recognizer;", "getRecognizer", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/Recognizer;", "Lcom/samsung/android/sdk/ocr/OCRType;", "ocrType", "isSupported", "(Lcom/samsung/android/sdk/ocr/OCRType;)Z", "Landroid/graphics/Bitmap;", "bitmap", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult;", "extractVisionText", "(Landroid/graphics/Bitmap;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public interface TextExtraction {
    @InterfaceC6854c
    OcrResult extractVisionText(Bitmap bitmap);

    ImageOverlayHelper getImageOverlayHelper(Context context);

    Recognizer getRecognizer();

    TextExtractionDrawHelper getTextExtractionDrawHelper(Context context);

    boolean isSupported(OCRType ocrType);

    TranslationOnboardingRequest requestTranslationOnboardingWithoutDefaultCapsule(Context context, String samsungAccountClientId, String appName, SamsungAccountLauncher launcher, Function1 onWaiting, Function1 onResult);
}
