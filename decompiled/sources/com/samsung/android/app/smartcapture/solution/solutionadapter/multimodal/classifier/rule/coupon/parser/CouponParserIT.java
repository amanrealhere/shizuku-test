package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.parser;

import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.CouponRule;
import java.util.List;
import kotlin.Metadata;
import mu.C7339v;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/parser/CouponParserIT;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/parser/CouponParserLatin;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CouponParserIT extends CouponParserLatin {

    /* JADX INFO: renamed from: l */
    public final String f17420l;

    /* JADX INFO: renamed from: m */
    public final List f17421m;

    /* JADX INFO: renamed from: n */
    public final String f17422n;

    /* JADX INFO: renamed from: o */
    public final String f17423o;

    /* JADX INFO: renamed from: p */
    public final String f17424p;

    /* JADX INFO: renamed from: q */
    public final String f17425q;

    public CouponParserIT(CouponRule couponRule, CouponRule couponRule2) {
        String parserFpInCoupon;
        super(couponRule);
        this.f17420l = "CouponParserIT";
        this.f17421m = (couponRule2 == null || (parserFpInCoupon = couponRule2.getParserFpInCoupon()) == null) ? C7339v.f30921a : AbstractC12165o.m21661P(parserFpInCoupon, new String[]{"|"}, 6);
        this.f17422n = couponRule2 != null ? couponRule2.getParserPatternHyphen() : null;
        this.f17423o = couponRule2 != null ? couponRule2.getParserPatternCopy() : null;
        this.f17424p = couponRule2 != null ? couponRule2.getParserPatternCode() : null;
        this.f17425q = couponRule2 != null ? couponRule2.getParserPatternKeywords() : null;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.parser.CouponParserLatin
    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getF17421m() {
        return this.f17421m;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.parser.CouponParserLatin
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getF17424p() {
        return this.f17424p;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.parser.CouponParserLatin
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getF17423o() {
        return this.f17423o;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.parser.CouponParserLatin
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getF17422n() {
        return this.f17422n;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.parser.CouponParserLatin
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getF17425q() {
        return this.f17425q;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.parser.CouponParserLatin
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getF17420l() {
        return this.f17420l;
    }
}
