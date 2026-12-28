package p463ty;

import p005a4.C0099k;
import p027b4.C0998f;
import sy.AbstractC9564c;

/* JADX INFO: renamed from: ty.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C9908g extends C0998f {

    /* JADX INFO: renamed from: d */
    public final AbstractC9564c f40580d;

    /* JADX INFO: renamed from: e */
    public int f40581e;

    public C9908g(C0099k c0099k, AbstractC9564c abstractC9564c) {
        super((Object) c0099k, 10, false);
        this.f40580d = abstractC9564c;
    }

    @Override // p027b4.C0998f
    /* JADX INFO: renamed from: D */
    public final void mo2544D() {
        m2569w(' ');
    }

    @Override // p027b4.C0998f
    /* JADX INFO: renamed from: E */
    public final void mo2545E() {
        this.f40581e--;
    }

    @Override // p027b4.C0998f
    /* JADX INFO: renamed from: p */
    public final void mo2562p() {
        this.f4148b = true;
        this.f40581e++;
    }

    @Override // p027b4.C0998f
    /* JADX INFO: renamed from: s */
    public final void mo2565s() {
        this.f4148b = false;
        m2572z("\n");
        int i11 = this.f40581e;
        for (int i12 = 0; i12 < i11; i12++) {
            m2572z(this.f40580d.f39264a.f39292f);
        }
    }

    @Override // p027b4.C0998f
    /* JADX INFO: renamed from: t */
    public final void mo2566t() {
        if (this.f4148b) {
            this.f4148b = false;
        } else {
            mo2565s();
        }
    }
}
