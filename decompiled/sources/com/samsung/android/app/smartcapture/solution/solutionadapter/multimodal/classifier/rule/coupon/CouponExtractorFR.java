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
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/CouponExtractorFR;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/CouponExtractorLatin;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CouponExtractorFR extends CouponExtractorLatin {

    /* JADX INFO: renamed from: r */
    public static final /* synthetic */ int f17327r = 0;

    /* JADX INFO: renamed from: l */
    public final CouponRule f17328l;

    /* JADX INFO: renamed from: m */
    public final CouponRule f17329m;

    /* JADX INFO: renamed from: n */
    public final String f17330n;

    /* JADX INFO: renamed from: o */
    public final ENTITY_TYPE f17331o;

    /* JADX INFO: renamed from: p */
    public final String f17332p;

    /* JADX INFO: renamed from: q */
    public final String f17333q;

    public CouponExtractorFR(CouponRule couponRule, CouponRule couponRule2) {
        super(couponRule2);
        this.f17328l = couponRule;
        this.f17329m = couponRule2;
        this.f17330n = "CouponExtractorFR";
        this.f17331o = ENTITY_TYPE.COUPON_BRAND_NAMES_FR;
        this.f17332p = couponRule != null ? couponRule.getExtractorExpiryDateKeywords() : null;
        this.f17333q = couponRule != null ? couponRule.getExtractorKeywords() : null;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.CouponExtractor
    /* JADX INFO: renamed from: a */
    public final Pair mo8150a(Context context, BarcodeEntity barcodeEntity, TextInfo textInfo, String str, List list) {
        boolean z9;
        String strM19443i;
        String str2;
        boolean z11;
        String str3;
        String str4;
        String str5;
        String str6;
        String negativeCouponRegexPattern;
        String str7;
        AbstractC6405j.m14278f(context, "context");
        String str8 = textInfo.f17469b;
        CouponParserLatin couponParserLatin = this.f17299a;
        CouponRule couponRule = this.f17329m;
        CouponRule couponRule2 = this.f17328l;
        if (couponParserLatin == null) {
            CouponParserFactory.f17419a.getClass();
            this.f17299a = CouponParserFactory.m8195a("fr", couponRule, couponRule2);
        }
        CouponParserLatin couponParserLatin2 = this.f17299a;
        ArrayList arrayListM8199h = couponParserLatin2 != null ? couponParserLatin2.m8199h(str8) : null;
        boolean zIsEmpty = TextUtils.isEmpty(arrayListM8199h != null ? AbstractC7332o.m15727O(arrayListM8199h, ArcCommonLog.TAG_COMMA, null, null, null, 62) : null);
        String str9 = this.f17330n;
        if (zIsEmpty) {
            z9 = false;
            strM19443i = null;
        } else {
            strM19443i = (arrayListM8199h == null || (str7 = (String) arrayListM8199h.get(0)) == null) ? "" : AbstractC10177l0.m19443i("\n", "compile(...)", str7, "", "replaceAll(...)");
            if (strM19443i.length() > 0) {
                Log.m6504d(str9, "$$$:: coupon string found");
            } else {
                strM19443i = null;
            }
            z9 = true;
        }
        if (barcodeEntity != null) {
            Log.m6504d(str9, "$$$:: barcode found");
            z9 = true;
        }
        C12163m c12163m = (couponRule2 == null || (negativeCouponRegexPattern = couponRule2.getNegativeCouponRegexPattern()) == null) ? null : new C12163m(negativeCouponRegexPattern, AbstractC7329l.m15683Q(new EnumC12164n[]{EnumC12164n.IGNORE_CASE, EnumC12164n.MULTILINE}));
        List listM20819l = c12163m != null ? AbstractC11564l.m20819l(AbstractC11564l.m20817j(C12163m.m21639c(c12163m, str8), new C3341b0(17))) : null;
        if (listM20819l == null || listM20819l.isEmpty()) {
            str2 = strM19443i;
        } else {
            Log.m6504d(str9, "$$$:: negative coupon keyword found " + listM20819l.size() + " times");
            z9 = false;
            str2 = null;
        }
        if (this.f17300b == null) {
            OfferDetailsParserFactory.f17369a.getClass();
            this.f17300b = OfferDetailsParserFactory.m8179a("fr", couponRule, couponRule2);
        }
        OfferDetailsParser offerDetailsParser = this.f17300b;
        List listMo8172a = offerDetailsParser != null ? offerDetailsParser.mo8172a(str8) : null;
        if (listMo8172a == null || listMo8172a.isEmpty()) {
            z11 = false;
            str3 = null;
        } else {
            String input = AbstractC12165o.m21669X((String) listMo8172a.get(0)).toString();
            Pattern patternCompile = Pattern.compile("\\n+");
            AbstractC6405j.m14277e(patternCompile, "compile(...)");
            AbstractC6405j.m14278f(input, "input");
            String strReplaceAll = patternCompile.matcher(input).replaceAll("");
            AbstractC6405j.m14277e(strReplaceAll, "replaceAll(...)");
            Log.m6504d(str9, "$$$:: offer string found");
            str3 = strReplaceAll;
            z11 = true;
        }
        String strM8149h = CouponExtractor.m8149h(str8);
        String str10 = this.f17333q;
        Pattern patternCompile2 = str10 != null ? Pattern.compile(str10, 2) : null;
        Matcher matcher = patternCompile2 != null ? patternCompile2.matcher(strM8149h) : null;
        if (matcher != null && matcher.find()) {
            matcher.group();
            Log.m6504d(str9, "$$$:: coupon keyword found");
            z11 = true;
        }
        Log.m6504d(str9, "codePresent=" + z9 + " and supportInformationPresent=" + z11);
        if (!z9 || !z11) {
            return new Pair(Boolean.FALSE, null);
        }
        List listMo8168i = mo8168i(context, str8, str);
        if (listMo8168i != null) {
            Log.m6504d(str9, "extractBrandNamesFR extractedBrands -->" + listMo8168i.get(0));
        }
        String strM8169k = m8169k(str8, textInfo.f17468a, list);
        if (TextUtils.isEmpty(strM8169k) || AbstractC12165o.m21661P(strM8169k, new String[]{"/"}, 6).size() != this.f17351i) {
            str4 = null;
            str5 = null;
            str6 = null;
        } else {
            List listM21661P = AbstractC12165o.m21661P(strM8169k, new String[]{"/"}, 6);
            String str11 = (String) listM21661P.get(0);
            String str12 = (String) listM21661P.get(1);
            str6 = (String) listM21661P.get(2);
            str4 = str11;
            str5 = str12;
        }
        return new Pair(Boolean.TRUE, new CouponExtractor.Coupon(null, str3, str4, str5, str6, listMo8168i != null ? (String) listMo8168i.get(0) : null, str2, barcodeEntity));
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.CouponExtractorLatin
    /* JADX INFO: renamed from: j, reason: from getter */
    public final ENTITY_TYPE getF17331o() {
        return this.f17331o;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.CouponExtractorLatin
    /* JADX INFO: renamed from: l */
    public final Pattern mo8155l() {
        String str = this.f17332p;
        if (str != null) {
            return Pattern.compile(str, 2);
        }
        return null;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.CouponExtractorLatin
    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getF17332p() {
        return this.f17332p;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.CouponExtractorLatin
    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getF17330n() {
        return this.f17330n;
    }
}
