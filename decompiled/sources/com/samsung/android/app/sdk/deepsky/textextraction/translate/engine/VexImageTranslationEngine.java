package com.samsung.android.app.sdk.deepsky.textextraction.translate.engine;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.fragment.app.C0436e0;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.app.sdk.deepsky.textextraction.languagepack.LanguageUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LogUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageTranslateListener;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.TextTranslator;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.data.ImageTranslationResult;
import com.samsung.android.app.sdk.deepsky.textextraction.util.Rune;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.vexfwk.imagetranslation.VexFwkLanguagePackInfo;
import com.samsung.android.vexfwk.param.VexFwkLanguageDirection;
import com.samsung.android.vexfwk.param.VexFwkOcrResult;
import com.samsung.android.vexfwk.param.VexFwkOcrResultV2;
import cy.C3583d;
import java.lang.AutoCloseable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;
import lu.C6864m;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import my.C7414b;
import ne.C7540a;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0903l1;
import p021ay.C0921r1;
import p021ay.InterfaceC0922s;
import p203hy.AbstractC5528m;
import p252jy.C6237f;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11960z6;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\b\t\b \u0018\u0000 W*\f\b\u0000\u0010\u0003*\u00060\u0001j\u0002`\u00022\u00020\u0004:\u0002XWB\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJF\u0010\u0016\u001a\u00020\u00152\u0010\u0010\r\u001a\f0\u000bR\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0014\u001a\u00020\u0013H¤@¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00028\u00002\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H$¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\u001c2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u001cH\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J'\u0010-\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00028\u00002\u0006\u0010,\u001a\u00020\u00152\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b-\u0010.J:\u0010/\u001a\u00020\u001c2\u0010\u0010\r\u001a\f0\u000bR\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010$\u001a\u00020#H\u0082@¢\u0006\u0004\b/\u00100J8\u00104\u001a\b\u0012\u0004\u0012\u00020\u0015012\u0010\u0010\r\u001a\f0\u000bR\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001fH\u0082@¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020\u001c2\u0006\u0010,\u001a\u000205H\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020)H\u0002¢\u0006\u0004\b8\u0010+R\u001a\u0010\u0006\u001a\u00020\u00058\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0006\u00109\u001a\u0004\b:\u0010;R\u0014\u0010=\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010@\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020F0E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010J\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010M\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR \u0010Q\u001a\u000e\u0012\u0004\u0012\u00020P\u0012\u0004\u0012\u00020F0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR \u0010S\u001a\u000e\u0012\u0004\u0012\u00020P\u0012\u0004\u0012\u00020I0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010RR\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00028\u00000\f8$X¤\u0004¢\u0006\u0006\u001a\u0004\bT\u0010U¨\u0006Y"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslationEngine;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "T", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/ImageTranslationEngine;", "Landroid/content/Context;", "context", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TextTranslator;", "textTranslator", "<init>", "(Landroid/content/Context;Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TextTranslator;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslatorPool$Lease;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslatorPool;", "lease", "Landroid/graphics/Bitmap;", "bitmap", "", "from", "to", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2;", "vexFwkOcrResult", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslationEngine$VexTranslationResult;", ExtensionConst.VALUE_SCS_OP_TRANSLATE, "(Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslatorPool$Lease;Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "translator", "", "Lcom/samsung/android/vexfwk/imagetranslation/VexFwkLanguagePackInfo;", "requiredLanguages", "", "showInstallPopup", "(Ljava/lang/AutoCloseable;Ljava/util/List;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;", "ocrData", "init", "(Landroid/graphics/Bitmap;Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageTranslateListener;", "listener", "doImageTranslation", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageTranslateListener;)V", "release", "()V", "", "isLangPackDownloadNeeded", "()Z", "result", "onImageTranslationComplete", "(Ljava/lang/AutoCloseable;Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslationEngine$VexTranslationResult;Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageTranslateListener;)V", "doImageTranslationInternal", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslatorPool$Lease;Landroid/graphics/Bitmap;Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageTranslateListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Result;", "translateImage-BWLJW6A", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslatorPool$Lease;Landroid/graphics/Bitmap;Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "translateImage", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslationEngine$VexTranslationResult$Success;", "logSuccessResult", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslationEngine$VexTranslationResult$Success;)V", "isTargetLanguageModified", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lay/s;", "engineJob", "Lay/s;", "Lkotlinx/coroutines/CoroutineScope;", "engineScope", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/sync/Mutex;", "translatorMutex", "Lkotlinx/coroutines/sync/Mutex;", "", "", "translationRequestList", "Ljava/util/List;", "Lkotlinx/coroutines/Job;", "concurrentTranslateTask", "Lkotlinx/coroutines/Job;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isSessionCreated", "Ljava/util/concurrent/atomic/AtomicBoolean;", "", "", "sessionTranslationRequestMap", "Ljava/util/Map;", "sessionTranslationTaskMap", "getTranslatorPool", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslatorPool;", "translatorPool", "Companion", "VexTranslationResult", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public abstract class VexImageTranslationEngine<T extends AutoCloseable> extends ImageTranslationEngine {
    private Job concurrentTranslateTask;
    private final Context context;
    private final InterfaceC0922s engineJob;
    private final CoroutineScope engineScope;
    private final AtomicBoolean isSessionCreated;
    private final Map<Integer, Object> sessionTranslationRequestMap;
    private final Map<Integer, Job> sessionTranslationTaskMap;
    private final List<Object> translationRequestList;
    private final Mutex translatorMutex;

    @Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b4\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslationEngine$VexTranslationResult;", "", "<init>", "()V", "Success", "LanguagePackRequired", "Unsupported", "Failed", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslationEngine$VexTranslationResult$Failed;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslationEngine$VexTranslationResult$LanguagePackRequired;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslationEngine$VexTranslationResult$Success;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslationEngine$VexTranslationResult$Unsupported;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static abstract class VexTranslationResult {

        @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslationEngine$VexTranslationResult$Failed;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslationEngine$VexTranslationResult;", "error", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/data/ImageTranslationResult$Error;", Contract.MESSAGE, "", "<init>", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/data/ImageTranslationResult$Error;Ljava/lang/String;)V", "getError", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/data/ImageTranslationResult$Error;", "getMessage", "()Ljava/lang/String;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
        public static final class Failed extends VexTranslationResult {
            private final ImageTranslationResult.Error error;
            private final String message;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failed(ImageTranslationResult.Error error, String message) {
                super(null);
                AbstractC6405j.m14278f(error, "error");
                AbstractC6405j.m14278f(message, "message");
                this.error = error;
                this.message = message;
            }

            public final ImageTranslationResult.Error getError() {
                return this.error;
            }

            public final String getMessage() {
                return this.message;
            }
        }

        @Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslationEngine$VexTranslationResult$LanguagePackRequired;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslationEngine$VexTranslationResult;", "requiredLanguages", "", "Lcom/samsung/android/vexfwk/imagetranslation/VexFwkLanguagePackInfo;", "<init>", "(Ljava/util/List;)V", "getRequiredLanguages", "()Ljava/util/List;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
        public static final class LanguagePackRequired extends VexTranslationResult {
            private final List<VexFwkLanguagePackInfo> requiredLanguages;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LanguagePackRequired(List<VexFwkLanguagePackInfo> requiredLanguages) {
                super(null);
                AbstractC6405j.m14278f(requiredLanguages, "requiredLanguages");
                this.requiredLanguages = requiredLanguages;
            }

            public final List<VexFwkLanguagePackInfo> getRequiredLanguages() {
                return this.requiredLanguages;
            }
        }

        @Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslationEngine$VexTranslationResult$Success;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslationEngine$VexTranslationResult;", "image", "Landroid/graphics/Bitmap;", "vexFwkOcrResult", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResult;", "translatedDirections", "", "Lcom/samsung/android/vexfwk/param/VexFwkLanguageDirection;", "<init>", "(Landroid/graphics/Bitmap;Lcom/samsung/android/vexfwk/param/VexFwkOcrResult;Ljava/util/List;)V", "getImage", "()Landroid/graphics/Bitmap;", "getVexFwkOcrResult", "()Lcom/samsung/android/vexfwk/param/VexFwkOcrResult;", "getTranslatedDirections", "()Ljava/util/List;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
        public static final class Success extends VexTranslationResult {
            private final Bitmap image;
            private final List<VexFwkLanguageDirection> translatedDirections;
            private final VexFwkOcrResult vexFwkOcrResult;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(Bitmap image, VexFwkOcrResult vexFwkOcrResult, List<VexFwkLanguageDirection> translatedDirections) {
                super(null);
                AbstractC6405j.m14278f(image, "image");
                AbstractC6405j.m14278f(translatedDirections, "translatedDirections");
                this.image = image;
                this.vexFwkOcrResult = vexFwkOcrResult;
                this.translatedDirections = translatedDirections;
            }

            public final Bitmap getImage() {
                return this.image;
            }

            public final List<VexFwkLanguageDirection> getTranslatedDirections() {
                return this.translatedDirections;
            }

            public final VexFwkOcrResult getVexFwkOcrResult() {
                return this.vexFwkOcrResult;
            }
        }

        @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslationEngine$VexTranslationResult$Unsupported;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslationEngine$VexTranslationResult;", Contract.MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
        public static final class Unsupported extends VexTranslationResult {
            private final String message;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Unsupported(String message) {
                super(null);
                AbstractC6405j.m14278f(message, "message");
                this.message = message;
            }

            public final String getMessage() {
                return this.message;
            }
        }

        public /* synthetic */ VexTranslationResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private VexTranslationResult() {
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexImageTranslationEngine$doImageTranslation$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexImageTranslationEngine$doImageTranslation$1", m18691f = "VexImageTranslationEngine.kt", m18692l = {490, 138}, m18693m = "invokeSuspend")
    public static final class C22111 extends AbstractC9534h implements Function2 {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ ImageTranslateListener $listener;
        final /* synthetic */ OcrData $ocrData;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ VexImageTranslationEngine<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22111(VexImageTranslationEngine<T> vexImageTranslationEngine, Bitmap bitmap, OcrData ocrData, ImageTranslateListener imageTranslateListener, Continuation<? super C22111> continuation) {
            super(2, continuation);
            this.this$0 = vexImageTranslationEngine;
            this.$bitmap = bitmap;
            this.$ocrData = ocrData;
            this.$listener = imageTranslateListener;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C22111(this.this$0, this.$bitmap, this.$ocrData, this.$listener, continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Mutex mutex;
            VexImageTranslationEngine<T> vexImageTranslationEngine;
            Bitmap bitmap;
            OcrData ocrData;
            ImageTranslateListener imageTranslateListener;
            Bitmap bitmap2;
            Throwable th2;
            Mutex mutex2;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i11 = this.label;
            try {
                if (i11 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    mutex = ((VexImageTranslationEngine) this.this$0).translatorMutex;
                    vexImageTranslationEngine = this.this$0;
                    bitmap = this.$bitmap;
                    OcrData ocrData2 = this.$ocrData;
                    ImageTranslateListener imageTranslateListener2 = this.$listener;
                    this.L$0 = mutex;
                    this.L$1 = vexImageTranslationEngine;
                    this.L$2 = bitmap;
                    this.L$3 = ocrData2;
                    this.L$4 = imageTranslateListener2;
                    this.label = 1;
                    if (mutex.mo14314a(this) != enumC9174a) {
                        ocrData = ocrData2;
                        imageTranslateListener = imageTranslateListener2;
                    }
                    return enumC9174a;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex2 = (Mutex) this.L$0;
                    try {
                        AbstractC11267qe.m20542b(obj);
                        mutex2.mo14315d(null);
                        return Unit.f28134a;
                    } catch (Throwable th3) {
                        th2 = th3;
                        mutex2.mo14315d(null);
                        throw th2;
                    }
                }
                ImageTranslateListener imageTranslateListener3 = (ImageTranslateListener) this.L$4;
                OcrData ocrData3 = (OcrData) this.L$3;
                bitmap = (Bitmap) this.L$2;
                vexImageTranslationEngine = (VexImageTranslationEngine) this.L$1;
                Mutex mutex3 = (Mutex) this.L$0;
                AbstractC11267qe.m20542b(obj);
                imageTranslateListener = imageTranslateListener3;
                ocrData = ocrData3;
                mutex = mutex3;
                VexImageTranslatorPool<T> translatorPool = vexImageTranslationEngine.getTranslatorPool();
                VexImageTranslationEngine$doImageTranslation$1$1$1 vexImageTranslationEngine$doImageTranslation$1$1$1 = new VexImageTranslationEngine$doImageTranslation$1$1$1(vexImageTranslationEngine, bitmap2, ocrData, imageTranslateListener, null);
                this.L$0 = mutex;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.label = 2;
                if (translatorPool.use(vexImageTranslationEngine$doImageTranslation$1$1$1, this) != enumC9174a) {
                    mutex2 = mutex;
                    mutex2.mo14315d(null);
                    return Unit.f28134a;
                }
                return enumC9174a;
            } catch (Throwable th4) {
                Mutex mutex4 = mutex;
                th2 = th4;
                mutex2 = mutex4;
                mutex2.mo14315d(null);
                throw th2;
            }
            bitmap2 = bitmap;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C22111) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexImageTranslationEngine$doImageTranslationInternal$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexImageTranslationEngine", m18691f = "VexImageTranslationEngine.kt", m18692l = {379, 382}, m18693m = "doImageTranslationInternal")
    public static final class C22121 extends AbstractC9529c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ VexImageTranslationEngine<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22121(VexImageTranslationEngine<T> vexImageTranslationEngine, Continuation<? super C22121> continuation) {
            super(continuation);
            this.this$0 = vexImageTranslationEngine;
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.doImageTranslationInternal(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexImageTranslationEngine$doImageTranslationInternal$2 */
    @Metadata(m14255d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslationEngine$VexTranslationResult;", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexImageTranslationEngine$doImageTranslationInternal$2", m18691f = "VexImageTranslationEngine.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C22132 extends AbstractC9534h implements Function2 {
        final /* synthetic */ VexImageTranslatorPool<T>.Lease $lease;
        final /* synthetic */ ImageTranslateListener $listener;
        final /* synthetic */ Object $translationResult;
        int label;
        final /* synthetic */ VexImageTranslationEngine<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22132(Object obj, VexImageTranslationEngine<T> vexImageTranslationEngine, VexImageTranslatorPool<T>.Lease lease, ImageTranslateListener imageTranslateListener, Continuation<? super C22132> continuation) {
            super(2, continuation);
            this.$translationResult = obj;
            this.this$0 = vexImageTranslationEngine;
            this.$lease = lease;
            this.$listener = imageTranslateListener;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C22132(this.$translationResult, this.this$0, this.$lease, this.$listener, continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            AbstractC0878d0.m2374p(getContext());
            Object obj2 = this.$translationResult;
            VexImageTranslationEngine<T> vexImageTranslationEngine = this.this$0;
            VexImageTranslatorPool<T>.Lease lease = this.$lease;
            ImageTranslateListener imageTranslateListener = this.$listener;
            if (!(obj2 instanceof C6864m)) {
                LibLogger.m5344i("VexImageTranslationEngine", "imageTranslateTask done successfully");
                vexImageTranslationEngine.onImageTranslationComplete(lease.getTranslator(), (VexTranslationResult) obj2, imageTranslateListener);
            }
            ImageTranslateListener imageTranslateListener2 = this.$listener;
            Throwable thM14262a = Result.m14262a(obj2);
            if (thM14262a != null) {
                LibLogger.m5343e("VexImageTranslationEngine", "image translation failed", thM14262a);
                imageTranslateListener2.onImageTranslateFail(new ImageTranslationResult.Error.RendererFail(0, 1, null));
            }
            return new Result(obj2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result> continuation) {
            return ((C22132) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VexImageTranslationEngine(Context context, TextTranslator textTranslator) {
        super(textTranslator);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(textTranslator, "textTranslator");
        this.context = context;
        C0921r1 c0921r1M2363e = AbstractC0878d0.m2363e();
        this.engineJob = c0921r1M2363e;
        C6237f c6237f = AbstractC0899k0.f3948a;
        c6237f.getClass();
        this.engineScope = AbstractC0878d0.m2361c(AbstractC11960z6.m21366c(c0921r1M2363e, c6237f));
        this.translatorMutex = new C7414b();
        this.translationRequestList = new ArrayList();
        this.isSessionCreated = new AtomicBoolean(false);
        this.sessionTranslationRequestMap = new LinkedHashMap();
        this.sessionTranslationTaskMap = new LinkedHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0073, code lost:
    
        if (p021ay.AbstractC0878d0.m2355M(r11, r4, r0) == r1) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object doImageTranslationInternal(VexImageTranslatorPool<T>.Lease lease, Bitmap bitmap, OcrData ocrData, ImageTranslateListener imageTranslateListener, Continuation<? super Unit> continuation) throws Throwable {
        C22121 c22121;
        Object objM22717translateImageBWLJW6A;
        if (continuation instanceof C22121) {
            c22121 = (C22121) continuation;
            int i11 = c22121.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c22121.label = i11 - Integer.MIN_VALUE;
            } else {
                c22121 = new C22121(this, continuation);
            }
        } else {
            c22121 = new C22121(this, continuation);
        }
        Object obj = c22121.result;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c22121.label;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            c22121.L$0 = lease;
            c22121.L$1 = imageTranslateListener;
            c22121.label = 1;
            objM22717translateImageBWLJW6A = m22717translateImageBWLJW6A(lease, bitmap, ocrData, c22121);
            if (objM22717translateImageBWLJW6A != enumC9174a) {
            }
            return enumC9174a;
        }
        if (i12 == 1) {
            imageTranslateListener = (ImageTranslateListener) c22121.L$1;
            lease = (VexImageTranslatorPool.Lease) c22121.L$0;
            AbstractC11267qe.m20542b(obj);
            objM22717translateImageBWLJW6A = ((Result) obj).f28133a;
        } else {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        return Unit.f28134a;
        VexImageTranslatorPool<T>.Lease lease2 = lease;
        Object obj2 = objM22717translateImageBWLJW6A;
        ImageTranslateListener imageTranslateListener2 = imageTranslateListener;
        AbstractC0878d0.m2374p(c22121.getContext());
        C6237f c6237f = AbstractC0899k0.f3948a;
        C3583d c3583d = AbstractC5528m.f25392a;
        C22132 c22132 = new C22132(obj2, this, lease2, imageTranslateListener2, null);
        c22121.L$0 = null;
        c22121.L$1 = null;
        c22121.label = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isTargetLanguageModified() {
        return !AbstractC6405j.m14274b(getTextTranslator().getTargetLanguage(), LanguageUtil.INSTANCE.createTargetLanguage());
    }

    private final void logSuccessResult(VexTranslationResult.Success result) {
        VexFwkOcrResult vexFwkOcrResult;
        if (Rune.INSTANCE.getSHOW_PRIVACY_LOG_FOR_DEBUG() && (vexFwkOcrResult = result.getVexFwkOcrResult()) != null) {
            int i11 = 0;
            for (Object obj : vexFwkOcrResult.getBlockInfoList()) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    AbstractC7333p.m15785o();
                    throw null;
                }
                VexFwkOcrResult.BlockInfo blockInfo = (VexFwkOcrResult.BlockInfo) obj;
                LibLogger.m5344i("VexImageTranslationEngine", "[block" + i11 + "] " + blockInfo.getString());
                LibLogger.m5344i("VexImageTranslationEngine", "[trans" + i11 + "] " + blockInfo.getTranslatedText());
                i11 = i12;
            }
        }
        Iterator<T> it = result.getTranslatedDirections().iterator();
        while (it.hasNext()) {
            LibLogger.m5344i("VexImageTranslationEngine", "translatedDirection: " + ((VexFwkLanguageDirection) it.next()));
        }
        LibLogger.m5344i("VexImageTranslationEngine", "translate success: " + LogUtil.INSTANCE.logString(result.getImage()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onImageTranslationComplete(T translator, VexTranslationResult result, ImageTranslateListener listener) {
        String strM15727O;
        if (result instanceof VexTranslationResult.Success) {
            VexTranslationResult.Success success = (VexTranslationResult.Success) result;
            VexFwkOcrResult vexFwkOcrResult = success.getVexFwkOcrResult();
            if (vexFwkOcrResult == null || (strM15727O = AbstractC7332o.m15727O(vexFwkOcrResult.getBlockInfoList(), "\n", null, null, new C7540a(2), 30)) == null) {
                strM15727O = "";
            }
            setLastTranslatedText(strM15727O);
            setRenderedBitmap(Bitmap.createBitmap(success.getImage()));
            logSuccessResult(success);
            listener.onImageTranslateSuccess();
            success.getImage().recycle();
            return;
        }
        if (result instanceof VexTranslationResult.LanguagePackRequired) {
            if (isLangPackDownloadNeeded()) {
                VexTranslationResult.LanguagePackRequired languagePackRequired = (VexTranslationResult.LanguagePackRequired) result;
                List<VexFwkLanguagePackInfo> requiredLanguages = languagePackRequired.getRequiredLanguages();
                ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(requiredLanguages, 10));
                Iterator<T> it = requiredLanguages.iterator();
                while (it.hasNext()) {
                    arrayList.add(((VexFwkLanguagePackInfo) it.next()).getLanguagePackCode());
                }
                LibLogger.m5344i("VexImageTranslationEngine", "required languages: " + arrayList);
                if (!Rune.INSTANCE.getSUPPORT_DISABLED_MENU_K05()) {
                    showInstallPopup(translator, languagePackRequired.getRequiredLanguages());
                }
            }
            listener.onImageTranslateFail(new ImageTranslationResult.Error.RequestLanguagePackDownload(0, 1, null));
            return;
        }
        if (result instanceof VexTranslationResult.Unsupported) {
            LibLogger.m5342e("VexImageTranslationEngine", "image translation failed: " + ((VexTranslationResult.Unsupported) result).getMessage());
            Bitmap originalBitmap = getOriginalBitmap();
            if (originalBitmap != null) {
                setRenderedBitmap(Bitmap.createBitmap(originalBitmap));
                listener.onImageTranslateSuccess();
                return;
            }
            return;
        }
        if (!(result instanceof VexTranslationResult.Failed)) {
            throw new C0436e0(7);
        }
        VexTranslationResult.Failed failed = (VexTranslationResult.Failed) result;
        LibLogger.m5342e("VexImageTranslationEngine", "image translation failed: " + failed.getError() + " - " + failed.getMessage());
        listener.onImageTranslateFail(failed.getError());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence onImageTranslationComplete$lambda$1$lambda$0(VexFwkOcrResult.BlockInfo it) {
        AbstractC6405j.m14278f(it, "it");
        return it.getTranslatedText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:34:0x0079  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ad, code lost:
    
        if (r11 == r1) goto L42;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00ad -> B:43:0x00b0). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: translateImage-BWLJW6A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m22717translateImageBWLJW6A(VexImageTranslatorPool<T>.Lease lease, Bitmap bitmap, OcrData ocrData, Continuation<? super Result> continuation) throws Throwable {
        VexImageTranslationEngine$translateImage$1 vexImageTranslationEngine$translateImage$1;
        Object objM20541a;
        Bitmap bitmap2;
        OcrData ocrData2;
        VexImageTranslatorPool<T>.Lease lease2;
        int i11;
        Throwable thM14262a;
        Throwable thM14262a2;
        if (continuation instanceof VexImageTranslationEngine$translateImage$1) {
            vexImageTranslationEngine$translateImage$1 = (VexImageTranslationEngine$translateImage$1) continuation;
            int i12 = vexImageTranslationEngine$translateImage$1.label;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                vexImageTranslationEngine$translateImage$1.label = i12 - Integer.MIN_VALUE;
            } else {
                vexImageTranslationEngine$translateImage$1 = new VexImageTranslationEngine$translateImage$1(this, continuation);
            }
        } else {
            vexImageTranslationEngine$translateImage$1 = new VexImageTranslationEngine$translateImage$1(this, continuation);
        }
        Object objTranslateImage_BWLJW6A$attempt = vexImageTranslationEngine$translateImage$1.result;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i13 = vexImageTranslationEngine$translateImage$1.label;
        try {
            if (i13 == 0) {
                AbstractC11267qe.m20542b(objTranslateImage_BWLJW6A$attempt);
                vexImageTranslationEngine$translateImage$1.L$0 = lease;
                vexImageTranslationEngine$translateImage$1.L$1 = bitmap;
                vexImageTranslationEngine$translateImage$1.L$2 = ocrData;
                vexImageTranslationEngine$translateImage$1.label = 1;
                objTranslateImage_BWLJW6A$attempt = translateImage_BWLJW6A$attempt(this, ocrData, bitmap, lease, vexImageTranslationEngine$translateImage$1);
                if (objTranslateImage_BWLJW6A$attempt == enumC9174a) {
                }
                return enumC9174a;
            }
            if (i13 == 1) {
                ocrData = (OcrData) vexImageTranslationEngine$translateImage$1.L$2;
                bitmap = (Bitmap) vexImageTranslationEngine$translateImage$1.L$1;
                lease = (VexImageTranslatorPool.Lease) vexImageTranslationEngine$translateImage$1.L$0;
                AbstractC11267qe.m20542b(objTranslateImage_BWLJW6A$attempt);
            } else {
                if (i13 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i11 = vexImageTranslationEngine$translateImage$1.I$0;
                ocrData2 = (OcrData) vexImageTranslationEngine$translateImage$1.L$2;
                bitmap2 = (Bitmap) vexImageTranslationEngine$translateImage$1.L$1;
                lease2 = (VexImageTranslatorPool.Lease) vexImageTranslationEngine$translateImage$1.L$0;
                try {
                    AbstractC11267qe.m20542b(objTranslateImage_BWLJW6A$attempt);
                } catch (Throwable th2) {
                    objM20541a = AbstractC11267qe.m20541a(th2);
                    i11++;
                    if (i11 < 3) {
                    }
                    thM14262a = Result.m14262a(objM20541a);
                    if (thM14262a != null) {
                        if (thM14262a instanceof CancellationException) {
                            throw thM14262a;
                        }
                        lease2.markFailed();
                    }
                    return objM20541a;
                }
            }
            objM20541a = (VexTranslationResult) objTranslateImage_BWLJW6A$attempt;
            i11++;
            if (i11 < 3 || (thM14262a2 = Result.m14262a(objM20541a)) == null) {
                thM14262a = Result.m14262a(objM20541a);
                if (thM14262a != null) {
                    if (thM14262a instanceof CancellationException) {
                        throw thM14262a;
                    }
                    lease2.markFailed();
                }
                return objM20541a;
            }
            if (thM14262a2 instanceof CancellationException) {
                throw thM14262a2;
            }
            LibLogger.m5343e("VexImageTranslationEngine", "image translation failed, retry " + i11 + " with a new translator", thM14262a2);
            lease2.replace();
            vexImageTranslationEngine$translateImage$1.L$0 = lease2;
            vexImageTranslationEngine$translateImage$1.L$1 = bitmap2;
            vexImageTranslationEngine$translateImage$1.L$2 = ocrData2;
            vexImageTranslationEngine$translateImage$1.I$0 = i11;
            vexImageTranslationEngine$translateImage$1.label = 2;
            objTranslateImage_BWLJW6A$attempt = translateImage_BWLJW6A$attempt(this, ocrData2, bitmap2, lease2, vexImageTranslationEngine$translateImage$1);
            objM20541a = (VexTranslationResult) objTranslateImage_BWLJW6A$attempt;
        } catch (Throwable th3) {
            objM20541a = AbstractC11267qe.m20541a(th3);
        }
        OcrData ocrData3 = ocrData;
        bitmap2 = bitmap;
        ocrData2 = ocrData3;
        lease2 = lease;
        i11 = 1;
        if (i11 < 3) {
        }
        thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            if (thM14262a instanceof CancellationException) {
                throw thM14262a;
            }
            lease2.markFailed();
        }
        return objM20541a;
    }

    private static final <T extends AutoCloseable> Object translateImage_BWLJW6A$attempt(VexImageTranslationEngine<T> vexImageTranslationEngine, OcrData ocrData, Bitmap bitmap, VexImageTranslatorPool<T>.Lease lease, Continuation<? super VexTranslationResult> continuation) {
        return AbstractC0878d0.m2355M(C0903l1.f3953b, new VexImageTranslationEngine$translateImage$attempt$2(vexImageTranslationEngine, ocrData, bitmap, lease, null), continuation);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.ImageTranslationEngine
    public void doImageTranslation(ImageTranslateListener listener) {
        AbstractC6405j.m14278f(listener, "listener");
        if (isProcessing()) {
            LibLogger.m5344i("VexImageTranslationEngine", "cancel the previous translate job and restart with new inputs");
            Job imageTranslateTask = getImageTranslateTask();
            if (imageTranslateTask != null) {
                imageTranslateTask.mo2419e(null);
            }
        }
        if (getRenderedBitmap() != null) {
            LibLogger.m5345w("VexImageTranslationEngine", "The same rendered bitmap exists");
            listener.onImageTranslateSuccess();
            return;
        }
        Bitmap originalBitmap = getOriginalBitmap();
        OcrData ocrData = getOcrData();
        if (originalBitmap == null || ocrData == null) {
            LibLogger.m5342e("VexImageTranslationEngine", "bitmap and ocrData are not set");
            listener.onImageTranslateFail(new ImageTranslationResult.Error.Unknown(0, 1, null));
        } else {
            setLastTranslatedText("");
            setImageTranslateTask(AbstractC0878d0.m2345C(this.engineScope, null, null, new C22111(this, originalBitmap, ocrData, listener, null), 3));
        }
    }

    public final Context getContext() {
        return this.context;
    }

    public abstract VexImageTranslatorPool<T> getTranslatorPool();

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.ImageTranslationEngine
    public void init(Bitmap bitmap, OcrData ocrData) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(ocrData, "ocrData");
        super.init(bitmap, ocrData);
        setRenderedBitmap(null);
    }

    public boolean isLangPackDownloadNeeded() {
        return getNeedToDownloadLangPack();
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.ImageTranslationEngine
    public void release() {
        LibLogger.m5344i("VexImageTranslationEngine", "release");
        Iterator it = AbstractC0878d0.m2379u(this.engineScope.mo1514d()).getChildren().iterator();
        while (it.hasNext()) {
            ((Job) it.next()).mo2419e(null);
        }
        Job job = this.concurrentTranslateTask;
        if (job != null) {
            job.mo2419e(null);
        }
        this.concurrentTranslateTask = null;
        Iterator<T> it2 = this.sessionTranslationTaskMap.values().iterator();
        while (it2.hasNext()) {
            ((Job) it2.next()).mo2419e(null);
        }
        this.sessionTranslationRequestMap.clear();
        this.sessionTranslationTaskMap.clear();
        this.translationRequestList.clear();
        this.isSessionCreated.set(false);
        super.release();
    }

    public abstract void showInstallPopup(T translator, List<VexFwkLanguagePackInfo> requiredLanguages);

    public abstract Object translate(VexImageTranslatorPool<T>.Lease lease, Bitmap bitmap, String str, String str2, VexFwkOcrResultV2 vexFwkOcrResultV2, Continuation<? super VexTranslationResult> continuation);
}
