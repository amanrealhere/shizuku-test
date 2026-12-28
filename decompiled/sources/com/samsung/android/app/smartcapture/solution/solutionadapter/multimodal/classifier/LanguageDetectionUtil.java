package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier;

import android.content.Context;
import android.icu.util.ULocale;
import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.view.textclassifier.TextLanguage;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p200hv.C5478g;
import p200hv.C5479h;
import p522w9.AbstractC11346v1;
import p545x9.AbstractC11726g0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/LanguageDetectionUtil;", "", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class LanguageDetectionUtil {

    /* JADX INFO: renamed from: a */
    public static final LanguageDetectionUtil f17211a = new LanguageDetectionUtil();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f17212b;

    static {
        Logger.f13199a.getClass();
        f17212b = Logger.Companion.m6513b("LanguageDetectionUtil");
    }

    private LanguageDetectionUtil() {
    }

    /* JADX INFO: renamed from: a */
    public static List m8122a(Context context, String str) {
        TextClassifier textClassifier;
        AbstractC6405j.m14278f(context, "context");
        Object systemService = context.getSystemService("textclassification");
        ArrayList arrayList = null;
        TextClassificationManager textClassificationManager = systemService instanceof TextClassificationManager ? (TextClassificationManager) systemService : null;
        TextLanguage.Request requestBuild = new TextLanguage.Request.Builder(str).build();
        AbstractC6405j.m14277e(requestBuild, "build(...)");
        TextLanguage textLanguageDetectLanguage = (textClassificationManager == null || (textClassifier = textClassificationManager.getTextClassifier()) == null) ? null : textClassifier.detectLanguage(requestBuild);
        LoggerBase loggerBase = f17212b;
        if (textLanguageDetectLanguage != null && textLanguageDetectLanguage.getLocaleHypothesisCount() == 0) {
            loggerBase.mo6509a("detectLanguage: localeHypothesisCount is 0", new Object[0]);
            String language = Locale.getDefault().getLanguage();
            loggerBase.mo6511c(AbstractC2834b.m8492i("detectLanguage returns ", language), new Object[0]);
            return AbstractC7333p.m15779i(language);
        }
        if (textLanguageDetectLanguage != null) {
            f17211a.getClass();
            C5479h c5479hM20600g = AbstractC11346v1.m20600g(0, textLanguageDetectLanguage.getLocaleHypothesisCount());
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(c5479hM20600g, 10));
            C5478g it = c5479hM20600g.iterator();
            while (it.f25227c) {
                ULocale locale = textLanguageDetectLanguage.getLocale(it.nextInt());
                AbstractC6405j.m14277e(locale, "getLocale(...)");
                String string = locale.toString();
                int iHashCode = string.hashCode();
                arrayList2.add(new Pair(locale, Float.valueOf((iHashCode == 3383 ? !string.equals("ja") : !(iHashCode == 3428 && string.equals("ko"))) ? textLanguageDetectLanguage.getConfidenceScore(locale) : textLanguageDetectLanguage.getConfidenceScore(locale) * 5.0f)));
            }
            List listM15754p0 = AbstractC7332o.m15754p0(arrayList2, new Comparator() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.LanguageDetectionUtil$getHypothesisLanguageByConfidence$$inlined$sortedByDescending$1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return AbstractC11726g0.m21021b((Float) ((Pair) obj2).f28132b, (Float) ((Pair) obj).f28132b);
                }
            });
            arrayList = new ArrayList(AbstractC7333p.m15774d(listM15754p0, 10));
            Iterator it2 = listM15754p0.iterator();
            while (it2.hasNext()) {
                arrayList.add(((ULocale) ((Pair) it2.next()).f28131a).toString());
            }
        }
        loggerBase.mo6511c("detectLanguage: " + arrayList, new Object[0]);
        return arrayList == null ? AbstractC7333p.m15779i(Locale.getDefault().getLanguage()) : arrayList;
    }
}
