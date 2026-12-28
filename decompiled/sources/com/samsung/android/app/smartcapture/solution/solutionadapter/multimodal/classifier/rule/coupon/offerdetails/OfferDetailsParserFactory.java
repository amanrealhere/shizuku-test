package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.offerdetails;

import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.CouponRule;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/offerdetails/OfferDetailsParserFactory;", "", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class OfferDetailsParserFactory {

    /* JADX INFO: renamed from: a */
    public static final OfferDetailsParserFactory f17369a = new OfferDetailsParserFactory();

    private OfferDetailsParserFactory() {
    }

    /* JADX INFO: renamed from: a */
    public static OfferDetailsParser m8179a(String str, CouponRule couponRule, CouponRule couponRule2) {
        int iHashCode = str.hashCode();
        if (iHashCode != 3201) {
            if (iHashCode != 3241) {
                if (iHashCode != 3246) {
                    if (iHashCode != 3276) {
                        if (iHashCode != 3371) {
                            if (iHashCode != 3428) {
                                if (iHashCode == 3588 && str.equals("pt")) {
                                    return new OfferDetailsParserPT(couponRule, couponRule2);
                                }
                            } else if (str.equals("ko")) {
                                return new OfferDetailsParserKO(couponRule);
                            }
                        } else if (str.equals("it")) {
                            return new OfferDetailsParserIT(couponRule, couponRule2);
                        }
                    } else if (str.equals("fr")) {
                        return new OfferDetailsParserFR(couponRule, couponRule2);
                    }
                } else if (str.equals("es")) {
                    return new OfferDetailsParserES(couponRule, couponRule2);
                }
            } else if (str.equals("en")) {
                return new OfferDetailsParserEN(couponRule);
            }
        } else if (str.equals("de")) {
            return new OfferDetailsParserDE(couponRule, couponRule2);
        }
        throw new IllegalArgumentException("Unsupported language : ".concat(str));
    }
}
