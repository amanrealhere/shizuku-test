package com.samsung.android.app.sdk.deepsky.textextraction.translate;

import ai.C0261d;
import android.content.Context;
import ar.C0758b;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.C2157e;
import com.samsung.android.app.sdk.deepsky.textextraction.languagepack.LangPackManager;
import com.samsung.android.app.sdk.deepsky.textextraction.languagepack.LanguageUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.languagepack.OnDeviceLanguage;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.data.ImageTranslationData;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.data.ImageTranslationResult;
import com.samsung.android.app.sdk.deepsky.textextraction.util.Rune;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sdk.scs.base.tasks.Tasks;
import com.samsung.android.sdk.scs.p071ai.language.C2995b;
import com.samsung.android.sdk.scs.p071ai.translation.LanguageDirectionState;
import com.samsung.android.sdk.scs.p071ai.translation.NeuralTranslationErrorCode;
import com.samsung.android.sdk.scs.p071ai.translation.NeuralTranslationRequest;
import com.samsung.android.sdk.scs.p071ai.translation.NeuralTranslationResult;
import com.samsung.android.sdk.scs.p071ai.translation.NeuralTranslationSource;
import com.samsung.android.sdk.scs.p071ai.translation.NeuralTranslator;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paManifestList;
import com.samsung.android.sivs.p073ai.sdkcommon.translation.LanguageDirection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import lu.C6864m;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0868a0;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p257k3.AbstractC6317a;
import p405qu.C8703g;
import p522w9.AbstractC11267qe;
import q00.AbstractC8471a;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b#\b\u0000\u0018\u0000 t2\u00020\u0001:\u0001tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0018\u001a\u00020\u00172\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\b2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\b¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000e0\u001a2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\b¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010\u001f\u001a\u00020\u000b2\b\b\u0002\u0010\u001d\u001a\u00020\u000e2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010#\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u0014¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0017¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\u00020\u000b2\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\b¢\u0006\u0004\b(\u0010\rJ\u0015\u0010*\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\u0014¢\u0006\u0004\b*\u0010+J9\u0010-\u001a\u00020\u00172\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\b2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00140\bH\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0017H\u0002¢\u0006\u0004\b/\u0010&J+\u00100\u001a\u00020\u00172\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\b2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00140\bH\u0002¢\u0006\u0004\b0\u0010\u0019J9\u00102\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000e\u0018\u0001012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\b2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00140\bH\u0002¢\u0006\u0004\b2\u00103J7\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000e0\u001a2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\b2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00140\bH\u0002¢\u0006\u0004\b\u001b\u00104J\u0017\u00106\u001a\u00020\u00172\u0006\u00105\u001a\u00020\u0014H\u0002¢\u0006\u0004\b6\u00107JI\u0010>\u001a\u00020\u00142\u0006\u00109\u001a\u0002082\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010:\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u00142\u0006\u0010;\u001a\u00020\u00142\u0006\u0010<\u001a\u00020\u00142\b\u0010=\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b>\u0010?J\u0015\u0010B\u001a\u0004\u0018\u00010A*\u00020@H\u0002¢\u0006\u0004\bB\u0010CJ[\u0010H\u001a\u00020\u00142\u0006\u00109\u001a\u0002082\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020E0\u001a2\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010:\u001a\u00020\u000e2\u0006\u0010G\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010=\u001a\u00020\tH\u0002¢\u0006\u0004\bH\u0010IJ3\u0010#\u001a\u00020\u00172\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020E0\u001a2\u0006\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u0014H\u0002¢\u0006\u0004\b#\u0010JJG\u0010K\u001a\u00020\u00142\u0006\u00109\u001a\u0002082\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010:\u001a\u00020\u000e2\u0006\u0010G\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010=\u001a\u00020\tH\u0002¢\u0006\u0004\bK\u0010?J\u0017\u0010M\u001a\u00020\u00142\u0006\u0010L\u001a\u00020\u0014H\u0002¢\u0006\u0004\bM\u0010+J#\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00140\b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\bH\u0002¢\u0006\u0004\bN\u0010OJ+\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00140\b2\u0006\u00109\u001a\u0002082\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\bH\u0002¢\u0006\u0004\bN\u0010PJ)\u0010T\u001a\u00028\u0000\"\u0004\b\u0000\u0010Q2\u0012\u0010S\u001a\u000e\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00028\u00000RH\u0002¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u000208H\u0002¢\u0006\u0004\bV\u0010WJ\u0013\u0010X\u001a\u00020\u000b*\u000208H\u0002¢\u0006\u0004\bX\u0010YR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010ZR\u001c\u0010\\\u001a\n [*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u001c\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00140\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\"\u0010`\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\"\u0010f\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010a\u001a\u0004\bg\u0010c\"\u0004\bh\u0010eR\"\u0010i\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010s¨\u0006u"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TextTranslator;", "", "Landroid/content/Context;", "context", "Lcom/samsung/android/app/sdk/deepsky/textextraction/languagepack/LangPackManager;", "langPackManager", "<init>", "(Landroid/content/Context;Lcom/samsung/android/app/sdk/deepsky/textextraction/languagepack/LangPackManager;)V", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/data/ImageTranslationData;", "resultList", "", "initSourceLangInfo", "(Ljava/util/List;)V", "", "minimumCharacterCount", "", "foreignLanguageRatioThreshold", "setTranslationThreshold", "(IF)V", "", "sourceTextList", "languageDetectionSourceTextList", "", "isTranslationNeeded", "(Ljava/util/List;Ljava/util/List;)Z", "", "getDetectedLanguageAndCount", "(Ljava/util/List;)Ljava/util/Map;", "requestId", "dataList", "translateAll", "(ILjava/util/List;)V", "sourceLang", "targetLang", "isOnDeviceTranslationAvailable", "(Ljava/lang/String;Ljava/lang/String;)Z", "isLangPackDownloadNeeded", "()Z", "requestLangPackList", "showLangPackDownloadDialog", "onDeviceLangCode", "convertOnDeviceLangCodeToDisplayLangCode", "(Ljava/lang/String;)Ljava/lang/String;", "detectedLangList", "isSourceLanguageTranslationNeeded", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)Z", "canSupportTranslateToTargetLanguage", "canSupportTranslateToSourceLanguage", "Lkotlin/Pair;", "getMostDetectedLanguageAndCount", "(Ljava/util/List;Ljava/util/List;)Lkotlin/Pair;", "(Ljava/util/List;Ljava/util/List;)Ljava/util/Map;", "detectedLang", "isSkippableDetectedLanguage", "(Ljava/lang/String;)Z", "Lcom/samsung/android/sdk/scs/ai/translation/NeuralTranslator;", "translator", "index", "destLang", "text", "data", "translateText", "(Lcom/samsung/android/sdk/scs/ai/translation/NeuralTranslator;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/data/ImageTranslationData;)Ljava/lang/String;", "Lcom/samsung/android/sdk/scs/ai/translation/NeuralTranslationErrorCode;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/data/ImageTranslationResult$Error;", "toSafetyFilterError", "(Lcom/samsung/android/sdk/scs/ai/translation/NeuralTranslationErrorCode;)Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/data/ImageTranslationResult$Error;", "Lcom/samsung/android/sivs/ai/sdkcommon/translation/LanguageDirection;", "Lcom/samsung/android/sdk/scs/ai/translation/LanguageDirectionState;", "languageDirectionStateMap", "sourceText", ExtensionConst.VALUE_SCS_OP_TRANSLATE, "(Lcom/samsung/android/sdk/scs/ai/translation/NeuralTranslator;Ljava/util/Map;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/data/ImageTranslationData;)Ljava/lang/String;", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Z", "translateOnDevice", "language", "getAvailableOnDeviceLangCode", TextConst.METHOD_DETECT_LANGUAGE, "(Ljava/util/List;)Ljava/util/List;", "(Lcom/samsung/android/sdk/scs/ai/translation/NeuralTranslator;Ljava/util/List;)Ljava/util/List;", "T", "Lkotlin/Function1;", "block", "withTranslator", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "createTranslator", "()Lcom/samsung/android/sdk/scs/ai/translation/NeuralTranslator;", "closeSafely", "(Lcom/samsung/android/sdk/scs/ai/translation/NeuralTranslator;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/languagepack/LangPackManager;", "kotlin.jvm.PlatformType", "applicationContext", "Landroid/content/Context;", "languagePackRequestLanguageList", "Ljava/util/List;", "sourceLanguage", "Ljava/lang/String;", "getSourceLanguage", "()Ljava/lang/String;", "setSourceLanguage", "(Ljava/lang/String;)V", "targetLanguage", "getTargetLanguage", "setTargetLanguage", "minCharCountForTranslation", "I", "getMinCharCountForTranslation", "()I", "setMinCharCountForTranslation", "(I)V", "F", "getForeignLanguageRatioThreshold", "()F", "setForeignLanguageRatioThreshold", "(F)V", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class TextTranslator {
    private final Context applicationContext;
    private float foreignLanguageRatioThreshold;
    private final LangPackManager langPackManager;
    private List<String> languagePackRequestLanguageList;
    private int minCharCountForTranslation;
    private String sourceLanguage;
    private String targetLanguage;

    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NeuralTranslationErrorCode.values().length];
            try {
                iArr[NeuralTranslationErrorCode.SAFETY_FILTER_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NeuralTranslationErrorCode.SAFETY_FILTER_NETWORK_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NeuralTranslationErrorCode.SAFETY_FILTER_SA_TOKEN_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.textextraction.translate.TextTranslator$initSourceLangInfo$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.translate.TextTranslator$initSourceLangInfo$1", m18691f = "TextTranslator.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C22061 extends AbstractC9534h implements Function2 {
        final /* synthetic */ List<ImageTranslationData> $resultList;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22061(List<ImageTranslationData> list, Continuation<? super C22061> continuation) {
            super(2, continuation);
            this.$resultList = list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2(TextTranslator textTranslator, List list, NeuralTranslator neuralTranslator) throws ExecutionException, InterruptedException {
            String str;
            Tasks.await(neuralTranslator.refresh());
            LibLogger.m5344i("TextTranslator", "initSourceLangInfo: refresh success");
            boolean zM14274b = AbstractC6405j.m14274b(textTranslator.getSourceLanguage(), "Auto");
            Unit unit = Unit.f28134a;
            if (zM14274b) {
                ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ImageTranslationData) it.next()).getSourceText());
                }
                List listDetectLanguage = textTranslator.detectLanguage(neuralTranslator, arrayList);
                Iterator it2 = list.iterator();
                Iterator it3 = listDetectLanguage.iterator();
                ArrayList arrayList2 = new ArrayList(Math.min(AbstractC7333p.m15774d(list, 10), AbstractC7333p.m15774d(listDetectLanguage, 10)));
                while (it2.hasNext() && it3.hasNext()) {
                    ImageTranslationData imageTranslationData = (ImageTranslationData) it2.next();
                    imageTranslationData.setSourceLang((String) it3.next());
                    imageTranslationData.setTargetLang(textTranslator.getTargetLanguage());
                    arrayList2.add(unit);
                }
                Pair mostDetectedLanguageAndCount = textTranslator.getMostDetectedLanguageAndCount(arrayList, listDetectLanguage);
                if (mostDetectedLanguageAndCount == null || (str = (String) mostDetectedLanguageAndCount.f28131a) == null) {
                    str = "";
                }
                textTranslator.languagePackRequestLanguageList = AbstractC7333p.m15780j(str, textTranslator.getTargetLanguage());
            } else {
                Iterator it4 = list.iterator();
                while (it4.hasNext()) {
                    ImageTranslationData imageTranslationData2 = (ImageTranslationData) it4.next();
                    imageTranslationData2.setSourceLang(textTranslator.getSourceLanguage());
                    imageTranslationData2.setTargetLang(textTranslator.getTargetLanguage());
                }
                textTranslator.languagePackRequestLanguageList = AbstractC7333p.m15780j(textTranslator.getSourceLanguage(), textTranslator.getTargetLanguage());
            }
            return unit;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TextTranslator.this.new C22061(this.$resultList, continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            final TextTranslator textTranslator = TextTranslator.this;
            final List<ImageTranslationData> list = this.$resultList;
            textTranslator.withTranslator(new Function1() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.translate.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return TextTranslator.C22061.invokeSuspend$lambda$2(textTranslator, list, (NeuralTranslator) obj2);
                }
            });
            return Unit.f28134a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C22061) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.textextraction.translate.TextTranslator$translateAll$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.translate.TextTranslator$translateAll$1", m18691f = "TextTranslator.kt", m18692l = {303}, m18693m = "invokeSuspend")
    public static final class C22071 extends AbstractC9534h implements Function2 {
        final /* synthetic */ List<ImageTranslationData> $dataList;
        final /* synthetic */ int $requestId;
        Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.textextraction.translate.TextTranslator$translateAll$1$1, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.translate.TextTranslator$translateAll$1$1", m18691f = "TextTranslator.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC9534h implements Function2 {
            final /* synthetic */ List<ImageTranslationData> $dataList;
            final /* synthetic */ Map<LanguageDirection, LanguageDirectionState> $languageDirectionStateMap;
            final /* synthetic */ int $requestId;
            final /* synthetic */ ImageTranslationData $result;
            final /* synthetic */ NeuralTranslator $translator;
            int label;
            final /* synthetic */ TextTranslator this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ImageTranslationData imageTranslationData, TextTranslator textTranslator, NeuralTranslator neuralTranslator, Map<LanguageDirection, LanguageDirectionState> map, int i11, List<ImageTranslationData> list, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$result = imageTranslationData;
                this.this$0 = textTranslator;
                this.$translator = neuralTranslator;
                this.$languageDirectionStateMap = map;
                this.$requestId = i11;
                this.$dataList = list;
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$result, this.this$0, this.$translator, this.$languageDirectionStateMap, this.$requestId, this.$dataList, continuation);
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) {
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                try {
                    ImageTranslationData imageTranslationData = this.$result;
                    TextTranslator textTranslator = this.this$0;
                    NeuralTranslator neuralTranslator = this.$translator;
                    Map<LanguageDirection, LanguageDirectionState> map = this.$languageDirectionStateMap;
                    AbstractC6405j.m14275c(map);
                    imageTranslationData.setTargetText(textTranslator.translate(neuralTranslator, map, this.$requestId, this.$dataList.indexOf(this.$result), this.$result.getSourceText(), this.$result.getSourceLang(), this.$result.getTargetLang(), this.$result));
                } catch (ExecutionException e2) {
                    ImageTranslationData imageTranslationData2 = this.$result;
                    imageTranslationData2.setTargetText(imageTranslationData2.getSourceText());
                    LibLogger.m5343e("TextTranslator", "Exception thrown during translation", e2);
                }
                return Unit.f28134a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22071(int i11, List<ImageTranslationData> list, Continuation<? super C22071> continuation) {
            super(2, continuation);
            this.$requestId = i11;
            this.$dataList = list;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TextTranslator.this.new C22071(this.$requestId, this.$dataList, continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Throwable th2;
            NeuralTranslator neuralTranslator;
            Iterator it;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i11 = this.label;
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                NeuralTranslator neuralTranslatorCreateTranslator = TextTranslator.this.createTranslator();
                try {
                    Map map = (Map) Tasks.await(neuralTranslatorCreateTranslator.refresh());
                    LibLogger.m5344i("TextTranslator", "translateAll: refresh success");
                    for (int i12 = 0; i12 < 3; i12++) {
                        Tasks.await(neuralTranslatorCreateTranslator.clear(this.$requestId + "DeepSky" + (i12 % 3)));
                    }
                    ArrayList arrayList = new ArrayList();
                    for (ImageTranslationData imageTranslationData : this.$dataList) {
                        C6237f c6237f = AbstractC0899k0.f3948a;
                        arrayList.add(AbstractC0878d0.m2365g(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), new C0868a0("dsl-translate"), null, new AnonymousClass1(imageTranslationData, TextTranslator.this, neuralTranslatorCreateTranslator, map, this.$requestId, this.$dataList, null), 2));
                    }
                    it = arrayList.iterator();
                    neuralTranslator = neuralTranslatorCreateTranslator;
                } catch (Throwable th3) {
                    th2 = th3;
                    neuralTranslator = neuralTranslatorCreateTranslator;
                    TextTranslator.this.closeSafely(neuralTranslator);
                    throw th2;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) this.L$1;
                neuralTranslator = (NeuralTranslator) this.L$0;
                try {
                    AbstractC11267qe.m20542b(obj);
                } catch (Throwable th4) {
                    th2 = th4;
                    TextTranslator.this.closeSafely(neuralTranslator);
                    throw th2;
                }
            }
            while (it.hasNext()) {
                Deferred deferred = (Deferred) it.next();
                this.L$0 = neuralTranslator;
                this.L$1 = it;
                this.label = 1;
                if (deferred.mo2387x(this) == enumC9174a) {
                    return enumC9174a;
                }
            }
            TextTranslator.this.closeSafely(neuralTranslator);
            return Unit.f28134a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C22071) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    public TextTranslator(Context context, LangPackManager langPackManager) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(langPackManager, "langPackManager");
        this.langPackManager = langPackManager;
        this.applicationContext = context.getApplicationContext();
        this.languagePackRequestLanguageList = C7339v.f30921a;
        Rune rune = Rune.INSTANCE;
        this.sourceLanguage = rune.getSUPPORT_DISABLED_MENU_K05() ? (String) LanguageUtil.createK05LanguagePair$default(LanguageUtil.INSTANCE, null, 1, null).f28131a : "Auto";
        this.targetLanguage = rune.getSUPPORT_DISABLED_MENU_K05() ? (String) LanguageUtil.createK05LanguagePair$default(LanguageUtil.INSTANCE, null, 1, null).f28132b : LanguageUtil.INSTANCE.createTargetLanguage();
        this.foreignLanguageRatioThreshold = 0.1f;
    }

    private final boolean canSupportTranslateToSourceLanguage(List<String> sourceTextList, List<String> detectedLangList) {
        String str;
        Pair mostDetectedLanguageAndCount = getMostDetectedLanguageAndCount(sourceTextList, detectedLangList);
        if (mostDetectedLanguageAndCount == null || (str = (String) mostDetectedLanguageAndCount.f28131a) == null) {
            str = "";
        }
        int iIntValue = mostDetectedLanguageAndCount != null ? ((Number) mostDetectedLanguageAndCount.f28132b).intValue() : 0;
        boolean zCheckSupportOnDevice = this.langPackManager.checkSupportOnDevice(str);
        LibLogger.m5344i("TextTranslator", "canSupportTranslateToSourceLanguage: " + zCheckSupportOnDevice + " (" + str + ":" + iIntValue + ")");
        return zCheckSupportOnDevice;
    }

    private final boolean canSupportTranslateToTargetLanguage() {
        boolean zCheckSupportOnDevice = this.langPackManager.checkSupportOnDevice(this.targetLanguage);
        LibLogger.m5344i("TextTranslator", "canSupportTranslateToTargetLanguage: " + zCheckSupportOnDevice + " (" + this.targetLanguage + ")");
        return zCheckSupportOnDevice;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void closeSafely(NeuralTranslator neuralTranslator) {
        Object objM20541a;
        try {
            neuralTranslator.close();
            objM20541a = Unit.f28134a;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            LibLogger.m5343e("TextTranslator", "close failed", thM14262a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NeuralTranslator createTranslator() {
        return new NeuralTranslator(this.applicationContext);
    }

    private final List<String> detectLanguage(List<String> sourceTextList) {
        return (List) withTranslator(new C0261d(29, this, sourceTextList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List detectLanguage$lambda$10(TextTranslator textTranslator, List list, NeuralTranslator translator) {
        AbstractC6405j.m14278f(translator, "translator");
        return textTranslator.detectLanguage(translator, list);
    }

    private final String getAvailableOnDeviceLangCode(String language) {
        Object next;
        String code;
        List<OnDeviceLanguage> installedOnDeviceLangList = this.langPackManager.getInstalledOnDeviceLangList(language);
        if (installedOnDeviceLangList.isEmpty()) {
            return language;
        }
        Iterator<T> it = installedOnDeviceLangList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC6405j.m14274b(((OnDeviceLanguage) next).getCode(), language));
        OnDeviceLanguage onDeviceLanguage = (OnDeviceLanguage) next;
        return (onDeviceLanguage == null || (code = onDeviceLanguage.getCode()) == null) ? ((OnDeviceLanguage) AbstractC7332o.m15720H(installedOnDeviceLangList)).getCode() : code;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair getMostDetectedLanguageAndCount(List<String> sourceTextList, List<String> detectedLangList) {
        Object next;
        Iterator<T> it = getDetectedLanguageAndCount(sourceTextList, detectedLangList).entrySet().iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int iIntValue = ((Number) ((Map.Entry) next).getValue()).intValue();
                do {
                    Object next2 = it.next();
                    int iIntValue2 = ((Number) ((Map.Entry) next2).getValue()).intValue();
                    if (iIntValue < iIntValue2) {
                        next = next2;
                        iIntValue = iIntValue2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return new Pair(entry.getKey(), entry.getValue());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isOnDeviceTranslationAvailable$lambda$7(TextTranslator textTranslator, String str, String str2, NeuralTranslator translator) throws ExecutionException, InterruptedException {
        AbstractC6405j.m14278f(translator, "translator");
        Object objAwait = Tasks.await(translator.refresh());
        AbstractC6405j.m14277e(objAwait, "await(...)");
        return textTranslator.isOnDeviceTranslationAvailable((Map) objAwait, str, str2);
    }

    private final boolean isSkippableDetectedLanguage(String detectedLang) {
        return !LanguageUtil.INSTANCE.isNormalLanguage(detectedLang) || AbstractC6405j.m14274b(detectedLang, this.targetLanguage);
    }

    private final boolean isSourceLanguageTranslationNeeded(List<String> sourceTextList, List<String> languageDetectionSourceTextList, List<String> detectedLangList) {
        int length = AbstractC7332o.m15727O(sourceTextList, "", null, null, null, 62).length();
        LibLogger.m5344i("TextTranslator", AbstractC6317a.m14167k("(sourceTextLength/minCharCount)(", "/", ")", length, this.minCharCountForTranslation));
        if (length >= this.minCharCountForTranslation) {
            String str = this.targetLanguage;
            Iterator<T> it = languageDetectionSourceTextList.iterator();
            Iterator<T> it2 = detectedLangList.iterator();
            ArrayList arrayList = new ArrayList(Math.min(AbstractC7333p.m15774d(languageDetectionSourceTextList, 10), AbstractC7333p.m15774d(detectedLangList, 10)));
            int length2 = 0;
            int length3 = 0;
            while (it.hasNext() && it2.hasNext()) {
                Object next = it.next();
                String str2 = (String) it2.next();
                String str3 = (String) next;
                if (this.langPackManager.checkSupportOnDevice(str2) && LanguageUtil.INSTANCE.isNormalLanguage(str2)) {
                    length2 += str3.length();
                    if (!AbstractC6405j.m14274b(str2, str)) {
                        length3 += str3.length();
                    }
                }
                arrayList.add(Unit.f28134a);
            }
            if (length2 == 0) {
                LibLogger.m5344i("TextTranslator", "No source text to check foreign language ratio");
                return false;
            }
            float f11 = this.foreignLanguageRatioThreshold;
            StringBuilder sbM171w = AbstractC0073a.m171w("sl=", length2, str, ", st=", ", ft=");
            sbM171w.append(length3);
            sbM171w.append(" (");
            sbM171w.append(f11);
            sbM171w.append(")");
            LibLogger.m5344i("TextTranslator", sbM171w.toString());
            if (Rune.INSTANCE.getSHOW_PRIVACY_LOG_FOR_DEBUG()) {
                int i11 = 0;
                for (Pair pair : AbstractC7332o.m15715C0(languageDetectionSourceTextList, detectedLangList)) {
                    int i12 = i11 + 1;
                    String str4 = (String) pair.f28131a;
                    String str5 = (String) pair.f28132b;
                    StringBuilder sbM8499p = AbstractC2834b.m8499p("[", i11, "] \"", str4, "\" is detected as \"");
                    sbM8499p.append(str5);
                    sbM8499p.append("\"");
                    LibLogger.m5344i("TextTranslator", sbM8499p.toString());
                    i11 = i12;
                }
            }
            if (length3 >= length2 * this.foreignLanguageRatioThreshold) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void showLangPackDownloadDialog$default(TextTranslator textTranslator, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = null;
        }
        textTranslator.showLangPackDownloadDialog(list);
    }

    private final ImageTranslationResult.Error toSafetyFilterError(NeuralTranslationErrorCode neuralTranslationErrorCode) {
        int i11 = WhenMappings.$EnumSwitchMapping$0[neuralTranslationErrorCode.ordinal()];
        int i12 = 0;
        DefaultConstructorMarker defaultConstructorMarker = null;
        int i13 = 1;
        if (i11 == 1) {
            return new ImageTranslationResult.Error.SafetyFilterError(i12, i13, defaultConstructorMarker);
        }
        if (i11 == 2) {
            return new ImageTranslationResult.Error.SafetyFilterNetworkError(i12, i13, defaultConstructorMarker);
        }
        if (i11 != 3) {
            return null;
        }
        return new ImageTranslationResult.Error.SafetyFilterSATokenError(i12, i13, defaultConstructorMarker);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String translate(NeuralTranslator translator, Map<LanguageDirection, ? extends LanguageDirectionState> languageDirectionStateMap, int requestId, int index, String sourceText, String sourceLang, String targetLang, ImageTranslationData data) {
        int length = sourceText.length();
        StringBuilder sbM8499p = AbstractC2834b.m8499p("[", index, "] translate from source[", sourceLang, "] to target[");
        sbM8499p.append(targetLang);
        sbM8499p.append("] (");
        sbM8499p.append(length);
        sbM8499p.append(")");
        LibLogger.m5344i("TextTranslator", sbM8499p.toString());
        if (isOnDeviceTranslationAvailable(languageDirectionStateMap, sourceLang, targetLang)) {
            return translateOnDevice(translator, requestId, index, sourceText, sourceLang, targetLang, data);
        }
        StringBuilder sbM8499p2 = AbstractC2834b.m8499p("[", index, "] OnDeviceOnly - lang pack not available ", sourceLang, " -> ");
        sbM8499p2.append(targetLang);
        LibLogger.m5342e("TextTranslator", sbM8499p2.toString());
        return sourceText;
    }

    public static /* synthetic */ void translateAll$default(TextTranslator textTranslator, int i11, List list, int i12, Object obj) throws Throwable {
        if ((i12 & 1) != 0) {
            i11 = 0;
        }
        textTranslator.translateAll(i11, list);
    }

    private final String translateOnDevice(NeuralTranslator translator, int requestId, int index, String sourceText, String sourceLang, String targetLang, ImageTranslationData data) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String availableOnDeviceLangCode = getAvailableOnDeviceLangCode(sourceLang);
        String availableOnDeviceLangCode2 = getAvailableOnDeviceLangCode(targetLang);
        String strTranslateText = translateText(translator, requestId, index, availableOnDeviceLangCode, availableOnDeviceLangCode2, sourceText, data);
        if (Rune.INSTANCE.getSHOW_PRIVACY_LOG_FOR_DEBUG()) {
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(index);
            sb2.append("] TranslateOnDevice Total Time: ");
            sb2.append(jCurrentTimeMillis2);
            AbstractC0073a.m146B(sb2, ", From: ", sourceText, "(", availableOnDeviceLangCode);
            AbstractC0073a.m146B(sb2, "), To:", strTranslateText, "(", availableOnDeviceLangCode2);
            sb2.append(")");
            LibLogger.m5344i("TextTranslator", sb2.toString());
        }
        return strTranslateText;
    }

    private final String translateText(NeuralTranslator translator, int requestId, int index, String sourceLang, String destLang, String text, ImageTranslationData data) {
        StringBuilder sb2 = new StringBuilder();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        String str = requestId + "DeepSky" + (index % 3);
        LibLogger.m5341d("TextTranslator", "translateText with index(" + index + ") sourceId(" + str + ")");
        C6415t c6415t = new C6415t();
        try {
            translator.translate(NeuralTranslationRequest.builder().source(NeuralTranslationSource.builder(text, sourceLang, destLang).requestingSourceId(str).verbose(Boolean.TRUE).safetyFilter(Rune.INSTANCE.getSUPPORT_AFTER_ONE_UI_9_5()).build()).onSuccess(new C2157e(11, sb2, countDownLatch)).onFailure(new C2995b(c6415t, this, sb2, text, countDownLatch)).build());
            countDownLatch.await();
            if (data != null) {
                data.setError((ImageTranslationResult.Error) c6415t.f28155a);
            }
            String string = sb2.toString();
            AbstractC6405j.m14277e(string, "toString(...)");
            return string;
        } catch (Exception e2) {
            e2.printStackTrace();
            LibLogger.m5345w("TextTranslator", "translateText failed");
            return text;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void translateText$lambda$4(StringBuilder sb2, CountDownLatch countDownLatch, NeuralTranslationResult neuralTranslationResult) {
        sb2.append(neuralTranslationResult.getTargetText());
        countDownLatch.countDown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void translateText$lambda$5(C6415t c6415t, TextTranslator textTranslator, StringBuilder sb2, String str, CountDownLatch countDownLatch, NeuralTranslationErrorCode neuralTranslationErrorCode) {
        LibLogger.m5342e("TextTranslator", "translation failed (ErrorCode=" + neuralTranslationErrorCode + ")");
        AbstractC6405j.m14275c(neuralTranslationErrorCode);
        c6415t.f28155a = textTranslator.toSafetyFilterError(neuralTranslationErrorCode);
        sb2.append(str);
        countDownLatch.countDown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> T withTranslator(Function1 block) {
        NeuralTranslator neuralTranslatorCreateTranslator = createTranslator();
        try {
            return (T) block.invoke(neuralTranslatorCreateTranslator);
        } finally {
            closeSafely(neuralTranslatorCreateTranslator);
        }
    }

    public final String convertOnDeviceLangCodeToDisplayLangCode(String onDeviceLangCode) {
        AbstractC6405j.m14278f(onDeviceLangCode, "onDeviceLangCode");
        return this.langPackManager.convertOnDeviceLangCodeToDisplayLangCode(getAvailableOnDeviceLangCode(onDeviceLangCode));
    }

    public final Map<String, Integer> getDetectedLanguageAndCount(List<String> sourceTextList) {
        AbstractC6405j.m14278f(sourceTextList, "sourceTextList");
        return getDetectedLanguageAndCount(sourceTextList, detectLanguage(sourceTextList));
    }

    public final String getSourceLanguage() {
        return this.sourceLanguage;
    }

    public final String getTargetLanguage() {
        return this.targetLanguage;
    }

    public final void initSourceLangInfo(List<ImageTranslationData> resultList) throws Throwable {
        AbstractC6405j.m14278f(resultList, "resultList");
        AbstractC0878d0.m2349G(C8703g.f36530a, new C22061(resultList, null));
    }

    public final boolean isLangPackDownloadNeeded() {
        return this.langPackManager.isLangPackDownloadNeeded(this.languagePackRequestLanguageList);
    }

    public final boolean isOnDeviceTranslationAvailable(String sourceLang, String targetLang) {
        AbstractC6405j.m14278f(sourceLang, "sourceLang");
        AbstractC6405j.m14278f(targetLang, "targetLang");
        return ((Boolean) withTranslator(new C0758b(this, sourceLang, targetLang))).booleanValue();
    }

    public final boolean isTranslationNeeded(List<String> sourceTextList, List<String> languageDetectionSourceTextList) {
        AbstractC6405j.m14278f(sourceTextList, "sourceTextList");
        AbstractC6405j.m14278f(languageDetectionSourceTextList, "languageDetectionSourceTextList");
        List<String> listDetectLanguage = detectLanguage(languageDetectionSourceTextList);
        return isSourceLanguageTranslationNeeded(sourceTextList, languageDetectionSourceTextList, listDetectLanguage) && canSupportTranslateToTargetLanguage() && canSupportTranslateToSourceLanguage(languageDetectionSourceTextList, listDetectLanguage);
    }

    public final void setSourceLanguage(String str) {
        AbstractC6405j.m14278f(str, "<set-?>");
        this.sourceLanguage = str;
    }

    public final void setTargetLanguage(String str) {
        AbstractC6405j.m14278f(str, "<set-?>");
        this.targetLanguage = str;
    }

    public final void setTranslationThreshold(int minimumCharacterCount, float foreignLanguageRatioThreshold) {
        this.minCharCountForTranslation = minimumCharacterCount;
        this.foreignLanguageRatioThreshold = foreignLanguageRatioThreshold;
    }

    public final void showLangPackDownloadDialog(List<String> requestLangPackList) {
        if (requestLangPackList == null) {
            requestLangPackList = this.languagePackRequestLanguageList;
        }
        this.langPackManager.requestLangPackDownload(requestLangPackList);
    }

    public final void translateAll(int requestId, List<ImageTranslationData> dataList) throws Throwable {
        AbstractC6405j.m14278f(dataList, "dataList");
        AbstractC0878d0.m2349G(C8703g.f36530a, new C22071(requestId, dataList, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [lu.m] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final List<String> detectLanguage(NeuralTranslator translator, List<String> sourceTextList) {
        ?? M20541a;
        try {
            Object objAwait = Tasks.await(translator.identifyLanguageWithList(new ArrayList<>(sourceTextList), C2paManifestList.UNKNOWN_VALUE));
            AbstractC6405j.m14277e(objAwait, "await(...)");
            Iterable<String> iterable = (Iterable) objAwait;
            M20541a = new ArrayList(AbstractC7333p.m15774d(iterable, 10));
            for (String str : iterable) {
                LanguageUtil languageUtil = LanguageUtil.INSTANCE;
                AbstractC6405j.m14275c(str);
                String strCreateSourceLanguage = languageUtil.createSourceLanguage(str);
                if (Rune.INSTANCE.getSUPPORT_DISABLED_MENU_K05() && !languageUtil.isK05Language(strCreateSourceLanguage)) {
                    strCreateSourceLanguage = C2paManifestList.UNKNOWN_VALUE;
                }
                M20541a.add(strCreateSourceLanguage);
            }
        } catch (Throwable th2) {
            M20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(M20541a);
        if (thM14262a != null) {
            LibLogger.m5343e("TextTranslator", "detectLanguage failed", thM14262a);
        }
        boolean z9 = M20541a instanceof C6864m;
        ?? r5 = M20541a;
        if (z9) {
            r5 = 0;
        }
        List<String> list = (List) r5;
        return list == null ? C7339v.f30921a : list;
    }

    private final boolean isOnDeviceTranslationAvailable(Map<LanguageDirection, ? extends LanguageDirectionState> languageDirectionStateMap, String sourceLang, String targetLang) {
        String availableOnDeviceLangCode = getAvailableOnDeviceLangCode(sourceLang);
        String availableOnDeviceLangCode2 = getAvailableOnDeviceLangCode(targetLang);
        LanguageDirectionState languageDirectionState = languageDirectionStateMap.get(new LanguageDirection(availableOnDeviceLangCode, availableOnDeviceLangCode2));
        boolean z9 = languageDirectionState == LanguageDirectionState.AVAILABLE || languageDirectionState == LanguageDirectionState.AVAILABLE_BY_PIVOT;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("isOnDeviceTranslationAvailable from ", availableOnDeviceLangCode, " to ", availableOnDeviceLangCode2, ": ");
        sbM17555p.append(z9);
        LibLogger.m5344i("TextTranslator", sbM17555p.toString());
        return z9;
    }

    private final Map<String, Integer> getDetectedLanguageAndCount(List<String> sourceTextList, List<String> detectedLangList) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it = sourceTextList.iterator();
        Iterator<T> it2 = detectedLangList.iterator();
        ArrayList arrayList = new ArrayList(Math.min(AbstractC7333p.m15774d(sourceTextList, 10), AbstractC7333p.m15774d(detectedLangList, 10)));
        while (it.hasNext() && it2.hasNext()) {
            Object next = it.next();
            String str = (String) it2.next();
            String str2 = (String) next;
            if (!isSkippableDetectedLanguage(str) && this.langPackManager.checkSupportOnDevice(str)) {
                linkedHashMap.put(str, Integer.valueOf(str2.length() + ((Number) linkedHashMap.getOrDefault(str, 0)).intValue()));
            }
            arrayList.add(Unit.f28134a);
        }
        return linkedHashMap;
    }
}
