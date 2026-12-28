package com.samsung.android.app.sdk.deepsky.textextraction;

import android.content.Context;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.ocrwrapper.OcrWrapper;
import com.samsung.android.app.sdk.deepsky.textextraction.util.Rune;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import com.samsung.android.sdk.ocr.OCRType;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ng.C7551d;
import p522w9.AbstractC11248pe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\f\u001a\u0004\u0018\u00010\u0007R\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/TextExtractionProvider;", "", StateHandler.KEY_APP_STATE, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "textExtractionByLazy", "Lcom/samsung/android/app/sdk/deepsky/textextraction/TextExtraction;", "getTextExtractionByLazy", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/TextExtraction;", "textExtractionByLazy$delegate", "Lkotlin/Lazy;", "getTextExtraction", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class TextExtractionProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile TextExtractionProvider instance;
    private static Boolean isTextExtractionSupported;

    /* JADX INFO: renamed from: textExtractionByLazy$delegate, reason: from kotlin metadata */
    private final Lazy textExtractionByLazy;

    @Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\bR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0012¨\u0006\u0013"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/TextExtractionProvider$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "isOcrSupported", "(Landroid/content/Context;)Z", "Lcom/samsung/android/app/sdk/deepsky/textextraction/TextExtractionProvider;", "with", "(Landroid/content/Context;)Lcom/samsung/android/app/sdk/deepsky/textextraction/TextExtractionProvider;", "isTextExtractionSupported", "", "TAG", "Ljava/lang/String;", "instance", "Lcom/samsung/android/app/sdk/deepsky/textextraction/TextExtractionProvider;", "Ljava/lang/Boolean;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final boolean isOcrSupported(Context context) {
            Rune rune = Rune.INSTANCE;
            if (rune.getSUPPORT_OCR()) {
                return rune.getSUPPORT_VEX() || OcrWrapper.isSupported$default(OcrWrapper.INSTANCE, context, null, 2, null);
            }
            return false;
        }

        public final boolean isTextExtractionSupported(Context context) {
            boolean zIsOcrSupported;
            AbstractC6405j.m14278f(context, "context");
            Boolean bool = TextExtractionProvider.isTextExtractionSupported;
            if (bool != null) {
                zIsOcrSupported = bool.booleanValue();
            } else {
                zIsOcrSupported = isOcrSupported(context);
                TextExtractionProvider.isTextExtractionSupported = Boolean.valueOf(zIsOcrSupported);
            }
            LibLogger.m5344i("TextExtractionProvider", "isTextExtractionSupported " + zIsOcrSupported);
            return zIsOcrSupported;
        }

        public final TextExtractionProvider with(Context context) {
            TextExtractionProvider textExtractionProvider;
            AbstractC6405j.m14278f(context, "context");
            TextExtractionProvider textExtractionProvider2 = TextExtractionProvider.instance;
            if (textExtractionProvider2 != null) {
                return textExtractionProvider2;
            }
            synchronized (this) {
                textExtractionProvider = TextExtractionProvider.instance;
                if (textExtractionProvider == null) {
                    Context applicationContext = context.getApplicationContext();
                    AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
                    textExtractionProvider = new TextExtractionProvider(applicationContext, null);
                    TextExtractionProvider.instance = textExtractionProvider;
                    LibLogger.m5344i("TextExtractionProvider", "TextExtraction version = 9.5.40");
                }
            }
            return textExtractionProvider;
        }

        private Companion() {
        }
    }

    public /* synthetic */ TextExtractionProvider(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    private final TextExtraction getTextExtractionByLazy() {
        return (TextExtraction) this.textExtractionByLazy.getValue();
    }

    public static final boolean isTextExtractionSupported(Context context) {
        return INSTANCE.isTextExtractionSupported(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextExtractionImpl textExtractionByLazy_delegate$lambda$2(Context context) {
        TextExtractionImpl textExtractionImpl = new TextExtractionImpl(context);
        if (!textExtractionImpl.isSupported(OCRType.OCR_ALL)) {
            textExtractionImpl = null;
        }
        if (textExtractionImpl == null) {
            LibLogger.m5345w("TextExtractionProvider", "TextExtraction is not supported");
        }
        return textExtractionImpl;
    }

    public static final TextExtractionProvider with(Context context) {
        return INSTANCE.with(context);
    }

    public final TextExtraction getTextExtraction() {
        return getTextExtractionByLazy();
    }

    private TextExtractionProvider(Context context) {
        this.textExtractionByLazy = AbstractC11248pe.m20529b(new C7551d(context, 11));
    }
}
