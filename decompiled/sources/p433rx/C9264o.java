package p433rx;

import java.util.Iterator;
import p295lx.C6990h;
import p490ux.C10484g;

/* JADX INFO: renamed from: rx.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C9264o extends AbstractC9250a {

    /* JADX INFO: renamed from: a */
    public final C6990h f38205a;

    /* JADX INFO: renamed from: b */
    public final int f38206b;

    public C9264o(int i11, C6990h c6990h) {
        this.f38205a = c6990h;
        this.f38206b = i11;
    }

    @Override // p433rx.AbstractC9250a
    /* JADX INFO: renamed from: e */
    public final int mo18492e() {
        return 1;
    }

    @Override // p433rx.AbstractC9250a
    /* JADX INFO: renamed from: f */
    public final void mo18493f(int i11, C6990h c6990h) {
        throw new IllegalStateException();
    }

    @Override // p433rx.AbstractC9250a
    public final Object get(int i11) {
        if (i11 == this.f38206b) {
            return this.f38205a;
        }
        return null;
    }

    @Override // p433rx.AbstractC9250a, java.lang.Iterable
    public final Iterator iterator() {
        return new C10484g(2, this);
    }
}
