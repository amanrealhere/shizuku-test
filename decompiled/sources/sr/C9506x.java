package sr;

import p227iz.C5906g;

/* JADX INFO: renamed from: sr.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C9506x {

    /* JADX INFO: renamed from: a */
    public final C5906g f39096a;

    /* JADX INFO: renamed from: b */
    public int f39097b;

    /* JADX INFO: renamed from: c */
    public int f39098c;

    public C9506x(C5906g c5906g, int i11) {
        this.f39096a = c5906g;
        this.f39097b = i11;
    }

    /* JADX INFO: renamed from: a */
    public final void m18666a(byte[] bArr, int i11, int i12) {
        this.f39096a.write(bArr, i11, i12);
        this.f39097b -= i12;
        this.f39098c += i12;
    }
}
