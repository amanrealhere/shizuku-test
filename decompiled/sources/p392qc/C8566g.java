package p392qc;

import com.arcsoft.libarccommon.utils.ArcCommonLog;

/* JADX INFO: renamed from: qc.g */
/* JADX INFO: loaded from: classes.dex */
public final class C8566g extends AbstractC8567h {

    /* JADX INFO: renamed from: e */
    public static final C8566g f36192e;

    /* JADX INFO: renamed from: b */
    public int[] f36193b;

    /* JADX INFO: renamed from: c */
    public int f36194c;

    /* JADX INFO: renamed from: d */
    public boolean f36195d;

    static {
        C8566g c8566g = new C8566g(0);
        f36192e = c8566g;
        c8566g.f36196a = false;
    }

    public C8566g(int i11) {
        super(true);
        try {
            this.f36193b = new int[i11];
            this.f36194c = 0;
            this.f36195d = true;
        } catch (NegativeArraySizeException unused) {
            throw new IllegalArgumentException("size < 0");
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m17675d(int i11) {
        m17678c();
        int i12 = this.f36194c;
        int[] iArr = this.f36193b;
        if (i12 == iArr.length) {
            int[] iArr2 = new int[((i12 * 3) / 2) + 10];
            System.arraycopy(iArr, 0, iArr2, 0, i12);
            this.f36193b = iArr2;
        }
        int[] iArr3 = this.f36193b;
        int i13 = this.f36194c;
        int i14 = i13 + 1;
        this.f36194c = i14;
        iArr3[i13] = i11;
        if (!this.f36195d || i14 <= 1) {
            return;
        }
        this.f36195d = i11 >= iArr3[i13 + (-1)];
    }

    /* JADX INFO: renamed from: e */
    public final int m17676e(int i11) {
        if (i11 >= this.f36194c) {
            throw new IndexOutOfBoundsException("n >= size()");
        }
        try {
            return this.f36193b[i11];
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new IndexOutOfBoundsException("n < 0");
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C8566g)) {
            return false;
        }
        C8566g c8566g = (C8566g) obj;
        if (this.f36195d != c8566g.f36195d || this.f36194c != c8566g.f36194c) {
            return false;
        }
        for (int i11 = 0; i11 < this.f36194c; i11++) {
            if (this.f36193b[i11] != c8566g.f36193b[i11]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m17677f(int i11, int i12) {
        m17678c();
        if (i11 >= this.f36194c) {
            throw new IndexOutOfBoundsException("n >= size()");
        }
        try {
            this.f36193b[i11] = i12;
            this.f36195d = false;
        } catch (ArrayIndexOutOfBoundsException unused) {
            if (i11 < 0) {
                throw new IllegalArgumentException("n < 0");
            }
        }
    }

    public final int hashCode() {
        int i11 = 0;
        for (int i12 = 0; i12 < this.f36194c; i12++) {
            i11 = (i11 * 31) + this.f36193b[i12];
        }
        return i11;
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer((this.f36194c * 5) + 10);
        stringBuffer.append('{');
        for (int i11 = 0; i11 < this.f36194c; i11++) {
            if (i11 != 0) {
                stringBuffer.append(ArcCommonLog.TAG_COMMA);
            }
            stringBuffer.append(this.f36193b[i11]);
        }
        stringBuffer.append('}');
        return stringBuffer.toString();
    }
}
