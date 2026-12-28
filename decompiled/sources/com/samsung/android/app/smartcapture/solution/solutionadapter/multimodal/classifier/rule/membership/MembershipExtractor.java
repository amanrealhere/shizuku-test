package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.membership;

import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.solution.model.BarcodeEntity;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.MembershipRule;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic.ENTITY_TYPE;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic.EntropicEntityExtractor;
import java.io.IOException;
import java.util.EnumMap;
import java.util.EnumSet;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/membership/MembershipExtractor;", "", "Companion", "Membership", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class MembershipExtractor {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f17459b = 0;

    /* JADX INFO: renamed from: a */
    public final MembershipRule f17460a;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/membership/MembershipExtractor$Companion;", "", "<init>", "()V", "TAG", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/membership/MembershipExtractor$Membership;", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class Membership {

        /* JADX INFO: renamed from: a */
        public final String f17461a;

        /* JADX INFO: renamed from: b */
        public final Bitmap f17462b;

        /* JADX INFO: renamed from: c */
        public final BarcodeEntity f17463c;

        public Membership(String str, Bitmap screenImg, BarcodeEntity barcodeEntity) {
            AbstractC6405j.m14278f(screenImg, "screenImg");
            this.f17461a = str;
            this.f17462b = screenImg;
            this.f17463c = barcodeEntity;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Membership)) {
                return false;
            }
            Membership membership = (Membership) obj;
            return AbstractC6405j.m14274b(this.f17461a, membership.f17461a) && AbstractC6405j.m14274b(this.f17462b, membership.f17462b) && this.f17463c.equals(membership.f17463c);
        }

        public final int hashCode() {
            String str = this.f17461a;
            int iHashCode = str == null ? 0 : str.hashCode();
            int iHashCode2 = this.f17462b.hashCode();
            return Boolean.hashCode(false) + ((this.f17463c.hashCode() + ((iHashCode2 + (iHashCode * 31)) * 961)) * 31);
        }

        public final String toString() {
            return "Membership(membershipName=" + this.f17461a + ", screenImg=" + this.f17462b + ", membershipImg=null, barcodeData=" + this.f17463c + ", isMembershipImg=false)";
        }
    }

    static {
        new Companion(0);
    }

    public MembershipExtractor(MembershipRule membershipRule) {
        this.f17460a = membershipRule;
    }

    /* JADX INFO: renamed from: c */
    public static EnumMap m8215c(Context context, String str, EnumSet enumSet) {
        try {
            return EntropicEntityExtractor.m8203a(context, str, enumSet);
        } catch (IOException e2) {
            Log.m6502b("BLoom entities", e2.toString());
            return new EnumMap(ENTITY_TYPE.class);
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo8216a(Context context, String str);

    /* JADX INFO: renamed from: b */
    public abstract String mo8217b();
}
