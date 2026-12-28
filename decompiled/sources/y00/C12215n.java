package y00;

/* JADX INFO: renamed from: y00.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C12215n {

    /* JADX INFO: renamed from: a */
    public final byte[] f46296a = new byte[16];

    /* JADX INFO: renamed from: b */
    public int f46297b;

    /* JADX INFO: renamed from: c */
    public long f46298c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C12216o f46299d;

    public C12215n(C12216o c12216o) {
        this.f46299d = c12216o;
    }

    /* JADX INFO: renamed from: a */
    public final void m21763a(int i11, int i12, byte[] bArr) {
        int i13;
        int i14 = this.f46297b;
        int i15 = 16 - i14;
        byte[] bArr2 = this.f46296a;
        C12216o c12216o = this.f46299d;
        if (i14 <= 0 || i12 < i15) {
            i13 = i12;
            i15 = 0;
        } else {
            System.arraycopy(bArr, i11, bArr2, i14, i15);
            C12216o.m21765m(bArr2, c12216o.f46303d, 0, 16);
            c12216o.m21768n(c12216o.f46303d);
            i13 = i12 - i15;
            this.f46297b = 0;
        }
        while (i13 >= 16) {
            C12216o.m21765m(bArr, c12216o.f46303d, i11 + i15, 16);
            c12216o.m21768n(c12216o.f46303d);
            i15 += 16;
            i13 -= 16;
        }
        if (i13 > 0) {
            System.arraycopy(bArr, i11 + i15, bArr2, this.f46297b, i13);
            this.f46297b += i13;
        }
        this.f46298c += (long) i12;
    }
}
