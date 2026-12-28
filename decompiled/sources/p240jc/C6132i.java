package p240jc;

import mc.AbstractC7245b;
import mc.C7244a;
import p522w9.AbstractC11211nf;
import p522w9.AbstractC11374wb;
import p545x9.AbstractC11828o6;

/* JADX INFO: renamed from: jc.i */
/* JADX INFO: loaded from: classes.dex */
public final class C6132i {

    /* JADX INFO: renamed from: a */
    public final int f27254a;

    /* JADX INFO: renamed from: b */
    public final int f27255b;

    /* JADX INFO: renamed from: c */
    public final int f27256c;

    /* JADX INFO: renamed from: d */
    public final AbstractC11374wb f27257d;

    /* JADX INFO: renamed from: e */
    public final boolean f27258e;

    public C6132i(int i11, int i12, int i13, AbstractC11374wb abstractC11374wb, boolean z9) {
        if (!AbstractC11211nf.m20511a(i11)) {
            throw new IllegalArgumentException("bogus opcode");
        }
        if (!AbstractC11211nf.m20511a(i12)) {
            throw new IllegalArgumentException("bogus family");
        }
        if (!AbstractC11211nf.m20511a(i13)) {
            throw new IllegalArgumentException("bogus nextOpcode");
        }
        if (abstractC11374wb == null) {
            throw new NullPointerException("format == null");
        }
        this.f27254a = i11;
        this.f27255b = i12;
        this.f27256c = i13;
        this.f27257d = abstractC11374wb;
        this.f27258e = z9;
    }

    /* JADX INFO: renamed from: a */
    public final String m13915a() {
        int i11 = this.f27254a;
        try {
            C7244a c7244a = AbstractC7245b.f30706a[i11 + 1];
            if (c7244a != null) {
                return c7244a.f30704a;
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        throw new IllegalArgumentException("bogus opcode: ".concat(i11 == ((char) i11) ? AbstractC11828o6.m21129b(i11) : AbstractC11828o6.m21130c(i11)));
    }

    public final String toString() {
        return m13915a();
    }
}
