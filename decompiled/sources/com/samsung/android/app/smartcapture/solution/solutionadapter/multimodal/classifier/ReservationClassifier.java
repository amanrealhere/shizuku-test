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
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.ReservationRule;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.SolutionConfig;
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
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12165o;
import p566xx.C12163m;
import p566xx.EnumC12164n;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/ReservationClassifier;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/Classifier;", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ReservationClassifier implements Classifier {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f17234c = 0;

    /* JADX INFO: renamed from: a */
    public final SolutionConfig f17235a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f17236b;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/ReservationClassifier$Companion;", "", "<init>", "()V", "TAG", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public ReservationClassifier(SolutionConfig configuration) {
        AbstractC6405j.m14278f(configuration, "configuration");
        this.f17235a = configuration;
        Logger.f13199a.getClass();
        this.f17236b = Logger.Companion.m6513b("ReservationClassifier");
    }

    /* JADX INFO: renamed from: b */
    public static boolean m8132b(String str, List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!AbstractC12165o.m21648C((String) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (AbstractC12165o.m21672s(str, (String) it.next(), true)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static List m8133d(List list) {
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
    public static boolean m8134e(List list) {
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
    public static boolean m8135f(String str, List list) {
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
    public final List mo8109a(Context context, Bitmap bitmap, List collectedOnScreenEntityList, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext) {
        List list;
        boolean z9;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        ArrayList arrayList;
        Object objM20541a;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : collectedOnScreenEntityList) {
            if (obj instanceof TextEntity) {
                arrayList2.add(obj);
            }
        }
        TextEntity textEntity = (TextEntity) AbstractC7332o.m15722J(arrayList2);
        C7339v c7339v = C7339v.f30921a;
        if (textEntity == null || (list = textEntity.f16757d) == null) {
            list = c7339v;
        }
        List listM15712B = AbstractC7332o.m15712B(AbstractC7332o.m15744f0(list, AbstractC7333p.m15779i(Locale.ENGLISH.getLanguage())));
        LocalDateTime localDateTimeNow = LocalDateTime.now();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : collectedOnScreenEntityList) {
            if (obj2 instanceof NamedTextEntity) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList3) {
            if (AbstractC6405j.m14274b(((NamedTextEntity) obj3).f16697c.getType(), IGPPDBInterface.IRequestQueue.FIELD_REQUEST_DATETIME)) {
                arrayList4.add(obj3);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it = arrayList4.iterator();
        while (it.hasNext()) {
            try {
                objM20541a = LocalDateTime.parse(((NamedTextEntity) it.next()).f16697c.getText(), DateTimeFormatter.ISO_OFFSET_DATE_TIME);
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
            LocalDateTime localDateTime = (LocalDateTime) (objM20541a instanceof C6864m ? null : objM20541a);
            if (localDateTime != null) {
                arrayList5.add(localDateTime);
            }
        }
        boolean z11 = true;
        if (arrayList5.isEmpty()) {
            z9 = true;
        } else {
            if (!arrayList5.isEmpty()) {
                Iterator it2 = arrayList5.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (((LocalDateTime) it2.next()).isAfter(localDateTimeNow)) {
                            z9 = true;
                        }
                    }
                }
            }
            z9 = false;
        }
        boolean z12 = !z9;
        ArrayList arrayListM8136c = m8136c(listM15712B);
        List listM8133d = m8133d(collectedOnScreenEntityList);
        ArrayList arrayList6 = new ArrayList();
        for (Object obj4 : listM8133d) {
            OcrDataUtils.f13439a.getClass();
            boolean z13 = z11;
            String strM15727O = AbstractC7332o.m15727O(OcrDataUtils.m6709c((OcrData.BlockInfo) obj4), "\n", null, null, new C0255a(25), 30);
            if (arrayListM8136c.isEmpty()) {
                arrayList = arrayListM8136c;
                break;
            }
            Iterator it3 = arrayListM8136c.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    arrayList = arrayListM8136c;
                    break;
                    break;
                }
                ReservationRule reservationRule = (ReservationRule) it3.next();
                String lowerCase = strM15727O.toLowerCase(Locale.ROOT);
                AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
                String negativeReservationRegexPattern = reservationRule.getNegativeReservationRegexPattern();
                arrayList = arrayListM8136c;
                List listM21661P = negativeReservationRegexPattern != null ? AbstractC12165o.m21661P(negativeReservationRegexPattern, new String[]{"|"}, 6) : null;
                if (listM21661P == null) {
                    listM21661P = c7339v;
                }
                if (m8132b(lowerCase, listM21661P)) {
                    arrayList6.add(obj4);
                    break;
                }
                arrayListM8136c = arrayList;
            }
            z11 = z13;
            arrayListM8136c = arrayList;
        }
        ArrayList arrayList7 = new ArrayList(AbstractC7333p.m15774d(arrayList6, 10));
        Iterator it4 = arrayList6.iterator();
        while (it4.hasNext()) {
            arrayList7.add(((OcrData.BlockInfo) it4.next()).getRect());
        }
        if (!arrayList7.isEmpty()) {
            return c7339v;
        }
        ArrayList arrayListM8136c2 = m8136c(listM15712B);
        List listM8133d2 = m8133d(collectedOnScreenEntityList);
        ArrayList arrayList8 = new ArrayList();
        for (Object obj5 : listM8133d2) {
            OcrDataUtils.f13439a.getClass();
            String strM15727O2 = AbstractC7332o.m15727O(OcrDataUtils.m6709c((OcrData.BlockInfo) obj5), "\n", null, null, new C0255a(22), 30);
            if (arrayListM8136c2.isEmpty()) {
                arrayListM8136c2 = arrayListM8136c2;
                break;
            }
            Iterator it5 = arrayListM8136c2.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    arrayListM8136c2 = arrayListM8136c2;
                    break;
                    break;
                }
                ReservationRule reservationRule2 = (ReservationRule) it5.next();
                String lowerCase2 = strM15727O2.toLowerCase(Locale.ROOT);
                AbstractC6405j.m14277e(lowerCase2, "toLowerCase(...)");
                String dateRegex = reservationRule2.getDateRegex();
                List listM15779i = dateRegex != null ? AbstractC7333p.m15779i(new C12163m(dateRegex, EnumC12164n.IGNORE_CASE)) : null;
                if (listM15779i == null) {
                    listM15779i = c7339v;
                }
                if (m8135f(lowerCase2, listM15779i)) {
                    arrayList8.add(obj5);
                    break;
                }
                arrayListM8136c2 = arrayListM8136c2;
            }
            arrayListM8136c2 = arrayListM8136c2;
        }
        ArrayList arrayList9 = new ArrayList(AbstractC7333p.m15774d(arrayList8, 10));
        Iterator it6 = arrayList8.iterator();
        while (it6.hasNext()) {
            arrayList9.add(((OcrData.BlockInfo) it6.next()).getRect());
        }
        ArrayList arrayListM8136c3 = m8136c(listM15712B);
        List listM8133d3 = m8133d(collectedOnScreenEntityList);
        ArrayList arrayList10 = new ArrayList();
        for (Object obj6 : listM8133d3) {
            OcrDataUtils.f13439a.getClass();
            String strM15727O3 = AbstractC7332o.m15727O(OcrDataUtils.m6709c((OcrData.BlockInfo) obj6), "\n", null, null, new C0255a(23), 30);
            if (!arrayListM8136c3.isEmpty()) {
                Iterator it7 = arrayListM8136c3.iterator();
                while (it7.hasNext()) {
                    String regex = ((ReservationRule) it7.next()).getRegex();
                    List listM15779i2 = regex != null ? AbstractC7333p.m15779i(new C12163m(regex, EnumC12164n.IGNORE_CASE)) : null;
                    if (listM15779i2 == null) {
                        listM15779i2 = c7339v;
                    }
                    if (m8135f(strM15727O3, listM15779i2)) {
                        arrayList10.add(obj6);
                        break;
                    }
                }
            }
        }
        ArrayList arrayList11 = new ArrayList(AbstractC7333p.m15774d(arrayList10, 10));
        Iterator it8 = arrayList10.iterator();
        while (it8.hasNext()) {
            arrayList11.add(((OcrData.BlockInfo) it8.next()).getRect());
        }
        ArrayList arrayListM8136c4 = m8136c(listM15712B);
        List listM8133d4 = m8133d(collectedOnScreenEntityList);
        ArrayList arrayList12 = new ArrayList();
        for (Object obj7 : listM8133d4) {
            OcrDataUtils.f13439a.getClass();
            String strM15727O4 = AbstractC7332o.m15727O(OcrDataUtils.m6709c((OcrData.BlockInfo) obj7), "\n", null, null, new C0255a(24), 30);
            if (!arrayListM8136c4.isEmpty()) {
                Iterator it9 = arrayListM8136c4.iterator();
                while (true) {
                    if (it9.hasNext()) {
                        String str = ((ReservationRule) it9.next()).getCom.samsung.android.settings.search.provider.SearchIndexablesContract.RawData.COLUMN_KEYWORDS java.lang.String();
                        List listM21661P2 = str != null ? AbstractC12165o.m21661P(str, new String[]{"|"}, 6) : null;
                        if (listM21661P2 == null) {
                            listM21661P2 = c7339v;
                        }
                        if (m8132b(strM15727O4, listM21661P2)) {
                            arrayList12.add(obj7);
                            break;
                        }
                    }
                }
            }
        }
        ArrayList arrayList13 = new ArrayList(AbstractC7333p.m15774d(arrayList12, 10));
        Iterator it10 = arrayList12.iterator();
        while (it10.hasNext()) {
            arrayList13.add(((OcrData.BlockInfo) it10.next()).getRect());
        }
        this.f17236b.mo6511c("dateRectList: " + (!arrayList9.isEmpty()) + ", textPatternRectList: " + (!arrayList11.isEmpty()) + ", keywordRectList: " + (!arrayList13.isEmpty()), new Object[0]);
        ArrayList arrayList14 = arrayList9.isEmpty() ? arrayList11 : arrayList9;
        if (arrayList14.isEmpty()) {
            arrayList14 = arrayList13;
        }
        Iterator it11 = arrayList14.iterator();
        if (it11.hasNext()) {
            numValueOf = Integer.valueOf(((Rect) it11.next()).left);
            while (it11.hasNext()) {
                Integer numValueOf5 = Integer.valueOf(((Rect) it11.next()).left);
                if (numValueOf.compareTo(numValueOf5) > 0) {
                    numValueOf = numValueOf5;
                }
            }
        } else {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        Iterator it12 = arrayList14.iterator();
        if (it12.hasNext()) {
            numValueOf2 = Integer.valueOf(((Rect) it12.next()).top);
            while (it12.hasNext()) {
                Integer numValueOf6 = Integer.valueOf(((Rect) it12.next()).top);
                if (numValueOf2.compareTo(numValueOf6) > 0) {
                    numValueOf2 = numValueOf6;
                }
            }
        } else {
            numValueOf2 = null;
        }
        int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : 0;
        Iterator it13 = arrayList14.iterator();
        if (it13.hasNext()) {
            numValueOf3 = Integer.valueOf(((Rect) it13.next()).right);
            while (it13.hasNext()) {
                Integer numValueOf7 = Integer.valueOf(((Rect) it13.next()).right);
                if (numValueOf3.compareTo(numValueOf7) < 0) {
                    numValueOf3 = numValueOf7;
                }
            }
        } else {
            numValueOf3 = null;
        }
        int iIntValue3 = numValueOf3 != null ? numValueOf3.intValue() : 0;
        Iterator it14 = arrayList14.iterator();
        if (it14.hasNext()) {
            numValueOf4 = Integer.valueOf(((Rect) it14.next()).bottom);
            while (it14.hasNext()) {
                Integer numValueOf8 = Integer.valueOf(((Rect) it14.next()).bottom);
                if (numValueOf4.compareTo(numValueOf8) < 0) {
                    numValueOf4 = numValueOf8;
                }
            }
        } else {
            numValueOf4 = null;
        }
        Rect rect = new Rect(iIntValue, iIntValue2, iIntValue3, numValueOf4 != null ? numValueOf4.intValue() : 0);
        if ((!arrayList9.isEmpty() || m8134e(collectedOnScreenEntityList)) && !arrayList11.isEmpty()) {
            return AbstractC7333p.m15779i(new MultimodalEntity(rect, 0.8f, Classification.RESERVATION, z12, null, null, 432));
        }
        if ((!arrayList9.isEmpty() || m8134e(collectedOnScreenEntityList)) && !arrayList13.isEmpty()) {
            return AbstractC7333p.m15779i(new MultimodalEntity(rect, 0.5f, Classification.RESERVATION, z12, null, null, 432));
        }
        return (arrayList11.isEmpty() || arrayList13.isEmpty()) ? c7339v : AbstractC7333p.m15779i(new MultimodalEntity(rect, 0.5f, Classification.RESERVATION, z12, null, null, 432));
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList m8136c(List list) {
        Map languageSpecificRule = this.f17235a.getScreenClassificationConfig().getClassificationRules().getLanguageSpecificRule();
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
            ReservationRule reservation = ((ClassificationRule) it3.next()).getReservation();
            if (reservation != null) {
                arrayList3.add(reservation);
            }
        }
        return arrayList3;
    }
}
