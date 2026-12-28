package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.textextraction.OcrDataUtils;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.model.NamedTextEntity;
import com.samsung.android.app.smartcapture.solution.model.ObjectCategory;
import com.samsung.android.app.smartcapture.solution.model.ObjectEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.ClassificationRule;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.SolutionConfig;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.TransportRule;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.globalpostprocmgr.IGPPDBInterface;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import mu.C7339v;
import p257k3.AbstractC6317a;
import p500v9.C10736h;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12165o;
import p566xx.C12161k;
import p566xx.C12163m;
import p566xx.EnumC12164n;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/TransportClassifier;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/Classifier;", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TransportClassifier implements Classifier {

    /* JADX INFO: renamed from: a */
    public final SolutionConfig f17288a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f17289b;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/TransportClassifier$Companion;", "", "<init>", "()V", "TAG", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public TransportClassifier(SolutionConfig configuration) {
        AbstractC6405j.m14278f(configuration, "configuration");
        this.f17288a = configuration;
        Logger.f13199a.getClass();
        this.f17289b = Logger.Companion.m6513b("TransportClassifier");
    }

    /* JADX WARN: Code duplicated, block: B:240:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:243:0x060f A[LOOP:8: B:241:0x0609->B:243:0x060f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:245:0x0619  */
    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.Classifier
    /* JADX INFO: renamed from: a */
    public final List mo8109a(Context context, Bitmap bitmap, List collectedOnScreenEntityList, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext) {
        boolean z9;
        Object next;
        MultimodalEntity multimodalEntity;
        MultimodalEntity multimodalEntity2;
        ArrayList arrayList;
        float f11;
        Object objM20541a;
        Iterator it;
        Object objM20541a2;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        int i11 = 0;
        LoggerBase loggerBase = this.f17289b;
        loggerBase.mo6511c("=== TransportClassifier Started ===", new Object[0]);
        loggerBase.mo6511c(AbstractC8471a.m17545f(collectedOnScreenEntityList.size(), "Total OnScreenEntities: "), new Object[0]);
        loggerBase.mo6511c("Checking Date for TRANSPORT category", new Object[0]);
        LocalDateTime localDateTimeNow = LocalDateTime.now();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : collectedOnScreenEntityList) {
            if (obj instanceof NamedTextEntity) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (AbstractC6405j.m14274b(((NamedTextEntity) obj2).f16697c.getType(), IGPPDBInterface.IRequestQueue.FIELD_REQUEST_DATETIME)) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            try {
                objM20541a2 = LocalDateTime.parse(((NamedTextEntity) it2.next()).f16697c.getText(), DateTimeFormatter.ISO_OFFSET_DATE_TIME);
            } catch (Throwable th2) {
                objM20541a2 = AbstractC11267qe.m20541a(th2);
            }
            LocalDateTime localDateTime = (LocalDateTime) (objM20541a2 instanceof C6864m ? null : objM20541a2);
            if (localDateTime != null) {
                arrayList4.add(localDateTime);
            }
        }
        if (arrayList4.isEmpty()) {
            z9 = true;
        } else {
            if (!arrayList4.isEmpty()) {
                Iterator it3 = arrayList4.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        if (((LocalDateTime) it3.next()).isAfter(localDateTimeNow)) {
                            z9 = true;
                        }
                    }
                }
            }
            z9 = false;
        }
        boolean z11 = !z9;
        loggerBase.mo6511c("Checking ObjectEntity for TRANSPORT category", new Object[0]);
        ArrayList arrayList5 = new ArrayList();
        for (Object obj3 : collectedOnScreenEntityList) {
            if (obj3 instanceof ObjectEntity) {
                arrayList5.add(obj3);
            }
        }
        loggerBase.mo6511c(AbstractC8471a.m17546g(arrayList5.size(), "Found ", " ObjectEntities"), new Object[0]);
        Iterator it4 = arrayList5.iterator();
        do {
            if (!it4.hasNext()) {
                next = null;
                break;
            }
            next = it4.next();
        } while (((ObjectEntity) next).f16702c != ObjectCategory.TRANSPORT);
        ObjectEntity objectEntity = (ObjectEntity) next;
        if (objectEntity != null) {
            loggerBase.mo6511c(AbstractC6317a.m14164h(objectEntity.f16700a, "TRANSPORT ObjectEntity found at rect: "), new Object[0]);
            multimodalEntity = new MultimodalEntity(objectEntity.f16700a, 0.0f, Classification.TRANSPORT, false, null, null, 442);
        } else {
            multimodalEntity = null;
        }
        if (multimodalEntity != null) {
            loggerBase.mo6511c("=== TRANSPORT DETECTED via ObjectEntity ===", new Object[0]);
            List listM15779i = AbstractC7333p.m15779i(multimodalEntity);
            Iterator it5 = listM15779i.iterator();
            while (it5.hasNext()) {
                ((MultimodalEntity) it5.next()).f16689d = z11;
            }
            return listM15779i;
        }
        loggerBase.mo6511c("No TRANSPORT ObjectEntity found, checking TextEntity", new Object[0]);
        ArrayList arrayList6 = new ArrayList();
        for (Object obj4 : collectedOnScreenEntityList) {
            if (obj4 instanceof TextEntity) {
                arrayList6.add(obj4);
            }
        }
        TextEntity textEntity = (TextEntity) AbstractC7332o.m15722J(arrayList6);
        OcrData ocrData = textEntity != null ? textEntity.f16755b : null;
        C7339v c7339v = C7339v.f30921a;
        if (ocrData != null) {
            ArrayList arrayList7 = new ArrayList();
            for (Object obj5 : collectedOnScreenEntityList) {
                if (obj5 instanceof NamedTextEntity) {
                    arrayList7.add(obj5);
                }
            }
            ArrayList arrayList8 = new ArrayList();
            for (Object obj6 : arrayList7) {
                if (AbstractC6405j.m14274b(((NamedTextEntity) obj6).f16697c.getType(), IGPPDBInterface.IRequestQueue.FIELD_REQUEST_DATETIME)) {
                    arrayList8.add(obj6);
                }
            }
            ArrayList arrayList9 = new ArrayList();
            Iterator it6 = arrayList8.iterator();
            while (it6.hasNext()) {
                try {
                    objM20541a = LocalDateTime.parse(((NamedTextEntity) it6.next()).f16697c.getText(), DateTimeFormatter.ISO_OFFSET_DATE_TIME);
                } catch (Throwable th3) {
                    objM20541a = AbstractC11267qe.m20541a(th3);
                }
                if (objM20541a instanceof C6864m) {
                    objM20541a = null;
                }
                LocalDateTime localDateTime2 = (LocalDateTime) objM20541a;
                if (localDateTime2 != null) {
                    arrayList9.add(localDateTime2);
                }
            }
            boolean zIsEmpty = arrayList9.isEmpty();
            List listM15712B = AbstractC7332o.m15712B(AbstractC7332o.m15744f0(textEntity.f16757d, AbstractC7333p.m15779i(Locale.ENGLISH.getLanguage())));
            ArrayList arrayList10 = new ArrayList();
            Map languageSpecificRule = this.f17288a.getScreenClassificationConfig().getClassificationRules().getLanguageSpecificRule();
            ArrayList arrayList11 = new ArrayList(AbstractC7333p.m15774d(listM15712B, 10));
            Iterator it7 = listM15712B.iterator();
            while (it7.hasNext()) {
                String upperCase = ((String) it7.next()).toUpperCase(Locale.ROOT);
                AbstractC6405j.m14277e(upperCase, "toUpperCase(...)");
                arrayList11.add(upperCase);
            }
            ArrayList arrayList12 = new ArrayList();
            Iterator it8 = arrayList11.iterator();
            while (it8.hasNext()) {
                ClassificationRule classificationRule = (ClassificationRule) languageSpecificRule.get((String) it8.next());
                if (classificationRule != null) {
                    arrayList12.add(classificationRule);
                }
            }
            ArrayList arrayList13 = new ArrayList();
            Iterator it9 = arrayList12.iterator();
            while (it9.hasNext()) {
                TransportRule transport = ((ClassificationRule) it9.next()).getTransport();
                if (transport != null) {
                    arrayList13.add(transport);
                }
            }
            OcrDataUtils ocrDataUtils = OcrDataUtils.f13439a;
            OcrData ocrData2 = textEntity.f16755b;
            ocrDataUtils.getClass();
            Iterator it10 = OcrDataUtils.m6707a(ocrData2).iterator();
            int size = 0;
            boolean z12 = false;
            boolean z13 = false;
            boolean z14 = false;
            while (it10.hasNext()) {
                OcrData.BlockInfo blockInfo = (OcrData.BlockInfo) it10.next();
                OcrDataUtils.f13439a.getClass();
                ArrayList<OcrDataUtils.Sentence> arrayListM6709c = OcrDataUtils.m6709c(blockInfo);
                size = arrayListM6709c.size() + size;
                for (OcrDataUtils.Sentence sentence : arrayListM6709c) {
                    String input = sentence.f13440a;
                    ArrayList arrayList14 = new ArrayList();
                    Iterator it11 = arrayList13.iterator();
                    while (it11.hasNext()) {
                        String str = ((TransportRule) it11.next()).getCom.samsung.android.settings.search.provider.SearchIndexablesContract.RawData.COLUMN_KEYWORDS java.lang.String();
                        List listM21661P = str != null ? AbstractC12165o.m21661P(str, new String[]{"|"}, 6) : null;
                        if (listM21661P == null) {
                            listM21661P = c7339v;
                        }
                        AbstractC7337t.m15788r(arrayList14, listM21661P);
                        zIsEmpty = zIsEmpty;
                        it10 = it10;
                    }
                    boolean z15 = zIsEmpty;
                    Iterator it12 = it10;
                    ArrayList arrayList15 = new ArrayList();
                    Iterator it13 = arrayList14.iterator();
                    while (it13.hasNext()) {
                        Object next2 = it13.next();
                        String literal = (String) next2;
                        Iterator it14 = it13;
                        AbstractC6405j.m14278f(literal, "literal");
                        String strQuote = Pattern.quote(literal);
                        AbstractC6405j.m14277e(strQuote, "quote(...)");
                        String pattern = AbstractC2834b.m8493j("\\b", strQuote, "\\b");
                        EnumC12164n option = EnumC12164n.IGNORE_CASE;
                        int i12 = size;
                        AbstractC6405j.m14278f(pattern, "pattern");
                        AbstractC6405j.m14278f(option, "option");
                        Pattern patternCompile = Pattern.compile(pattern, C10736h.m20068b(option.m21645a()));
                        AbstractC6405j.m14277e(patternCompile, "compile(...)");
                        AbstractC6405j.m14278f(input, "input");
                        if (patternCompile.matcher(input).find()) {
                            arrayList15.add(next2);
                        }
                        it13 = it14;
                        size = i12;
                    }
                    int i13 = size;
                    if (arrayList15.isEmpty()) {
                        arrayList = arrayList15;
                    } else {
                        arrayList = arrayList15;
                        loggerBase.mo6511c(AbstractC2834b.m8492i("Transport keywords found: ", AbstractC7332o.m15727O(arrayList, ArcCommonLog.TAG_COMMA, null, null, null, 62)), new Object[0]);
                    }
                    if (!arrayList.isEmpty()) {
                        z12 = true;
                    }
                    ArrayList arrayList16 = new ArrayList();
                    Iterator it15 = arrayList13.iterator();
                    while (it15.hasNext()) {
                        List regexps = ((TransportRule) it15.next()).getRegexps();
                        if (regexps != null) {
                            arrayList16.add(regexps);
                        }
                    }
                    ArrayList arrayList17 = new ArrayList();
                    Iterator it16 = arrayList16.iterator();
                    while (it16.hasNext()) {
                        AbstractC7337t.m15788r(arrayList17, (List) it16.next());
                    }
                    ArrayList arrayList18 = new ArrayList(AbstractC7333p.m15774d(arrayList17, 10));
                    Iterator it17 = arrayList17.iterator();
                    while (it17.hasNext()) {
                        arrayList18.add(new C12163m((String) it17.next(), EnumC12164n.IGNORE_CASE));
                    }
                    ArrayList arrayList19 = new ArrayList();
                    Iterator it18 = arrayList18.iterator();
                    while (it18.hasNext()) {
                        C12161k c12161kM21641b = ((C12163m) it18.next()).m21641b(input);
                        String strM21637c = c12161kM21641b != null ? c12161kM21641b.m21637c() : null;
                        if (strM21637c != null) {
                            arrayList19.add(strM21637c);
                        }
                    }
                    if (!arrayList19.isEmpty()) {
                        loggerBase.mo6511c("Structural patterns found", new Object[0]);
                    }
                    if (!arrayList19.isEmpty()) {
                        z13 = true;
                    }
                    ArrayList arrayList20 = new ArrayList();
                    Iterator it19 = arrayList13.iterator();
                    while (it19.hasNext()) {
                        String dateRegex = ((TransportRule) it19.next()).getDateRegex();
                        C12163m c12163m = dateRegex != null ? new C12163m(dateRegex, EnumC12164n.IGNORE_CASE) : null;
                        if (c12163m != null) {
                            arrayList20.add(c12163m);
                        }
                    }
                    ArrayList arrayList21 = new ArrayList();
                    for (Object obj7 : arrayList20) {
                        C12161k c12161kM21641b2 = ((C12163m) obj7).m21641b(input);
                        if (c12161kM21641b2 != null && c12161kM21641b2.m21637c().length() > 0) {
                            arrayList21.add(obj7);
                        }
                    }
                    if (arrayList21.size() > 1 || !z15) {
                        z14 = true;
                    }
                    loggerBase.mo6511c("Transport sentence matched: keywords=" + z12 + ", patterns=" + z13 + ", hasDatetime=" + z14, new Object[0]);
                    if (z13 && z12) {
                        f11 = 0.8f;
                    } else if (z14 && z13) {
                        f11 = 0.7f;
                    } else {
                        f11 = (z12 || z13) ? 0.5f : 0.0f;
                    }
                    if (f11 > 0.0f) {
                        arrayList10.add(new Pair(m8140b(sentence.f13441b), Float.valueOf(f11)));
                    }
                    zIsEmpty = z15;
                    it10 = it12;
                    size = i13;
                }
            }
            loggerBase.mo6511c(AbstractC6317a.m14167k("Analyzed ", " sentences, found ", " transport sentences", size, arrayList10.size()), new Object[0]);
            if (arrayList10.isEmpty()) {
                i11 = 0;
                loggerBase.mo6511c("No transport sentences found", new Object[0]);
            } else {
                ArrayList arrayList22 = new ArrayList(AbstractC7333p.m15774d(arrayList10, 10));
                Iterator it20 = arrayList10.iterator();
                while (it20.hasNext()) {
                    arrayList22.add((Rect) ((Pair) it20.next()).f28131a);
                }
                Rect rectM8140b = m8140b(arrayList22);
                Iterator it21 = arrayList10.iterator();
                if (!it21.hasNext()) {
                    throw new NoSuchElementException();
                }
                float fFloatValue = ((Number) ((Pair) it21.next()).f28132b).floatValue();
                while (it21.hasNext()) {
                    fFloatValue = Math.max(fFloatValue, ((Number) ((Pair) it21.next()).f28132b).floatValue());
                }
                loggerBase.mo6511c("TRANSPORT found by TextEntity - " + arrayList10.size() + " matching sentences, combined rect: " + rectM8140b, new Object[0]);
                multimodalEntity2 = fFloatValue > 0.5f ? new MultimodalEntity(rectM8140b, fFloatValue, Classification.TRANSPORT, false, null, null, 440) : new MultimodalEntity(rectM8140b, 0.5f, Classification.TRANSPORT, false, null, null, 440);
                i11 = 0;
            }
            if (multimodalEntity2 != null) {
                loggerBase.mo6511c("=== No TRANSPORT detected ===", new Object[0]);
                return c7339v;
            }
            loggerBase.mo6511c("=== TRANSPORT DETECTED via TextEntity ===", new Object[i11]);
            List listM15779i2 = AbstractC7333p.m15779i(multimodalEntity2);
            it = listM15779i2.iterator();
            while (it.hasNext()) {
                ((MultimodalEntity) it.next()).f16689d = z11;
            }
            return listM15779i2;
        }
        loggerBase.mo6511c("No TextEntity found", new Object[0]);
        multimodalEntity2 = null;
        if (multimodalEntity2 != null) {
            loggerBase.mo6511c("=== No TRANSPORT detected ===", new Object[0]);
            return c7339v;
        }
        loggerBase.mo6511c("=== TRANSPORT DETECTED via TextEntity ===", new Object[i11]);
        List listM15779i3 = AbstractC7333p.m15779i(multimodalEntity2);
        it = listM15779i3.iterator();
        while (it.hasNext()) {
            ((MultimodalEntity) it.next()).f16689d = z11;
        }
        return listM15779i3;
    }

    /* JADX INFO: renamed from: b */
    public final Rect m8140b(List list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("Cannot combine empty rect list");
        }
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = ((Rect) it.next()).left;
        while (it.hasNext()) {
            int i12 = ((Rect) it.next()).left;
            if (i11 > i12) {
                i11 = i12;
            }
        }
        Iterator it2 = list.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        int i13 = ((Rect) it2.next()).top;
        while (it2.hasNext()) {
            int i14 = ((Rect) it2.next()).top;
            if (i13 > i14) {
                i13 = i14;
            }
        }
        Iterator it3 = list.iterator();
        if (!it3.hasNext()) {
            throw new NoSuchElementException();
        }
        int i15 = ((Rect) it3.next()).right;
        while (it3.hasNext()) {
            int i16 = ((Rect) it3.next()).right;
            if (i15 < i16) {
                i15 = i16;
            }
        }
        Iterator it4 = list.iterator();
        if (!it4.hasNext()) {
            throw new NoSuchElementException();
        }
        int i17 = ((Rect) it4.next()).bottom;
        while (it4.hasNext()) {
            int i18 = ((Rect) it4.next()).bottom;
            if (i17 < i18) {
                i17 = i18;
            }
        }
        Rect rect = new Rect(i11, i13, i15, i17);
        this.f17289b.mo6511c("Combined " + list.size() + " rects into: " + rect, new Object[0]);
        return rect;
    }
}
