package p410qz;

import b50.AbstractC1064d;
import java.io.IOException;
import java.util.Arrays;
import p334o2.C7783n;

/* JADX INFO: renamed from: qz.f1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8752f1 extends AbstractC8792t implements InterfaceC8806y {

    /* JADX INFO: renamed from: b */
    public static final C8735a f36642b = new C8735a(22, C8752f1.class);

    /* JADX INFO: renamed from: c */
    public static final char[] f36643c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a */
    public final byte[] f36644a;

    public C8752f1(byte[] bArr) {
        this.f36644a = bArr;
    }

    /* JADX INFO: renamed from: B */
    public static void m17967B(int i11, StringBuilder sb2) {
        char[] cArr = f36643c;
        sb2.append(cArr[(i11 >>> 4) & 15]);
        sb2.append(cArr[i11 & 15]);
    }

    @Override // p410qz.InterfaceC8806y
    /* JADX INFO: renamed from: h */
    public final String mo10909h() {
        int i11;
        byte[] bArr = this.f36644a;
        int length = bArr.length;
        StringBuilder sb2 = new StringBuilder(((C7783n.m16456r(length) + length) * 2) + 3);
        sb2.append("#1C");
        if (length < 128) {
            m17967B(length, sb2);
        } else {
            byte[] bArr2 = new byte[5];
            int i12 = length;
            int i13 = 5;
            while (true) {
                i11 = i13 - 1;
                bArr2[i11] = (byte) i12;
                i12 >>>= 8;
                if (i12 == 0) {
                    break;
                }
                i13 = i11;
            }
            int i14 = i13 - 2;
            bArr2[i14] = (byte) (128 | (5 - i11));
            while (true) {
                int i15 = i14 + 1;
                m17967B(bArr2[i14], sb2);
                if (i15 >= 5) {
                    break;
                }
                i14 = i15;
            }
        }
        for (byte b9 : bArr) {
            m17967B(b9, sb2);
        }
        return sb2.toString();
    }

    @Override // p410qz.AbstractC8792t, p410qz.AbstractC8774n
    public final int hashCode() {
        return AbstractC1064d.m2664y(this.f36644a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: q */
    public final boolean mo17939q(AbstractC8792t abstractC8792t) {
        if (abstractC8792t instanceof C8752f1) {
            return Arrays.equals(this.f36644a, ((C8752f1) abstractC8792t).f36644a);
        }
        return false;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: r */
    public final void mo17940r(C7783n c7783n, boolean z9) throws IOException {
        c7783n.m16465H(28, z9, this.f36644a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: s */
    public final boolean mo17941s() {
        return false;
    }

    public final String toString() {
        return mo10909h();
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: v */
    public final int mo17942v(boolean z9) {
        return C7783n.m16457t(this.f36644a.length, z9);
    }
}
