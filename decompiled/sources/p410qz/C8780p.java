package p410qz;

import b50.AbstractC1064d;

/* JADX INFO: renamed from: qz.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C8780p {

    /* JADX INFO: renamed from: a */
    public final byte[] f36694a;

    /* JADX INFO: renamed from: b */
    public final int f36695b;

    /* JADX INFO: renamed from: c */
    public final int f36696c;

    public C8780p(byte[] bArr, int i11) {
        int i12;
        this.f36694a = bArr;
        this.f36695b = i11;
        if (bArr == null) {
            i12 = 0;
        } else {
            int i13 = i11 + 1;
            while (true) {
                i11--;
                if (i11 < 0) {
                    break;
                } else {
                    i13 = (i13 * 257) ^ bArr[i11];
                }
            }
            i12 = i13;
        }
        this.f36696c = i12;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C8780p)) {
            return false;
        }
        C8780p c8780p = (C8780p) obj;
        return AbstractC1064d.m2642c(this.f36694a, c8780p.f36694a, this.f36695b, c8780p.f36695b);
    }

    public final int hashCode() {
        return this.f36696c;
    }
}
