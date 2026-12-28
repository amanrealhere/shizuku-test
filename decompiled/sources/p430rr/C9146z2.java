package p430rr;

import androidx.fragment.app.C0468m0;
import ec.C4223b;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p403qr.EnumC8665s1;
import p578y9.AbstractC12544nf;
import p578y9.AbstractC12580pf;
import p578y9.AbstractC12616rf;

/* JADX INFO: renamed from: rr.z2 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9146z2 {

    /* JADX INFO: renamed from: g */
    public static final C4223b f37995g = new C4223b("io.grpc.internal.ManagedChannelServiceConfig.MethodInfo", 2);

    /* JADX INFO: renamed from: a */
    public final Long f37996a;

    /* JADX INFO: renamed from: b */
    public final Boolean f37997b;

    /* JADX INFO: renamed from: c */
    public final Integer f37998c;

    /* JADX INFO: renamed from: d */
    public final Integer f37999d;

    /* JADX INFO: renamed from: e */
    public final C9136x4 f38000e;

    /* JADX INFO: renamed from: f */
    public final C9044k1 f38001f;

    public C9146z2(Map map, boolean z9, int i11, int i12) {
        long j11;
        boolean z11;
        C9136x4 c9136x4;
        C9044k1 c9044k1;
        this.f37996a = AbstractC9027h5.m18337l("timeout", map);
        this.f37997b = AbstractC9027h5.m18328c("waitForReady", map);
        Integer numM18334i = AbstractC9027h5.m18334i("maxResponseMessageBytes", map);
        this.f37998c = numM18334i;
        if (numM18334i != null) {
            AbstractC12580pf.m22106c("maxInboundMessageSize %s exceeds bounds", numM18334i, numM18334i.intValue() >= 0);
        }
        Integer numM18334i2 = AbstractC9027h5.m18334i("maxRequestMessageBytes", map);
        this.f37999d = numM18334i2;
        if (numM18334i2 != null) {
            AbstractC12580pf.m22106c("maxOutboundMessageSize %s exceeds bounds", numM18334i2, numM18334i2.intValue() >= 0);
        }
        Map mapM18335j = z9 ? AbstractC9027h5.m18335j("retryPolicy", map) : null;
        if (mapM18335j == null) {
            j11 = 0;
            c9136x4 = null;
            z11 = true;
        } else {
            Integer numM18334i3 = AbstractC9027h5.m18334i("maxAttempts", mapM18335j);
            AbstractC12580pf.m22112i(numM18334i3, "maxAttempts cannot be empty");
            int iIntValue = numM18334i3.intValue();
            AbstractC12580pf.m22105b(iIntValue, "maxAttempts must be greater than 1: %s", iIntValue >= 2);
            int iMin = Math.min(iIntValue, i11);
            Long lM18337l = AbstractC9027h5.m18337l("initialBackoff", mapM18335j);
            AbstractC12580pf.m22112i(lM18337l, "initialBackoff cannot be empty");
            long jLongValue = lM18337l.longValue();
            AbstractC12580pf.m22109f(jLongValue > 0, "initialBackoffNanos must be greater than 0: %s", jLongValue);
            Long lM18337l2 = AbstractC9027h5.m18337l("maxBackoff", mapM18335j);
            AbstractC12580pf.m22112i(lM18337l2, "maxBackoff cannot be empty");
            long jLongValue2 = lM18337l2.longValue();
            j11 = 0;
            z11 = true;
            AbstractC12580pf.m22109f(jLongValue2 > 0, "maxBackoff must be greater than 0: %s", jLongValue2);
            Double dM18333h = AbstractC9027h5.m18333h("backoffMultiplier", mapM18335j);
            AbstractC12580pf.m22112i(dM18333h, "backoffMultiplier cannot be empty");
            double dDoubleValue = dM18333h.doubleValue();
            AbstractC12580pf.m22106c("backoffMultiplier must be greater than 0: %s", dM18333h, dDoubleValue > 0.0d);
            Long lM18337l3 = AbstractC9027h5.m18337l("perAttemptRecvTimeout", mapM18335j);
            AbstractC12580pf.m22106c("perAttemptRecvTimeout cannot be negative: %s", lM18337l3, lM18337l3 == null || lM18337l3.longValue() >= 0);
            Set setM18330e = AbstractC9027h5.m18330e("retryableStatusCodes", mapM18335j);
            AbstractC12616rf.m22144a("%s is required in retry policy", "retryableStatusCodes", setM18330e != null);
            AbstractC12616rf.m22144a("%s must not contain OK", "retryableStatusCodes", !setM18330e.contains(EnumC8665s1.OK));
            AbstractC12580pf.m22108e((lM18337l3 == null && setM18330e.isEmpty()) ? false : true, "retryableStatusCodes cannot be empty without perAttemptRecvTimeout");
            c9136x4 = new C9136x4(iMin, jLongValue, jLongValue2, dDoubleValue, lM18337l3, setM18330e);
        }
        this.f38000e = c9136x4;
        Map mapM18335j2 = z9 ? AbstractC9027h5.m18335j("hedgingPolicy", map) : null;
        if (mapM18335j2 == null) {
            c9044k1 = null;
        } else {
            Integer numM18334i4 = AbstractC9027h5.m18334i("maxAttempts", mapM18335j2);
            AbstractC12580pf.m22112i(numM18334i4, "maxAttempts cannot be empty");
            int iIntValue2 = numM18334i4.intValue();
            AbstractC12580pf.m22105b(iIntValue2, "maxAttempts must be greater than 1: %s", iIntValue2 >= 2 ? z11 : false);
            int iMin2 = Math.min(iIntValue2, i12);
            Long lM18337l4 = AbstractC9027h5.m18337l("hedgingDelay", mapM18335j2);
            AbstractC12580pf.m22112i(lM18337l4, "hedgingDelay cannot be empty");
            long jLongValue3 = lM18337l4.longValue();
            AbstractC12580pf.m22109f(jLongValue3 >= j11 ? z11 : false, "hedgingDelay must not be negative: %s", jLongValue3);
            Set setM18330e2 = AbstractC9027h5.m18330e("nonFatalStatusCodes", mapM18335j2);
            if (setM18330e2 == null) {
                setM18330e2 = Collections.unmodifiableSet(EnumSet.noneOf(EnumC8665s1.class));
            } else {
                AbstractC12616rf.m22144a("%s must not contain OK", "nonFatalStatusCodes", !setM18330e2.contains(EnumC8665s1.OK));
            }
            c9044k1 = new C9044k1(iMin2, jLongValue3, setM18330e2);
        }
        this.f38001f = c9044k1;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C9146z2)) {
            return false;
        }
        C9146z2 c9146z2 = (C9146z2) obj;
        return Objects.equals(this.f37996a, c9146z2.f37996a) && Objects.equals(this.f37997b, c9146z2.f37997b) && Objects.equals(this.f37998c, c9146z2.f37998c) && Objects.equals(this.f37999d, c9146z2.f37999d) && Objects.equals(this.f38000e, c9146z2.f38000e) && Objects.equals(this.f38001f, c9146z2.f38001f);
    }

    public final int hashCode() {
        return Objects.hash(this.f37996a, this.f37997b, this.f37998c, this.f37999d, this.f38000e, this.f38001f);
    }

    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        c0468m0M22073b.m1372j(this.f37996a, "timeoutNanos");
        c0468m0M22073b.m1372j(this.f37997b, "waitForReady");
        c0468m0M22073b.m1372j(this.f37998c, "maxInboundMessageSize");
        c0468m0M22073b.m1372j(this.f37999d, "maxOutboundMessageSize");
        c0468m0M22073b.m1372j(this.f38000e, "retryPolicy");
        c0468m0M22073b.m1372j(this.f38001f, "hedgingPolicy");
        return c0468m0M22073b.toString();
    }
}
