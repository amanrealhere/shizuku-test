package p378pv;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p295lx.AbstractC6976b;
import p295lx.AbstractC6979c;
import p295lx.C6989g0;
import p295lx.C6993i0;
import p358ov.AbstractC8047q;
import p432rv.AbstractC9231w;
import p432rv.C9218p0;
import p432rv.InterfaceC9182a0;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9224s0;
import p488uv.AbstractC10426b0;
import p489uw.C10469b;
import p512vx.AbstractC10850a;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: pv.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C8274b extends AbstractC6976b {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C8275c f34847c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8274b(C8275c c8275c) {
        super(c8275c.f34854e);
        this.f34847c = c8275c;
    }

    @Override // p295lx.AbstractC6988g
    /* JADX INFO: renamed from: b */
    public final Collection mo13433b() {
        List<C10469b> listM15780j;
        Iterable iterableM15779i;
        C8275c c8275c = this.f34847c;
        int i11 = c8275c.f34850H;
        AbstractC8284l abstractC8284l = c8275c.f34856s;
        C8280h c8280h = C8280h.f34857c;
        if (AbstractC6405j.m14274b(abstractC8284l, c8280h)) {
            listM15780j = AbstractC7333p.m15779i(C8275c.f34848X);
        } else if (AbstractC6405j.m14274b(abstractC8284l, C8281i.f34858c)) {
            listM15780j = AbstractC7333p.m15780j(C8275c.f34849Y, new C10469b(AbstractC8047q.f34099l, c8280h.m17374a(i11)));
        } else {
            C8283k c8283k = C8283k.f34860c;
            if (AbstractC6405j.m14274b(abstractC8284l, c8283k)) {
                listM15780j = AbstractC7333p.m15779i(C8275c.f34848X);
            } else {
                if (!AbstractC6405j.m14274b(abstractC8284l, C8282j.f34859c)) {
                    int i12 = AbstractC10850a.f43180a;
                    throw new IllegalStateException("should not be called");
                }
                listM15780j = AbstractC7333p.m15780j(C8275c.f34849Y, new C10469b(AbstractC8047q.f34093f, c8283k.m17374a(i11)));
            }
        }
        InterfaceC9182a0 interfaceC9182a0Mo14041j = ((AbstractC10426b0) c8275c.f34855f).mo14041j();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listM15780j, 10));
        for (C10469b c10469b : listM15780j) {
            InterfaceC9196f interfaceC9196fM18477d = AbstractC9231w.m18477d(interfaceC9182a0Mo14041j, c10469b);
            if (interfaceC9196fM18477d == null) {
                throw new IllegalStateException(("Built-in class " + c10469b + " not found").toString());
            }
            List list = c8275c.f34853Q;
            int size = interfaceC9196fM18477d.mo13451s().getParameters().size();
            AbstractC6405j.m14278f(list, "<this>");
            if (size < 0) {
                throw new IllegalArgumentException(AbstractC8471a.m17546g(size, "Requested element count ", " is less than zero.").toString());
            }
            if (size == 0) {
                iterableM15779i = C7339v.f30921a;
            } else {
                int size2 = list.size();
                if (size >= size2) {
                    iterableM15779i = AbstractC7332o.m15762v0(list);
                } else if (size == 1) {
                    iterableM15779i = AbstractC7333p.m15779i(AbstractC7332o.m15729Q(list));
                } else {
                    ArrayList arrayList2 = new ArrayList(size);
                    if (list instanceof RandomAccess) {
                        for (int i13 = size2 - size; i13 < size2; i13++) {
                            arrayList2.add(list.get(i13));
                        }
                    } else {
                        ListIterator listIterator = list.listIterator(size2 - size);
                        while (listIterator.hasNext()) {
                            arrayList2.add(listIterator.next());
                        }
                    }
                    iterableM15779i = arrayList2;
                }
            }
            ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(iterableM15779i, 10));
            Iterator it = iterableM15779i.iterator();
            while (it.hasNext()) {
                arrayList3.add(new C6989g0(((InterfaceC9224s0) it.next()).mo14055n()));
            }
            C6993i0.f30074b.getClass();
            arrayList.add(AbstractC6979c.m15158t(C6993i0.f30075c, interfaceC9196fM18477d, arrayList3));
        }
        return AbstractC7332o.m15762v0(arrayList);
    }

    @Override // p295lx.AbstractC6988g
    /* JADX INFO: renamed from: d */
    public final C9218p0 mo13434d() {
        return C9218p0.f38096c;
    }

    @Override // p295lx.AbstractC6976b, p295lx.InterfaceC7001m0
    /* JADX INFO: renamed from: f */
    public final InterfaceC9203i mo13435f() {
        return this.f34847c;
    }

    @Override // p295lx.InterfaceC7001m0
    public final List getParameters() {
        return this.f34847c.f34853Q;
    }

    @Override // p295lx.InterfaceC7001m0
    /* JADX INFO: renamed from: h */
    public final boolean mo13436h() {
        return true;
    }

    @Override // p295lx.AbstractC6976b
    /* JADX INFO: renamed from: m */
    public final InterfaceC9196f mo13435f() {
        return this.f34847c;
    }

    public final String toString() {
        return this.f34847c.toString();
    }
}
