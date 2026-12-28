package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.lmm;

import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.extractor.model.Prompt;
import com.samsung.android.sdk.scs.p071ai.AiServices;
import com.samsung.android.sdk.scs.p071ai.language.ExtractionCategory;
import com.samsung.android.sdk.scs.p071ai.language.Extractor;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/lmm/ChnLMM;", "", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ChnLMM {

    /* JADX INFO: renamed from: a */
    public static final ChnLMM f17489a = new ChnLMM();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f17490b;

    /* JADX INFO: renamed from: c */
    public static Extractor f17491c;

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f17492a;

        static {
            int[] iArr = new int[Classification.values().length];
            try {
                iArr[Classification.EVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Classification.RESERVATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f17492a = iArr;
        }
    }

    static {
        Logger.f13199a.getClass();
        f17490b = Logger.Companion.m6513b("ChnLMM");
    }

    private ChnLMM() {
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0038  */
    /* JADX INFO: renamed from: a */
    public static String m8232a(Context context, Bitmap bitmap, Prompt prompt) {
        ExtractionCategory.MultiModal multiModal;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(prompt, "prompt");
        LoggerBase loggerBase = f17490b;
        loggerBase.mo6511c("inference", new Object[0]);
        if (f17491c == null) {
            f17491c = AiServices.getExtractor(context);
        }
        Classification classification = prompt.f17488c;
        if (classification == null) {
            multiModal = null;
        } else {
            int i11 = WhenMappings.f17492a[classification.ordinal()];
            if (i11 == 1) {
                multiModal = ExtractionCategory.MultiModal.AI_SELECT_SCREEN_KEY_VALUE_EVENT;
            } else if (i11 != 2) {
                multiModal = null;
            } else {
                multiModal = ExtractionCategory.MultiModal.AI_SELECT_SCREEN_KEY_VALUE_RESERVATION;
            }
        }
        if (multiModal == null) {
            loggerBase.mo6510b("Unsupported classification", new Object[0]);
            return null;
        }
        C6237f c6237f = AbstractC0899k0.f3948a;
        return (String) AbstractC0878d0.m2349G(ExecutorC6236e.f27668c, new ChnLMM$inference$1(multiModal, bitmap, null));
    }
}
