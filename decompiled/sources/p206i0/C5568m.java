package p206i0;

import androidx.fragment.app.C0436e0;
import p003a2.AbstractC0025f;
import p025b2.C0988h;
import p025b2.InterfaceC0986f;
import p108e0.EnumC4118i0;
import p115e8.C4206c;
import p180h0.C5205e;
import p494v2.EnumC10649j;

/* JADX INFO: renamed from: i0.m */
/* JADX INFO: loaded from: classes.dex */
public final class C5568m implements InterfaceC0986f {

    /* JADX INFO: renamed from: e */
    public static final C5562j f25487e = new C5562j();

    /* JADX INFO: renamed from: a */
    public final C5205e f25488a;

    /* JADX INFO: renamed from: b */
    public final C4206c f25489b;

    /* JADX INFO: renamed from: c */
    public final EnumC10649j f25490c;

    /* JADX INFO: renamed from: d */
    public final EnumC4118i0 f25491d;

    public C5568m(C5205e c5205e, C4206c c4206c, EnumC10649j enumC10649j, EnumC4118i0 enumC4118i0) {
        this.f25488a = c5205e;
        this.f25489b = c4206c;
        this.f25490c = enumC10649j;
        this.f25491d = enumC4118i0;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m13097f(C5560i c5560i, int i11) {
        EnumC4118i0 enumC4118i0 = this.f25491d;
        if (i11 == 5 || i11 == 6) {
            if (enumC4118i0 == EnumC4118i0.Horizontal) {
                return false;
            }
        } else if (i11 == 3 || i11 == 4) {
            if (enumC4118i0 == EnumC4118i0.Vertical) {
                return false;
            }
        } else if (i11 != 1 && i11 != 2) {
            throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
        }
        if (m13098g(i11)) {
            if (c5560i.f25466b >= this.f25488a.f24298a.m12682c().f24356m - 1) {
                return false;
            }
        } else if (c5560i.f25465a <= 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m13098g(int i11) {
        if (i11 == 1) {
            return false;
        }
        if (i11 != 2) {
            if (i11 != 5) {
                if (i11 != 6) {
                    EnumC10649j enumC10649j = this.f25490c;
                    if (i11 == 3) {
                        int i12 = AbstractC5564k.f25471a[enumC10649j.ordinal()];
                        if (i12 != 1) {
                            if (i12 != 2) {
                                throw new C0436e0(7);
                            }
                        }
                    } else {
                        if (i11 != 4) {
                            throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
                        }
                        int i13 = AbstractC5564k.f25471a[enumC10649j.ordinal()];
                        if (i13 != 1) {
                            if (i13 != 2) {
                                throw new C0436e0(7);
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p025b2.InterfaceC0986f
    public final C0988h getKey() {
        return AbstractC0025f.f77a;
    }

    @Override // p025b2.InterfaceC0986f
    public final Object getValue() {
        return this;
    }
}
