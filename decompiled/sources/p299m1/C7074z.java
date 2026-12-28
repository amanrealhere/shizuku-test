package p299m1;

import kotlin.jvm.internal.AbstractC6405j;
import p274l1.C6520e;
import p522w9.AbstractC11285rd;

/* JADX INFO: renamed from: m1.z */
/* JADX INFO: loaded from: classes.dex */
public final class C7074z extends AbstractC7038a0 {

    /* JADX INFO: renamed from: a */
    public final C6520e f30222a;

    /* JADX INFO: renamed from: b */
    public final C7051h f30223b;

    public C7074z(C6520e c6520e) {
        C7051h c7051hM15267f;
        this.f30222a = c6520e;
        if (AbstractC11285rd.m20547a(c6520e)) {
            c7051hM15267f = null;
        } else {
            c7051hM15267f = AbstractC7044d0.m15267f();
            InterfaceC7042c0.m15260b(c7051hM15267f, c6520e);
        }
        this.f30223b = c7051hM15267f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C7074z) {
            return AbstractC6405j.m14274b(this.f30222a, ((C7074z) obj).f30222a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f30222a.hashCode();
    }
}
