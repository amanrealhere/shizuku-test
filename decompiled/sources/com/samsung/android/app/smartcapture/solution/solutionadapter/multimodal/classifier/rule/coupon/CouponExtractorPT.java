package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon;

import android.content.Context;
import android.text.TextUtils;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.solution.model.BarcodeEntity;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.CouponRule;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.offerdetails.OfferDetailsParser;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.offerdetails.OfferDetailsParserFactory;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.parser.CouponParserFactory;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.parser.CouponParserLatin;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic.ENTITY_TYPE;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.model.TextInfo;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6419x;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p474u9.AbstractC10177l0;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/CouponExtractorPT;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/CouponExtractorLatin;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CouponExtractorPT extends CouponExtractorLatin {

    /* JADX INFO: renamed from: l */
    public final CouponRule f17354l;

    /* JADX INFO: renamed from: m */
    public final CouponRule f17355m;

    /* JADX INFO: renamed from: n */
    public final String f17356n;

    /* JADX INFO: renamed from: o */
    public final ENTITY_TYPE f17357o;

    /* JADX INFO: renamed from: p */
    public final String f17358p;

    /* JADX INFO: renamed from: q */
    public final String f17359q;

    public CouponExtractorPT(CouponRule couponRule, CouponRule couponRule2) {
        super(couponRule2);
        this.f17354l = couponRule;
        this.f17355m = couponRule2;
        this.f17356n = "CouponExtractorPT";
        this.f17357o = ENTITY_TYPE.COUPON_BRAND_NAMES_PT;
        this.f17358p = couponRule != null ? couponRule.getExtractorExpiryDateKeywords() : null;
        this.f17359q = couponRule != null ? couponRule.getExtractorKeywords() : null;
    }

    /* JADX WARN: Code duplicated, block: B:82:0x01e0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v21, types: [java.lang.String] */
    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.CouponExtractor
    /* JADX INFO: renamed from: a */
    public final Pair mo8150a(Context context, BarcodeEntity barcodeEntity, TextInfo textInfo, String str, List list) {
        boolean z9;
        boolean z11;
        String str2;
        String str3;
        boolean z12;
        Object string;
        String str4;
        String str5;
        String str6;
        CharSequence charSequence;
        boolean z13;
        String str7;
        AbstractC6405j.m14278f(context, "context");
        String str8 = textInfo.f17469b;
        String str9 = this.f17356n;
        if (barcodeEntity != null) {
            Log.m6501a(str9, "Bar Code  present");
            z9 = true;
        } else {
            z9 = false;
        }
        String str10 = this.f17359q;
        Pattern patternCompile = str10 != null ? Pattern.compile(str10, 2) : null;
        Matcher matcher = patternCompile != null ? patternCompile.matcher(str8) : null;
        if (matcher == null || !matcher.find()) {
            z11 = false;
        } else {
            Log.m6501a(str9, "Keyword present : " + matcher.group());
            z11 = true;
        }
        CouponParserLatin couponParserLatin = this.f17299a;
        CouponRule couponRule = this.f17354l;
        CouponRule couponRule2 = this.f17355m;
        if (couponParserLatin == null) {
            CouponParserFactory.f17419a.getClass();
            this.f17299a = CouponParserFactory.m8195a("pt", couponRule2, couponRule);
        }
        CouponParserLatin couponParserLatin2 = this.f17299a;
        ArrayList arrayListM8199h = couponParserLatin2 != null ? couponParserLatin2.m8199h(str8) : null;
        if (TextUtils.isEmpty(arrayListM8199h != null ? AbstractC7332o.m15727O(arrayListM8199h, ArcCommonLog.TAG_COMMA, null, null, null, 62) : null)) {
            str2 = null;
        } else {
            String strM19443i = (arrayListM8199h == null || (str7 = (String) arrayListM8199h.get(0)) == null) ? "" : AbstractC10177l0.m19443i("\n", "compile(...)", str7, "", "replaceAll(...)");
            if (strM19443i.length() > 0) {
                str2 = strM19443i;
                z9 = true;
            } else {
                z9 = true;
                str2 = null;
            }
        }
        if (this.f17300b == null) {
            OfferDetailsParserFactory.f17369a.getClass();
            this.f17300b = OfferDetailsParserFactory.m8179a("pt", couponRule2, couponRule);
        }
        OfferDetailsParser offerDetailsParser = this.f17300b;
        List listMo8172a = offerDetailsParser != null ? offerDetailsParser.mo8172a(str8) : null;
        if (listMo8172a == null || listMo8172a.isEmpty()) {
            str3 = null;
        } else {
            String input = AbstractC12165o.m21669X((String) listMo8172a.get(0)).toString();
            Pattern patternCompile2 = Pattern.compile("\\n+");
            AbstractC6405j.m14277e(patternCompile2, "compile(...)");
            AbstractC6405j.m14278f(input, "input");
            String strReplaceAll = patternCompile2.matcher(input).replaceAll("");
            AbstractC6405j.m14277e(strReplaceAll, "replaceAll(...)");
            Log.m6504d("CouponExtractor", "$$$:: offer string found");
            str3 = strReplaceAll;
            z11 = true;
        }
        Log.m6504d(str9, "couponCodePresent= " + z9 + " and supportInforamtionPresent=" + z11);
        if (z9 && z11) {
            String strM8169k = m8169k(str8, textInfo.f17468a, list);
            Object objMo8168i = mo8168i(context, str8, str);
            string = (objMo8168i == 0 || objMo8168i.isEmpty()) ? null : objMo8168i.get(0);
            if (objMo8168i == 0) {
                objMo8168i = "null";
            }
            Log.m6501a(str9, "extractCouponPT expiry Date -->" + strM8169k + ":: brandName -->" + objMo8168i);
            if (TextUtils.isEmpty(strM8169k) || AbstractC12165o.m21661P(strM8169k, new String[]{"/"}, 6).size() != 3) {
                z12 = true;
            } else {
                List listM21661P = AbstractC12165o.m21661P(strM8169k, new String[]{"/"}, 6);
                String str11 = (String) listM21661P.get(0);
                z12 = true;
                String str12 = (String) listM21661P.get(1);
                str6 = (String) listM21661P.get(2);
                str4 = str11;
                str5 = str12;
            }
            charSequence = (CharSequence) string;
            if (charSequence != null && charSequence.length() != 0) {
                AbstractC6405j.m14275c(string);
                Pattern patternCompile3 = Pattern.compile("[.,!@#':\"%*+=;|<>_(){}$^&?/\\\\-]");
                AbstractC6405j.m14277e(patternCompile3, "compile(...)");
                String strReplaceAll2 = patternCompile3.matcher((CharSequence) string).replaceAll("");
                AbstractC6405j.m14277e(strReplaceAll2, "replaceAll(...)");
                string = AbstractC12165o.m21669X(AbstractC12172v.m21691l(AbstractC10177l0.m19443i("[\\n\\t\\r]", "compile(...)", strReplaceAll2, " ", "replaceAll(...)"), "\\s+", " ", false)).toString();
            }
            if (z9 || !z11) {
                z13 = false;
            } else {
                z13 = z12;
            }
            return new Pair(Boolean.valueOf(z13), new CouponExtractor.Coupon(null, str3, str4, str5, str6, (String) string, str2, barcodeEntity));
        }
        z12 = true;
        string = null;
        str4 = null;
        str5 = null;
        str6 = null;
        charSequence = (CharSequence) string;
        if (charSequence != null) {
            AbstractC6405j.m14275c(string);
            Pattern patternCompile4 = Pattern.compile("[.,!@#':\"%*+=;|<>_(){}$^&?/\\\\-]");
            AbstractC6405j.m14277e(patternCompile4, "compile(...)");
            String strReplaceAll3 = patternCompile4.matcher((CharSequence) string).replaceAll("");
            AbstractC6405j.m14277e(strReplaceAll3, "replaceAll(...)");
            string = AbstractC12165o.m21669X(AbstractC12172v.m21691l(AbstractC10177l0.m19443i("[\\n\\t\\r]", "compile(...)", strReplaceAll3, " ", "replaceAll(...)"), "\\s+", " ", false)).toString();
        }
        if (z9) {
            z13 = false;
        } else {
            z13 = false;
        }
        return new Pair(Boolean.valueOf(z13), new CouponExtractor.Coupon(null, str3, str4, str5, str6, (String) string, str2, barcodeEntity));
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.CouponExtractorLatin
    /* JADX INFO: renamed from: i */
    public final List mo8168i(Context context, String str, String str2) {
        String strM8148g;
        AbstractC6405j.m14278f(context, "context");
        ArrayList arrayList = null;
        String strM8149h = str != null ? CouponExtractor.m8149h(str) : null;
        String strM19443i = strM8149h != null ? AbstractC10177l0.m19443i("\\s*\n\\s*", "compile(...)", strM8149h, " ", "replaceAll(...)") : null;
        ENTITY_TYPE entity_type = ENTITY_TYPE.BRAND_NAMES;
        ENTITY_TYPE entity_type2 = ENTITY_TYPE.LOCATION_STATE_AND_POPULAR_CITY;
        ENTITY_TYPE entity_type3 = this.f17357o;
        EnumSet enumSetOf = EnumSet.of(entity_type3, entity_type, entity_type2);
        AbstractC6405j.m14277e(enumSetOf, "of(...)");
        List list = (List) CouponExtractor.m8147e(context, strM19443i, enumSetOf).get(entity_type3);
        ArrayList arrayListM15766x0 = list != null ? AbstractC7332o.m15766x0(list) : null;
        if ((arrayListM15766x0 == null || arrayListM15766x0.isEmpty()) && (strM8148g = CouponExtractor.m8148g(context, str2)) != null) {
            arrayListM15766x0 = AbstractC7333p.m15782l(strM8148g);
        }
        if (arrayListM15766x0 != null) {
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayListM15766x0, 10));
            int i11 = 0;
            for (Object obj : arrayListM15766x0) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    AbstractC7333p.m15785o();
                    throw null;
                }
                String str3 = (String) obj;
                Matcher matcher = str3 != null ? Pattern.compile("^[^a-zA-ZÀ-ÿ0-9]+|[^a-zA-ZÀ-ÿ0-9]+$").matcher(str3) : null;
                arrayList2.add(matcher != null ? matcher.replaceAll("") : null);
                i11 = i12;
            }
            arrayList = arrayList2;
        }
        return AbstractC6419x.m14297b(arrayList);
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.CouponExtractorLatin
    /* JADX INFO: renamed from: j, reason: from getter */
    public final ENTITY_TYPE getF17357o() {
        return this.f17357o;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.CouponExtractorLatin
    /* JADX INFO: renamed from: l */
    public final Pattern mo8155l() {
        String str = this.f17358p;
        if (str != null) {
            return Pattern.compile(str, 2);
        }
        return null;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.CouponExtractorLatin
    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getF17358p() {
        return this.f17358p;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.CouponExtractorLatin
    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getF17356n() {
        return this.f17356n;
    }
}
