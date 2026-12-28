package p410qz;

/* JADX INFO: renamed from: qz.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C8756h {

    /* JADX INFO: renamed from: d */
    public static final InterfaceC8753g[] f36647d = new InterfaceC8753g[0];

    /* JADX INFO: renamed from: a */
    public InterfaceC8753g[] f36648a;

    /* JADX INFO: renamed from: b */
    public int f36649b;

    /* JADX INFO: renamed from: c */
    public boolean f36650c;

    public C8756h() {
        this(10);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC8753g[] m17968b(InterfaceC8753g[] interfaceC8753gArr) {
        return interfaceC8753gArr.length < 1 ? f36647d : (InterfaceC8753g[]) interfaceC8753gArr.clone();
    }

    /* JADX INFO: renamed from: a */
    public final void m17969a(InterfaceC8753g interfaceC8753g) {
        if (interfaceC8753g == null) {
            throw new NullPointerException("'element' cannot be null");
        }
        InterfaceC8753g[] interfaceC8753gArr = this.f36648a;
        int length = interfaceC8753gArr.length;
        int i11 = this.f36649b + 1;
        if (this.f36650c | (i11 > length)) {
            InterfaceC8753g[] interfaceC8753gArr2 = new InterfaceC8753g[Math.max(interfaceC8753gArr.length, (i11 >> 1) + i11)];
            System.arraycopy(this.f36648a, 0, interfaceC8753gArr2, 0, this.f36649b);
            this.f36648a = interfaceC8753gArr2;
            this.f36650c = false;
        }
        this.f36648a[this.f36649b] = interfaceC8753g;
        this.f36649b = i11;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC8753g m17970c(int i11) {
        if (i11 < this.f36649b) {
            return this.f36648a[i11];
        }
        throw new ArrayIndexOutOfBoundsException(i11 + " >= " + this.f36649b);
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC8753g[] m17971d() {
        int i11 = this.f36649b;
        if (i11 == 0) {
            return f36647d;
        }
        InterfaceC8753g[] interfaceC8753gArr = this.f36648a;
        if (interfaceC8753gArr.length == i11) {
            this.f36650c = true;
            return interfaceC8753gArr;
        }
        InterfaceC8753g[] interfaceC8753gArr2 = new InterfaceC8753g[i11];
        System.arraycopy(interfaceC8753gArr, 0, interfaceC8753gArr2, 0, i11);
        return interfaceC8753gArr2;
    }

    public C8756h(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("'initialCapacity' must not be negative");
        }
        this.f36648a = i11 == 0 ? f36647d : new InterfaceC8753g[i11];
        this.f36649b = 0;
        this.f36650c = false;
    }
}
