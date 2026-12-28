package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.offerdetails;

import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.CouponRule;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/offerdetails/OfferDetailsParserIT;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/offerdetails/OfferDetailsParserLatin;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class OfferDetailsParserIT extends OfferDetailsParserLatin {

    /* JADX INFO: renamed from: s */
    public final String f17370s;

    /* JADX INFO: renamed from: t */
    public final String f17371t;

    /* JADX INFO: renamed from: u */
    public final String f17372u;

    /* JADX INFO: renamed from: v */
    public final String f17373v;

    public OfferDetailsParserIT(CouponRule couponRule, CouponRule couponRule2) {
        super(couponRule);
        this.f17370s = couponRule2 != null ? couponRule2.getOfferPatternVoucher() : null;
        this.f17371t = couponRule2 != null ? couponRule2.getOfferPatternFlat() : null;
        this.f17372u = couponRule2 != null ? couponRule2.getOfferPatternCodePercent() : null;
        this.f17373v = couponRule2 != null ? couponRule2.getOfferPatternSave() : null;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.offerdetails.OfferDetailsParserLatin
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getF17402y() {
        return this.f17372u;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.offerdetails.OfferDetailsParserLatin
    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getF17371t() {
        return this.f17371t;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.offerdetails.OfferDetailsParserLatin
    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getF17403z() {
        return this.f17373v;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.offerdetails.OfferDetailsParserLatin
    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getF17370s() {
        return this.f17370s;
    }
}
