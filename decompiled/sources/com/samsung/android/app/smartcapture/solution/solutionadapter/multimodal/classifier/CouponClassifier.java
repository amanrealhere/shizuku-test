package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier;

import af.C0254l;
import ag.C0255a;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.room.C0624a0;
import au.C0784d;
import au.EnumC0781a;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.model.BarcodeEntity;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.ClassificationRule;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.CouponRule;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.SolutionConfig;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.model.TextInfo;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.util.TextBlockUtil;
import com.samsung.android.sdk.scs.p071ai.AiServices;
import com.samsung.android.sdk.scs.p071ai.text.entity.BasicEntity;
import com.samsung.android.sdk.scs.p071ai.text.entity.BasicEntityExtractor;
import cu.C3562a;
import cu.C3563b;
import eu.C4300b;
import eu.C4301c;
import eu.C4303e;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p005a4.RunnableC0089a;
import p034bl.C1140a;
import p037bu.AbstractC1204b;
import p248ju.AbstractC6197f;
import p474u9.AbstractC10177l0;
import p500v9.C10736h;
import p530wt.AbstractC11520f;
import p545x9.AbstractC11726g0;
import p562xt.InterfaceC12092a;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p566xx.EnumC12164n;
import p578y9.AbstractC12471je;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/CouponClassifier;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/Classifier;", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CouponClassifier implements Classifier {

    /* JADX INFO: renamed from: d */
    public static final List f17202d;

    /* JADX INFO: renamed from: e */
    public static final EnumSet f17203e;

    /* JADX INFO: renamed from: f */
    public static final EnumSet f17204f;

    /* JADX INFO: renamed from: a */
    public final SolutionConfig f17205a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f17206b;

    /* JADX INFO: renamed from: c */
    public BasicEntityExtractor f17207c;

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/CouponClassifier$Companion;", "", "<init>", "()V", "TAG", "", "LANGUAGES_WITH_NEGATIVE_SCHEME", "", "BASIC_ENTITY_TYPE", "", "Lcom/samsung/android/sdk/scs/ai/text/entity/BasicEntityExtractor$EntityType;", "BASIC_ENTITY_TYPE_EN", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
        f17202d = AbstractC7333p.m15779i("EN");
        BasicEntityExtractor.EntityType entityType = BasicEntityExtractor.EntityType.URL;
        BasicEntityExtractor.EntityType entityType2 = BasicEntityExtractor.EntityType.EMAIL_ADDRESS;
        BasicEntityExtractor.EntityType entityType3 = BasicEntityExtractor.EntityType.DATE_TIME;
        EnumSet enumSetOf = EnumSet.of(entityType, entityType2, entityType3, BasicEntityExtractor.EntityType.PHONE_NUMBER, BasicEntityExtractor.EntityType.MAP_ADDRESS_POI, BasicEntityExtractor.EntityType.MAP_ADDRESS, BasicEntityExtractor.EntityType.DATE_TIME_NUMERAL);
        AbstractC6405j.m14277e(enumSetOf, "of(...)");
        f17203e = enumSetOf;
        EnumSet enumSetOf2 = EnumSet.of(entityType3);
        AbstractC6405j.m14277e(enumSetOf2, "of(...)");
        f17204f = enumSetOf2;
    }

    public CouponClassifier(SolutionConfig configuration) {
        AbstractC6405j.m14278f(configuration, "configuration");
        this.f17205a = configuration;
        Logger.f13199a.getClass();
        this.f17206b = Logger.Companion.m6513b("CouponClassifier");
    }

    /* JADX INFO: renamed from: c */
    public static OcrData m8114c(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof TextEntity) {
                arrayList.add(obj);
            }
        }
        TextEntity textEntity = (TextEntity) AbstractC7332o.m15722J(arrayList);
        if (textEntity != null) {
            return textEntity.f16755b;
        }
        return null;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.Classifier
    /* JADX INFO: renamed from: a */
    public final List mo8109a(Context context, Bitmap bitmap, List collectedOnScreenEntityList, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext) {
        Object next;
        List list;
        CouponRule coupon;
        String negativeBarcodeSchemePattern;
        Context context2 = context;
        AbstractC6405j.m14278f(context2, "context");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectedOnScreenEntityList) {
            if (obj instanceof BarcodeEntity) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            Object next2 = it.next();
            String string = AbstractC12165o.m21669X(((BarcodeEntity) next2).f16650d).toString();
            if (string.length() != 0) {
                Iterator it2 = f17202d.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        String scheme = Uri.parse(string).getScheme();
                        if (scheme != null) {
                            Locale ROOT = Locale.ROOT;
                            AbstractC6405j.m14277e(ROOT, "ROOT");
                            next = scheme.toLowerCase(ROOT);
                            AbstractC6405j.m14277e(next, "toLowerCase(...)");
                        }
                        if (next != null || !AbstractC12165o.m21672s(string, " ", false)) {
                            arrayList2.add(next2);
                            break;
                        }
                        break;
                    }
                    ClassificationRule classificationRule = (ClassificationRule) this.f17205a.getScreenClassificationConfig().getClassificationRules().getLanguageSpecificRule().get((String) it2.next());
                    if (classificationRule != null && (coupon = classificationRule.getCoupon()) != null && (negativeBarcodeSchemePattern = coupon.getNegativeBarcodeSchemePattern()) != null) {
                        EnumC12164n option = EnumC12164n.IGNORE_CASE;
                        AbstractC6405j.m14278f(option, "option");
                        Pattern patternCompile = Pattern.compile(negativeBarcodeSchemePattern, C10736h.m20068b(option.m21645a()));
                        AbstractC6405j.m14277e(patternCompile, "compile(...)");
                        if (patternCompile.matcher(string).find()) {
                            break;
                        }
                    }
                }
            }
        }
        Iterator it3 = arrayList2.iterator();
        if (it3.hasNext()) {
            next = it3.next();
            if (it3.hasNext()) {
                BarcodeEntity barcodeEntity = (BarcodeEntity) next;
                int iHeight = barcodeEntity.f16647a.height() * barcodeEntity.f16647a.width();
                while (true) {
                    Object next3 = it3.next();
                    BarcodeEntity barcodeEntity2 = (BarcodeEntity) next3;
                    int iHeight2 = barcodeEntity2.f16647a.height() * barcodeEntity2.f16647a.width();
                    if (iHeight < iHeight2) {
                        next = next3;
                        iHeight = iHeight2;
                    }
                    if (!it3.hasNext()) {
                        break;
                    }
                    context2 = context;
                }
            }
        }
        BarcodeEntity barcodeEntity3 = (BarcodeEntity) next;
        OcrData ocrDataM8114c = m8114c(screenAiContext.f16480c);
        LoggerBase loggerBase = this.f17206b;
        C7339v c7339v = C7339v.f30921a;
        if (ocrDataM8114c == null && (ocrDataM8114c = m8114c(collectedOnScreenEntityList)) == null) {
            loggerBase.mo6511c("TextEntity not found", new Object[0]);
            return c7339v;
        }
        this.f17207c = AiServices.getBasicEntityExtractor(context2);
        TextBlockUtil.f17474a.getClass();
        ArrayList arrayListM8223a = TextBlockUtil.m8223a(ocrDataM8114c);
        String strM15727O = AbstractC7332o.m15727O(AbstractC7332o.m15754p0(ocrDataM8114c.getBlockList(), new Comparator() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.CouponClassifier$classify$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return AbstractC11726g0.m21021b(Integer.valueOf(((OcrData.BlockInfo) obj2).getRect().top), Integer.valueOf(((OcrData.BlockInfo) obj3).getRect().top));
            }
        }), "\n", null, null, new C0255a(12), 30);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : collectedOnScreenEntityList) {
            if (obj2 instanceof TextEntity) {
                arrayList3.add(obj2);
            }
        }
        TextEntity textEntity = (TextEntity) AbstractC7332o.m15722J(arrayList3);
        if (textEntity == null || (list = textEntity.f16757d) == null) {
            list = c7339v;
        }
        TextInfo textInfo = new TextInfo(strM15727O, arrayListM8223a, AbstractC7332o.m15712B(AbstractC7332o.m15744f0(list, AbstractC7333p.m15779i(Locale.ENGLISH.getLanguage()))));
        Uri uri = screenAiContext.f16479b;
        if (uri == null) {
            uri = Uri.EMPTY;
        }
        Uri uri2 = uri;
        AbstractC6405j.m14275c(uri2);
        C4303e c4303e = new C4303e(new C4300b(new C1140a(textInfo, this, context2, uri2, barcodeEntity3)), new C0254l(7, new C0624a0(5, this)), 0);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        C4303e c4303eM21985c = c4303e.m21985c();
        AbstractC11520f abstractC11520f = AbstractC6197f.f27539a;
        AbstractC1204b.m2909a(abstractC11520f, "scheduler is null");
        C3562a c3562a = new C3562a(1);
        try {
            C4301c c4301c = new C4301c(c3562a);
            try {
                C3563b c3563b = new C3563b(c4301c, 1);
                c4301c.mo10785b(c3563b);
                C0784d c0784d = (C0784d) c3563b.f19398b;
                InterfaceC12092a interfaceC12092aM20732b = abstractC11520f.m20732b(new RunnableC0089a(10, c3563b, c4303eM21985c));
                c0784d.getClass();
                EnumC0781a.m2310b(c0784d, interfaceC12092aM20732b);
                MultimodalEntity multimodalEntity = (MultimodalEntity) c3562a.m10784a();
                if (multimodalEntity != null) {
                    return AbstractC7333p.m15779i(multimodalEntity);
                }
                loggerBase.mo6511c("Coupon not found", new Object[0]);
                return c7339v;
            } catch (NullPointerException e2) {
                throw e2;
            } catch (Throwable th2) {
                AbstractC12471je.m21986a(th2);
                NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
                nullPointerException.initCause(th2);
                throw nullPointerException;
            }
        } catch (NullPointerException e11) {
            throw e11;
        } catch (Throwable th3) {
            AbstractC12471je.m21986a(th3);
            NullPointerException nullPointerException2 = new NullPointerException("subscribeActual failed");
            nullPointerException2.initCause(th3);
            throw nullPointerException2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a5 A[PHI: r10
      0x00a5: PHI (r10v2 java.lang.String) = (r10v1 java.lang.String), (r10v4 java.lang.String) binds: [B:34:0x00ad, B:30:0x00a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: b */
    public final List m8115b(Context context, String input, String str) {
        String str2;
        String str3;
        int size;
        int i11;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Pattern patternCompile = Pattern.compile("\n");
        AbstractC6405j.m14277e(patternCompile, "compile(...)");
        AbstractC6405j.m14278f(input, "input");
        String strReplaceAll = patternCompile.matcher(input).replaceAll(" ");
        AbstractC6405j.m14277e(strReplaceAll, "replaceAll(...)");
        Pattern patternCompile2 = Pattern.compile(" {2,}");
        AbstractC6405j.m14277e(patternCompile2, "compile(...)");
        String strReplaceAll2 = patternCompile2.matcher(strReplaceAll).replaceAll(" ");
        AbstractC6405j.m14277e(strReplaceAll2, "replaceAll(...)");
        String country = Locale.getDefault().getCountry();
        if ("".equals(country)) {
            str2 = "US";
        } else {
            AbstractC6405j.m14275c(country);
            str2 = country;
        }
        Locale locale = Locale.ROOT;
        String upperCase = str.toUpperCase(locale);
        AbstractC6405j.m14277e(upperCase, "toUpperCase(...)");
        int iHashCode = upperCase.hashCode();
        if (iHashCode == 2252) {
            str3 = "FR";
            if (upperCase.equals("FR")) {
                str2 = str3;
            }
        } else if (iHashCode == 2347) {
            str3 = "IT";
            if (upperCase.equals("IT")) {
                str2 = str3;
            }
        } else if (iHashCode != 2359) {
            if (iHashCode != 2404) {
                if (iHashCode == 2564 && upperCase.equals("PT")) {
                    str2 = "BR";
                }
            } else if (upperCase.equals("KO")) {
                str2 = "KR";
            }
        } else if (upperCase.equals("JA")) {
            str2 = "JP";
        }
        String upperCase2 = str2.toUpperCase(locale);
        AbstractC6405j.m14277e(upperCase2, "toUpperCase(...)");
        int iHashCode2 = upperCase2.hashCode();
        LoggerBase loggerBase = this.f17206b;
        if (iHashCode2 == 2332 ? upperCase2.equals("IE") : iHashCode2 == 2341 ? upperCase2.equals("IN") : iHashCode2 == 2508 && upperCase2.equals("NZ")) {
            loggerBase.m6514d("BEE Date Mapping Mapping to GB for the country -->".concat(str2), new Object[0]);
            str2 = "GB";
        }
        BasicEntityExtractor basicEntityExtractor = this.f17207c;
        List<BasicEntity> listExtract = basicEntityExtractor != null ? basicEntityExtractor.extract(strReplaceAll2, str, str2, f17203e) : null;
        ArrayList arrayList = new ArrayList();
        if (str.equalsIgnoreCase("en")) {
            if (listExtract == null) {
            }
            loggerBase.m6514d(AbstractC10177l0.m19438d(System.currentTimeMillis() - jCurrentTimeMillis, "extractBeeResults - time taken : ", " ms "), new Object[0]);
            return listExtract;
        }
        BasicEntityExtractor basicEntityExtractor2 = this.f17207c;
        List<BasicEntity> listExtract2 = basicEntityExtractor2 != null ? basicEntityExtractor2.extract(strReplaceAll2, "en", country, f17204f) : null;
        int size2 = listExtract != null ? listExtract.size() : 0;
        if (listExtract2 != null) {
            size = listExtract2.size();
            i11 = 0;
        } else {
            size = 0;
            i11 = 0;
        }
        int i12 = i11;
        while (listExtract != null && listExtract2 != null && i11 < size2 && i12 < size) {
            int startIndex = listExtract.get(i11).getStartIndex();
            int startIndex2 = listExtract2.get(i12).getStartIndex();
            if (startIndex < startIndex2) {
                arrayList.add(listExtract.get(i11));
            } else {
                if (startIndex2 < startIndex) {
                    arrayList.add(listExtract2.get(i12));
                } else if (listExtract.get(i11).getType() == BasicEntityExtractor.EntityType.DATE_TIME) {
                    int i13 = startIndex2 - 30;
                    if (i13 <= 0) {
                        i13 = 0;
                    }
                    int endIndex = listExtract2.get(i12).getEndIndex() + 30;
                    int length = strReplaceAll2.length();
                    if (endIndex > length) {
                        endIndex = length;
                    }
                    LanguageDetectionUtil languageDetectionUtil = LanguageDetectionUtil.f17211a;
                    String strSubstring = strReplaceAll2.substring(i13, endIndex);
                    AbstractC6405j.m14277e(strSubstring, "substring(...)");
                    languageDetectionUtil.getClass();
                    if (!AbstractC12172v.m21687h((String) AbstractC7332o.m15722J(LanguageDetectionUtil.m8122a(context, strSubstring)), "en", true) || listExtract.get(i11).getEndIndex() > listExtract2.get(i12).getEndIndex()) {
                        arrayList.add(listExtract.get(i11));
                    } else {
                        arrayList.add(listExtract2.get(i12));
                    }
                    i11++;
                } else {
                    arrayList.add(listExtract2.get(i12));
                    i12++;
                    arrayList.add(listExtract.get(i11));
                }
                i12++;
            }
            i11++;
        }
        while (listExtract != null && i11 < size2) {
            arrayList.add(listExtract.get(i11));
            i11++;
        }
        while (listExtract2 != null && i12 < size) {
            arrayList.add(listExtract2.get(i12));
            i12++;
        }
        listExtract = arrayList;
        loggerBase.m6514d(AbstractC10177l0.m19438d(System.currentTimeMillis() - jCurrentTimeMillis, "extractBeeResults - time taken : ", " ms "), new Object[0]);
        return listExtract;
    }
}
