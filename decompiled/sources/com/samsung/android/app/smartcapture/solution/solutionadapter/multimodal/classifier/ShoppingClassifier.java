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
import com.samsung.android.app.smartcapture.solution.model.ObjectCategory;
import com.samsung.android.app.smartcapture.solution.model.ObjectEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.AppClassificationAllowList;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.ClassificationRule;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.ShoppingRule;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.SolutionConfig;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.util.AppClassificationUtil;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7325h0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p500v9.C10736h;
import p545x9.AbstractC11726g0;
import p566xx.AbstractC12165o;
import p566xx.EnumC12164n;
import p566xx.InterfaceC12154d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/ShoppingClassifier;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/Classifier;", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ShoppingClassifier implements Classifier {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f17237c = 0;

    /* JADX INFO: renamed from: a */
    public final SolutionConfig f17238a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f17239b;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/ShoppingClassifier$Companion;", "", "<init>", "()V", "TAG", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public ShoppingClassifier(SolutionConfig configuration) {
        AbstractC6405j.m14278f(configuration, "configuration");
        this.f17238a = configuration;
        Logger.f13199a.getClass();
        this.f17239b = Logger.Companion.m6513b("ShoppingClassifier");
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.Classifier
    /* JADX INFO: renamed from: a */
    public final List mo8109a(Context context, Bitmap bitmap, List collectedOnScreenEntityList, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext) {
        List list;
        LoggerBase loggerBase;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        ArrayList arrayList = new ArrayList();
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
        Map languageSpecificRule = this.f17238a.getScreenClassificationConfig().getClassificationRules().getLanguageSpecificRule();
        ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(listM15712B, 10));
        Iterator it = listM15712B.iterator();
        while (it.hasNext()) {
            String upperCase = ((String) it.next()).toUpperCase(Locale.ROOT);
            AbstractC6405j.m14277e(upperCase, "toUpperCase(...)");
            arrayList3.add(upperCase);
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            ClassificationRule classificationRule = (ClassificationRule) languageSpecificRule.get((String) it2.next());
            if (classificationRule != null) {
                arrayList4.add(classificationRule);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it3 = arrayList4.iterator();
        while (it3.hasNext()) {
            ShoppingRule shopping = ((ClassificationRule) it3.next()).getShopping();
            if (shopping != null) {
                arrayList5.add(shopping);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj2 : collectedOnScreenEntityList) {
            if (obj2 instanceof TextEntity) {
                arrayList6.add(obj2);
            }
        }
        List listM15754p0 = AbstractC7332o.m15754p0(arrayList6, new Comparator() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.ShoppingClassifier$getKeywordRectList$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj3, Object obj4) {
                return AbstractC11726g0.m21021b(Integer.valueOf(((TextEntity) obj3).f16754a.top), Integer.valueOf(((TextEntity) obj4).f16754a.top));
            }
        });
        ArrayList arrayList7 = new ArrayList();
        Iterator it4 = listM15754p0.iterator();
        while (true) {
            boolean zHasNext = it4.hasNext();
            loggerBase = this.f17239b;
            if (!zHasNext) {
                break;
            }
            Object next = it4.next();
            OcrDataUtils ocrDataUtils = OcrDataUtils.f13439a;
            OcrData.BlockInfo blockInfo = ((TextEntity) next).f16756c;
            ocrDataUtils.getClass();
            String strM15727O = AbstractC7332o.m15727O(OcrDataUtils.m6709c(blockInfo), "\n", null, null, new C0255a(26), 30);
            if (!arrayList5.isEmpty()) {
                Iterator it5 = arrayList5.iterator();
                while (it5.hasNext()) {
                    String shoppingKeywords = ((ShoppingRule) it5.next()).getShoppingKeywords();
                    List listM21661P = shoppingKeywords != null ? AbstractC12165o.m21661P(shoppingKeywords, new String[]{"|"}, 6) : null;
                    if (listM21661P == null) {
                        listM21661P = c7339v;
                    }
                    ArrayList<String> arrayList8 = new ArrayList();
                    for (Object obj3 : listM21661P) {
                        if (!AbstractC12165o.m21648C((String) obj3)) {
                            arrayList8.add(obj3);
                        }
                    }
                    if (!arrayList8.isEmpty()) {
                        for (String other : arrayList8) {
                            AbstractC6405j.m14278f(strM15727O, "<this>");
                            AbstractC6405j.m14278f(other, "other");
                            String literal = other.toString();
                            AbstractC6405j.m14278f(literal, "literal");
                            String strQuote = Pattern.quote(literal);
                            AbstractC6405j.m14277e(strQuote, "quote(...)");
                            String pattern = "\\b" + strQuote + "\\b";
                            Set setM15659g = AbstractC7325h0.m15659g(EnumC12164n.IGNORE_CASE);
                            AbstractC6405j.m14278f(pattern, "pattern");
                            Iterator it6 = setM15659g.iterator();
                            int iM21645a = 0;
                            while (it6.hasNext()) {
                                iM21645a |= ((EnumC12164n) ((InterfaceC12154d) it6.next())).m21645a();
                            }
                            Pattern patternCompile = Pattern.compile(pattern, C10736h.m20068b(iM21645a));
                            AbstractC6405j.m14277e(patternCompile, "compile(...)");
                            boolean zFind = patternCompile.matcher(strM15727O).find();
                            if (zFind) {
                                loggerBase.mo6511c(AbstractC2834b.m8493j("SHOPPING found by keyword(", other, ")"), new Object[0]);
                            }
                            if (zFind) {
                                arrayList7.add(next);
                                break;
                            }
                        }
                    }
                }
            }
        }
        ArrayList arrayList9 = new ArrayList(AbstractC7333p.m15774d(arrayList7, 10));
        Iterator it7 = arrayList7.iterator();
        while (it7.hasNext()) {
            arrayList9.add(((TextEntity) it7.next()).f16754a);
        }
        if (arrayList9.isEmpty()) {
            arrayList9 = null;
        }
        if (arrayList9 != null) {
            Iterator it8 = arrayList9.iterator();
            if (!it8.hasNext()) {
                throw new NoSuchElementException();
            }
            int i11 = ((Rect) it8.next()).left;
            while (it8.hasNext()) {
                int i12 = ((Rect) it8.next()).left;
                if (i11 > i12) {
                    i11 = i12;
                }
            }
            Iterator it9 = arrayList9.iterator();
            if (!it9.hasNext()) {
                throw new NoSuchElementException();
            }
            int i13 = ((Rect) it9.next()).top;
            while (it9.hasNext()) {
                int i14 = ((Rect) it9.next()).top;
                if (i13 > i14) {
                    i13 = i14;
                }
            }
            Iterator it10 = arrayList9.iterator();
            if (!it10.hasNext()) {
                throw new NoSuchElementException();
            }
            int i15 = ((Rect) it10.next()).right;
            while (it10.hasNext()) {
                int i16 = ((Rect) it10.next()).right;
                if (i15 < i16) {
                    i15 = i16;
                }
            }
            Iterator it11 = arrayList9.iterator();
            if (!it11.hasNext()) {
                throw new NoSuchElementException();
            }
            int i17 = ((Rect) it11.next()).bottom;
            while (it11.hasNext()) {
                int i18 = ((Rect) it11.next()).bottom;
                if (i17 < i18) {
                    i17 = i18;
                }
            }
            arrayList.add(new MultimodalEntity(new Rect(i11, i13, i15, i17), m8137b(screenAiContext) ? 1.0f : 0.5f, Classification.SHOPPING, false, null, null, 440));
        }
        ArrayList arrayList10 = new ArrayList();
        for (Object obj4 : collectedOnScreenEntityList) {
            if (obj4 instanceof ObjectEntity) {
                arrayList10.add(obj4);
            }
        }
        ArrayList arrayList11 = new ArrayList();
        for (Object obj5 : arrayList10) {
            if (AbstractC7333p.m15780j(ObjectCategory.HOME_GOOD, ObjectCategory.HOME_GOOD_WINE_BOTTLE, ObjectCategory.FASHION_GOOD).contains(((ObjectEntity) obj5).f16702c)) {
                arrayList11.add(obj5);
            }
        }
        ArrayList<ObjectEntity> arrayList12 = !arrayList11.isEmpty() ? arrayList11 : null;
        if (arrayList12 != null) {
            for (ObjectEntity objectEntity : arrayList12) {
                loggerBase.mo6511c("SHOPPING found by object entity", new Object[0]);
                arrayList.add(new MultimodalEntity(objectEntity.f16700a, m8137b(screenAiContext) ? 1.0f : 0.5f, Classification.SHOPPING, false, null, null, 440));
            }
        }
        loggerBase.mo6511c(AbstractC0073a.m164p("shoppingObjectRectList: ", !arrayList.isEmpty()), new Object[0]);
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m8137b(ScreenAiContext screenAiContext) {
        List shopping;
        AppClassificationAllowList appAllowList = this.f17238a.getScreenClassificationConfig().getClassificationRules().getAppAllowList();
        if (appAllowList == null || (shopping = appAllowList.getShopping()) == null) {
            return false;
        }
        AppClassificationUtil.f17471a.getClass();
        return AppClassificationUtil.m8218a(screenAiContext, shopping);
    }
}
