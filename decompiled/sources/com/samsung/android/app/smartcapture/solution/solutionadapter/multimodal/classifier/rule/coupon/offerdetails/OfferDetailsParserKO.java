package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.offerdetails;

import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.CouponRule;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/offerdetails/OfferDetailsParserKO;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/offerdetails/OfferDetailsParser;", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class OfferDetailsParserKO implements OfferDetailsParser {

    /* JADX INFO: renamed from: a */
    public final CouponRule f17374a;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/offerdetails/OfferDetailsParserKO$Companion;", "", "<init>", "()V", "TAG", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public OfferDetailsParserKO(CouponRule couponRule) {
        this.f17374a = couponRule;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.offerdetails.OfferDetailsParser
    /* JADX INFO: renamed from: a */
    public final List mo8172a(String msg) {
        String offerPattern;
        AbstractC6405j.m14278f(msg, "msg");
        Log.m6501a("OfferDetailsParserKO", "Message for offer extraction, length " + msg.length());
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        CouponRule couponRule = this.f17374a;
        Pattern patternCompile = (couponRule == null || (offerPattern = couponRule.getOfferPattern()) == null) ? null : Pattern.compile(offerPattern, 2);
        Matcher matcher = patternCompile != null ? patternCompile.matcher(msg) : null;
        if (matcher != null && matcher.find()) {
            String strGroup = matcher.group();
            AbstractC6405j.m14277e(strGroup, "group(...)");
            arrayList.add(strGroup);
            Log.m6501a("OfferDetailsParserKO", "Extracted offerDetails PATTERNKOOFFER, length " + matcher.group().length());
        }
        Log.m6501a("OfferDetailsParserKO", "Extracted offer:" + arrayList.size());
        Log.m6501a("OfferDetailsParserKO", "::Time:: " + (System.currentTimeMillis() - jCurrentTimeMillis));
        return arrayList;
    }
}
