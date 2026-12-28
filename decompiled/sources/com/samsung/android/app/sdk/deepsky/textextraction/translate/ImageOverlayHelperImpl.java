package com.samsung.android.app.sdk.deepsky.textextraction.translate;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.LinearLayout;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.app.sdk.deepsky.textextraction.languagepack.LangPackManager;
import com.samsung.android.app.sdk.deepsky.textextraction.languagepack.LanguageUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.languagepack.OnDeviceLanguage;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LogUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrResult;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.util.DrawUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.data.ImageTranslationResult;
import com.samsung.android.app.sdk.deepsky.textextraction.util.OcrUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.util.Rune;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import lu.InterfaceC6854c;
import mu.AbstractC7333p;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 Q2\u00020\u0001:\u0001QB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0013J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001aJ\u000f\u0010\u001f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00100!H\u0016¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00100!H\u0016¢\u0006\u0004\b$\u0010#J'\u0010*\u001a\u00020\n2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\rH\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\n2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J+\u00104\u001a\u00020\n2\u0006\u00101\u001a\u0002002\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n02H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020\n2\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u000206H\u0016¢\u0006\u0004\b:\u0010;J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010=\u001a\u00020<H\u0017¢\u0006\u0004\b\u000b\u0010>J\u0017\u0010@\u001a\u00020?2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b@\u0010AR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010B\u001a\u0004\bC\u0010DR\u0014\u0010F\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010I\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010L\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010O\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010P¨\u0006R"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageOverlayHelperImpl;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageOverlayHelper;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/graphics/Bitmap;", "bitmap", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;", "textData", "", "init", "(Landroid/graphics/Bitmap;Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;)V", "", "isAvailable", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;Landroid/graphics/Bitmap;)Z", "", "language", "setTargetLanguage", "(Ljava/lang/String;)V", "Lkotlin/Pair;", "getCurrentLanguages", "()Lkotlin/Pair;", "setSourceLanguage", "value", "setNeedToDownloadLangPack", "(Z)V", "cancelCurrentTask", "()V", CaptureRoutineContract.Tool.PARAM_ENABLED, "setCheckImageMinimumSizeOnTranslation", "getDefaultTargetLanguage", "()Ljava/lang/String;", "", "getAllInstalledOnDeviceLangList", "()Ljava/util/List;", "getDetectedLanguageList", "", "minimumCharacterCount", "", "foreignLanguageRatioThreshold", "excludeEntityText", "setTranslationThreshold", "(IFZ)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageOverlayHelper$ImageOverlayResultCallback;", "callback", "doImageOverlay", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageOverlayHelper$ImageOverlayResultCallback;)V", "Landroid/widget/LinearLayout;", "layout", "Lkotlin/Function1;", "onLanguageChanged", "initLangManageLayout", "(Landroid/widget/LinearLayout;Lkotlin/jvm/functions/Function1;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/LayoutState;", "state", "invalidateLangManageLayout", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/LayoutState;)V", "getLangManageLayoutState", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/LayoutState;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult;", "ocrResult", "(Landroid/graphics/Bitmap;Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageTranslateListener;", "createImageTranslateListener", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageOverlayHelper$ImageOverlayResultCallback;)Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageTranslateListener;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/languagepack/LangPackManager;", "langPackManager", "Lcom/samsung/android/app/sdk/deepsky/textextraction/languagepack/LangPackManager;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TextTranslator;", "textTranslator", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TextTranslator;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageTranslator;", "imageTranslator", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageTranslator;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TranslateLanguageHelperImpl;", "translateLangHelper", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TranslateLanguageHelperImpl;", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ImageOverlayHelperImpl implements ImageOverlayHelper {
    private final Context context;
    private final ImageTranslator imageTranslator;
    private final LangPackManager langPackManager;
    private final TextTranslator textTranslator;
    private TranslateLanguageHelperImpl translateLangHelper;

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelperImpl$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelperImpl$1", m18691f = "ImageOverlayHelperImpl.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C22031 extends AbstractC9534h implements Function2 {
        int label;

        public C22031(Continuation<? super C22031> continuation) {
            super(2, continuation);
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ImageOverlayHelperImpl.this.new C22031(continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            ImageOverlayHelperImpl.this.langPackManager.init();
            return Unit.f28134a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C22031) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    public ImageOverlayHelperImpl(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.context = context;
        LangPackManager langPackManager = new LangPackManager(context);
        this.langPackManager = langPackManager;
        TextTranslator textTranslator = new TextTranslator(context, langPackManager);
        this.textTranslator = textTranslator;
        this.imageTranslator = new ImageTranslator(context, textTranslator);
        AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC0899k0.f3948a), null, null, new C22031(null), 3);
    }

    private final ImageTranslateListener createImageTranslateListener(final ImageOverlayHelper.ImageOverlayResultCallback callback) {
        return new ImageTranslateListener() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelperImpl.createImageTranslateListener.1
            @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageTranslateListener
            public void onImageTranslateFail(ImageTranslationResult.Error error) {
                AbstractC6405j.m14278f(error, "error");
                LibLogger.m5345w("ImageOverlayHelper", "doImageOverlay failed: " + error);
                callback.onFail(error.getCode());
            }

            @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageTranslateListener
            public void onImageTranslateSuccess() {
                Bitmap renderedBitmap = ImageOverlayHelperImpl.this.imageTranslator.getRenderedBitmap();
                if (renderedBitmap != null) {
                    ImageOverlayHelper.ImageOverlayResultCallback imageOverlayResultCallback = callback;
                    LibLogger.m5344i("ImageOverlayHelper", "doImageOverlay success: " + LogUtil.INSTANCE.logString(renderedBitmap));
                    imageOverlayResultCallback.onSuccess(renderedBitmap);
                }
            }
        };
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper
    public void cancelCurrentTask() {
        LibLogger.m5344i("ImageOverlayHelper", "cancelCurrentTask");
        this.imageTranslator.cancel();
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper
    public void doImageOverlay(ImageOverlayHelper.ImageOverlayResultCallback callback) {
        AbstractC6405j.m14278f(callback, "callback");
        LibLogger.m5344i("ImageOverlayHelper", "doImageOverlay called");
        this.imageTranslator.doImageTranslate(createImageTranslateListener(callback));
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper
    public List<String> getAllInstalledOnDeviceLangList() {
        List<OnDeviceLanguage> allInstalledOnDeviceLangList = this.langPackManager.getAllInstalledOnDeviceLangList();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(allInstalledOnDeviceLangList, 10));
        Iterator<T> it = allInstalledOnDeviceLangList.iterator();
        while (it.hasNext()) {
            arrayList.add(((OnDeviceLanguage) it.next()).getCode());
        }
        return arrayList;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper
    public Pair getCurrentLanguages() {
        return new Pair(this.textTranslator.getSourceLanguage(), this.textTranslator.getTargetLanguage());
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper
    public String getDefaultTargetLanguage() {
        return Rune.INSTANCE.getSUPPORT_DISABLED_MENU_K05() ? (String) LanguageUtil.createK05LanguagePair$default(LanguageUtil.INSTANCE, null, 1, null).f28132b : LanguageUtil.INSTANCE.createTargetLanguage();
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper
    public List<String> getDetectedLanguageList() {
        return this.imageTranslator.getDetectedLanguageList();
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper
    public LayoutState getLangManageLayoutState() {
        LayoutState layoutState;
        TranslateLanguageHelperImpl translateLanguageHelperImpl = this.translateLangHelper;
        return (translateLanguageHelperImpl == null || (layoutState = translateLanguageHelperImpl.getLayoutState()) == null) ? LayoutState.HIDDEN : layoutState;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper
    public void init(Bitmap bitmap, TextData textData) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(textData, "textData");
        LibLogger.m5344i("ImageOverlayHelper", "init with " + LogUtil.INSTANCE.logString(bitmap) + ArcCommonLog.TAG_COMMA + textData.getOcrData().getBlockList().size() + " blocks");
        OcrData ocrDataSortOcrData = OcrUtil.INSTANCE.sortOcrData(textData.getOcrData());
        if (Rune.INSTANCE.getSHOW_PRIVACY_LOG_FOR_DEBUG()) {
            LibLogger.m5344i("ImageOverlayHelper", "OcrData at ImageOverlayHelper:");
            DrawUtil.INSTANCE.logOcrData(ocrDataSortOcrData);
        }
        this.imageTranslator.init(bitmap, ocrDataSortOcrData);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper
    public void initLangManageLayout(LinearLayout layout, final Function1 onLanguageChanged) {
        AbstractC6405j.m14278f(layout, "layout");
        AbstractC6405j.m14278f(onLanguageChanged, "onLanguageChanged");
        LibLogger.m5344i("ImageOverlayHelper", "initLangManageLayout called");
        TranslateLanguageHelperImpl translateLanguageHelperImpl = new TranslateLanguageHelperImpl(this.context, this.imageTranslator, this.langPackManager, this.textTranslator, new LanguageChangeListener() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelperImpl.initLangManageLayout.1
            @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.LanguageChangeListener
            public void onLanguageChanged(boolean doTranslate) {
                onLanguageChanged.invoke(Boolean.valueOf(doTranslate));
            }
        });
        translateLanguageHelperImpl.initLayout(layout);
        this.translateLangHelper = translateLanguageHelperImpl;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper
    public void invalidateLangManageLayout(LayoutState state) {
        AbstractC6405j.m14278f(state, "state");
        LibLogger.m5344i("ImageOverlayHelper", "invalidateLangManageLayout with state " + state);
        TranslateLanguageHelperImpl translateLanguageHelperImpl = this.translateLangHelper;
        if (translateLanguageHelperImpl != null) {
            translateLanguageHelperImpl.invalidateLayout(state);
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper
    public boolean isAvailable(TextData textData, Bitmap bitmap) {
        boolean zIsTranslationAvailable;
        AbstractC6405j.m14278f(textData, "textData");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        try {
            zIsTranslationAvailable = this.imageTranslator.isTranslationAvailable(textData, bitmap);
        } catch (InterruptedException e2) {
            LibLogger.m5345w("ImageOverlayHelper", "isAvailable causes interrupted exception : " + e2);
            zIsTranslationAvailable = false;
        }
        LibLogger.m5344i("ImageOverlayHelper", "isAvailable " + zIsTranslationAvailable);
        return zIsTranslationAvailable;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper
    public void setCheckImageMinimumSizeOnTranslation(boolean enabled) {
        LibLogger.m5344i("ImageOverlayHelper", "setCheckImageMinimumSizeOnTranslation " + enabled);
        this.imageTranslator.setCheckImageMinimumSize(enabled);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper
    public void setNeedToDownloadLangPack(boolean value) {
        LibLogger.m5344i("ImageOverlayHelper", "setNeedToDownloadLangPack " + value);
        this.imageTranslator.setNeedToDownloadLangPack(value);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper
    public void setSourceLanguage(String language) {
        if (Rune.INSTANCE.getSUPPORT_DISABLED_MENU_K05()) {
            if (language == null || !LanguageUtil.INSTANCE.isK05Language(language)) {
                language = (String) LanguageUtil.createK05LanguagePair$default(LanguageUtil.INSTANCE, null, 1, null).f28131a;
            }
        } else if (language == null) {
            language = "Auto";
        }
        LibLogger.m5344i("ImageOverlayHelper", "setSourceLanguage: " + language);
        this.textTranslator.setSourceLanguage(language);
        this.imageTranslator.setSourceLanguage(language);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper
    public void setTargetLanguage(String language) {
        if (Rune.INSTANCE.getSUPPORT_DISABLED_MENU_K05()) {
            if (language == null || !LanguageUtil.INSTANCE.isK05Language(language)) {
                language = (String) LanguageUtil.createK05LanguagePair$default(LanguageUtil.INSTANCE, null, 1, null).f28132b;
            }
        } else if (language == null) {
            language = LanguageUtil.INSTANCE.createTargetLanguage();
        }
        LibLogger.m5344i("ImageOverlayHelper", "setTargetLanguage: " + language);
        this.textTranslator.setTargetLanguage(language);
        this.imageTranslator.setTargetLanguage(language);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper
    public void setTranslationThreshold(int minimumCharacterCount, float foreignLanguageRatioThreshold, boolean excludeEntityText) {
        LibLogger.m5344i("ImageOverlayHelper", "setTranslationThreshold (" + minimumCharacterCount + "/" + foreignLanguageRatioThreshold + "/" + excludeEntityText + ")");
        this.imageTranslator.setTranslationThreshold(minimumCharacterCount, foreignLanguageRatioThreshold, excludeEntityText);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper
    @InterfaceC6854c
    public void init(Bitmap bitmap, OcrResult ocrResult) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(ocrResult, "ocrResult");
        LibLogger.m5344i("ImageOverlayHelper", "init with " + LogUtil.INSTANCE.logString(bitmap) + ArcCommonLog.TAG_COMMA + ocrResult.getBlockInfoList().size() + " blocks");
        init(bitmap, TextData.INSTANCE.fromOcrResult(ocrResult));
    }
}
