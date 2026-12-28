package com.samsung.android.sdk.scs.p071ai.language;

import com.samsung.android.app.sdk.deepsky.textextraction.translate.TextTranslator;
import com.samsung.android.sdk.scs.p071ai.language.service.LlmServiceObserver2;
import com.samsung.android.sdk.scs.p071ai.translation.NeuralTranslationErrorCode;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.function.Consumer;
import kotlin.jvm.internal.C6415t;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.language.b */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2995b implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18349a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18350b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f18351c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f18352d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f18353e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f18354f;

    public /* synthetic */ C2995b(Extractor extractor, Object obj, AppInfo.RequestType requestType, AppInfo appInfo, Map map, int i11) {
        this.f18349a = i11;
        this.f18352d = extractor;
        this.f18353e = obj;
        this.f18354f = requestType;
        this.f18350b = appInfo;
        this.f18351c = map;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) throws Throwable {
        switch (this.f18349a) {
            case 0:
                ((Corrector) this.f18352d).lambda$correct$0((AppInfo) this.f18350b, (String) this.f18353e, (CorrectionSubTask) this.f18354f, (Map) this.f18351c, (LlmServiceObserver2) obj);
                break;
            case 1:
                ((Extractor) this.f18352d).lambda$extract$1((ExtractionInputParams) this.f18353e, (AppInfo.RequestType) this.f18354f, (AppInfo) this.f18350b, (Map) this.f18351c, (LlmServiceObserver2) obj);
                break;
            case 2:
                ((Extractor) this.f18352d).lambda$extract$2((ExtractionMultiInputParams) this.f18353e, (AppInfo.RequestType) this.f18354f, (AppInfo) this.f18350b, (Map) this.f18351c, (LlmServiceObserver2) obj);
                break;
            case 3:
                ((Extractor) this.f18352d).lambda$extract$0((AppInfo) this.f18350b, (String) this.f18353e, (ExtractionCategory) this.f18354f, (Map) this.f18351c, (LlmServiceObserver2) obj);
                break;
            case 4:
                ((FormatConverter) this.f18352d).lambda$convert$0((AppInfo) this.f18350b, (String) this.f18353e, (FormatConversionType) this.f18354f, (Map) this.f18351c, (LlmServiceObserver2) obj);
                break;
            case 5:
                ((Generic) this.f18352d).lambda$generic$0((AppInfo) this.f18350b, (String) this.f18353e, (String) this.f18354f, (Map) this.f18351c, (LlmServiceObserver2) obj);
                break;
            case 6:
                ((NotesOrganizer) this.f18352d).lambda$notesOrganize$0((AppInfo) this.f18350b, (String) this.f18353e, (NotesOrganizationFormatType) this.f18354f, (Map) this.f18351c, (LlmServiceObserver2) obj);
                break;
            case 7:
                ((SmartReplyer) this.f18352d).lambda$smartReply$1((AppInfo) this.f18350b, (String) this.f18353e, (SmartReplyCategory) this.f18354f, (Map) this.f18351c, (LlmServiceObserver2) obj);
                break;
            case 8:
                ((Suggester) this.f18352d).lambda$reportGeneration$3((AppInfo) this.f18350b, (String) this.f18353e, (String) this.f18354f, (Map) this.f18351c, (LlmServiceObserver2) obj);
                break;
            case 9:
                ((Summarizer) this.f18352d).lambda$summarizeOnDevice$1((AppInfo) this.f18350b, (String) this.f18353e, (SummaryOnDeviceType) this.f18354f, (Map) this.f18351c, (LlmServiceObserver2) obj);
                break;
            case 10:
                ((ToneConverter) this.f18352d).lambda$toneConvert$0((AppInfo) this.f18350b, (String) this.f18353e, (ToneType) this.f18354f, (Map) this.f18351c, (LlmServiceObserver2) obj);
                break;
            case 11:
                ((ToneConverter) this.f18352d).lambda$toneConvert$1((AppInfo) this.f18350b, (String) this.f18353e, (String) this.f18354f, (Map) this.f18351c, (LlmServiceObserver2) obj);
                break;
            default:
                TextTranslator.translateText$lambda$5((C6415t) this.f18352d, (TextTranslator) this.f18350b, (StringBuilder) this.f18354f, (String) this.f18353e, (CountDownLatch) this.f18351c, (NeuralTranslationErrorCode) obj);
                break;
        }
    }

    public /* synthetic */ C2995b(Object obj, AppInfo appInfo, String str, Object obj2, Map map, int i11) {
        this.f18349a = i11;
        this.f18352d = obj;
        this.f18350b = appInfo;
        this.f18353e = str;
        this.f18354f = obj2;
        this.f18351c = map;
    }

    public /* synthetic */ C2995b(C6415t c6415t, TextTranslator textTranslator, StringBuilder sb2, String str, CountDownLatch countDownLatch) {
        this.f18349a = 12;
        this.f18352d = c6415t;
        this.f18350b = textTranslator;
        this.f18354f = sb2;
        this.f18353e = str;
        this.f18351c = countDownLatch;
    }
}
