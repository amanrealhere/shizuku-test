package com.samsung.android.app.sdk.deepsky.textextraction.translate.engine;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.samsung.android.app.sdk.deepsky.textextraction.languagepack.LanguageUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.ocrwrapper.OcrDataConverter;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageTranslateListener;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.TextTranslator;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.data.ImageTranslationData;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.data.ImageTranslationResult;
import com.samsung.android.app.sdk.deepsky.textextraction.util.Rune;
import com.samsung.android.app.sdk.deepsky.textextraction.util.SingleThreadCoroutineSwitcher;
import com.samsung.android.imagetranslation.LttEngineClient;
import com.samsung.android.imagetranslation.data.LttOcrResult;
import com.samsung.android.imagetranslation.inpainting.InpainterParam;
import com.samsung.android.scs.p069ai.sdkcommon.suggestion.SuggestionConst;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import ne.C7540a;
import ng.C7548a;
import ng.C7549b;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u0000 J2\u00020\u0001:\u0002KJB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0004¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ/\u0010#\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 H&¢\u0006\u0004\b#\u0010$J5\u0010(\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020 H&¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016H$¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b,\u0010+J'\u0010-\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 H\u0002¢\u0006\u0004\b-\u0010.J'\u0010/\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\fH\u0002¢\u0006\u0004\b1\u0010\u001dJ\u0017\u00104\u001a\u00020\f2\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b6\u0010+J\u000f\u00107\u001a\u00020\fH\u0002¢\u0006\u0004\b7\u0010\u001dJ\u000f\u00108\u001a\u00020\fH\u0002¢\u0006\u0004\b8\u0010\u001dJ\u000f\u00109\u001a\u00020\fH\u0002¢\u0006\u0004\b9\u0010\u001dJ\u000f\u0010:\u001a\u00020\fH\u0002¢\u0006\u0004\b:\u0010\u001dJ\u000f\u0010;\u001a\u00020\fH\u0002¢\u0006\u0004\b;\u0010\u001dR\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0003\u0010<\u001a\u0004\b=\u0010>R\u0014\u0010@\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010B\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u001c\u0010F\u001a\b\u0012\u0004\u0012\u00020E0D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u001c\u0010I\u001a\b\u0012\u0004\u0012\u00020H0D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010G¨\u0006L"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/LttImageTranslationEngine;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/ImageTranslationEngine;", "Landroid/content/Context;", "context", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TextTranslator;", "textTranslator", "<init>", "(Landroid/content/Context;Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TextTranslator;)V", "Landroid/graphics/Bitmap;", "bitmap", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;", "ocrData", "", "init", "(Landroid/graphics/Bitmap;Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageTranslateListener;", "listener", "doImageTranslation", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageTranslateListener;)V", "Lcom/samsung/android/imagetranslation/data/LttOcrResult;", "getLttOcrResult", "()Lcom/samsung/android/imagetranslation/data/LttOcrResult;", "Lcom/samsung/android/imagetranslation/LttEngineClient;", "lttEngineClient", "", "releaseLttEngineClientIfCurrent", "(Lcom/samsung/android/imagetranslation/LttEngineClient;)Z", "isCurrentLttEngineClient", "release", "()V", "isLangPackDownloadNeeded", "()Z", "Ljava/util/concurrent/CountDownLatch;", "inPaintCountDownLatch", "renderCountDownLatch", "initLttEngineClient", "(Lcom/samsung/android/imagetranslation/LttEngineClient;Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageTranslateListener;Ljava/util/concurrent/CountDownLatch;Ljava/util/concurrent/CountDownLatch;)V", "", "", "translatedTextList", "renderTranslatedImage", "(Lcom/samsung/android/imagetranslation/LttEngineClient;Ljava/util/List;Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageTranslateListener;Ljava/util/concurrent/CountDownLatch;)V", "releaseLttEngineClient", "(Lcom/samsung/android/imagetranslation/LttEngineClient;)V", "initImageTranslationData", "createLttEngineClient", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageTranslateListener;Ljava/util/concurrent/CountDownLatch;Ljava/util/concurrent/CountDownLatch;)Lcom/samsung/android/imagetranslation/LttEngineClient;", "setCurrentLttOperation", "(Lcom/samsung/android/imagetranslation/LttEngineClient;Ljava/util/concurrent/CountDownLatch;Ljava/util/concurrent/CountDownLatch;)V", "releaseCurrentLttOperation", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/LttImageTranslationEngine$LttOperation;", "operation", "releaseLttOperation", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/LttImageTranslationEngine$LttOperation;)V", "releaseLttEngineClientSafely", "trimSkippingCases", "trimSameSourceAndTargetLanguage", "trimInvalidSourceLanguage", "trimUnsupportedSourceLanguage", "trimOnDeviceTranslationUnavailable", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "", "lttOperationLock", "Ljava/lang/Object;", "currentLttOperation", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/LttImageTranslationEngine$LttOperation;", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/data/ImageTranslationData;", "imageTranslationDataList", "Ljava/util/List;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$BlockInfo;", "targetBlockInfoList", "Companion", "LttOperation", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public abstract class LttImageTranslationEngine extends ImageTranslationEngine {
    private final Context context;
    private LttOperation currentLttOperation;
    private List<ImageTranslationData> imageTranslationDataList;
    private final Object lttOperationLock;
    private List<OcrData.BlockInfo> targetBlockInfoList;

    @Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/LttImageTranslationEngine$LttOperation;", "", "Lcom/samsung/android/imagetranslation/LttEngineClient;", SuggestionConst.KEY_PARAM_CLIENT, "Ljava/util/concurrent/CountDownLatch;", "inPaintCountDownLatch", "renderCountDownLatch", "<init>", "(Lcom/samsung/android/imagetranslation/LttEngineClient;Ljava/util/concurrent/CountDownLatch;Ljava/util/concurrent/CountDownLatch;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/samsung/android/imagetranslation/LttEngineClient;", "getClient", "()Lcom/samsung/android/imagetranslation/LttEngineClient;", "Ljava/util/concurrent/CountDownLatch;", "getInPaintCountDownLatch", "()Ljava/util/concurrent/CountDownLatch;", "getRenderCountDownLatch", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final /* data */ class LttOperation {
        private final LttEngineClient client;
        private final CountDownLatch inPaintCountDownLatch;
        private final CountDownLatch renderCountDownLatch;

        public LttOperation(LttEngineClient client, CountDownLatch inPaintCountDownLatch, CountDownLatch renderCountDownLatch) {
            AbstractC6405j.m14278f(client, "client");
            AbstractC6405j.m14278f(inPaintCountDownLatch, "inPaintCountDownLatch");
            AbstractC6405j.m14278f(renderCountDownLatch, "renderCountDownLatch");
            this.client = client;
            this.inPaintCountDownLatch = inPaintCountDownLatch;
            this.renderCountDownLatch = renderCountDownLatch;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LttOperation)) {
                return false;
            }
            LttOperation lttOperation = (LttOperation) other;
            return AbstractC6405j.m14274b(this.client, lttOperation.client) && AbstractC6405j.m14274b(this.inPaintCountDownLatch, lttOperation.inPaintCountDownLatch) && AbstractC6405j.m14274b(this.renderCountDownLatch, lttOperation.renderCountDownLatch);
        }

        public final LttEngineClient getClient() {
            return this.client;
        }

        public final CountDownLatch getInPaintCountDownLatch() {
            return this.inPaintCountDownLatch;
        }

        public final CountDownLatch getRenderCountDownLatch() {
            return this.renderCountDownLatch;
        }

        public int hashCode() {
            return this.renderCountDownLatch.hashCode() + ((this.inPaintCountDownLatch.hashCode() + (this.client.hashCode() * 31)) * 31);
        }

        public String toString() {
            return "LttOperation(client=" + this.client + ", inPaintCountDownLatch=" + this.inPaintCountDownLatch + ", renderCountDownLatch=" + this.renderCountDownLatch + ")";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LttImageTranslationEngine(Context context, TextTranslator textTranslator) {
        super(textTranslator);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(textTranslator, "textTranslator");
        this.context = context;
        this.lttOperationLock = new Object();
        this.imageTranslationDataList = new ArrayList();
        this.targetBlockInfoList = new ArrayList();
    }

    private final LttEngineClient createLttEngineClient(ImageTranslateListener listener, CountDownLatch inPaintCountDownLatch, CountDownLatch renderCountDownLatch) {
        LttEngineClient lttEngineClientCreateInstance = LttEngineClient.createInstance();
        AbstractC6405j.m14275c(lttEngineClientCreateInstance);
        setCurrentLttOperation(lttEngineClientCreateInstance, inPaintCountDownLatch, renderCountDownLatch);
        try {
            initImageTranslationData(lttEngineClientCreateInstance);
            initLttEngineClient(lttEngineClientCreateInstance, listener, inPaintCountDownLatch, renderCountDownLatch);
            return lttEngineClientCreateInstance;
        } catch (Throwable th2) {
            releaseLttEngineClientIfCurrent(lttEngineClientCreateInstance);
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:27:0x00bd A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:3:0x0019, B:6:0x002e, B:8:0x0034, B:12:0x0058, B:14:0x0068, B:16:0x006e, B:18:0x0082, B:20:0x008b, B:23:0x0093, B:24:0x00a8, B:25:0x00b7, B:27:0x00bd, B:32:0x00cd, B:34:0x00d3, B:36:0x00e7, B:37:0x00f8, B:39:0x00fe, B:40:0x010c, B:43:0x0117, B:45:0x012d, B:46:0x0135, B:49:0x013c), top: B:53:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00cd A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:3:0x0019, B:6:0x002e, B:8:0x0034, B:12:0x0058, B:14:0x0068, B:16:0x006e, B:18:0x0082, B:20:0x008b, B:23:0x0093, B:24:0x00a8, B:25:0x00b7, B:27:0x00bd, B:32:0x00cd, B:34:0x00d3, B:36:0x00e7, B:37:0x00f8, B:39:0x00fe, B:40:0x010c, B:43:0x0117, B:45:0x012d, B:46:0x0135, B:49:0x013c), top: B:53:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00d3 A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:3:0x0019, B:6:0x002e, B:8:0x0034, B:12:0x0058, B:14:0x0068, B:16:0x006e, B:18:0x0082, B:20:0x008b, B:23:0x0093, B:24:0x00a8, B:25:0x00b7, B:27:0x00bd, B:32:0x00cd, B:34:0x00d3, B:36:0x00e7, B:37:0x00f8, B:39:0x00fe, B:40:0x010c, B:43:0x0117, B:45:0x012d, B:46:0x0135, B:49:0x013c), top: B:53:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00e7 A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:3:0x0019, B:6:0x002e, B:8:0x0034, B:12:0x0058, B:14:0x0068, B:16:0x006e, B:18:0x0082, B:20:0x008b, B:23:0x0093, B:24:0x00a8, B:25:0x00b7, B:27:0x00bd, B:32:0x00cd, B:34:0x00d3, B:36:0x00e7, B:37:0x00f8, B:39:0x00fe, B:40:0x010c, B:43:0x0117, B:45:0x012d, B:46:0x0135, B:49:0x013c), top: B:53:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00fe A[Catch: all -> 0x0054, LOOP:1: B:37:0x00f8->B:39:0x00fe, LOOP_END, TryCatch #0 {all -> 0x0054, blocks: (B:3:0x0019, B:6:0x002e, B:8:0x0034, B:12:0x0058, B:14:0x0068, B:16:0x006e, B:18:0x0082, B:20:0x008b, B:23:0x0093, B:24:0x00a8, B:25:0x00b7, B:27:0x00bd, B:32:0x00cd, B:34:0x00d3, B:36:0x00e7, B:37:0x00f8, B:39:0x00fe, B:40:0x010c, B:43:0x0117, B:45:0x012d, B:46:0x0135, B:49:0x013c), top: B:53:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0116  */
    /* JADX WARN: Code duplicated, block: B:43:0x0117 A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:3:0x0019, B:6:0x002e, B:8:0x0034, B:12:0x0058, B:14:0x0068, B:16:0x006e, B:18:0x0082, B:20:0x008b, B:23:0x0093, B:24:0x00a8, B:25:0x00b7, B:27:0x00bd, B:32:0x00cd, B:34:0x00d3, B:36:0x00e7, B:37:0x00f8, B:39:0x00fe, B:40:0x010c, B:43:0x0117, B:45:0x012d, B:46:0x0135, B:49:0x013c), top: B:53:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x012d A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:3:0x0019, B:6:0x002e, B:8:0x0034, B:12:0x0058, B:14:0x0068, B:16:0x006e, B:18:0x0082, B:20:0x008b, B:23:0x0093, B:24:0x00a8, B:25:0x00b7, B:27:0x00bd, B:32:0x00cd, B:34:0x00d3, B:36:0x00e7, B:37:0x00f8, B:39:0x00fe, B:40:0x010c, B:43:0x0117, B:45:0x012d, B:46:0x0135, B:49:0x013c), top: B:53:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x013c A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #0 {all -> 0x0054, blocks: (B:3:0x0019, B:6:0x002e, B:8:0x0034, B:12:0x0058, B:14:0x0068, B:16:0x006e, B:18:0x0082, B:20:0x008b, B:23:0x0093, B:24:0x00a8, B:25:0x00b7, B:27:0x00bd, B:32:0x00cd, B:34:0x00d3, B:36:0x00e7, B:37:0x00f8, B:39:0x00fe, B:40:0x010c, B:43:0x0117, B:45:0x012d, B:46:0x0135, B:49:0x013c), top: B:53:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00ca A[SYNTHETIC] */
    public static final Unit doImageTranslation$lambda$5(LttImageTranslationEngine lttImageTranslationEngine, ImageTranslateListener imageTranslateListener, Unit it) {
        Iterator<T> it2;
        ImageTranslationResult.Error error;
        ArrayList arrayList;
        Iterator<T> it3;
        List<String> listM15762v0;
        AbstractC6405j.m14278f(it, "it");
        lttImageTranslationEngine.setLastTranslatedText("");
        CountDownLatch countDownLatch = new CountDownLatch(1);
        CountDownLatch countDownLatch2 = new CountDownLatch(1);
        LttEngineClient lttEngineClientCreateLttEngineClient = lttImageTranslationEngine.createLttEngineClient(imageTranslateListener, countDownLatch, countDownLatch2);
        try {
            lttImageTranslationEngine.getTextTranslator().initSourceLangInfo(lttImageTranslationEngine.imageTranslationDataList);
            boolean zIsLangPackDownloadNeeded = lttImageTranslationEngine.isLangPackDownloadNeeded();
            Unit unit = Unit.f28134a;
            if (!zIsLangPackDownloadNeeded) {
                LibLogger.m5344i("LttImageTranslationEngine", "LangPack Done, Translate starts");
                lttImageTranslationEngine.trimSkippingCases();
                if (lttImageTranslationEngine.targetBlockInfoList.isEmpty()) {
                    if (lttImageTranslationEngine.releaseLttEngineClientIfCurrent(lttEngineClientCreateLttEngineClient)) {
                        SingleThreadCoroutineSwitcher.Chain.start$default(SingleThreadCoroutineSwitcher.INSTANCE.newChain().onMain(new C7549b(imageTranslateListener, 2)), null, null, 3, null);
                        return unit;
                    }
                } else if (!Rune.INSTANCE.getSUPPORT_IMAGE_IN_PAINTING()) {
                    TextTranslator.translateAll$default(lttImageTranslationEngine.getTextTranslator(), 0, lttImageTranslationEngine.imageTranslationDataList, 1, null);
                    it2 = lttImageTranslationEngine.imageTranslationDataList.iterator();
                    do {
                        if (it2.hasNext()) {
                            error = null;
                            break;
                        }
                        error = ((ImageTranslationData) it2.next()).getError();
                    } while (error == null);
                    if (error != null) {
                        List<ImageTranslationData> list = lttImageTranslationEngine.imageTranslationDataList;
                        arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
                        it3 = list.iterator();
                        while (it3.hasNext()) {
                            arrayList.add(((ImageTranslationData) it3.next()).getTargetText());
                        }
                        listM15762v0 = AbstractC7332o.m15762v0(arrayList);
                        if (!lttImageTranslationEngine.isCurrentLttEngineClient(lttEngineClientCreateLttEngineClient)) {
                            lttImageTranslationEngine.setLastTranslatedText(AbstractC7332o.m15727O(listM15762v0, "\n", null, null, null, 62));
                            if (Rune.INSTANCE.getSUPPORT_IMAGE_IN_PAINTING()) {
                                LibLogger.m5344i("LttImageTranslationEngine", "Waits for finishing inPainting");
                                countDownLatch.await();
                            }
                            if (lttImageTranslationEngine.isCurrentLttEngineClient(lttEngineClientCreateLttEngineClient)) {
                                LibLogger.m5344i("LttImageTranslationEngine", "Translate Done, Overlay starts");
                                lttImageTranslationEngine.renderTranslatedImage(lttEngineClientCreateLttEngineClient, listM15762v0, imageTranslateListener, countDownLatch2);
                                countDownLatch2.await();
                                return unit;
                            }
                        }
                    } else if (lttImageTranslationEngine.releaseLttEngineClientIfCurrent(lttEngineClientCreateLttEngineClient)) {
                        SingleThreadCoroutineSwitcher.Chain.start$default(SingleThreadCoroutineSwitcher.INSTANCE.newChain().onMain(new C7548a(1, error, imageTranslateListener)), null, null, 3, null);
                        return unit;
                    }
                } else if (lttImageTranslationEngine.isCurrentLttEngineClient(lttEngineClientCreateLttEngineClient)) {
                    LibLogger.m5344i("LttImageTranslationEngine", "LttEngineClient - starts image in-painting");
                    lttEngineClientCreateLttEngineClient.inPaintImage(0, new InpainterParam(0, lttImageTranslationEngine.getOriginalBitmap(), lttImageTranslationEngine.getLttOcrResult()));
                    TextTranslator.translateAll$default(lttImageTranslationEngine.getTextTranslator(), 0, lttImageTranslationEngine.imageTranslationDataList, 1, null);
                    it2 = lttImageTranslationEngine.imageTranslationDataList.iterator();
                    do {
                        if (it2.hasNext()) {
                            error = null;
                            break;
                        }
                        error = ((ImageTranslationData) it2.next()).getError();
                    } while (error == null);
                    if (error != null) {
                        List<ImageTranslationData> list2 = lttImageTranslationEngine.imageTranslationDataList;
                        arrayList = new ArrayList(AbstractC7333p.m15774d(list2, 10));
                        it3 = list2.iterator();
                        while (it3.hasNext()) {
                            arrayList.add(((ImageTranslationData) it3.next()).getTargetText());
                        }
                        listM15762v0 = AbstractC7332o.m15762v0(arrayList);
                        if (!lttImageTranslationEngine.isCurrentLttEngineClient(lttEngineClientCreateLttEngineClient)) {
                            lttImageTranslationEngine.setLastTranslatedText(AbstractC7332o.m15727O(listM15762v0, "\n", null, null, null, 62));
                            if (Rune.INSTANCE.getSUPPORT_IMAGE_IN_PAINTING()) {
                                LibLogger.m5344i("LttImageTranslationEngine", "Waits for finishing inPainting");
                                countDownLatch.await();
                            }
                            if (lttImageTranslationEngine.isCurrentLttEngineClient(lttEngineClientCreateLttEngineClient)) {
                                LibLogger.m5344i("LttImageTranslationEngine", "Translate Done, Overlay starts");
                                lttImageTranslationEngine.renderTranslatedImage(lttEngineClientCreateLttEngineClient, listM15762v0, imageTranslateListener, countDownLatch2);
                                countDownLatch2.await();
                                return unit;
                            }
                        }
                    } else if (lttImageTranslationEngine.releaseLttEngineClientIfCurrent(lttEngineClientCreateLttEngineClient)) {
                        SingleThreadCoroutineSwitcher.Chain.start$default(SingleThreadCoroutineSwitcher.INSTANCE.newChain().onMain(new C7548a(1, error, imageTranslateListener)), null, null, 3, null);
                        return unit;
                    }
                }
            } else if (lttImageTranslationEngine.releaseLttEngineClientIfCurrent(lttEngineClientCreateLttEngineClient)) {
                LibLogger.m5345w("LttImageTranslationEngine", "Lang pack download needed");
                TextTranslator.showLangPackDownloadDialog$default(lttImageTranslationEngine.getTextTranslator(), null, 1, null);
                SingleThreadCoroutineSwitcher.Chain.start$default(SingleThreadCoroutineSwitcher.INSTANCE.newChain().onMain(new C7549b(imageTranslateListener, 1)), null, null, 3, null);
                return unit;
            }
            return unit;
        } catch (Throwable th2) {
            lttImageTranslationEngine.releaseLttEngineClientIfCurrent(lttEngineClientCreateLttEngineClient);
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit doImageTranslation$lambda$5$lambda$0(ImageTranslateListener imageTranslateListener, Unit it) {
        AbstractC6405j.m14278f(it, "it");
        imageTranslateListener.onImageTranslateFail(new ImageTranslationResult.Error.RequestLanguagePackDownload(0, 1, null));
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit doImageTranslation$lambda$5$lambda$1(ImageTranslateListener imageTranslateListener, Unit it) {
        AbstractC6405j.m14278f(it, "it");
        LibLogger.m5345w("LttImageTranslationEngine", "targetBlockInfoList empty after trimming");
        imageTranslateListener.onImageTranslateFail(new ImageTranslationResult.Error.EmptyBlockList(0, 1, null));
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit doImageTranslation$lambda$5$lambda$3(ImageTranslationResult.Error error, ImageTranslateListener imageTranslateListener, Unit it) {
        AbstractC6405j.m14278f(it, "it");
        LibLogger.m5345w("LttImageTranslationEngine", "translation blocked by safety filter: " + error);
        imageTranslateListener.onImageTranslateFail(error);
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit doImageTranslation$lambda$6(Unit unit) {
        LibLogger.m5344i("LttImageTranslationEngine", "imageTranslateTask done successfully");
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit doImageTranslation$lambda$7(ImageTranslateListener imageTranslateListener, Throwable it) {
        AbstractC6405j.m14278f(it, "it");
        if (!(it instanceof CancellationException)) {
            LibLogger.m5343e("LttImageTranslationEngine", "image translation failed", it);
            imageTranslateListener.onImageTranslateFail(new ImageTranslationResult.Error.Unknown(0, 1, null));
        }
        return Unit.f28134a;
    }

    private final void initImageTranslationData(LttEngineClient lttEngineClient) {
        List<OcrData.BlockInfo> blockList;
        this.imageTranslationDataList = new ArrayList();
        OcrData ocrData = getOcrData();
        this.targetBlockInfoList = (ocrData == null || (blockList = ocrData.getBlockList()) == null) ? new ArrayList() : AbstractC7332o.m15766x0(blockList);
        List<String> resultsWithLineBreak = lttEngineClient.getResultsWithLineBreak(this.context, getLttOcrResult());
        AbstractC6405j.m14277e(resultsWithLineBreak, "getResultsWithLineBreak(...)");
        List<OcrData.BlockInfo> list = this.targetBlockInfoList;
        Iterator<T> it = list.iterator();
        Iterator<T> it2 = resultsWithLineBreak.iterator();
        ArrayList arrayList = new ArrayList(Math.min(AbstractC7333p.m15774d(list, 10), AbstractC7333p.m15774d(resultsWithLineBreak, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(Boolean.valueOf(this.imageTranslationDataList.add(new ImageTranslationData(((OcrData.BlockInfo) it.next()).getPoly(), (String) it2.next(), "", "", "", null, 32, null))));
        }
    }

    private final void releaseCurrentLttOperation() {
        LttOperation lttOperation;
        synchronized (this.lttOperationLock) {
            lttOperation = this.currentLttOperation;
            this.currentLttOperation = null;
        }
        if (lttOperation != null) {
            releaseLttOperation(lttOperation);
        }
    }

    private final void releaseLttEngineClientSafely(LttEngineClient lttEngineClient) {
        Object objM20541a;
        try {
            releaseLttEngineClient(lttEngineClient);
            objM20541a = Unit.f28134a;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            LibLogger.m5343e("LttImageTranslationEngine", "LttEngineClient release failed", thM14262a);
        }
    }

    private final void releaseLttOperation(LttOperation operation) {
        releaseLttEngineClientSafely(operation.getClient());
        operation.getInPaintCountDownLatch().countDown();
        operation.getRenderCountDownLatch().countDown();
    }

    private final void setCurrentLttOperation(LttEngineClient lttEngineClient, CountDownLatch inPaintCountDownLatch, CountDownLatch renderCountDownLatch) {
        LttOperation lttOperation;
        synchronized (this.lttOperationLock) {
            lttOperation = this.currentLttOperation;
            this.currentLttOperation = new LttOperation(lttEngineClient, inPaintCountDownLatch, renderCountDownLatch);
        }
        if (lttOperation != null) {
            releaseLttOperation(lttOperation);
        }
    }

    private final void trimInvalidSourceLanguage() {
        int size = this.imageTranslationDataList.size();
        ArrayList arrayListM15715C0 = AbstractC7332o.m15715C0(this.targetBlockInfoList, this.imageTranslationDataList);
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListM15715C0) {
            if (LanguageUtil.INSTANCE.isNormalLanguage(((ImageTranslationData) ((Pair) obj).f28132b).getSourceLang())) {
                arrayList.add(obj);
            }
        }
        Pair pairM15786p = AbstractC7333p.m15786p(arrayList);
        this.targetBlockInfoList = AbstractC7332o.m15766x0((Collection) pairM15786p.f28131a);
        ArrayList arrayListM15766x0 = AbstractC7332o.m15766x0((Collection) pairM15786p.f28132b);
        this.imageTranslationDataList = arrayListM15766x0;
        LibLogger.m5344i("LttImageTranslationEngine", AbstractC6317a.m14167k("trimInvalidSourceLanguage: ", " results trimmed, ", " left", size - arrayListM15766x0.size(), this.imageTranslationDataList.size()));
    }

    private final void trimOnDeviceTranslationUnavailable() {
        int size = this.imageTranslationDataList.size();
        if (isAutoTranslationMode()) {
            ArrayList arrayListM15715C0 = AbstractC7332o.m15715C0(this.targetBlockInfoList, this.imageTranslationDataList);
            ArrayList arrayList = new ArrayList();
            for (Object obj : arrayListM15715C0) {
                ImageTranslationData imageTranslationData = (ImageTranslationData) ((Pair) obj).f28132b;
                if (getTextTranslator().isOnDeviceTranslationAvailable(imageTranslationData.getSourceLang(), imageTranslationData.getTargetLang())) {
                    arrayList.add(obj);
                }
            }
            Pair pairM15786p = AbstractC7333p.m15786p(arrayList);
            this.targetBlockInfoList = AbstractC7332o.m15766x0((Collection) pairM15786p.f28131a);
            this.imageTranslationDataList = AbstractC7332o.m15766x0((Collection) pairM15786p.f28132b);
        }
        LibLogger.m5344i("LttImageTranslationEngine", AbstractC6317a.m14167k("trimOnDeviceTranslationUnavailable: ", " results trimmed, ", " left", size - this.imageTranslationDataList.size(), this.imageTranslationDataList.size()));
    }

    private final void trimSameSourceAndTargetLanguage() {
        int size = this.imageTranslationDataList.size();
        if (isAutoTranslationMode()) {
            ArrayList arrayListM15715C0 = AbstractC7332o.m15715C0(this.targetBlockInfoList, this.imageTranslationDataList);
            ArrayList arrayList = new ArrayList();
            for (Object obj : arrayListM15715C0) {
                ImageTranslationData imageTranslationData = (ImageTranslationData) ((Pair) obj).f28132b;
                if (!AbstractC6405j.m14274b(imageTranslationData.getSourceLang(), imageTranslationData.getTargetLang())) {
                    arrayList.add(obj);
                }
            }
            Pair pairM15786p = AbstractC7333p.m15786p(arrayList);
            this.targetBlockInfoList = AbstractC7332o.m15766x0((Collection) pairM15786p.f28131a);
            this.imageTranslationDataList = AbstractC7332o.m15766x0((Collection) pairM15786p.f28132b);
        }
        LibLogger.m5344i("LttImageTranslationEngine", AbstractC6317a.m14167k("trimSameSourceAndTargetLanguage: ", " results trimmed, ", " left", size - this.imageTranslationDataList.size(), this.imageTranslationDataList.size()));
    }

    private final void trimSkippingCases() {
        trimSameSourceAndTargetLanguage();
        trimInvalidSourceLanguage();
        trimUnsupportedSourceLanguage();
        trimOnDeviceTranslationUnavailable();
    }

    private final void trimUnsupportedSourceLanguage() {
        int size = this.imageTranslationDataList.size();
        if (!getSupportedSourceLangList().isEmpty()) {
            ArrayList arrayListM15715C0 = AbstractC7332o.m15715C0(this.targetBlockInfoList, this.imageTranslationDataList);
            ArrayList arrayList = new ArrayList();
            for (Object obj : arrayListM15715C0) {
                if (getSupportedSourceLangList().contains(((ImageTranslationData) ((Pair) obj).f28132b).getSourceLang())) {
                    arrayList.add(obj);
                }
            }
            Pair pairM15786p = AbstractC7333p.m15786p(arrayList);
            this.targetBlockInfoList = AbstractC7332o.m15766x0((Collection) pairM15786p.f28131a);
            this.imageTranslationDataList = AbstractC7332o.m15766x0((Collection) pairM15786p.f28132b);
        }
        LibLogger.m5344i("LttImageTranslationEngine", AbstractC6317a.m14167k("trimUnsupportedSourceLanguage: ", " results trimmed, ", " left", size - this.imageTranslationDataList.size(), this.imageTranslationDataList.size()));
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.ImageTranslationEngine
    public void doImageTranslation(ImageTranslateListener listener) {
        AbstractC6405j.m14278f(listener, "listener");
        if (isProcessing()) {
            LibLogger.m5345w("LttImageTranslationEngine", "The previous translate job wasn't complete");
        } else if (getRenderedBitmap() == null) {
            setImageTranslateTask(SingleThreadCoroutineSwitcher.INSTANCE.newChain().onBackground(new C7548a(0, this, listener)).start(new C7540a(1), new C7549b(listener, 0)));
        } else {
            LibLogger.m5345w("LttImageTranslationEngine", "The same rendered bitmap exists");
            listener.onImageTranslateSuccess();
        }
    }

    public final Context getContext() {
        return this.context;
    }

    public final LttOcrResult getLttOcrResult() {
        Rect rect;
        OcrDataConverter ocrDataConverter = OcrDataConverter.INSTANCE;
        List<OcrData.BlockInfo> list = this.targetBlockInfoList;
        OcrData ocrData = getOcrData();
        if (ocrData == null || (rect = ocrData.getValidRect()) == null) {
            rect = new Rect();
        }
        return ocrDataConverter.toLttOcrResult(new OcrData(null, list, rect, null, 9, null));
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.ImageTranslationEngine
    public void init(Bitmap bitmap, OcrData ocrData) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(ocrData, "ocrData");
        super.init(bitmap, ocrData);
        this.targetBlockInfoList = AbstractC7332o.m15766x0(ocrData.getBlockList());
        this.imageTranslationDataList = new ArrayList();
        setRenderedBitmap(null);
    }

    public abstract void initLttEngineClient(LttEngineClient lttEngineClient, ImageTranslateListener listener, CountDownLatch inPaintCountDownLatch, CountDownLatch renderCountDownLatch);

    public final boolean isCurrentLttEngineClient(LttEngineClient lttEngineClient) {
        boolean z9;
        AbstractC6405j.m14278f(lttEngineClient, "lttEngineClient");
        synchronized (this.lttOperationLock) {
            LttOperation lttOperation = this.currentLttOperation;
            z9 = (lttOperation != null ? lttOperation.getClient() : null) == lttEngineClient;
        }
        return z9;
    }

    public boolean isLangPackDownloadNeeded() {
        return getNeedToDownloadLangPack() && getTextTranslator().isLangPackDownloadNeeded();
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.ImageTranslationEngine
    public void release() {
        LibLogger.m5344i("LttImageTranslationEngine", "release");
        releaseCurrentLttOperation();
        this.imageTranslationDataList.clear();
        this.targetBlockInfoList.clear();
        super.release();
    }

    public abstract void releaseLttEngineClient(LttEngineClient lttEngineClient);

    public final boolean releaseLttEngineClientIfCurrent(LttEngineClient lttEngineClient) {
        LttOperation lttOperation;
        AbstractC6405j.m14278f(lttEngineClient, "lttEngineClient");
        synchronized (this.lttOperationLock) {
            try {
                LttOperation lttOperation2 = this.currentLttOperation;
                lttOperation = null;
                if ((lttOperation2 != null ? lttOperation2.getClient() : null) == lttEngineClient) {
                    LttOperation lttOperation3 = this.currentLttOperation;
                    this.currentLttOperation = null;
                    lttOperation = lttOperation3;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (lttOperation != null) {
            releaseLttEngineClientSafely(lttOperation.getClient());
        }
        return lttOperation != null;
    }

    public abstract void renderTranslatedImage(LttEngineClient lttEngineClient, List<String> translatedTextList, ImageTranslateListener listener, CountDownLatch renderCountDownLatch);
}
