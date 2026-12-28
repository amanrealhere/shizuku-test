package p578y9;

import com.samsung.android.ocr.AbstractC2834b;
import com.sec.spac.core.domain.model.AttestationBundle;
import com.sec.spac.shaded.google.protobuf.C3520y1;
import java.nio.ByteBuffer;
import java.time.Instant;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.AbstractC6405j;
import p099dq.AbstractC4012c;
import p483up.AbstractC10390a;
import p566xx.AbstractC12151a;

/* JADX INFO: renamed from: y9.dd */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12363dd {
    /* JADX INFO: renamed from: a */
    public static Cipher m21887a(int i11, byte[] nonce, long j11, SecretKeySpec key, boolean z9) {
        byte[] bytes;
        AbstractC6405j.m14278f(nonce, "nonce");
        AbstractC6405j.m14278f(key, "key");
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.putLong(j11);
        byte[] bArr = new byte[nonce.length];
        for (int i12 = 0; i12 < 8; i12++) {
            bArr[(nonce.length - 8) + i12] = byteBufferAllocate.get(i12);
        }
        int length = nonce.length;
        for (int i13 = 0; i13 < length; i13++) {
            bArr[i13] = (byte) (bArr[i13] ^ nonce[i13]);
        }
        GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, bArr);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(i11, key, gCMParameterSpec);
        if (z9) {
            if (z9) {
                bytes = "final".getBytes(AbstractC12151a.f46090a);
                AbstractC6405j.m14277e(bytes, "getBytes(...)");
            } else {
                bytes = null;
            }
            cipher.updateAAD(bytes);
        }
        return cipher;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m21888b(String model, AttestationBundle bundle) {
        boolean zM21883b;
        AbstractC6405j.m14278f(model, "model");
        AbstractC6405j.m14278f(bundle, "bundle");
        try {
            if (bundle.getReportData().getModelName().length() != 0 && AbstractC6405j.m14274b(bundle.getReportData().getModelName(), model)) {
                C3520y1 expiredAt = bundle.getReportData().getExpiredAt();
                if (!(expiredAt == null ? false : Instant.ofEpochSecond(expiredAt.m10764w(), expiredAt.m10763v()).isAfter(Instant.now()))) {
                    AbstractC4012c.m11454f("AttestationBundleVerifier", "bundle expired at " + bundle.getReportData().getExpiredAt(), null);
                    return false;
                }
                int i11 = AbstractC10390a.f41616a[bundle.getMode().ordinal()];
                if (i11 == 1) {
                    zM21883b = AbstractC12351d1.m21883b(bundle);
                } else if (i11 != 2) {
                    AbstractC4012c.m11454f("AttestationBundleVerifier", "unsupported attestation mode " + bundle.getMode(), null);
                    zM21883b = false;
                } else {
                    zM21883b = AbstractC12351d1.m21882a(bundle);
                }
                if (zM21883b) {
                    AbstractC4012c.m11451c("AttestationBundleVerifier", "bundle verification succeeded: model=" + model + " mode=" + bundle.getMode());
                }
                return zM21883b;
            }
            AbstractC4012c.m11454f("AttestationBundleVerifier", "bundle model '" + bundle.getReportData().getModelName() + "' != '" + model + "'", null);
            return false;
        } catch (Exception e2) {
            AbstractC2834b.m8480A("verification failed: ", e2.getMessage(), "AttestationBundleVerifier", null);
            return false;
        }
    }
}
