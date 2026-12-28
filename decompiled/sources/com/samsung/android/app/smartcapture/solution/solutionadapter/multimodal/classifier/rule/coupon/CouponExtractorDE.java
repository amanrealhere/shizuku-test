package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon;

import android.content.Context;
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
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p004a3.AbstractC0073a;
import p474u9.AbstractC10177l0;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/CouponExtractorDE;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/CouponExtractorLatin;", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CouponExtractorDE extends CouponExtractorLatin {

    /* JADX INFO: renamed from: l */
    public final CouponRule f17311l;

    /* JADX INFO: renamed from: m */
    public final CouponRule f17312m;

    /* JADX INFO: renamed from: n */
    public final String f17313n;

    /* JADX INFO: renamed from: o */
    public final ENTITY_TYPE f17314o;

    /* JADX INFO: renamed from: p */
    public final String f17315p;

    /* JADX INFO: renamed from: q */
    public final String f17316q;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/CouponExtractorDE$Companion;", "", "<init>", "()V", "ALL_ENTITY", "", "COUPON_THRESHOLD", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public CouponExtractorDE(CouponRule couponRule, CouponRule couponRule2) {
        String extractorKeywords;
        String strConcat;
        super(couponRule2);
        this.f17311l = couponRule;
        this.f17312m = couponRule2;
        this.f17313n = "CouponExtractorDE";
        this.f17314o = ENTITY_TYPE.COUPON_BRAND_NAMES_DE;
        String extractorKeywords2 = null;
        this.f17315p = couponRule != null ? couponRule.getExtractorExpiryDateKeywords() : null;
        String str = this.f17348f;
        if (str != null) {
            extractorKeywords2 = (couponRule == null || (extractorKeywords = couponRule.getExtractorKeywords()) == null || (strConcat = extractorKeywords.concat(str)) == null) ? str : strConcat;
        } else if (couponRule != null) {
            extractorKeywords2 = couponRule.getExtractorKeywords();
        }
        this.f17316q = extractorKeywords2;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.CouponExtractor
    /* JADX INFO: renamed from: a */
    public final Pair mo8150a(Context context, BarcodeEntity barcodeEntity, TextInfo textInfo, String str, List list) {
        boolean z9;
        boolean z11;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        AbstractC6405j.m14278f(context, "context");
        String str8 = textInfo.f17469b;
        String str9 = this.f17313n;
        if (barcodeEntity != null) {
            Log.m6504d(str9, "Bar Code present, increase score");
            z9 = true;
        } else {
            z9 = false;
        }
        OfferDetailsParser offerDetailsParser = this.f17300b;
        CouponRule couponRule = this.f17311l;
        CouponRule couponRule2 = this.f17312m;
        if (offerDetailsParser == null) {
            OfferDetailsParserFactory.f17369a.getClass();
            this.f17300b = OfferDetailsParserFactory.m8179a("de", couponRule2, couponRule);
        }
        OfferDetailsParser offerDetailsParser2 = this.f17300b;
        List listMo8172a = offerDetailsParser2 != null ? offerDetailsParser2.mo8172a(str8) : null;
        String strM19443i = "";
        if (listMo8172a == null || listMo8172a.isEmpty()) {
            z11 = false;
            str2 = null;
        } else {
            String input = AbstractC12165o.m21669X((String) listMo8172a.get(0)).toString();
            Pattern patternCompile = Pattern.compile("\\n+");
            AbstractC6405j.m14277e(patternCompile, "compile(...)");
            AbstractC6405j.m14278f(input, "input");
            String strReplaceAll = patternCompile.matcher(input).replaceAll("");
            AbstractC6405j.m14277e(strReplaceAll, "replaceAll(...)");
            Log.m6504d("CouponExtractor", "$$$:: offer string found");
            str2 = strReplaceAll;
            z11 = true;
        }
        String strM8149h = CouponExtractor.m8149h(str8);
        String str10 = this.f17316q;
        Pattern patternCompile2 = str10 != null ? Pattern.compile(str10, 2) : null;
        Matcher matcher = patternCompile2 != null ? patternCompile2.matcher(strM8149h) : null;
        if (matcher != null && matcher.find()) {
            AbstractC0073a.m148D("Keyword present, increase score : ", matcher.group(), str9);
            z11 = true;
        }
        if (this.f17299a == null) {
            CouponParserFactory.f17419a.getClass();
            this.f17299a = CouponParserFactory.m8195a("de", couponRule2, couponRule);
        }
        CouponParserLatin couponParserLatin = this.f17299a;
        ArrayList arrayListM8199h = couponParserLatin != null ? couponParserLatin.m8199h(str8) : null;
        String strM15727O = arrayListM8199h != null ? AbstractC7332o.m15727O(arrayListM8199h, ",", null, null, null, 62) : null;
        ArrayList arrayList = arrayListM8199h;
        if (strM15727O == null || strM15727O.length() == 0) {
            str3 = null;
        } else {
            AbstractC0073a.m148D("Coupon found, increase score :\nCoupon Parser Output : ", strM15727O, str9);
            if (arrayList != null && (str7 = (String) arrayList.get(0)) != null) {
                strM19443i = AbstractC10177l0.m19443i("\n", "compile(...)", str7, "", "replaceAll(...)");
            }
            if (strM19443i.length() > 0) {
                str3 = strM19443i;
                z9 = true;
            } else {
                z9 = true;
                str3 = null;
            }
        }
        if (!z9 || !z11) {
            return new Pair(Boolean.FALSE, null);
        }
        List listMo8168i = mo8168i(context, str8, str);
        Log.m6501a(str9, "parseCouponBrandDE  result before return -->" + (listMo8168i == null ? "null" : listMo8168i));
        String str11 = listMo8168i != null ? (String) listMo8168i.get(0) : null;
        String strM8169k = m8169k(str8, textInfo.f17468a, list);
        if (strM8169k.length() <= 0 || AbstractC12165o.m21661P(strM8169k, new String[]{"/"}, 6).size() != 3) {
            str4 = null;
            str5 = null;
            str6 = null;
        } else {
            List listM21661P = AbstractC12165o.m21661P(strM8169k, new String[]{"/"}, 6);
            String str12 = (String) listM21661P.get(0);
            String str13 = (String) listM21661P.get(1);
            str6 = (String) listM21661P.get(2);
            str5 = str13;
            str4 = str12;
        }
        return new Pair(Boolean.TRUE, new CouponExtractor.Coupon(null, str2, str4, str5, str6, str11, str3, barcodeEntity));
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.CouponExtractorLatin
    /* JADX INFO: renamed from: j, reason: from getter */
    public final ENTITY_TYPE getF17314o() {
        return this.f17314o;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.CouponExtractorLatin
    /* JADX INFO: renamed from: l */
    public final Pattern mo8155l() {
        String str = this.f17315p;
        if (str != null) {
            return Pattern.compile(str, 2);
        }
        return null;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.CouponExtractorLatin
    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getF17315p() {
        return this.f17315p;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.CouponExtractorLatin
    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getF17313n() {
        return this.f17313n;
    }
}
