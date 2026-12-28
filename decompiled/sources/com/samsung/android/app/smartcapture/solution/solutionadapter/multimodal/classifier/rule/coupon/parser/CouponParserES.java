package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.parser;

import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.CouponRule;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/parser/CouponParserES;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/parser/CouponParserLatin;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CouponParserES extends CouponParserLatin {

    /* JADX INFO: renamed from: l */
    public final String f17409l;

    /* JADX INFO: renamed from: m */
    public final List f17410m;

    /* JADX INFO: renamed from: n */
    public final String f17411n;

    /* JADX INFO: renamed from: o */
    public final String f17412o;

    /* JADX INFO: renamed from: p */
    public final String f17413p;

    public CouponParserES(CouponRule couponRule, CouponRule couponRule2) {
        String parserFpInCoupon;
        super(couponRule);
        this.f17409l = "CouponParserES";
        this.f17410m = (couponRule2 == null || (parserFpInCoupon = couponRule2.getParserFpInCoupon()) == null) ? new ArrayList() : AbstractC12165o.m21661P(parserFpInCoupon, new String[]{"|"}, 6);
        this.f17411n = couponRule2 != null ? couponRule2.getParserPatternCopy() : null;
        this.f17412o = couponRule2 != null ? couponRule2.getParserPatternCopyReverse() : null;
        this.f17413p = couponRule2 != null ? couponRule2.getParserPatternKeywords() : null;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.parser.CouponParserLatin
    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getF17410m() {
        return this.f17410m;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.parser.CouponParserLatin
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getF17411n() {
        return this.f17411n;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.parser.CouponParserLatin
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getF17412o() {
        return this.f17412o;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.parser.CouponParserLatin
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getF17413p() {
        return this.f17413p;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.parser.CouponParserLatin
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getF17409l() {
        return this.f17409l;
    }
}
