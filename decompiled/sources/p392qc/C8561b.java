package p392qc;

import com.google.protobuf.EnumC1814f0;
import java.util.ArrayList;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: qc.b */
/* JADX INFO: loaded from: classes.dex */
public final class C8561b {

    /* JADX INFO: renamed from: a */
    public final boolean f36178a;

    /* JADX INFO: renamed from: b */
    public byte[] f36179b;

    /* JADX INFO: renamed from: c */
    public int f36180c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f36181d;

    /* JADX INFO: renamed from: e */
    public final int f36182e;

    /* JADX INFO: renamed from: f */
    public final int f36183f;

    public C8561b() {
        this(new byte[1000], true);
    }

    /* JADX INFO: renamed from: g */
    public static void m17657g() {
        throw new IndexOutOfBoundsException("attempt to write past the end");
    }

    /* JADX INFO: renamed from: a */
    public final void m17658a(int i11) {
        int i12 = i11 - 1;
        if (i11 < 0 || (i11 & i12) != 0) {
            throw new IllegalArgumentException("bogus alignment");
        }
        int i13 = (this.f36180c + i12) & (~i12);
        if (this.f36178a) {
            m17663f(i13);
        } else if (i13 > this.f36179b.length) {
            m17657g();
            throw null;
        }
        this.f36180c = i13;
    }

    /* JADX INFO: renamed from: b */
    public final void m17659b(int i11, String str) {
        int i12;
        if (this.f36181d == null) {
            return;
        }
        m17662e();
        int size = this.f36181d.size();
        if (size == 0) {
            i12 = 0;
        } else {
            i12 = ((C8560a) this.f36181d.get(size - 1)).f36177a;
        }
        int i13 = this.f36180c;
        if (i12 <= i13) {
            i12 = i13;
        }
        this.f36181d.add(new C8560a(i12, i11 + i12, str));
    }

    /* JADX INFO: renamed from: c */
    public final void m17660c(String str) {
        if (this.f36181d == null) {
            return;
        }
        m17662e();
        this.f36181d.add(new C8560a(this.f36180c, EnumC1814f0.EDITION_MAX_VALUE, str));
    }

    /* JADX INFO: renamed from: d */
    public final boolean m17661d() {
        return this.f36181d != null;
    }

    /* JADX INFO: renamed from: e */
    public final void m17662e() {
        int size;
        ArrayList arrayList = this.f36181d;
        if (arrayList == null || (size = arrayList.size()) == 0) {
            return;
        }
        C8560a c8560a = (C8560a) this.f36181d.get(size - 1);
        int i11 = this.f36180c;
        if (c8560a.f36177a == Integer.MAX_VALUE) {
            c8560a.f36177a = i11;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m17663f(int i11) {
        byte[] bArr = this.f36179b;
        if (bArr.length < i11) {
            byte[] bArr2 = new byte[(i11 * 2) + 1000];
            System.arraycopy(bArr, 0, bArr2, 0, this.f36180c);
            this.f36179b = bArr2;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m17664h(byte[] bArr) {
        int length = bArr.length;
        int i11 = this.f36180c;
        int i12 = i11 + length;
        if ((length | i12) < 0 || length > bArr.length) {
            throw new IndexOutOfBoundsException(AbstractC0073a.m156h(bArr.length, i12, "; 0..!", new StringBuilder("bytes.length ")));
        }
        if (this.f36178a) {
            m17663f(i12);
        } else if (i12 > this.f36179b.length) {
            m17657g();
            throw null;
        }
        System.arraycopy(bArr, 0, this.f36179b, i11, length);
        this.f36180c = i12;
    }

    /* JADX INFO: renamed from: i */
    public final void m17665i(int i11) {
        int i12 = this.f36180c;
        int i13 = i12 + 1;
        if (this.f36178a) {
            m17663f(i13);
        } else if (i13 > this.f36179b.length) {
            m17657g();
            throw null;
        }
        this.f36179b[i12] = (byte) i11;
        this.f36180c = i13;
    }

    /* JADX INFO: renamed from: j */
    public final void m17666j(int i11) {
        int i12 = this.f36180c;
        int i13 = i12 + 4;
        if (this.f36178a) {
            m17663f(i13);
        } else if (i13 > this.f36179b.length) {
            m17657g();
            throw null;
        }
        byte[] bArr = this.f36179b;
        bArr[i12] = (byte) i11;
        bArr[i12 + 1] = (byte) (i11 >> 8);
        bArr[i12 + 2] = (byte) (i11 >> 16);
        bArr[i12 + 3] = (byte) (i11 >> 24);
        this.f36180c = i13;
    }

    /* JADX INFO: renamed from: k */
    public final void m17667k(int i11) {
        int i12 = this.f36180c;
        int i13 = i12 + 2;
        if (this.f36178a) {
            m17663f(i13);
        } else if (i13 > this.f36179b.length) {
            m17657g();
            throw null;
        }
        byte[] bArr = this.f36179b;
        bArr[i12] = (byte) i11;
        bArr[i12 + 1] = (byte) (i11 >> 8);
        this.f36180c = i13;
    }

    /* JADX INFO: renamed from: l */
    public final void m17668l(int i11) {
        if (this.f36178a) {
            m17663f(this.f36180c + 5);
        }
        int i12 = i11 >> 7;
        int i13 = (Integer.MIN_VALUE & i11) == 0 ? 0 : -1;
        int i14 = i11;
        int i15 = i12;
        boolean z9 = true;
        while (z9) {
            z9 = (i15 == i13 && (i15 & 1) == ((i14 >> 6) & 1)) ? false : true;
            m17665i((byte) ((i14 & 127) | (z9 ? 128 : 0)));
            i14 = i15;
            i15 >>= 7;
        }
    }

    /* JADX INFO: renamed from: m */
    public final int m17669m(int i11) {
        if (this.f36178a) {
            m17663f(this.f36180c + 5);
        }
        int i12 = this.f36180c;
        while (true) {
            int i13 = i11;
            i11 >>>= 7;
            if (i11 == 0) {
                m17665i((byte) (i13 & 127));
                return this.f36180c - i12;
            }
            m17665i((byte) ((i13 & 127) | 128));
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m17670n(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("count < 0");
        }
        int i12 = this.f36180c + i11;
        if (this.f36178a) {
            m17663f(i12);
        } else if (i12 > this.f36179b.length) {
            m17657g();
            throw null;
        }
        this.f36180c = i12;
    }

    public C8561b(byte[] bArr, boolean z9) {
        this.f36178a = z9;
        this.f36179b = bArr;
        this.f36180c = 0;
        this.f36181d = null;
        this.f36182e = 0;
        this.f36183f = 0;
    }
}
