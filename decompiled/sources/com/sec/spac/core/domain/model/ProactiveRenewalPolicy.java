package com.sec.spac.core.domain.model;

import com.samsung.android.security.keystore.AttestationUtils;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p566xx.AbstractC12151a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0007¨\u0006\n"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/ProactiveRenewalPolicy;", "", "", "MIN_RESCHEDULE_SECONDS", "J", "", "TOKEN_LTT", "Ljava/lang/String;", "TOKEN_FPT", "TOKEN_OTT", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class ProactiveRenewalPolicy {
    public static final ProactiveRenewalPolicy INSTANCE = new ProactiveRenewalPolicy();
    public static final long MIN_RESCHEDULE_SECONDS = 60;
    public static final String TOKEN_FPT = "fpt";
    public static final String TOKEN_LTT = "ltt";
    public static final String TOKEN_OTT = "ott";

    /* JADX INFO: renamed from: a */
    public static long m10262a(long j11, long j12, long j13, long j14, RenewalWindow renewalWindow, String jitterSeed, String str) {
        Long lValueOf;
        AbstractC6405j.m14278f(renewalWindow, "renewalWindow");
        AbstractC6405j.m14278f(jitterSeed, "jitterSeed");
        long j15 = j11 - j13;
        long jLongValue = 1;
        if (j14 > 1) {
            j15 = j14;
        }
        if (j15 <= 1) {
            lValueOf = null;
        } else if (j12 <= 0 || j12 >= j15) {
            long j16 = j15 / 4;
            if (j16 < 1) {
                j16 = 1;
            }
            long j17 = j15 - 1;
            if (j16 > j17) {
                j16 = j17;
            }
            lValueOf = Long.valueOf(j16);
        } else {
            lValueOf = Long.valueOf(j12);
        }
        if (lValueOf != null) {
            jLongValue = lValueOf.longValue();
        } else if (j15 > 1) {
            long j18 = j15 / 4;
            if (j18 < 1) {
                j18 = 1;
            }
            jLongValue = j15 - 1;
            if (j18 <= jLongValue) {
                jLongValue = j18;
            }
        }
        long j19 = j11 - jLongValue;
        Long lM10264c = m10264c(j11, renewalWindow, jitterSeed, str);
        return lM10264c != null ? Math.min(j19, lM10264c.longValue()) : j19;
    }

    /* JADX INFO: renamed from: b */
    public static RenewalWindow m10263b(RenewalWindow renewalWindow, long j11, long j12) {
        if (!renewalWindow.m10281e()) {
            RenewalWindow.INSTANCE.getClass();
            return RenewalWindow.DISABLED;
        }
        long j13 = j12 > 0 ? j11 - j12 : j11;
        if (j11 <= 0 || renewalWindow.getStartBeforeExpirySeconds() < j13) {
            return renewalWindow;
        }
        RenewalWindow.INSTANCE.getClass();
        return RenewalWindow.DISABLED;
    }

    /* JADX INFO: renamed from: c */
    public static Long m10264c(long j11, RenewalWindow renewalWindow, String jitterSeed, String str) {
        AbstractC6405j.m14278f(renewalWindow, "renewalWindow");
        AbstractC6405j.m14278f(jitterSeed, "jitterSeed");
        if (!renewalWindow.m10281e()) {
            return null;
        }
        long jM10280d = renewalWindow.m10280d();
        long j12 = 0;
        if (jM10280d <= 0) {
            return null;
        }
        String str2 = jitterSeed + '|' + str + '|' + j11 + '|' + renewalWindow.getStartBeforeExpirySeconds() + '|' + renewalWindow.getEndBeforeExpirySeconds();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM);
            byte[] bytes = str2.getBytes(AbstractC12151a.f46090a);
            AbstractC6405j.m14277e(bytes, "getBytes(...)");
            byte[] bArrDigest = messageDigest.digest(bytes);
            for (int i11 = 0; i11 < 8; i11++) {
                j12 = (j12 << 8) | (((long) bArrDigest[i11]) & 255);
            }
            j12 = (Long.MAX_VALUE & j12) % jM10280d;
        } catch (NoSuchAlgorithmException unused) {
        }
        return Long.valueOf((j11 - renewalWindow.getEndBeforeExpirySeconds()) - j12);
    }

    /* JADX INFO: renamed from: d */
    public static Long m10265d(Long l11, long j11, long j12, long j13, RenewalWindow renewalWindow, String jitterSeed, String str) {
        AbstractC6405j.m14278f(renewalWindow, "renewalWindow");
        AbstractC6405j.m14278f(jitterSeed, "jitterSeed");
        if (l11 == null) {
            return null;
        }
        if (l11.longValue() - j12 <= 0) {
            return 0L;
        }
        long jM10262a = m10262a(l11.longValue(), j11, j12, j13, renewalWindow, jitterSeed, str) - j12;
        return Long.valueOf(jM10262a >= 0 ? jM10262a : 0L);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m10266e(long j11, Long l11, long j12, long j13) {
        if (j11 <= 0) {
            return true;
        }
        return Math.min((j12 > 1L ? 1 : (j12 == 1L ? 0 : -1)) > 0 ? j13 + j12 : l11.longValue(), l11.longValue()) > j11;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m10267f(long j11, Long l11, long j12, long j13, long j14) {
        if (l11 == null) {
            return false;
        }
        if (j11 <= 0) {
            return true;
        }
        return Math.min(((j12 > 1L ? 1 : (j12 == 1L ? 0 : -1)) <= 0 || (j14 > 0L ? 1 : (j14 == 0L ? 0 : -1)) <= 0) ? l11.longValue() : ((j13 + j12) / j14) * j14, l11.longValue()) > j11;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m10268g(Long l11, long j11, RenewalWindow renewalWindow, String jitterSeed) {
        Long lM10264c;
        AbstractC6405j.m14278f(renewalWindow, "renewalWindow");
        AbstractC6405j.m14278f(jitterSeed, "jitterSeed");
        return renewalWindow.m10281e() && (lM10264c = m10264c(l11.longValue(), renewalWindow, jitterSeed, TOKEN_OTT)) != null && j11 >= lM10264c.longValue();
    }
}
