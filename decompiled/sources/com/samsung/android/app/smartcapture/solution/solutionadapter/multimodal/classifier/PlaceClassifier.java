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
import com.samsung.android.app.smartcapture.solution.model.ObjectCategory;
import com.samsung.android.app.smartcapture.solution.model.ObjectEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.AppClassificationAllowList;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.ClassificationRule;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.LocationRule;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.SolutionConfig;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.util.AppClassificationUtil;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7325h0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p500v9.C10736h;
import p545x9.AbstractC11726g0;
import p566xx.AbstractC12165o;
import p566xx.EnumC12164n;
import p566xx.InterfaceC12154d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/PlaceClassifier;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/Classifier;", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PlaceClassifier implements Classifier {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f17231c = 0;

    /* JADX INFO: renamed from: a */
    public final SolutionConfig f17232a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f17233b;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/PlaceClassifier$Companion;", "", "<init>", "()V", "TAG", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public PlaceClassifier(SolutionConfig configuration) {
        AbstractC6405j.m14278f(configuration, "configuration");
        this.f17232a = configuration;
        Logger.f13199a.getClass();
        this.f17233b = Logger.Companion.m6513b("PlaceClassifier");
    }

    /* JADX WARN: Code duplicated, block: B:80:0x01b7  */
    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.Classifier
    /* JADX INFO: renamed from: a */
    public final List mo8109a(Context context, Bitmap bitmap, List collectedOnScreenEntityList, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext) {
        List list;
        boolean zFind;
        boolean z9;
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
        ArrayList arrayListM8130c = m8130c(listM15712B);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : collectedOnScreenEntityList) {
            if (obj2 instanceof ObjectEntity) {
                arrayList2.add(obj2);
            }
        }
        ArrayList<ObjectEntity> arrayList3 = new ArrayList();
        for (Object obj3 : arrayList2) {
            if (AbstractC7333p.m15779i(ObjectCategory.PLACE).contains(((ObjectEntity) obj3).f16702c)) {
                arrayList3.add(obj3);
            }
        }
        if (arrayList3.isEmpty()) {
            arrayList3 = null;
        }
        LoggerBase loggerBase = this.f17233b;
        if (arrayList3 != null) {
            ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(arrayList3, 10));
            for (ObjectEntity objectEntity : arrayList3) {
                loggerBase.mo6511c("PLACE found by object entity", new Object[0]);
                arrayList4.add(new MultimodalEntity(objectEntity.f16700a, m8131d(screenAiContext) ? 1.0f : 0.8f, Classification.PLACE, false, null, null, 440));
            }
            return arrayList4;
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj4 : collectedOnScreenEntityList) {
            if (obj4 instanceof NamedTextEntity) {
                arrayList5.add(obj4);
            }
        }
        ArrayList<NamedTextEntity> arrayList6 = new ArrayList();
        for (Object obj5 : arrayList5) {
            if (AbstractC6405j.m14274b(((NamedTextEntity) obj5).f16697c.getType(), "address")) {
                arrayList6.add(obj5);
            }
        }
        if (arrayList6.isEmpty()) {
            arrayList6 = null;
        }
        if (arrayList6 != null) {
            ArrayList arrayList7 = new ArrayList(AbstractC7333p.m15774d(arrayList6, 10));
            for (NamedTextEntity namedTextEntity : arrayList6) {
                String string = AbstractC12165o.m21669X(namedTextEntity.f16697c.getText()).toString();
                int size = AbstractC12165o.m21661P(string, new String[]{" "}, 6).size();
                loggerBase.mo6511c("PLACE found by named text entity", new Object[0]);
                boolean z11 = true;
                if (size != 1) {
                    if (size >= 3) {
                        z11 = false;
                    } else {
                        if (arrayListM8130c.isEmpty()) {
                            z9 = false;
                            break;
                        }
                        Iterator it = arrayListM8130c.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z9 = false;
                                break;
                            }
                            String invalidPoiPattern = ((LocationRule) it.next()).getInvalidPoiPattern();
                            if (invalidPoiPattern != null) {
                                Pattern patternCompile = Pattern.compile(invalidPoiPattern);
                                AbstractC6405j.m14277e(patternCompile, "compile(...)");
                                zFind = patternCompile.matcher(string).find();
                            } else {
                                zFind = false;
                            }
                            if (zFind) {
                                z9 = true;
                                break;
                            }
                        }
                        if (!z9) {
                            z11 = false;
                        }
                    }
                }
                Rect rect = namedTextEntity.f16695a;
                Classification classification = Classification.PLACE;
                arrayList7.add(new MultimodalEntity(rect, m8131d(screenAiContext) ? 1.0f : z11 ? 0.5f : 0.8f, classification, false, null, null, 440));
            }
            return arrayList7;
        }
        ArrayList<LocationRule> arrayListM8130c2 = m8130c(listM15712B);
        ArrayList arrayList8 = new ArrayList();
        for (Object obj6 : collectedOnScreenEntityList) {
            if (obj6 instanceof TextEntity) {
                arrayList8.add(obj6);
            }
        }
        List listM15754p0 = AbstractC7332o.m15754p0(arrayList8, new Comparator() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.PlaceClassifier$getKeywordsRectList$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj7, Object obj8) {
                return AbstractC11726g0.m21021b(Integer.valueOf(((TextEntity) obj7).f16754a.top), Integer.valueOf(((TextEntity) obj8).f16754a.top));
            }
        });
        ArrayList arrayList9 = new ArrayList();
        for (Object obj7 : listM15754p0) {
            OcrDataUtils ocrDataUtils = OcrDataUtils.f13439a;
            OcrData.BlockInfo blockInfo = ((TextEntity) obj7).f16756c;
            ocrDataUtils.getClass();
            String strM15727O = AbstractC7332o.m15727O(OcrDataUtils.m6709c(blockInfo), "\n", null, null, new C0255a(21), 30);
            if (!arrayListM8130c2.isEmpty()) {
                for (LocationRule locationRule : arrayListM8130c2) {
                    String directionWords = locationRule.getDirectionWords();
                    List listM21661P = directionWords != null ? AbstractC12165o.m21661P(directionWords, new String[]{"|"}, 6) : null;
                    if (listM21661P == null) {
                        listM21661P = c7339v;
                    }
                    if (!m8129b(strM15727O, listM21661P)) {
                        String placeKeywords = locationRule.getPlaceKeywords();
                        List listM21661P2 = placeKeywords != null ? AbstractC12165o.m21661P(placeKeywords, new String[]{"|"}, 6) : null;
                        if (listM21661P2 == null) {
                            listM21661P2 = c7339v;
                        }
                        if (m8129b(strM15727O, listM21661P2)) {
                        }
                    }
                    arrayList9.add(obj7);
                }
            }
        }
        ArrayList arrayList10 = new ArrayList(AbstractC7333p.m15774d(arrayList9, 10));
        Iterator it2 = arrayList9.iterator();
        while (it2.hasNext()) {
            arrayList10.add(((TextEntity) it2.next()).f16754a);
        }
        ArrayList arrayList11 = new ArrayList(AbstractC7333p.m15774d(arrayList10, 10));
        Iterator it3 = arrayList10.iterator();
        while (it3.hasNext()) {
            arrayList11.add(new MultimodalEntity((Rect) it3.next(), m8131d(screenAiContext) ? 1.0f : 0.5f, Classification.PLACE, false, null, null, 440));
        }
        return arrayList11;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m8129b(String str, List list) {
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : list) {
            if (!AbstractC12165o.m21648C((String) obj)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            for (String other : arrayList) {
                AbstractC6405j.m14278f(str, "<this>");
                AbstractC6405j.m14278f(other, "other");
                String literal = other.toString();
                AbstractC6405j.m14278f(literal, "literal");
                String strQuote = Pattern.quote(literal);
                AbstractC6405j.m14277e(strQuote, "quote(...)");
                String pattern = "\\b" + strQuote + "\\b";
                Set setM15659g = AbstractC7325h0.m15659g(EnumC12164n.IGNORE_CASE);
                AbstractC6405j.m14278f(pattern, "pattern");
                Iterator it = setM15659g.iterator();
                int iM21645a = 0;
                while (it.hasNext()) {
                    iM21645a |= ((EnumC12164n) ((InterfaceC12154d) it.next())).m21645a();
                }
                Pattern patternCompile = Pattern.compile(pattern, C10736h.m20068b(iM21645a));
                AbstractC6405j.m14277e(patternCompile, "compile(...)");
                boolean zFind = patternCompile.matcher(str).find();
                if (zFind) {
                    this.f17233b.mo6511c(AbstractC2834b.m8493j("PLACE found by keyword(", other, ")"), new Object[0]);
                }
                if (zFind) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList m8130c(List list) {
        Map languageSpecificRule = this.f17232a.getScreenClassificationConfig().getClassificationRules().getLanguageSpecificRule();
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
            LocationRule location = ((ClassificationRule) it3.next()).getLocation();
            if (location != null) {
                arrayList3.add(location);
            }
        }
        return arrayList3;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m8131d(ScreenAiContext screenAiContext) {
        List location;
        AppClassificationAllowList appAllowList = this.f17232a.getScreenClassificationConfig().getClassificationRules().getAppAllowList();
        if (appAllowList == null || (location = appAllowList.getLocation()) == null) {
            return false;
        }
        AppClassificationUtil.f17471a.getClass();
        return AppClassificationUtil.m8218a(screenAiContext, location);
    }
}
