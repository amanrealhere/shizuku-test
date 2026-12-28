package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.offerdetails;

import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.CouponRule;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import mu.AbstractC7315c0;
import p020av.InterfaceC0796l;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/offerdetails/OfferDetailsParserLatin;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/offerdetails/OfferDetailsParser;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class OfferDetailsParserLatin implements OfferDetailsParser {

    /* JADX INFO: renamed from: a */
    public final String f17375a;

    /* JADX INFO: renamed from: b */
    public final String f17376b;

    /* JADX INFO: renamed from: c */
    public final String f17377c;

    /* JADX INFO: renamed from: d */
    public final String f17378d;

    /* JADX INFO: renamed from: e */
    public final String f17379e;

    /* JADX INFO: renamed from: f */
    public final String f17380f;

    /* JADX INFO: renamed from: g */
    public final String f17381g;

    /* JADX INFO: renamed from: h */
    public final String f17382h;

    /* JADX INFO: renamed from: i */
    public final String f17383i;

    /* JADX INFO: renamed from: j */
    public final String f17384j;

    /* JADX INFO: renamed from: k */
    public final String f17385k;

    /* JADX INFO: renamed from: l */
    public final String f17386l;

    /* JADX INFO: renamed from: m */
    public final String f17387m;

    /* JADX INFO: renamed from: n */
    public final String f17388n;

    /* JADX INFO: renamed from: o */
    public final String f17389o;

    /* JADX INFO: renamed from: p */
    public final String f17390p;

    /* JADX INFO: renamed from: q */
    public final String f17391q;

    /* JADX INFO: renamed from: r */
    public final String f17392r;

    public OfferDetailsParserLatin(CouponRule couponRule) {
        this.f17375a = couponRule != null ? couponRule.getOfferPatternPlus() : null;
        this.f17376b = couponRule != null ? couponRule.getOfferPatternPlusRs() : null;
        this.f17377c = couponRule != null ? couponRule.getOfferPatternPlusBonus() : null;
        this.f17378d = couponRule != null ? couponRule.getOfferPatternCodeCB() : null;
        this.f17379e = couponRule != null ? couponRule.getOfferPatternCodePercent() : null;
        this.f17380f = couponRule != null ? couponRule.getOfferPatternSave() : null;
        this.f17381g = couponRule != null ? couponRule.getOfferPatternUpto() : null;
        this.f17382h = couponRule != null ? couponRule.getOfferPatternBuyGet() : null;
        this.f17383i = couponRule != null ? couponRule.getOfferPatternBuyGet2() : null;
        this.f17384j = couponRule != null ? couponRule.getOfferPatternVoucher() : null;
        this.f17385k = couponRule != null ? couponRule.getOfferPatternInterest() : null;
        this.f17386l = couponRule != null ? couponRule.getOfferPatternFlat() : null;
        this.f17387m = couponRule != null ? couponRule.getOfferPatternPrice() : null;
        this.f17388n = couponRule != null ? couponRule.getOfferPatternAtTheRate() : null;
        this.f17389o = couponRule != null ? couponRule.getOfferPatternNonKeywordHyphen() : null;
        this.f17390p = couponRule != null ? couponRule.getOfferPatternBigBazaar() : null;
        this.f17391q = couponRule != null ? couponRule.getOfferPatternHotelFree() : null;
        this.f17392r = couponRule != null ? couponRule.getOfferPatternFreeGetWith() : null;
    }

    /* JADX INFO: renamed from: b */
    public static final ArrayList m8182b(OfferDetailsParserLatin offerDetailsParserLatin, String str, String str2, String str3, int i11) {
        offerDetailsParserLatin.getClass();
        ArrayList arrayList = new ArrayList();
        Pattern patternCompile = str2 != null ? Pattern.compile(str2, 2) : null;
        Matcher matcher = patternCompile != null ? patternCompile.matcher(str) : null;
        while (matcher != null && matcher.find()) {
            Log.m6501a("OfferDetailsParserEN", "Extracted offerDetails  " + str3);
            String strGroup = matcher.group(i11);
            if (strGroup != null) {
                if (AbstractC12165o.m21648C(strGroup)) {
                    strGroup = null;
                }
                if (strGroup != null) {
                    arrayList.add(strGroup);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static final ArrayList m8183c(OfferDetailsParserLatin offerDetailsParserLatin, String str, String str2, String str3, int i11) {
        offerDetailsParserLatin.getClass();
        ArrayList arrayList = new ArrayList();
        Pattern patternCompile = str2 != null ? Pattern.compile(str2, 2) : null;
        Matcher matcher = patternCompile != null ? patternCompile.matcher(str) : null;
        while (matcher != null && matcher.find()) {
            String strGroup = matcher.group(i11);
            int length = (strGroup != null ? strGroup.length() : 0) - 1;
            while (length >= 0 && length == 32) {
                length--;
            }
            if (length >= 0 && strGroup != null && strGroup.charAt(length) != '&' && strGroup.charAt(length) != '-' && strGroup.charAt(length) != '+') {
                Log.m6501a("OfferDetailsParserEN", "Extracted offerDetails " + str3 + " ");
                arrayList.add(strGroup);
            }
        }
        return arrayList;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.offerdetails.OfferDetailsParser
    /* JADX INFO: renamed from: a */
    public final List mo8172a(String msg) {
        AbstractC6405j.m14278f(msg, "msg");
        String strM21691l = AbstractC12172v.m21691l(msg, "\n", " ", false);
        Pattern patternCompile = Pattern.compile(" {2,}");
        AbstractC6405j.m14277e(patternCompile, "compile(...)");
        AbstractC6405j.m14277e(patternCompile.matcher(strM21691l).replaceAll(" "), "replaceAll(...)");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        Pair[] pairArr = {new Pair("PATTERNPLUS", new Pair(getF17375a(), new OfferDetailsParserLatin$parseOfferDetail$patternMap$1(4, 0, OfferDetailsParserLatin.class, this, "preProcessMatchAndAddOperation", "preProcessMatchAndAddOperation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ljava/util/List;"))), new Pair("PATTERNPLUSBONUS", new Pair(getF17377c(), new OfferDetailsParserLatin$parseOfferDetail$patternMap$2(4, 0, OfferDetailsParserLatin.class, this, "defaultMatchAndAddOperation", "defaultMatchAndAddOperation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ljava/util/List;"))), new Pair("PATTERNPLUSRS", new Pair(getF17376b(), new OfferDetailsParserLatin$parseOfferDetail$patternMap$3(4, 0, OfferDetailsParserLatin.class, this, "preProcessMatchAndAddOperation", "preProcessMatchAndAddOperation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ljava/util/List;"))), new Pair("PATTERNCODECB", new Pair(getF17378d(), new OfferDetailsParserLatin$parseOfferDetail$patternMap$4(4, 0, OfferDetailsParserLatin.class, this, "defaultMatchAndAddOperation", "defaultMatchAndAddOperation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ljava/util/List;"))), new Pair("PATTERNCODEPERCENT", new Pair(getF17379e(), new OfferDetailsParserLatin$parseOfferDetail$patternMap$5(4, 0, OfferDetailsParserLatin.class, this, "defaultMatchAndAddOperation", "defaultMatchAndAddOperation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ljava/util/List;"))), new Pair("PATTERNSAVE", new Pair(getF17380f(), new OfferDetailsParserLatin$parseOfferDetail$patternMap$6(4, 0, OfferDetailsParserLatin.class, this, "defaultMatchAndAddOperation", "defaultMatchAndAddOperation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ljava/util/List;"))), new Pair("PATTERNUPTO", new Pair(getF17381g(), new OfferDetailsParserLatin$parseOfferDetail$patternMap$7(4, 0, OfferDetailsParserLatin.class, this, "defaultMatchAndAddOperation", "defaultMatchAndAddOperation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ljava/util/List;"))), new Pair("PATTERNBUYGET", new Pair(getF17382h(), new OfferDetailsParserLatin$parseOfferDetail$patternMap$8(4, 0, OfferDetailsParserLatin.class, this, "defaultMatchAndAddOperation", "defaultMatchAndAddOperation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ljava/util/List;"))), new Pair("PATTERNBUYGET2", new Pair(getF17383i(), new OfferDetailsParserLatin$parseOfferDetail$patternMap$9(4, 0, OfferDetailsParserLatin.class, this, "defaultMatchAndAddOperation", "defaultMatchAndAddOperation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ljava/util/List;"))), new Pair("PATTERNVOUCHER", new Pair(getF17384j(), new OfferDetailsParserLatin$parseOfferDetail$patternMap$10(4, 0, OfferDetailsParserLatin.class, this, "defaultMatchAndAddOperation", "defaultMatchAndAddOperation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ljava/util/List;"))), new Pair("PATTERNINTEREST", new Pair(this.f17385k, new OfferDetailsParserLatin$parseOfferDetail$patternMap$11(4, 0, OfferDetailsParserLatin.class, this, "defaultMatchAndAddOperation", "defaultMatchAndAddOperation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ljava/util/List;"))), new Pair("PATTERNFLAT", new Pair(getF17386l(), new OfferDetailsParserLatin$parseOfferDetail$patternMap$12(4, 0, OfferDetailsParserLatin.class, this, "defaultMatchAndAddOperation", "defaultMatchAndAddOperation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ljava/util/List;"))), new Pair("PATTERNPRICE", new Pair(getF17387m(), new OfferDetailsParserLatin$parseOfferDetail$patternMap$13(4, 0, OfferDetailsParserLatin.class, this, "defaultMatchAndAddOperation", "defaultMatchAndAddOperation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ljava/util/List;"))), new Pair("PATTERNATTHERATE", new Pair(this.f17388n, new OfferDetailsParserLatin$parseOfferDetail$patternMap$14(4, 0, OfferDetailsParserLatin.class, this, "defaultMatchAndAddOperation", "defaultMatchAndAddOperation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ljava/util/List;"))), new Pair("NONKEYWORDHYPHEN", new Pair(this.f17389o, new OfferDetailsParserLatin$parseOfferDetail$patternMap$15(4, 0, OfferDetailsParserLatin.class, this, "defaultMatchAndAddOperation", "defaultMatchAndAddOperation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ljava/util/List;"))), new Pair("BIGBAZAAR", new Pair(this.f17390p, new OfferDetailsParserLatin$parseOfferDetail$patternMap$16(4, 0, OfferDetailsParserLatin.class, this, "defaultMatchAndAddOperation", "defaultMatchAndAddOperation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ljava/util/List;"))), new Pair("HOTELFREE", new Pair(this.f17391q, new OfferDetailsParserLatin$parseOfferDetail$patternMap$17(4, 0, OfferDetailsParserLatin.class, this, "defaultMatchAndAddOperation", "defaultMatchAndAddOperation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ljava/util/List;"))), new Pair("PATTERNFREEGETWITH", new Pair(this.f17392r, new OfferDetailsParserLatin$parseOfferDetail$patternMap$18(4, 0, OfferDetailsParserLatin.class, this, "defaultMatchAndAddOperation", "defaultMatchAndAddOperation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ljava/util/List;"))), new Pair("MCOffer", new Pair(mo8185e(), new OfferDetailsParserLatin$parseOfferDetail$patternMap$19(4, 0, OfferDetailsParserLatin.class, this, "defaultMatchAndAddOperation", "defaultMatchAndAddOperation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ljava/util/List;"))), new Pair("DESCONTODE", new Pair(mo8184d(), new OfferDetailsParserLatin$parseOfferDetail$patternMap$20(4, 0, OfferDetailsParserLatin.class, this, "defaultMatchAndAddOperation", "defaultMatchAndAddOperation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ljava/util/List;")))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC7315c0.m15647a(20));
        AbstractC7313b0.m15642i(linkedHashMap, pairArr);
        List list = arrayList;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            list = AbstractC6405j.m14274b(str, "BIGBAZAAR") ? (List) ((InterfaceC0796l) ((Pair) entry.getValue()).f28132b).mo373f(msg, ((Pair) entry.getValue()).f28131a, entry.getKey(), 2) : AbstractC6405j.m14274b(str, "PATTERNCODECB") ? (List) ((InterfaceC0796l) ((Pair) entry.getValue()).f28132b).mo373f(msg, ((Pair) entry.getValue()).f28131a, entry.getKey(), 1) : (List) ((InterfaceC0796l) ((Pair) entry.getValue()).f28132b).mo373f(msg, ((Pair) entry.getValue()).f28131a, entry.getKey(), 0);
            if (!list.isEmpty()) {
                Log.m6501a("OfferDetailsParserEN", "Offer String found with pattern : " + entry.getKey());
                Log.m6501a("OfferDetailsParserEN", "found groups size : " + list.size());
                return list;
            }
        }
        Log.m6501a("OfferDetailsParserEN", "no offer string found | size of foundGroups : " + list.size());
        Log.m6501a("OfferDetailsParserEN", "::Time:: " + (System.currentTimeMillis() - jCurrentTimeMillis));
        return list;
    }

    /* JADX INFO: renamed from: d */
    public String mo8184d() {
        return null;
    }

    /* JADX INFO: renamed from: e */
    public String mo8185e() {
        return null;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getF17382h() {
        return this.f17382h;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public String getF17383i() {
        return this.f17383i;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public String getF17378d() {
        return this.f17378d;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public String getF17379e() {
        return this.f17379e;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public String getF17386l() {
        return this.f17386l;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public String getF17375a() {
        return this.f17375a;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public String getF17377c() {
        return this.f17377c;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public String getF17376b() {
        return this.f17376b;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public String getF17387m() {
        return this.f17387m;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public String getF17380f() {
        return this.f17380f;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public String getF17381g() {
        return this.f17381g;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public String getF17384j() {
        return this.f17384j;
    }
}
