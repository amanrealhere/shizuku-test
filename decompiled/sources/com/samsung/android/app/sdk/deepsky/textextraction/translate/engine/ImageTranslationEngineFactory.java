package com.samsung.android.app.sdk.deepsky.textextraction.translate.engine;

import android.content.Context;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.TextTranslator;
import com.samsung.android.app.sdk.deepsky.textextraction.util.Rune;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/ImageTranslationEngineFactory;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TextTranslator;", "textTranslator", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/ImageTranslationEngine;", "create", "(Landroid/content/Context;Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TextTranslator;)Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/ImageTranslationEngine;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ImageTranslationEngineFactory {
    public static final ImageTranslationEngineFactory INSTANCE = new ImageTranslationEngineFactory();

    private ImageTranslationEngineFactory() {
    }

    public final ImageTranslationEngine create(Context context, TextTranslator textTranslator) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(textTranslator, "textTranslator");
        Rune rune = Rune.INSTANCE;
        if (rune.getSUPPORT_VEX_IMAGE_TRANSLATION_V2()) {
            LibLogger.m5344i("ImageTranslationEngineFactory", "create VexV2ImageTranslationEngine");
            return new VexV2ImageTranslationEngine(context, textTranslator);
        }
        if (rune.getSUPPORT_VEX_IMAGE_TRANSLATION()) {
            LibLogger.m5344i("ImageTranslationEngineFactory", "create VexV1ImageTranslationEngine");
            return new VexV1ImageTranslationEngine(context, textTranslator);
        }
        if (rune.getSUPPORT_IMAGE_IN_PAINTING()) {
            LibLogger.m5344i("ImageTranslationEngineFactory", "create LttV5ImageTranslationEngine");
            return new LttV5ImageTranslationEngine(context, textTranslator);
        }
        LibLogger.m5344i("ImageTranslationEngineFactory", "create LttV4ImageTranslationEngine");
        return new LttV4ImageTranslationEngine(context, textTranslator);
    }
}
