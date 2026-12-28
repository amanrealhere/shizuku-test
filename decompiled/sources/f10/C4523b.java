package f10;

import b50.AbstractC1064d;
import com.samsung.android.security.keystore.AttestationUtils;
import e10.InterfaceC4167a;
import java.util.Hashtable;
import l00.C6485f0;

/* JADX INFO: renamed from: f10.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4523b implements InterfaceC4524c {

    /* JADX INFO: renamed from: h */
    public static final byte[] f22188h = {1};

    /* JADX INFO: renamed from: i */
    public static final Hashtable f22189i;

    /* JADX INFO: renamed from: a */
    public C6485f0 f22190a;

    /* JADX INFO: renamed from: b */
    public byte[] f22191b;

    /* JADX INFO: renamed from: c */
    public byte[] f22192c;

    /* JADX INFO: renamed from: d */
    public long f22193d;

    /* JADX INFO: renamed from: e */
    public InterfaceC4167a f22194e;

    /* JADX INFO: renamed from: f */
    public int f22195f;

    /* JADX INFO: renamed from: g */
    public int f22196g;

    static {
        Hashtable hashtable = new Hashtable();
        f22189i = hashtable;
        hashtable.put("SHA-1", 440);
        hashtable.put("SHA-224", 440);
        hashtable.put(AttestationUtils.PUBKEY_DIGEST_ALGORITHM, 440);
        hashtable.put("SHA-512/256", 440);
        hashtable.put("SHA-512/224", 440);
        hashtable.put("SHA-384", 888);
        hashtable.put("SHA-512", 888);
    }

    /* JADX INFO: renamed from: c */
    public static void m11945c(byte[] bArr, byte[] bArr2) {
        int i11 = 0;
        for (int i12 = 1; i12 <= bArr2.length; i12++) {
            int i13 = (bArr[bArr.length - i12] & 255) + (bArr2[bArr2.length - i12] & 255) + i11;
            i11 = i13 > 255 ? 1 : 0;
            bArr[bArr.length - i12] = (byte) i13;
        }
        for (int length = bArr2.length + 1; length <= bArr.length; length++) {
            int i14 = (bArr[bArr.length - length] & 255) + i11;
            i11 = i14 > 255 ? 1 : 0;
            bArr[bArr.length - length] = (byte) i14;
        }
    }

    @Override // f10.InterfaceC4524c
    /* JADX INFO: renamed from: a */
    public final int mo11937a(byte[] bArr, boolean z9) {
        C6485f0 c6485f0 = this.f22190a;
        int length = bArr.length * 8;
        if (length > 262144) {
            throw new IllegalArgumentException("Number of bits per request limited to 262144");
        }
        if (this.f22193d > 140737488355328L) {
            return -1;
        }
        if (z9) {
            mo11938b(null);
        }
        byte[] bArr2 = this.f22191b;
        c6485f0.getClass();
        int i11 = length / 8;
        int i12 = i11 / 64;
        int length2 = bArr2.length;
        byte[] bArr3 = new byte[length2];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        byte[] bArr4 = new byte[i11];
        byte[] bArr5 = new byte[64];
        for (int i13 = 0; i13 <= i12; i13++) {
            c6485f0.mo11227e(0, length2, bArr3);
            c6485f0.mo11225c(0, bArr5);
            int i14 = i13 * 64;
            int i15 = i11 - i14;
            if (i15 > 64) {
                i15 = 64;
            }
            System.arraycopy(bArr5, 0, bArr4, i14, i15);
            m11945c(bArr3, f22188h);
        }
        byte[] bArr6 = this.f22191b;
        int length3 = bArr6.length + 1;
        byte[] bArr7 = new byte[length3];
        System.arraycopy(bArr6, 0, bArr7, 1, bArr6.length);
        bArr7[0] = 3;
        c6485f0.getClass();
        byte[] bArr8 = new byte[64];
        c6485f0.mo11227e(0, length3, bArr7);
        c6485f0.mo11225c(0, bArr8);
        m11945c(this.f22191b, bArr8);
        m11945c(this.f22191b, this.f22192c);
        long j11 = this.f22193d;
        m11945c(this.f22191b, new byte[]{(byte) (j11 >> 24), (byte) (j11 >> 16), (byte) (j11 >> 8), (byte) j11});
        this.f22193d++;
        System.arraycopy(bArr4, 0, bArr, 0, bArr.length);
        return length;
    }

    @Override // f10.InterfaceC4524c
    /* JADX INFO: renamed from: b */
    public final void mo11938b(byte[] bArr) {
        byte[] bArrMo11568b = this.f22194e.mo11568b();
        if (bArrMo11568b.length < (this.f22195f + 7) / 8) {
            throw new IllegalStateException("Insufficient entropy provided by entropy source");
        }
        byte[] bArrM2654o = AbstractC1064d.m2654o(f22188h, this.f22191b, bArrMo11568b, bArr);
        C6485f0 c6485f0 = this.f22190a;
        int i11 = this.f22196g;
        byte[] bArrM11946a = AbstractC4525d.m11946a(c6485f0, bArrM2654o, i11);
        this.f22191b = bArrM11946a;
        byte[] bArr2 = new byte[bArrM11946a.length + 1];
        bArr2[0] = 0;
        System.arraycopy(bArrM11946a, 0, bArr2, 1, bArrM11946a.length);
        this.f22192c = AbstractC4525d.m11946a(c6485f0, bArr2, i11);
        this.f22193d = 1L;
    }
}
