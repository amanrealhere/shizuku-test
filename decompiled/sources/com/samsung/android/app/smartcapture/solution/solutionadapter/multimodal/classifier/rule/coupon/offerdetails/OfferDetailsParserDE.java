package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.offerdetails;

import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.CouponRule;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/offerdetails/OfferDetailsParserDE;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/offerdetails/OfferDetailsParserLatin;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class OfferDetailsParserDE extends OfferDetailsParserLatin {

    /* JADX INFO: renamed from: s */
    public final String f17360s;

    /* JADX INFO: renamed from: t */
    public final String f17361t;

    /* JADX INFO: renamed from: u */
    public final String f17362u;

    public OfferDetailsParserDE(CouponRule couponRule, CouponRule couponRule2) {
        super(couponRule);
        this.f17360s = couponRule2 != null ? couponRule2.getOfferPatternSave() : null;
        this.f17361t = couponRule2 != null ? couponRule2.getOfferPatternBuyGet() : null;
        this.f17362u = couponRule2 != null ? couponRule2.getOfferPatternFlat() : null;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.offerdetails.OfferDetailsParserLatin
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getF17361t() {
        return this.f17361t;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.offerdetails.OfferDetailsParserLatin
    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getF17362u() {
        return this.f17362u;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.offerdetails.OfferDetailsParserLatin
    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getF17360s() {
        return this.f17360s;
    }
}
