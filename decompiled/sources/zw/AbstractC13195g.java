package zw;

import kotlin.jvm.internal.AbstractC6405j;
import p295lx.AbstractC7022x;
import p432rv.InterfaceC9182a0;

/* JADX INFO: renamed from: zw.g */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC13195g {

    /* JADX INFO: renamed from: a */
    public final Object f48430a;

    public AbstractC13195g(Object obj) {
        this.f48430a = obj;
    }

    /* JADX INFO: renamed from: a */
    public abstract AbstractC7022x mo22665a(InterfaceC9182a0 interfaceC9182a0);

    /* JADX INFO: renamed from: b */
    public Object mo22666b() {
        return this.f48430a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        Object objMo22666b = mo22666b();
        AbstractC13195g abstractC13195g = obj instanceof AbstractC13195g ? (AbstractC13195g) obj : null;
        return AbstractC6405j.m14274b(objMo22666b, abstractC13195g != null ? abstractC13195g.mo22666b() : null);
    }

    public final int hashCode() {
        Object objMo22666b = mo22666b();
        if (objMo22666b != null) {
            return objMo22666b.hashCode();
        }
        return 0;
    }

    public String toString() {
        return String.valueOf(mo22666b());
    }
}
