package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier;

import ag.C0255a;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.textextraction.OcrDataUtils;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.model.NamedTextEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.ClassificationRule;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.EventRule;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.SolutionConfig;
import com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.FindSemanticTextRect;
import com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.minilm.MiniLmTextEncoder;
import com.samsung.android.sdk.globalpostprocmgr.IGPPDBInterface;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12165o;
import p566xx.C12163m;
import p566xx.EnumC12164n;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/EventClassifier;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/Classifier;", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class EventClassifier implements Classifier {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f17208c = 0;

    /* JADX INFO: renamed from: a */
    public final SolutionConfig f17209a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f17210b;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/EventClassifier$Companion;", "", "<init>", "()V", "TAG", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public EventClassifier(SolutionConfig configuration) {
        AbstractC6405j.m14278f(configuration, "configuration");
        this.f17209a = configuration;
        Logger.f13199a.getClass();
        this.f17210b = Logger.Companion.m6513b("EventClassifier");
    }

    /* JADX INFO: renamed from: d */
    public static List m8116d(List list) {
        List listM6707a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof TextEntity) {
                arrayList.add(obj);
            }
        }
        TextEntity textEntity = (TextEntity) AbstractC7332o.m15722J(arrayList);
        if (textEntity != null) {
            OcrDataUtils ocrDataUtils = OcrDataUtils.f13439a;
            OcrData ocrData = textEntity.f16755b;
            ocrDataUtils.getClass();
            listM6707a = OcrDataUtils.m6707a(ocrData);
        } else {
            listM6707a = null;
        }
        return listM6707a == null ? C7339v.f30921a : listM6707a;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m8117e(List list) {
        Object objM20541a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof NamedTextEntity) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (AbstractC6405j.m14274b(((NamedTextEntity) obj2).f16697c.getType(), IGPPDBInterface.IRequestQueue.FIELD_REQUEST_DATETIME)) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            try {
                objM20541a = LocalDateTime.parse(((NamedTextEntity) it.next()).f16697c.getText(), DateTimeFormatter.ISO_OFFSET_DATE_TIME);
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
            if (objM20541a instanceof C6864m) {
                objM20541a = null;
            }
            LocalDateTime localDateTime = (LocalDateTime) objM20541a;
            if (localDateTime != null) {
                arrayList3.add(localDateTime);
            }
        }
        return !arrayList3.isEmpty();
    }

    /* JADX INFO: renamed from: f */
    public static boolean m8118f(List list) {
        Object objM20541a;
        LocalDateTime localDateTimeNow = LocalDateTime.now();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof NamedTextEntity) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (AbstractC6405j.m14274b(((NamedTextEntity) obj2).f16697c.getType(), IGPPDBInterface.IRequestQueue.FIELD_REQUEST_DATETIME)) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            try {
                objM20541a = LocalDateTime.parse(((NamedTextEntity) it.next()).f16697c.getText(), DateTimeFormatter.ISO_OFFSET_DATE_TIME);
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
            if (objM20541a instanceof C6864m) {
                objM20541a = null;
            }
            LocalDateTime localDateTime = (LocalDateTime) objM20541a;
            if (localDateTime != null) {
                arrayList3.add(localDateTime);
            }
        }
        if (!arrayList3.isEmpty()) {
            if (!arrayList3.isEmpty()) {
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    if (((LocalDateTime) it2.next()).isAfter(localDateTimeNow)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m8119g(String str, List list) {
        if (list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((C12163m) it.next()).m21640a(str)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.Classifier
    /* JADX INFO: renamed from: a */
    public final List mo8109a(Context context, Bitmap bitmap, List collectedOnScreenEntityList, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext) throws Throwable {
        List list;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectedOnScreenEntityList) {
            if (obj instanceof TextEntity) {
                arrayList.add(obj);
            }
        }
        TextEntity textEntity = (TextEntity) AbstractC7332o.m15722J(arrayList);
        C7339v c7339v = C7339v.f30921a;
        if (textEntity == null || (list = textEntity.f16757d) == null) {
            list = c7339v;
        }
        List listM15712B = AbstractC7332o.m15712B(AbstractC7332o.m15744f0(list, AbstractC7333p.m15779i(Locale.ENGLISH.getLanguage())));
        ArrayList arrayListM8121c = m8121c(listM15712B);
        List listM8116d = m8116d(collectedOnScreenEntityList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listM8116d) {
            OcrDataUtils.f13439a.getClass();
            String strM15727O = AbstractC7332o.m15727O(OcrDataUtils.m6709c((OcrData.BlockInfo) obj2), "\n", null, null, new C0255a(17), 30);
            if (!arrayListM8121c.isEmpty()) {
                Iterator it = arrayListM8121c.iterator();
                while (it.hasNext()) {
                    String dateRegex = ((EventRule) it.next()).getDateRegex();
                    List listM15779i = dateRegex != null ? AbstractC7333p.m15779i(new C12163m(dateRegex, EnumC12164n.IGNORE_CASE)) : null;
                    if (listM15779i == null) {
                        listM15779i = c7339v;
                    }
                    if (m8119g(strM15727O, listM15779i)) {
                        arrayList2.add(obj2);
                        break;
                    }
                }
            }
        }
        ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((OcrData.BlockInfo) it2.next()).getRect());
        }
        ArrayList arrayListM8121c2 = m8121c(listM15712B);
        List listM8116d2 = m8116d(collectedOnScreenEntityList);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : listM8116d2) {
            OcrDataUtils.f13439a.getClass();
            String strM15727O2 = AbstractC7332o.m15727O(OcrDataUtils.m6709c((OcrData.BlockInfo) obj3), "\n", null, null, new C0255a(15), 30);
            if (!arrayListM8121c2.isEmpty()) {
                Iterator it3 = arrayListM8121c2.iterator();
                while (it3.hasNext()) {
                    String regex = ((EventRule) it3.next()).getRegex();
                    List listM15779i2 = regex != null ? AbstractC7333p.m15779i(new C12163m(regex, EnumC12164n.IGNORE_CASE)) : null;
                    if (listM15779i2 == null) {
                        listM15779i2 = c7339v;
                    }
                    if (m8119g(strM15727O2, listM15779i2)) {
                        arrayList4.add(obj3);
                        break;
                    }
                }
            }
        }
        ArrayList arrayList5 = new ArrayList(AbstractC7333p.m15774d(arrayList4, 10));
        Iterator it4 = arrayList4.iterator();
        while (it4.hasNext()) {
            arrayList5.add(((OcrData.BlockInfo) it4.next()).getRect());
        }
        ArrayList arrayListM8121c3 = m8121c(listM15712B);
        List listM8116d3 = m8116d(collectedOnScreenEntityList);
        ArrayList arrayList6 = new ArrayList();
        for (Object obj4 : listM8116d3) {
            OcrDataUtils.f13439a.getClass();
            String strM15727O3 = AbstractC7332o.m15727O(OcrDataUtils.m6709c((OcrData.BlockInfo) obj4), "\n", null, null, new C0255a(16), 30);
            if (!arrayListM8121c3.isEmpty()) {
                Iterator it5 = arrayListM8121c3.iterator();
                while (it5.hasNext()) {
                    String patternRegex = ((EventRule) it5.next()).getPatternRegex();
                    List listM15779i3 = patternRegex != null ? AbstractC7333p.m15779i(new C12163m(patternRegex, EnumC12164n.IGNORE_CASE)) : null;
                    if (listM15779i3 == null) {
                        listM15779i3 = c7339v;
                    }
                    if (m8119g(strM15727O3, listM15779i3)) {
                        arrayList6.add(obj4);
                        break;
                    }
                }
            }
        }
        ArrayList arrayList7 = new ArrayList(AbstractC7333p.m15774d(arrayList6, 10));
        Iterator it6 = arrayList6.iterator();
        while (it6.hasNext()) {
            arrayList7.add(((OcrData.BlockInfo) it6.next()).getRect());
        }
        ArrayList arrayListM8121c4 = m8121c(listM15712B);
        List listM8116d4 = m8116d(collectedOnScreenEntityList);
        ArrayList arrayList8 = new ArrayList();
        for (Object obj5 : listM8116d4) {
            OcrDataUtils.f13439a.getClass();
            String strM15727O4 = AbstractC7332o.m15727O(OcrDataUtils.m6709c((OcrData.BlockInfo) obj5), "\n", null, null, new C0255a(14), 30);
            if (!arrayListM8121c4.isEmpty()) {
                Iterator it7 = arrayListM8121c4.iterator();
                while (it7.hasNext()) {
                    String str = ((EventRule) it7.next()).getCom.samsung.android.settings.search.provider.SearchIndexablesContract.RawData.COLUMN_KEYWORDS java.lang.String();
                    List listM21661P = str != null ? AbstractC12165o.m21661P(str, new String[]{"|"}, 6) : null;
                    if (listM21661P == null) {
                        listM21661P = c7339v;
                    }
                    ArrayList arrayList9 = new ArrayList();
                    for (Object obj6 : listM21661P) {
                        if (!AbstractC12165o.m21648C((String) obj6)) {
                            arrayList9.add(obj6);
                        }
                    }
                    if (!arrayList9.isEmpty()) {
                        Iterator it8 = arrayList9.iterator();
                        while (it8.hasNext()) {
                            if (AbstractC12165o.m21672s(strM15727O4, (String) it8.next(), true)) {
                                arrayList8.add(obj5);
                                break;
                            }
                        }
                    }
                }
            }
        }
        ArrayList arrayList10 = new ArrayList(AbstractC7333p.m15774d(arrayList8, 10));
        Iterator it9 = arrayList8.iterator();
        while (it9.hasNext()) {
            arrayList10.add(((OcrData.BlockInfo) it9.next()).getRect());
        }
        this.f17210b.mo6511c("dateRectList: " + (!arrayList3.isEmpty()) + ", textPatternRectList: " + (!arrayList5.isEmpty()) + ", superPatternRectList: " + (!arrayList7.isEmpty()) + ", keywordRectList: " + (!arrayList10.isEmpty()), new Object[0]);
        if ((arrayList3.isEmpty() && !m8117e(collectedOnScreenEntityList)) || arrayList5.isEmpty()) {
            return ((!arrayList3.isEmpty() || m8117e(collectedOnScreenEntityList)) && !arrayList10.isEmpty()) ? AbstractC7333p.m15779i(new MultimodalEntity(m8120b(context, collectedOnScreenEntityList), 0.5f, Classification.EVENT, !m8118f(collectedOnScreenEntityList), null, null, 432)) : c7339v;
        }
        return AbstractC7333p.m15779i(new MultimodalEntity(m8120b(context, collectedOnScreenEntityList), !arrayList7.isEmpty() ? 1.0f : 0.5f, Classification.EVENT, !m8118f(collectedOnScreenEntityList), null, null, 432));
    }

    /* JADX INFO: renamed from: b */
    public final Rect m8120b(Context context, List list) throws Throwable {
        List<OcrData.BlockInfo> blockList;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof TextEntity) {
                arrayList.add(obj);
            }
        }
        TextEntity textEntity = (TextEntity) AbstractC7332o.m15722J(arrayList);
        Rect rect = null;
        Integer numValueOf4 = null;
        rect = null;
        OcrData ocrData = textEntity != null ? textEntity.f16755b : null;
        Rect rectM8085b = new FindSemanticTextRect(new MiniLmTextEncoder(context)).m8085b(ocrData);
        LoggerBase loggerBase = this.f17210b;
        if (rectM8085b != null) {
            loggerBase.m6514d(AbstractC6317a.m14164h(rectM8085b, "semanticRect found. "), new Object[0]);
            return rectM8085b;
        }
        if (ocrData != null && (blockList = ocrData.getBlockList()) != null) {
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(blockList, 10));
            Iterator<T> it = blockList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((OcrData.BlockInfo) it.next()).getRect());
            }
            Iterator it2 = arrayList2.iterator();
            if (it2.hasNext()) {
                numValueOf = Integer.valueOf(((Rect) it2.next()).left);
                while (it2.hasNext()) {
                    Integer numValueOf5 = Integer.valueOf(((Rect) it2.next()).left);
                    if (numValueOf.compareTo(numValueOf5) > 0) {
                        numValueOf = numValueOf5;
                    }
                }
            } else {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
            Iterator it3 = arrayList2.iterator();
            if (it3.hasNext()) {
                numValueOf2 = Integer.valueOf(((Rect) it3.next()).top);
                while (it3.hasNext()) {
                    Integer numValueOf6 = Integer.valueOf(((Rect) it3.next()).top);
                    if (numValueOf2.compareTo(numValueOf6) > 0) {
                        numValueOf2 = numValueOf6;
                    }
                }
            } else {
                numValueOf2 = null;
            }
            int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : 0;
            Iterator it4 = arrayList2.iterator();
            if (it4.hasNext()) {
                numValueOf3 = Integer.valueOf(((Rect) it4.next()).right);
                while (it4.hasNext()) {
                    Integer numValueOf7 = Integer.valueOf(((Rect) it4.next()).right);
                    if (numValueOf3.compareTo(numValueOf7) < 0) {
                        numValueOf3 = numValueOf7;
                    }
                }
            } else {
                numValueOf3 = null;
            }
            int iIntValue3 = numValueOf3 != null ? numValueOf3.intValue() : 0;
            Iterator it5 = arrayList2.iterator();
            if (it5.hasNext()) {
                numValueOf4 = Integer.valueOf(((Rect) it5.next()).bottom);
                while (it5.hasNext()) {
                    Integer numValueOf8 = Integer.valueOf(((Rect) it5.next()).bottom);
                    if (numValueOf4.compareTo(numValueOf8) < 0) {
                        numValueOf4 = numValueOf8;
                    }
                }
            }
            rect = new Rect(iIntValue, iIntValue2, iIntValue3, numValueOf4 != null ? numValueOf4.intValue() : 0);
        }
        if (rect == null) {
            return new Rect();
        }
        loggerBase.m6514d(AbstractC6317a.m14164h(rect, "ocrRect found. "), new Object[0]);
        return rect;
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList m8121c(List list) {
        Map languageSpecificRule = this.f17209a.getScreenClassificationConfig().getClassificationRules().getLanguageSpecificRule();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String upperCase = ((String) it.next()).toUpperCase(Locale.ROOT);
            AbstractC6405j.m14277e(upperCase, "toUpperCase(...)");
            arrayList.add(upperCase);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ClassificationRule classificationRule = (ClassificationRule) languageSpecificRule.get((String) it2.next());
            if (classificationRule != null) {
                arrayList2.add(classificationRule);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            EventRule event = ((ClassificationRule) it3.next()).getEvent();
            if (event != null) {
                arrayList3.add(event);
            }
        }
        return arrayList3;
    }
}
