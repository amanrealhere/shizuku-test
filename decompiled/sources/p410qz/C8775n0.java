package p410qz;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import p334o2.C7783n;
import p474u9.AbstractC10256s6;

/* JADX INFO: renamed from: qz.n0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8775n0 extends AbstractC8792t implements InterfaceC8806y {

    /* JADX INFO: renamed from: b */
    public static final C8735a f36689b = new C8735a(0, C8775n0.class);

    /* JADX INFO: renamed from: a */
    public final char[] f36690a;

    public C8775n0(String str) {
        if (str == null) {
            throw new NullPointerException("'string' cannot be null");
        }
        this.f36690a = str.toCharArray();
    }

    /* JADX INFO: renamed from: B */
    public static C8775n0 m18008B(C8785q1 c8785q1) throws IOException {
        int iM18024d = c8785q1.m18024d();
        if ((iM18024d & 1) != 0) {
            throw new IOException("malformed BMPString encoding encountered");
        }
        int i11 = iM18024d / 2;
        char[] cArr = new char[i11];
        byte[] bArr = new byte[8];
        int i12 = 0;
        int i13 = 0;
        while (iM18024d >= 8) {
            if (AbstractC10256s6.m19526c(c8785q1, bArr, 0, 8) != 8) {
                throw new EOFException("EOF encountered in middle of BMPString");
            }
            cArr[i13] = (char) ((bArr[0] << 8) | (bArr[1] & 255));
            cArr[i13 + 1] = (char) ((bArr[2] << 8) | (bArr[3] & 255));
            cArr[i13 + 2] = (char) ((bArr[4] << 8) | (bArr[5] & 255));
            cArr[i13 + 3] = (char) ((bArr[6] << 8) | (bArr[7] & 255));
            i13 += 4;
            iM18024d -= 8;
        }
        if (iM18024d > 0) {
            if (AbstractC10256s6.m19526c(c8785q1, bArr, 0, iM18024d) != iM18024d) {
                throw new EOFException("EOF encountered in middle of BMPString");
            }
            do {
                int i14 = i12 + 1;
                int i15 = bArr[i12] << 8;
                i12 += 2;
                cArr[i13] = (char) ((bArr[i14] & 255) | i15);
                i13++;
            } while (i12 < iM18024d);
        }
        if (c8785q1.m18024d() == 0 && i11 == i13) {
            return new C8775n0(cArr);
        }
        throw new IllegalStateException();
    }

    @Override // p410qz.InterfaceC8806y
    /* JADX INFO: renamed from: h */
    public final String mo10909h() {
        return new String(this.f36690a);
    }

    @Override // p410qz.AbstractC8792t, p410qz.AbstractC8774n
    public final int hashCode() {
        char[] cArr = this.f36690a;
        if (cArr == null) {
            return 0;
        }
        int length = cArr.length;
        int i11 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i11;
            }
            i11 = (i11 * 257) ^ cArr[length];
        }
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: q */
    public final boolean mo17939q(AbstractC8792t abstractC8792t) {
        if (abstractC8792t instanceof C8775n0) {
            return Arrays.equals(this.f36690a, ((C8775n0) abstractC8792t).f36690a);
        }
        return false;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: r */
    public final void mo17940r(C7783n c7783n, boolean z9) throws IOException {
        char[] cArr = this.f36690a;
        int length = cArr.length;
        c7783n.m16468L(30, z9);
        c7783n.m16463F(length * 2);
        byte[] bArr = new byte[8];
        int i11 = length & (-4);
        int i12 = 0;
        while (i12 < i11) {
            char c11 = cArr[i12];
            char c12 = cArr[i12 + 1];
            char c13 = cArr[i12 + 2];
            char c14 = cArr[i12 + 3];
            i12 += 4;
            bArr[0] = (byte) (c11 >> '\b');
            bArr[1] = (byte) c11;
            bArr[2] = (byte) (c12 >> '\b');
            bArr[3] = (byte) c12;
            bArr[4] = (byte) (c13 >> '\b');
            bArr[5] = (byte) c13;
            bArr[6] = (byte) (c14 >> '\b');
            bArr[7] = (byte) c14;
            c7783n.m16462E(bArr, 0, 8);
        }
        if (i12 < length) {
            int i13 = 0;
            do {
                char c15 = cArr[i12];
                i12++;
                int i14 = i13 + 1;
                bArr[i13] = (byte) (c15 >> '\b');
                i13 += 2;
                bArr[i14] = (byte) c15;
            } while (i12 < length);
            c7783n.m16462E(bArr, 0, i13);
        }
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
        return C7783n.m16457t(this.f36690a.length * 2, z9);
    }

    public C8775n0(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("'string' cannot be null");
        }
        int length = bArr.length;
        if ((length & 1) != 0) {
            throw new IllegalArgumentException("malformed BMPString encoding encountered");
        }
        int i11 = length / 2;
        char[] cArr = new char[i11];
        for (int i12 = 0; i12 != i11; i12++) {
            int i13 = i12 * 2;
            cArr[i12] = (char) ((bArr[i13 + 1] & 255) | (bArr[i13] << 8));
        }
        this.f36690a = cArr;
    }

    public C8775n0(char[] cArr) {
        this.f36690a = cArr;
    }
}
