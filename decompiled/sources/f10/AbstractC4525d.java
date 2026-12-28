package f10;

import com.samsung.android.security.keystore.AttestationUtils;
import java.util.Hashtable;
import l00.C6485f0;

/* JADX INFO: renamed from: f10.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4525d {

    /* JADX INFO: renamed from: a */
    public static final Hashtable f22197a;

    static {
        Hashtable hashtable = new Hashtable();
        f22197a = hashtable;
        hashtable.put("SHA-1", 128);
        hashtable.put("SHA-224", 192);
        hashtable.put(AttestationUtils.PUBKEY_DIGEST_ALGORITHM, 256);
        hashtable.put("SHA-384", 256);
        hashtable.put("SHA-512", 256);
        hashtable.put("SHA-512/224", 192);
        hashtable.put("SHA-512/256", 256);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m11946a(C6485f0 c6485f0, byte[] bArr, int i11) {
        int i12 = (i11 + 7) / 8;
        byte[] bArr2 = new byte[i12];
        c6485f0.getClass();
        int i13 = i12 / 64;
        byte[] bArr3 = new byte[64];
        int i14 = 1;
        int i15 = 0;
        for (int i16 = 0; i16 <= i13; i16++) {
            c6485f0.mo11226d((byte) i14);
            c6485f0.mo11226d((byte) (i11 >> 24));
            c6485f0.mo11226d((byte) (i11 >> 16));
            c6485f0.mo11226d((byte) (i11 >> 8));
            c6485f0.mo11226d((byte) i11);
            c6485f0.mo11227e(0, bArr.length, bArr);
            c6485f0.mo11225c(0, bArr3);
            int i17 = i16 * 64;
            int i18 = i12 - i17;
            if (i18 > 64) {
                i18 = 64;
            }
            System.arraycopy(bArr3, 0, bArr2, i17, i18);
            i14++;
        }
        int i19 = i11 % 8;
        if (i19 != 0) {
            int i21 = 8 - i19;
            int i22 = 0;
            while (i15 != i12) {
                int i23 = bArr2[i15] & 255;
                bArr2[i15] = (byte) ((i22 << (8 - i21)) | (i23 >>> i21));
                i15++;
                i22 = i23;
            }
        }
        return bArr2;
    }
}
