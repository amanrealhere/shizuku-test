package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon;

import android.content.Context;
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
import com.sec.spac.core.data.local.p075db.dao.C3341b0;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import p474u9.AbstractC10177l0;
import p534wx.AbstractC11564l;
import p566xx.AbstractC12165o;
import p566xx.C12163m;
import p566xx.EnumC12164n;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/CouponExtractorIT;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/CouponExtractorLatin;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CouponExtractorIT extends CouponExtractorLatin {

    /* JADX INFO: renamed from: r */
    public static final /* synthetic */ int f17335r = 0;

    /* JADX INFO: renamed from: l */
    public final CouponRule f17336l;

    /* JADX INFO: renamed from: m */
    public final CouponRule f17337m;

    /* JADX INFO: renamed from: n */
    public final String f17338n;

    /* JADX INFO: renamed from: o */
    public final ENTITY_TYPE f17339o;

    /* JADX INFO: renamed from: p */
    public final String f17340p;

    /* JADX INFO: renamed from: q */
    public final String f17341q;

    public CouponExtractorIT(CouponRule couponRule, CouponRule couponRule2) {
        super(couponRule2);
        this.f17336l = couponRule;
        this.f17337m = couponRule2;
        this.f17338n = "CouponExtractorIT";
        this.f17339o = ENTITY_TYPE.COUPON_BRAND_NAMES_IT;
        this.f17340p = couponRule != null ? couponRule.getExtractorExpiryDateKeywords() : null;
        this.f17341q = couponRule != null ? couponRule.getExtractorKeywords() : null;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0177  */
    /* JADX WARN: Code duplicated, block: B:72:0x017c  */
    /* JADX WARN: Code duplicated, block: B:74:0x017f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0184  */
    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.CouponExtractor
    /* JADX INFO: renamed from: a */
    public final Pair mo8150a(Context context, BarcodeEntity barcodeEntity, TextInfo textInfo, String str, List list) {
        Boolean boolValueOf;
        boolean z9;
        String strM19443i;
        String str2;
        boolean z11;
        boolean z12;
        String str3;
        String strM8149h;
        String str4;
        Pattern patternCompile;
        Matcher matcher;
        String str5;
        String str6;
        String str7;
        String negativeCouponRegexPattern;
        String str8;
        AbstractC6405j.m14278f(context, "context");
        String str9 = textInfo.f17469b;
        CouponParserLatin couponParserLatin = this.f17299a;
        CouponRule couponRule = this.f17337m;
        CouponRule couponRule2 = this.f17336l;
        String str10 = this.f17338n;
        if (couponParserLatin == null) {
            CouponParserFactory.f17419a.getClass();
            this.f17299a = CouponParserFactory.m8195a("it", couponRule, couponRule2);
            Log.m6501a(str10, "CouponParserIT Instantiated");
        }
        CouponParserLatin couponParserLatin2 = this.f17299a;
        ArrayList arrayListM8199h = couponParserLatin2 != null ? couponParserLatin2.m8199h(str9) : null;
        Log.m6501a(str10, "Size of valid coupon list = " + (arrayListM8199h != null ? Integer.valueOf(arrayListM8199h.size()) : null));
        String strM15727O = arrayListM8199h != null ? AbstractC7332o.m15727O(arrayListM8199h, ArcCommonLog.TAG_COMMA, null, null, null, 62) : null;
        if (strM15727O != null) {
            boolValueOf = Boolean.valueOf(strM15727O.length() > 0);
        } else {
            boolValueOf = null;
        }
        Boolean bool = Boolean.TRUE;
        if (AbstractC6405j.m14274b(boolValueOf, bool)) {
            strM19443i = (arrayListM8199h == null || (str8 = (String) arrayListM8199h.get(0)) == null) ? "" : AbstractC10177l0.m19443i("\n", "compile(...)", str8, "", "replaceAll(...)");
            if (strM19443i.length() > 0) {
                Log.m6504d(str10, "$$$:: coupon string found");
            } else {
                strM19443i = null;
            }
            z9 = true;
        } else {
            z9 = false;
            strM19443i = null;
        }
        if (barcodeEntity != null) {
            Log.m6504d(str10, "$$$:: barcode found");
            z9 = true;
        }
        C12163m c12163m = (couponRule2 == null || (negativeCouponRegexPattern = couponRule2.getNegativeCouponRegexPattern()) == null) ? null : new C12163m(negativeCouponRegexPattern, AbstractC7329l.m15683Q(new EnumC12164n[]{EnumC12164n.IGNORE_CASE, EnumC12164n.MULTILINE}));
        List listM20819l = c12163m != null ? AbstractC11564l.m20819l(AbstractC11564l.m20817j(C12163m.m21639c(c12163m, str9), new C3341b0(18))) : null;
        if (listM20819l == null || listM20819l.isEmpty()) {
            str2 = strM19443i;
            z11 = z9;
        } else {
            Log.m6504d(str10, "$$$:: negative coupon keyword found " + listM20819l.size() + " times");
            z11 = false;
            str2 = null;
        }
        if (this.f17300b == null) {
            OfferDetailsParserFactory.f17369a.getClass();
            this.f17300b = OfferDetailsParserFactory.m8179a("it", couponRule, couponRule2);
        }
        OfferDetailsParser offerDetailsParser = this.f17300b;
        List listMo8172a = offerDetailsParser != null ? offerDetailsParser.mo8172a(str9) : null;
        if (listMo8172a != null && !listMo8172a.isEmpty()) {
            String input = AbstractC12165o.m21669X((String) listMo8172a.get(0)).toString();
            Pattern patternCompile2 = Pattern.compile("\\n+");
            AbstractC6405j.m14277e(patternCompile2, "compile(...)");
            AbstractC6405j.m14278f(input, "input");
            String strReplaceAll = patternCompile2.matcher(input).replaceAll("");
            AbstractC6405j.m14277e(strReplaceAll, "replaceAll(...)");
            if (strReplaceAll.length() > 0) {
                Log.m6504d(str10, "$$$:: offer string found");
                str3 = strReplaceAll;
                z12 = true;
            } else {
                z12 = true;
            }
            strM8149h = CouponExtractor.m8149h(str9);
            str4 = this.f17341q;
            if (str4 != null) {
                patternCompile = Pattern.compile(str4, 2);
            } else {
                patternCompile = null;
            }
            if (patternCompile != null) {
                matcher = patternCompile.matcher(strM8149h);
            } else {
                matcher = null;
            }
            if (matcher != null && matcher.find()) {
                matcher.group();
                Log.m6504d(str10, "$$$:: coupon keyword found");
                z12 = true;
            }
            Log.m6504d(str10, "codePresent=" + z11 + " and supportInformationPresent=" + z12);
            if (z11 || !z12) {
                return new Pair(Boolean.FALSE, null);
            }
            List listMo8168i = mo8168i(context, str9, str);
            if (listMo8168i != null) {
                Log.m6504d(str10, "extractCouponIT extractBrandNamesIT extractedBrands -->" + listMo8168i.get(0));
            }
            String strM8169k = m8169k(str9, textInfo.f17468a, list);
            if (strM8169k.length() <= 0 || AbstractC12165o.m21661P(strM8169k, new String[]{"/"}, 6).size() != this.f17351i) {
                str5 = null;
                str6 = null;
                str7 = null;
            } else {
                List listM21661P = AbstractC12165o.m21661P(strM8169k, new String[]{"/"}, 6);
                String str11 = (String) listM21661P.get(0);
                String str12 = (String) listM21661P.get(1);
                str7 = (String) listM21661P.get(2);
                str5 = str11;
                str6 = str12;
            }
            return new Pair(bool, new CouponExtractor.Coupon(null, str3, str5, str6, str7, listMo8168i != null ? (String) listMo8168i.get(0) : null, str2, barcodeEntity));
        }
        z12 = false;
        str3 = null;
        strM8149h = CouponExtractor.m8149h(str9);
        str4 = this.f17341q;
        if (str4 != null) {
            patternCompile = Pattern.compile(str4, 2);
        } else {
            patternCompile = null;
        }
        if (patternCompile != null) {
            matcher = patternCompile.matcher(strM8149h);
        } else {
            matcher = null;
        }
        if (matcher != null) {
            matcher.group();
            Log.m6504d(str10, "$$$:: coupon keyword found");
            z12 = true;
        }
        Log.m6504d(str10, "codePresent=" + z11 + " and supportInformationPresent=" + z12);
        if (z11) {
        }
        return new Pair(Boolean.FALSE, null);
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.CouponExtractorLatin
    /* JADX INFO: renamed from: j, reason: from getter */
    public final ENTITY_TYPE getF17339o() {
        return this.f17339o;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.CouponExtractorLatin
    /* JADX INFO: renamed from: l */
    public final Pattern mo8155l() {
        String extractorExpiryDateKeywords;
        CouponRule couponRule = this.f17336l;
        if (couponRule == null || (extractorExpiryDateKeywords = couponRule.getExtractorExpiryDateKeywords()) == null) {
            return null;
        }
        return Pattern.compile(extractorExpiryDateKeywords, 2);
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.CouponExtractorLatin
    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getF17340p() {
        return this.f17340p;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.CouponExtractorLatin
    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getF17338n() {
        return this.f17338n;
    }
}
