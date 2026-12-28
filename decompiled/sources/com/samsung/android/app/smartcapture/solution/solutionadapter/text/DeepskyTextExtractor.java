package com.samsung.android.app.smartcapture.solution.solutionadapter.text;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.fragment.app.C0459k;
import com.samsung.android.app.sdk.deepsky.textextraction.Recognizer;
import com.samsung.android.app.sdk.deepsky.textextraction.TextExtraction;
import com.samsung.android.app.sdk.deepsky.textextraction.TextExtractionProvider;
import com.samsung.android.app.sdk.deepsky.textextraction.ocrwrapper.TextExtractionOCRLanguage;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.memory.MemoryCache;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.solutionadapter.DeepskyEngineLock;
import com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter;
import com.samsung.android.sdk.ocr.OCRType;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.C7339v;
import ng.C7551d;
import p015ak.C0270e;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/text/DeepskyTextExtractor;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/SolutionAdapter;", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class DeepskyTextExtractor implements SolutionAdapter {

    /* JADX INFO: renamed from: c */
    public static Recognizer f17573c;

    /* JADX INFO: renamed from: e */
    public static volatile boolean f17575e;

    /* JADX INFO: renamed from: a */
    public final LoggerBase f17576a;

    /* JADX INFO: renamed from: b */
    public static final Companion f17572b = new Companion(0);

    /* JADX INFO: renamed from: d */
    public static final MemoryCache f17574d = new MemoryCache();

    @Metadata(m14255d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR \u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/text/DeepskyTextExtractor$Companion;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "", "MAX_STRAIGHT_LINE_SKEW_RATIO", "F", "SOLUTION", "Lcom/samsung/android/app/sdk/deepsky/textextraction/Recognizer;", "recognizer", "Lcom/samsung/android/app/sdk/deepsky/textextraction/Recognizer;", "Lcom/samsung/android/app/smartcapture/baseutil/memory/MemoryCache;", "", "Lcom/samsung/android/app/smartcapture/solution/model/OnScreenEntity;", "cache", "Lcom/samsung/android/app/smartcapture/baseutil/memory/MemoryCache;", "", "ocrInProgress", "Z", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static final Recognizer m8257a(Companion companion, Context context) {
            Recognizer recognizer;
            synchronized (companion) {
                recognizer = DeepskyTextExtractor.f17573c;
                if (recognizer == null) {
                    TextExtraction textExtraction = TextExtractionProvider.INSTANCE.with(context).getTextExtraction();
                    if (textExtraction == null || (recognizer = textExtraction.getRecognizer()) == null) {
                        recognizer = null;
                    } else {
                        recognizer.initialize(TextExtractionOCRLanguage.All.getId());
                        DeepskyTextExtractor.f17573c = recognizer;
                    }
                }
            }
            return recognizer;
        }

        private Companion() {
        }
    }

    public DeepskyTextExtractor(Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration) {
        Logger.f13199a.getClass();
        this.f17576a = Logger.Companion.m6513b("DeepskyTextExtractor");
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter
    /* JADX INFO: renamed from: a */
    public final void mo8046a(Context context) {
        AbstractC6405j.m14278f(context, "context");
        DeepskyEngineLock deepskyEngineLock = DeepskyEngineLock.f16967a;
        C7551d c7551d = new C7551d(context, 3);
        deepskyEngineLock.getClass();
        EnumEntries enumEntriesM8045a = DeepskyEngineLock.Engine.m8045a();
        if (enumEntriesM8045a.isEmpty()) {
            c7551d.invoke();
        } else {
            DeepskyEngineLock.Engine engine = (DeepskyEngineLock.Engine) AbstractC7332o.m15720H(enumEntriesM8045a);
            C0270e c0270e = new C0270e(24, enumEntriesM8045a, c7551d);
            deepskyEngineLock.getClass();
            DeepskyEngineLock.m8044a(engine, "DeepskyTextExtractor", c0270e);
        }
        f17574d.f13241b.evictAll();
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter
    /* JADX INFO: renamed from: b */
    public final List mo8047b(Context context, Bitmap bitmap, List collectedOnScreenEntityList, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        TextExtraction textExtraction = TextExtractionProvider.INSTANCE.with(context).getTextExtraction();
        if (textExtraction == null || !textExtraction.isSupported(OCRType.OCR_ALL)) {
            return C7339v.f30921a;
        }
        DeepskyEngineLock deepskyEngineLock = DeepskyEngineLock.f16967a;
        DeepskyEngineLock.Engine engine = DeepskyEngineLock.Engine.OCR;
        C0459k c0459k = new C0459k(bitmap, screenAiContext, context, this, 5);
        deepskyEngineLock.getClass();
        return (List) DeepskyEngineLock.m8044a(engine, "DeepskyTextExtractor", c0459k);
    }
}
