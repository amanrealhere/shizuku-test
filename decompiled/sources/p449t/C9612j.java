package p449t;

import p083d4.AbstractC3913u0;
import p083d4.InterfaceC3911t0;
import p491v.C10625z3;

/* JADX INFO: renamed from: t.j */
/* JADX INFO: loaded from: classes.dex */
public final class C9612j extends AbstractC3913u0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f39729a;

    /* JADX INFO: renamed from: b */
    public boolean f39730b;

    /* JADX INFO: renamed from: c */
    public int f39731c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f39732d;

    public C9612j(C9613k c9613k) {
        this.f39729a = 0;
        this.f39732d = c9613k;
        this.f39730b = false;
        this.f39731c = 0;
    }

    @Override // p083d4.AbstractC3913u0, p083d4.InterfaceC3911t0
    public void onAnimationCancel() {
        switch (this.f39729a) {
            case 1:
                this.f39730b = true;
                break;
        }
    }

    @Override // p083d4.InterfaceC3911t0
    public final void onAnimationEnd() {
        switch (this.f39729a) {
            case 0:
                int i11 = this.f39731c + 1;
                this.f39731c = i11;
                C9613k c9613k = (C9613k) this.f39732d;
                if (i11 == c9613k.f39733a.size()) {
                    InterfaceC3911t0 interfaceC3911t0 = c9613k.f39736d;
                    if (interfaceC3911t0 != null) {
                        interfaceC3911t0.onAnimationEnd();
                    }
                    this.f39731c = 0;
                    this.f39730b = false;
                    c9613k.f39737e = false;
                }
                break;
            default:
                if (!this.f39730b) {
                    ((C10625z3) this.f39732d).f42434a.setVisibility(this.f39731c);
                }
                break;
        }
    }

    @Override // p083d4.AbstractC3913u0, p083d4.InterfaceC3911t0
    public final void onAnimationStart() {
        switch (this.f39729a) {
            case 0:
                if (!this.f39730b) {
                    this.f39730b = true;
                    InterfaceC3911t0 interfaceC3911t0 = ((C9613k) this.f39732d).f39736d;
                    if (interfaceC3911t0 != null) {
                        interfaceC3911t0.onAnimationStart();
                    }
                    break;
                }
                break;
            default:
                ((C10625z3) this.f39732d).f42434a.setVisibility(0);
                break;
        }
    }

    public C9612j(C10625z3 c10625z3, int i11) {
        this.f39729a = 1;
        this.f39732d = c10625z3;
        this.f39731c = i11;
        this.f39730b = false;
    }
}
