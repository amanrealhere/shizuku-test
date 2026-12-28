package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon;

import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.ClassificationRule;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.CouponRule;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.LanguageCode;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/CouponExtractorFactory;", "", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CouponExtractorFactory {

    /* JADX INFO: renamed from: a */
    public static final CouponExtractorFactory f17334a = new CouponExtractorFactory();

    private CouponExtractorFactory() {
    }

    /* JADX INFO: renamed from: a */
    public static CouponExtractor m8158a(String str, Map map) {
        ClassificationRule classificationRule;
        ClassificationRule classificationRule2;
        ClassificationRule classificationRule3;
        ClassificationRule classificationRule4;
        ClassificationRule classificationRule5;
        ClassificationRule classificationRule6;
        ClassificationRule classificationRule7;
        ClassificationRule classificationRule8;
        ClassificationRule classificationRule9;
        ClassificationRule classificationRule10;
        ClassificationRule classificationRule11;
        ClassificationRule classificationRule12;
        ClassificationRule classificationRule13;
        int iHashCode = str.hashCode();
        CouponRule coupon = null;
        if (iHashCode != 3201) {
            if (iHashCode != 3241) {
                if (iHashCode != 3246) {
                    if (iHashCode != 3276) {
                        if (iHashCode != 3371) {
                            if (iHashCode != 3383) {
                                if (iHashCode != 3428) {
                                    if (iHashCode == 3588 && str.equals("pt")) {
                                        CouponRule coupon2 = (map == null || (classificationRule13 = (ClassificationRule) map.get(LanguageCode.PT.getLanguage())) == null) ? null : classificationRule13.getCoupon();
                                        if (map != null && (classificationRule12 = (ClassificationRule) map.get(LanguageCode.EN.getLanguage())) != null) {
                                            coupon = classificationRule12.getCoupon();
                                        }
                                        return new CouponExtractorPT(coupon2, coupon);
                                    }
                                } else if (str.equals("ko")) {
                                    if (map != null && (classificationRule11 = (ClassificationRule) map.get(LanguageCode.KO.getLanguage())) != null) {
                                        coupon = classificationRule11.getCoupon();
                                    }
                                    return new CouponExtractorKO(coupon);
                                }
                            } else if (str.equals("ja")) {
                                if (map != null && (classificationRule10 = (ClassificationRule) map.get(LanguageCode.JA.getLanguage())) != null) {
                                    coupon = classificationRule10.getCoupon();
                                }
                                return new CouponExtractorJA(coupon);
                            }
                        } else if (str.equals("it")) {
                            CouponRule coupon3 = (map == null || (classificationRule9 = (ClassificationRule) map.get(LanguageCode.IT.getLanguage())) == null) ? null : classificationRule9.getCoupon();
                            if (map != null && (classificationRule8 = (ClassificationRule) map.get(LanguageCode.EN.getLanguage())) != null) {
                                coupon = classificationRule8.getCoupon();
                            }
                            return new CouponExtractorIT(coupon3, coupon);
                        }
                    } else if (str.equals("fr")) {
                        CouponRule coupon4 = (map == null || (classificationRule7 = (ClassificationRule) map.get(LanguageCode.FR.getLanguage())) == null) ? null : classificationRule7.getCoupon();
                        if (map != null && (classificationRule6 = (ClassificationRule) map.get(LanguageCode.EN.getLanguage())) != null) {
                            coupon = classificationRule6.getCoupon();
                        }
                        return new CouponExtractorFR(coupon4, coupon);
                    }
                } else if (str.equals("es")) {
                    CouponRule coupon5 = (map == null || (classificationRule5 = (ClassificationRule) map.get(LanguageCode.ES.getLanguage())) == null) ? null : classificationRule5.getCoupon();
                    if (map != null && (classificationRule4 = (ClassificationRule) map.get(LanguageCode.EN.getLanguage())) != null) {
                        coupon = classificationRule4.getCoupon();
                    }
                    return new CouponExtractorES(coupon5, coupon);
                }
            } else if (str.equals("en")) {
                if (map != null && (classificationRule3 = (ClassificationRule) map.get(LanguageCode.EN.getLanguage())) != null) {
                    coupon = classificationRule3.getCoupon();
                }
                return new CouponExtractorEN(coupon);
            }
        } else if (str.equals("de")) {
            CouponRule coupon6 = (map == null || (classificationRule2 = (ClassificationRule) map.get(LanguageCode.DE.getLanguage())) == null) ? null : classificationRule2.getCoupon();
            if (map != null && (classificationRule = (ClassificationRule) map.get(LanguageCode.EN.getLanguage())) != null) {
                coupon = classificationRule.getCoupon();
            }
            return new CouponExtractorDE(coupon6, coupon);
        }
        throw new IllegalArgumentException("Unsupported language : ".concat(str));
    }
}
