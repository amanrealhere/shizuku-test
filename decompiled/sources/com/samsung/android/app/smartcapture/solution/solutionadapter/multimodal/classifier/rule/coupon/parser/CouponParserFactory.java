package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.parser;

import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.CouponRule;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/parser/CouponParserFactory;", "", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CouponParserFactory {

    /* JADX INFO: renamed from: a */
    public static final CouponParserFactory f17419a = new CouponParserFactory();

    private CouponParserFactory() {
    }

    /* JADX INFO: renamed from: a */
    public static CouponParserLatin m8195a(String str, CouponRule couponRule, CouponRule couponRule2) {
        int iHashCode = str.hashCode();
        if (iHashCode != 3201) {
            if (iHashCode != 3241) {
                if (iHashCode != 3246) {
                    if (iHashCode != 3276) {
                        if (iHashCode != 3371) {
                            if (iHashCode == 3588 && str.equals("pt")) {
                                return new CouponParserPT(couponRule, couponRule2);
                            }
                        } else if (str.equals("it")) {
                            return new CouponParserIT(couponRule, couponRule2);
                        }
                    } else if (str.equals("fr")) {
                        return new CouponParserFR(couponRule, couponRule2);
                    }
                } else if (str.equals("es")) {
                    return new CouponParserES(couponRule, couponRule2);
                }
            } else if (str.equals("en")) {
                return new CouponParserEN(couponRule);
            }
        } else if (str.equals("de")) {
            return new CouponParserDE(couponRule, couponRule2);
        }
        throw new IllegalArgumentException("Unsupported language : ".concat(str));
    }
}
