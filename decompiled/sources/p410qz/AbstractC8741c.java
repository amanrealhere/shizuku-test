package p410qz;

import b50.AbstractC1064d;
import c50.C1558b;
import com.samsung.android.sdk.cover.ScoverState;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: qz.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8741c extends AbstractC8792t implements InterfaceC8806y, InterfaceC8744d {

    /* JADX INFO: renamed from: b */
    public static final C8735a f36623b = new C8735a(1, AbstractC8741c.class);

    /* JADX INFO: renamed from: c */
    public static final byte[] f36624c = {0};

    /* JADX INFO: renamed from: d */
    public static final char[] f36625d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a */
    public final byte[] f36626a;

    public AbstractC8741c(byte[] bArr) {
        this.f36626a = bArr;
    }

    /* JADX INFO: renamed from: B */
    public static AbstractC8741c m17952B(byte[] bArr) {
        int length = bArr.length;
        if (length < 1) {
            throw new IllegalArgumentException("truncated BIT STRING detected");
        }
        int i11 = bArr[0] & 255;
        if (i11 > 0) {
            if (i11 > 7 || length < 2) {
                throw new IllegalArgumentException("invalid pad bits detected");
            }
            byte b9 = bArr[length - 1];
            if (b9 != ((byte) ((ScoverState.TYPE_NFC_SMART_COVER << i11) & b9))) {
                return new C8761i1(bArr);
            }
        }
        return new C8778o0(bArr);
    }

    /* JADX INFO: renamed from: D */
    public static AbstractC8741c m17953D(Object obj) {
        if (obj == null || (obj instanceof AbstractC8741c)) {
            return (AbstractC8741c) obj;
        }
        if (obj instanceof InterfaceC8753g) {
            AbstractC8792t abstractC8792tMo2505f = ((InterfaceC8753g) obj).mo2505f();
            if (abstractC8792tMo2505f instanceof AbstractC8741c) {
                return (AbstractC8741c) abstractC8792tMo2505f;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (AbstractC8741c) f36623b.m2702L0((byte[]) obj);
            } catch (IOException e2) {
                throw AbstractC1064d.m2613A(e2, "failed to construct BIT STRING from byte[]");
            }
        }
        throw new IllegalArgumentException("illegal object in getInstance: ".concat(obj.getClass().getName()));
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: A */
    public AbstractC8792t mo17944A() {
        return new C8761i1(this.f36626a);
    }

    /* JADX INFO: renamed from: C */
    public final byte[] m17954C() {
        byte[] bArr = this.f36626a;
        if (bArr.length == 1) {
            return AbstractC8786r.f36713c;
        }
        int i11 = bArr[0] & 255;
        byte[] bArrM2659t = AbstractC1064d.m2659t(1, bArr.length, bArr);
        int length = bArrM2659t.length - 1;
        bArrM2659t[length] = (byte) (((byte) (ScoverState.TYPE_NFC_SMART_COVER << i11)) & bArrM2659t[length]);
        return bArrM2659t;
    }

    /* JADX INFO: renamed from: E */
    public final byte[] m17955E() {
        byte[] bArr = this.f36626a;
        if (bArr[0] == 0) {
            return bArr.length == 1 ? AbstractC8786r.f36713c : AbstractC1064d.m2659t(1, bArr.length, bArr);
        }
        throw new IllegalStateException("attempt to get non-octet aligned data from BIT STRING");
    }

    /* JADX INFO: renamed from: F */
    public final int m17956F() {
        byte[] bArr = this.f36626a;
        int iMin = Math.min(5, bArr.length - 1);
        int i11 = 0;
        for (int i12 = 1; i12 < iMin; i12++) {
            i11 |= (255 & bArr[i12]) << ((i12 - 1) * 8);
        }
        if (1 > iMin || iMin >= 5) {
            return i11;
        }
        return ((((byte) (bArr[iMin] & (ScoverState.TYPE_NFC_SMART_COVER << (bArr[0] & 255)))) & 255) << ((iMin - 1) * 8)) | i11;
    }

    @Override // p410qz.InterfaceC8806y
    /* JADX INFO: renamed from: h */
    public final String mo10909h() {
        try {
            byte[] encoded = getEncoded();
            StringBuilder sb2 = new StringBuilder((encoded.length * 2) + 1);
            sb2.append('#');
            for (int i11 = 0; i11 != encoded.length; i11++) {
                byte b9 = encoded[i11];
                char[] cArr = f36625d;
                sb2.append(cArr[(b9 >>> 4) & 15]);
                sb2.append(cArr[b9 & 15]);
            }
            return sb2.toString();
        } catch (IOException e2) {
            throw new C1558b(2, e2, "Internal error encoding BitString");
        }
    }

    @Override // p410qz.AbstractC8792t, p410qz.AbstractC8774n
    public final int hashCode() {
        byte[] bArr = this.f36626a;
        if (bArr.length < 2) {
            return 1;
        }
        int i11 = bArr[0] & 255;
        int length = bArr.length;
        int i12 = length - 1;
        byte b9 = (byte) ((ScoverState.TYPE_NFC_SMART_COVER << i11) & bArr[i12]);
        while (true) {
            i12--;
            if (i12 < 0) {
                return (length * 257) ^ b9;
            }
            length = (length * 257) ^ bArr[i12];
        }
    }

    @Override // p410qz.InterfaceC8744d
    /* JADX INFO: renamed from: j */
    public final InputStream mo17957j() {
        byte[] bArr = this.f36626a;
        return new ByteArrayInputStream(bArr, 1, bArr.length - 1);
    }

    @Override // p410qz.InterfaceC8744d
    /* JADX INFO: renamed from: k */
    public final int mo17958k() {
        return this.f36626a[0] & 255;
    }

    @Override // p410qz.InterfaceC8788r1
    /* JADX INFO: renamed from: l */
    public final AbstractC8792t mo17959l() {
        return this;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: q */
    public final boolean mo17939q(AbstractC8792t abstractC8792t) {
        if (!(abstractC8792t instanceof AbstractC8741c)) {
            return false;
        }
        byte[] bArr = ((AbstractC8741c) abstractC8792t).f36626a;
        byte[] bArr2 = this.f36626a;
        int length = bArr2.length;
        if (bArr.length != length) {
            return false;
        }
        if (length == 1) {
            return true;
        }
        int i11 = length - 1;
        for (int i12 = 0; i12 < i11; i12++) {
            if (bArr2[i12] != bArr[i12]) {
                return false;
            }
        }
        int i13 = bArr2[0] & 255;
        byte b9 = bArr2[i11];
        int i14 = ScoverState.TYPE_NFC_SMART_COVER << i13;
        return ((byte) (b9 & i14)) == ((byte) (bArr[i11] & i14));
    }

    public String toString() {
        return mo10909h();
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: z */
    public AbstractC8792t mo17943z() {
        return new C8778o0(this.f36626a);
    }

    public AbstractC8741c(byte[] bArr, int i11) {
        if (bArr == null) {
            throw new NullPointerException("'data' cannot be null");
        }
        if (i11 > 7 || i11 < 0) {
            throw new IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
        }
        if (bArr.length == 0 && i11 != 0) {
            throw new IllegalArgumentException("zero length data with non-zero pad bits");
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length + 1];
        System.arraycopy(bArr, 0, bArr2, 1, length);
        bArr2[0] = (byte) i11;
        this.f36626a = bArr2;
    }
}
