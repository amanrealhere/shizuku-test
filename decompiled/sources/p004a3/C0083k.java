package p004a3;

import java.util.Arrays;

/* JADX INFO: renamed from: a3.k */
/* JADX INFO: loaded from: classes.dex */
public final class C0083k implements Comparable {

    /* JADX INFO: renamed from: L */
    public EnumC0082j f209L;

    /* JADX INFO: renamed from: a */
    public boolean f213a;

    /* JADX INFO: renamed from: e */
    public float f217e;

    /* JADX INFO: renamed from: b */
    public int f214b = -1;

    /* JADX INFO: renamed from: c */
    public int f215c = -1;

    /* JADX INFO: renamed from: d */
    public int f216d = 0;

    /* JADX INFO: renamed from: f */
    public boolean f218f = false;

    /* JADX INFO: renamed from: s */
    public final float[] f219s = new float[9];

    /* JADX INFO: renamed from: H */
    public final float[] f208H = new float[9];

    /* JADX INFO: renamed from: M */
    public C0075c[] f210M = new C0075c[16];

    /* JADX INFO: renamed from: Q */
    public int f211Q = 0;

    /* JADX INFO: renamed from: X */
    public int f212X = 0;

    public C0083k(EnumC0082j enumC0082j) {
        this.f209L = enumC0082j;
    }

    /* JADX INFO: renamed from: a */
    public final void m292a(C0075c c0075c) {
        int i11 = 0;
        while (true) {
            int i12 = this.f211Q;
            if (i11 >= i12) {
                C0075c[] c0075cArr = this.f210M;
                if (i12 >= c0075cArr.length) {
                    this.f210M = (C0075c[]) Arrays.copyOf(c0075cArr, c0075cArr.length * 2);
                }
                C0075c[] c0075cArr2 = this.f210M;
                int i13 = this.f211Q;
                c0075cArr2[i13] = c0075c;
                this.f211Q = i13 + 1;
                return;
            }
            if (this.f210M[i11] == c0075c) {
                return;
            } else {
                i11++;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m293b(C0075c c0075c) {
        int i11 = this.f211Q;
        int i12 = 0;
        while (i12 < i11) {
            if (this.f210M[i12] == c0075c) {
                while (i12 < i11 - 1) {
                    C0075c[] c0075cArr = this.f210M;
                    int i13 = i12 + 1;
                    c0075cArr[i12] = c0075cArr[i13];
                    i12 = i13;
                }
                this.f211Q--;
                return;
            }
            i12++;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m294c() {
        this.f209L = EnumC0082j.UNKNOWN;
        this.f216d = 0;
        this.f214b = -1;
        this.f215c = -1;
        this.f217e = 0.0f;
        this.f218f = false;
        int i11 = this.f211Q;
        for (int i12 = 0; i12 < i11; i12++) {
            this.f210M[i12] = null;
        }
        this.f211Q = 0;
        this.f212X = 0;
        this.f213a = false;
        Arrays.fill(this.f208H, 0.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f214b - ((C0083k) obj).f214b;
    }

    /* JADX INFO: renamed from: d */
    public final void m295d(C0077e c0077e, float f11) {
        this.f217e = f11;
        this.f218f = true;
        int i11 = this.f211Q;
        this.f215c = -1;
        for (int i12 = 0; i12 < i11; i12++) {
            this.f210M[i12].m190h(c0077e, this, false);
        }
        this.f211Q = 0;
    }

    /* JADX INFO: renamed from: e */
    public final void m296e(C0077e c0077e, C0075c c0075c) {
        int i11 = this.f211Q;
        for (int i12 = 0; i12 < i11; i12++) {
            this.f210M[i12].mo191i(c0077e, c0075c, false);
        }
        this.f211Q = 0;
    }

    public final String toString() {
        return "" + this.f214b;
    }
}
