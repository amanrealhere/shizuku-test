package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.offerdetails;

import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.CouponRule;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/offerdetails/OfferDetailsParserPT;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/offerdetails/OfferDetailsParserLatin;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class OfferDetailsParserPT extends OfferDetailsParserLatin {

    /* JADX INFO: renamed from: A */
    public final String f17393A;

    /* JADX INFO: renamed from: B */
    public final String f17394B;

    /* JADX INFO: renamed from: C */
    public final String f17395C;

    /* JADX INFO: renamed from: s */
    public final String f17396s;

    /* JADX INFO: renamed from: t */
    public final String f17397t;

    /* JADX INFO: renamed from: u */
    public final String f17398u;

    /* JADX INFO: renamed from: v */
    public final String f17399v;

    /* JADX INFO: renamed from: w */
    public final String f17400w;

    /* JADX INFO: renamed from: x */
    public final String f17401x;

    /* JADX INFO: renamed from: y */
    public final String f17402y;

    /* JADX INFO: renamed from: z */
    public final String f17403z;

    public OfferDetailsParserPT(CouponRule couponRule, CouponRule couponRule2) {
        super(couponRule);
        this.f17396s = couponRule2 != null ? couponRule2.getOfferDescontode() : null;
        this.f17397t = couponRule2 != null ? couponRule2.getOfferMcOffer() : null;
        this.f17398u = couponRule2 != null ? couponRule2.getOfferPatternPlus() : null;
        this.f17399v = couponRule2 != null ? couponRule2.getOfferPatternPlusRs() : null;
        this.f17400w = couponRule2 != null ? couponRule2.getOfferPatternPlusBonus() : null;
        this.f17401x = couponRule2 != null ? couponRule2.getOfferPatternCodeCB() : null;
        this.f17402y = couponRule2 != null ? couponRule2.getOfferPatternCodePercent() : null;
        this.f17403z = couponRule2 != null ? couponRule2.getOfferPatternSave() : null;
        this.f17393A = couponRule2 != null ? couponRule2.getOfferPatternUpto() : null;
        this.f17394B = couponRule2 != null ? couponRule2.getOfferPatternBuyGet() : null;
        this.f17395C = couponRule2 != null ? couponRule2.getOfferPatternBuyGet2() : null;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.offerdetails.OfferDetailsParserLatin
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getF17396s() {
        return this.f17396s;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.offerdetails.OfferDetailsParserLatin
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getF17397t() {
        return this.f17397t;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.offerdetails.OfferDetailsParserLatin
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getF17394B() {
        return this.f17394B;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.offerdetails.OfferDetailsParserLatin
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getF17395C() {
        return this.f17395C;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.offerdetails.OfferDetailsParserLatin
    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getF17401x() {
        return this.f17401x;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.offerdetails.OfferDetailsParserLatin
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getF17402y() {
        return this.f17402y;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.offerdetails.OfferDetailsParserLatin
    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getF17398u() {
        return this.f17398u;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.offerdetails.OfferDetailsParserLatin
    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getF17400w() {
        return this.f17400w;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.offerdetails.OfferDetailsParserLatin
    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getF17399v() {
        return this.f17399v;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.offerdetails.OfferDetailsParserLatin
    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getF17403z() {
        return this.f17403z;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.offerdetails.OfferDetailsParserLatin
    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getF17393A() {
        return this.f17393A;
    }
}
