package com.samsung.android.app.sdk.deepsky.textextraction.translate;

import android.graphics.Bitmap;
import android.widget.LinearLayout;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrResult;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import lu.InterfaceC6854c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001;J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u00020\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u00020\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\tH&¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H&¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\tH&¢\u0006\u0004\b\u001b\u0010\u0017J\u000f\u0010\u001c\u001a\u00020\u0010H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u001eH&¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00100!H&¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00100!H&¢\u0006\u0004\b$\u0010#J)\u0010*\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\b\b\u0002\u0010)\u001a\u00020\tH&¢\u0006\u0004\b*\u0010+J+\u00100\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060.H&¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\u00062\u0006\u00103\u001a\u000202H&¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u000202H&¢\u0006\u0004\b6\u00107J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00109\u001a\u000208H'¢\u0006\u0004\b\u0007\u0010:¨\u0006<À\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageOverlayHelper;", "", "Landroid/graphics/Bitmap;", "bitmap", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;", "textData", "", "init", "(Landroid/graphics/Bitmap;Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;)V", "", "isAvailable", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;Landroid/graphics/Bitmap;)Z", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageOverlayHelper$ImageOverlayResultCallback;", "callback", "doImageOverlay", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageOverlayHelper$ImageOverlayResultCallback;)V", "", "language", "setTargetLanguage", "(Ljava/lang/String;)V", "setSourceLanguage", "value", "setNeedToDownloadLangPack", "(Z)V", "cancelCurrentTask", "()V", CaptureRoutineContract.Tool.PARAM_ENABLED, "setCheckImageMinimumSizeOnTranslation", "getDefaultTargetLanguage", "()Ljava/lang/String;", "Lkotlin/Pair;", "getCurrentLanguages", "()Lkotlin/Pair;", "", "getAllInstalledOnDeviceLangList", "()Ljava/util/List;", "getDetectedLanguageList", "", "minimumCharacterCount", "", "foreignLanguageRatioThreshold", "excludeEntityText", "setTranslationThreshold", "(IFZ)V", "Landroid/widget/LinearLayout;", "layout", "Lkotlin/Function1;", "onLanguageChanged", "initLangManageLayout", "(Landroid/widget/LinearLayout;Lkotlin/jvm/functions/Function1;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/LayoutState;", "state", "invalidateLangManageLayout", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/LayoutState;)V", "getLangManageLayoutState", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/LayoutState;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult;", "ocrResult", "(Landroid/graphics/Bitmap;Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult;)V", "ImageOverlayResultCallback", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public interface ImageOverlayHelper {

    @Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageOverlayHelper$ImageOverlayResultCallback;", "", "onSuccess", "", "overlaidBitmap", "Landroid/graphics/Bitmap;", "onFail", "resultCode", "", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public interface ImageOverlayResultCallback {
        void onFail(int resultCode);

        void onSuccess(Bitmap overlaidBitmap);
    }

    static /* synthetic */ void setTranslationThreshold$default(ImageOverlayHelper imageOverlayHelper, int i11, float f11, boolean z9, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setTranslationThreshold");
        }
        if ((i12 & 4) != 0) {
            z9 = false;
        }
        imageOverlayHelper.setTranslationThreshold(i11, f11, z9);
    }

    void cancelCurrentTask();

    void doImageOverlay(ImageOverlayResultCallback callback);

    List<String> getAllInstalledOnDeviceLangList();

    Pair getCurrentLanguages();

    String getDefaultTargetLanguage();

    List<String> getDetectedLanguageList();

    LayoutState getLangManageLayoutState();

    @InterfaceC6854c
    void init(Bitmap bitmap, OcrResult ocrResult);

    void init(Bitmap bitmap, TextData textData);

    void initLangManageLayout(LinearLayout layout, Function1 onLanguageChanged);

    void invalidateLangManageLayout(LayoutState state);

    boolean isAvailable(TextData textData, Bitmap bitmap);

    void setCheckImageMinimumSizeOnTranslation(boolean enabled);

    void setNeedToDownloadLangPack(boolean value);

    void setSourceLanguage(String language);

    void setTargetLanguage(String language);

    void setTranslationThreshold(int minimumCharacterCount, float foreignLanguageRatioThreshold, boolean excludeEntityText);
}
