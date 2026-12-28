package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.parser;

import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.CouponRule;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/parser/CouponParserFR;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/parser/CouponParserLatin;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CouponParserFR extends CouponParserLatin {

    /* JADX INFO: renamed from: l */
    public final String f17414l;

    /* JADX INFO: renamed from: m */
    public final String f17415m;

    /* JADX INFO: renamed from: n */
    public final String f17416n;

    /* JADX INFO: renamed from: o */
    public final String f17417o;

    /* JADX INFO: renamed from: p */
    public final List f17418p;

    public CouponParserFR(CouponRule couponRule, CouponRule couponRule2) {
        String parserFpInCoupon;
        super(couponRule);
        this.f17414l = "CouponParserFR";
        this.f17415m = couponRule2 != null ? couponRule2.getParserPatternCopy() : null;
        this.f17416n = couponRule2 != null ? couponRule2.getParserPatternCopyReverse() : null;
        this.f17417o = couponRule2 != null ? couponRule2.getParserPatternKeywords() : null;
        this.f17418p = (couponRule2 == null || (parserFpInCoupon = couponRule2.getParserFpInCoupon()) == null) ? new ArrayList() : AbstractC12165o.m21661P(parserFpInCoupon, new String[]{"|"}, 6);
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.parser.CouponParserLatin
    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getF17418p() {
        return this.f17418p;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.parser.CouponParserLatin
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getF17415m() {
        return this.f17415m;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.parser.CouponParserLatin
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getF17416n() {
        return this.f17416n;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.parser.CouponParserLatin
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getF17417o() {
        return this.f17417o;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.parser.CouponParserLatin
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getF17414l() {
        return this.f17414l;
    }
}
