package p367p5;

/* JADX INFO: renamed from: p5.d */
/* JADX INFO: loaded from: classes.dex */
public final class C8129d implements InterfaceC8163u {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8163u f34388a;

    /* JADX INFO: renamed from: b */
    public int f34389b = 0;

    /* JADX INFO: renamed from: c */
    public int f34390c = -1;

    /* JADX INFO: renamed from: d */
    public int f34391d = -1;

    /* JADX INFO: renamed from: e */
    public Object f34392e = null;

    public C8129d(InterfaceC8163u interfaceC8163u) {
        this.f34388a = interfaceC8163u;
    }

    @Override // p367p5.InterfaceC8163u
    /* JADX INFO: renamed from: a */
    public final void mo1925a(int i11, int i12) {
        m17260e();
        this.f34388a.mo1925a(i11, i12);
    }

    @Override // p367p5.InterfaceC8163u
    /* JADX INFO: renamed from: b */
    public final void mo1926b(int i11, int i12) {
        int i13;
        if (this.f34389b == 1 && i11 >= (i13 = this.f34390c)) {
            int i14 = this.f34391d;
            if (i11 <= i13 + i14) {
                this.f34391d = i14 + i12;
                this.f34390c = Math.min(i11, i13);
                return;
            }
        }
        m17260e();
        this.f34390c = i11;
        this.f34391d = i12;
        this.f34389b = 1;
    }

    @Override // p367p5.InterfaceC8163u
    /* JADX INFO: renamed from: c */
    public final void mo1927c(int i11, int i12) {
        int i13;
        if (this.f34389b == 2 && (i13 = this.f34390c) >= i11 && i13 <= i11 + i12) {
            this.f34391d += i12;
            this.f34390c = i11;
        } else {
            m17260e();
            this.f34390c = i11;
            this.f34391d = i12;
            this.f34389b = 2;
        }
    }

    @Override // p367p5.InterfaceC8163u
    /* JADX INFO: renamed from: d */
    public final void mo1928d(int i11, int i12, Object obj) {
        int i13;
        int i14;
        int i15;
        if (this.f34389b == 3 && i11 <= (i14 = this.f34391d + (i13 = this.f34390c)) && (i15 = i11 + i12) >= i13 && this.f34392e == obj) {
            this.f34390c = Math.min(i11, i13);
            this.f34391d = Math.max(i14, i15) - this.f34390c;
            return;
        }
        m17260e();
        this.f34390c = i11;
        this.f34391d = i12;
        this.f34392e = obj;
        this.f34389b = 3;
    }

    /* JADX INFO: renamed from: e */
    public final void m17260e() {
        int i11 = this.f34389b;
        if (i11 == 0) {
            return;
        }
        InterfaceC8163u interfaceC8163u = this.f34388a;
        if (i11 == 1) {
            interfaceC8163u.mo1926b(this.f34390c, this.f34391d);
        } else if (i11 == 2) {
            interfaceC8163u.mo1927c(this.f34390c, this.f34391d);
        } else if (i11 == 3) {
            interfaceC8163u.mo1928d(this.f34390c, this.f34391d, this.f34392e);
        }
        this.f34392e = null;
        this.f34389b = 0;
    }
}
