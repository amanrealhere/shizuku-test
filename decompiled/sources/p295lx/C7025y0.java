package p295lx;

import mx.C7398f;

/* JADX INFO: renamed from: lx.y0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7025y0 extends AbstractC7002n {

    /* JADX INFO: renamed from: b */
    public final String f30123b;

    public C7025y0(String str) {
        this.f30123b = str;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0030  */
    /* JADX INFO: renamed from: I0 */
    public static /* synthetic */ void m15224I0(int i11) {
        String str = (i11 == 1 || i11 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 1 || i11 == 4) ? 2 : 3];
        if (i11 == 1) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
        } else if (i11 == 2) {
            objArr[0] = "delegate";
        } else if (i11 == 3) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i11 != 4) {
            objArr[0] = "newAttributes";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
        }
        if (i11 == 1) {
            objArr[1] = "toString";
        } else if (i11 != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
        } else {
            objArr[1] = "refine";
        }
        if (i11 != 1) {
            if (i11 == 2) {
                objArr[2] = "replaceDelegate";
            } else if (i11 == 3) {
                objArr[2] = "refine";
            } else if (i11 != 4) {
                objArr[2] = "replaceAttributes";
            }
        }
        String str2 = String.format(str, objArr);
        if (i11 != 1 && i11 != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p295lx.AbstractC6977b0, p295lx.AbstractC6978b1
    /* JADX INFO: renamed from: A0 */
    public final /* bridge */ /* synthetic */ AbstractC6978b1 mo14016A0(C6993i0 c6993i0) {
        mo14016A0(c6993i0);
        throw null;
    }

    @Override // p295lx.AbstractC6977b0
    /* JADX INFO: renamed from: C0 */
    public final AbstractC6977b0 mo14021u0(boolean z9) {
        throw new IllegalStateException(this.f30123b);
    }

    @Override // p295lx.AbstractC6977b0
    /* JADX INFO: renamed from: E0 */
    public final AbstractC6977b0 mo14016A0(C6993i0 c6993i0) {
        if (c6993i0 != null) {
            throw new IllegalStateException(this.f30123b);
        }
        m15224I0(0);
        throw null;
    }

    @Override // p295lx.AbstractC7002n
    /* JADX INFO: renamed from: F0 */
    public final AbstractC6977b0 mo15119F0() {
        throw new IllegalStateException(this.f30123b);
    }

    @Override // p295lx.AbstractC7002n
    /* JADX INFO: renamed from: G0 */
    public final AbstractC6977b0 mo14022z0(C7398f c7398f) {
        if (c7398f != null) {
            return this;
        }
        m15224I0(3);
        throw null;
    }

    @Override // p295lx.AbstractC7002n
    /* JADX INFO: renamed from: H0 */
    public final AbstractC7002n mo15121H0(AbstractC6977b0 abstractC6977b0) {
        throw new IllegalStateException(this.f30123b);
    }

    @Override // p295lx.AbstractC7002n, p295lx.AbstractC7022x
    /* JADX INFO: renamed from: n0 */
    public final AbstractC7022x mo14022z0(C7398f c7398f) {
        if (c7398f != null) {
            return this;
        }
        m15224I0(3);
        throw null;
    }

    @Override // p295lx.AbstractC6977b0
    public final String toString() {
        String str = this.f30123b;
        if (str != null) {
            return str;
        }
        m15224I0(1);
        throw null;
    }

    @Override // p295lx.AbstractC6977b0, p295lx.AbstractC6978b1
    /* JADX INFO: renamed from: u0 */
    public final /* bridge */ /* synthetic */ AbstractC6978b1 mo14021u0(boolean z9) {
        mo14021u0(z9);
        throw null;
    }

    @Override // p295lx.AbstractC7002n, p295lx.AbstractC6978b1
    /* JADX INFO: renamed from: z0 */
    public final AbstractC6978b1 mo14022z0(C7398f c7398f) {
        if (c7398f != null) {
            return this;
        }
        m15224I0(3);
        throw null;
    }
}
