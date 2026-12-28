package p295lx;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p086d7.C3950h;
import p106dy.C4075x;
import p271kx.C6444d;
import p271kx.C6452l;
import p271kx.InterfaceC6456p;
import p329nx.C7694l;
import p432rv.C9218p0;
import p432rv.InterfaceC9203i;
import p565xw.AbstractC12138e;

/* JADX INFO: renamed from: lx.g */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6988g implements InterfaceC7001m0 {

    /* JADX INFO: renamed from: a */
    public int f30064a;

    /* JADX INFO: renamed from: b */
    public final C6444d f30065b;

    public AbstractC6988g(InterfaceC6456p storageManager) {
        AbstractC6405j.m14278f(storageManager, "storageManager");
        this.f30065b = new C6444d((C6452l) storageManager, new C3950h(19, this), new C4075x(13, this));
    }

    /* JADX INFO: renamed from: b */
    public abstract Collection mo13433b();

    /* JADX INFO: renamed from: c */
    public abstract AbstractC7022x mo15128c();

    /* JADX INFO: renamed from: d */
    public abstract C9218p0 mo13434d();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof InterfaceC7001m0) && obj.hashCode() == hashCode()) {
            InterfaceC7001m0 interfaceC7001m0 = (InterfaceC7001m0) obj;
            if (interfaceC7001m0.getParameters().size() == getParameters().size()) {
                InterfaceC9203i interfaceC9203iMo13435f = mo13435f();
                InterfaceC9203i interfaceC9203iMo13435f2 = interfaceC7001m0.mo13435f();
                if (interfaceC9203iMo13435f2 == null || C7694l.m16254f(interfaceC9203iMo13435f) || AbstractC12138e.m21579n(interfaceC9203iMo13435f) || C7694l.m16254f(interfaceC9203iMo13435f2) || AbstractC12138e.m21579n(interfaceC9203iMo13435f2)) {
                    return false;
                }
                return mo15130j(interfaceC9203iMo13435f2);
            }
        }
        return false;
    }

    public final int hashCode() {
        int i11 = this.f30064a;
        if (i11 != 0) {
            return i11;
        }
        InterfaceC9203i interfaceC9203iMo13435f = mo13435f();
        int iIdentityHashCode = (C7694l.m16254f(interfaceC9203iMo13435f) || AbstractC12138e.m21579n(interfaceC9203iMo13435f)) ? System.identityHashCode(this) : AbstractC12138e.m21572g(interfaceC9203iMo13435f).f41887a.hashCode();
        this.f30064a = iIdentityHashCode;
        return iIdentityHashCode;
    }

    @Override // p295lx.InterfaceC7001m0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final List mo15193g() {
        return ((C6986f) this.f30065b.invoke()).f30062b;
    }

    /* JADX INFO: renamed from: j */
    public abstract boolean mo15130j(InterfaceC9203i interfaceC9203i);

    /* JADX INFO: renamed from: k */
    public List mo15195k(List list) {
        return list;
    }
}
