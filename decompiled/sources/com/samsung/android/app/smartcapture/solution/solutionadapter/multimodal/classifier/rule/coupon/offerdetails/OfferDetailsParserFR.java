package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.offerdetails;

import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.CouponRule;
import kotlin.Metadata;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/offerdetails/OfferDetailsParserFR;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/offerdetails/OfferDetailsParserLatin;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class OfferDetailsParserFR extends OfferDetailsParserLatin {

    /* JADX INFO: renamed from: s */
    public final String f17366s;

    /* JADX INFO: renamed from: t */
    public final String f17367t;

    /* JADX INFO: renamed from: u */
    public final String f17368u;

    public OfferDetailsParserFR(CouponRule couponRule, CouponRule couponRule2) {
        super(couponRule);
        this.f17366s = AbstractC10177l0.m19442h(this.f17382h, "|", couponRule2 != null ? couponRule2.getOfferPatternBuyGet() : null);
        this.f17367t = AbstractC10177l0.m19442h(this.f17383i, "|", couponRule2 != null ? couponRule2.getOfferPatternBuyGet2() : null);
        this.f17368u = AbstractC10177l0.m19442h(this.f17375a, "|", couponRule2 != null ? couponRule2.getOfferPatternPlus() : null);
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.offerdetails.OfferDetailsParserLatin
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getF17366s() {
        return this.f17366s;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.offerdetails.OfferDetailsParserLatin
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getF17367t() {
        return this.f17367t;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.offerdetails.OfferDetailsParserLatin
    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getF17368u() {
        return this.f17368u;
    }
}
