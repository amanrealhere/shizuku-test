package p225iw;

import aq.C0726b0;
import com.google.protobuf.C1832g6;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import mw.C7376d;
import mw.C7387o;
import p004a3.C0076d;
import p129ew.EnumC4307a;
import p201hw.C5480a;
import p201hw.C5482c;
import p295lx.AbstractC6979c;
import p295lx.AbstractC7022x;
import p295lx.AbstractC7027z0;
import p295lx.EnumC6981c1;
import p295lx.EnumC7023x0;
import p432rv.InterfaceC9211m;
import p488uv.AbstractC10427c;
import p489uw.C10473f;
import p522w9.AbstractC11208nc;
import p564xv.C12108c0;
import p564xv.C12124q;
import sv.InterfaceC9535a;

/* JADX INFO: renamed from: iw.f0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5874f0 extends AbstractC10427c {

    /* JADX INFO: renamed from: X */
    public final C0726b0 f26407X;

    /* JADX INFO: renamed from: Y */
    public final C12108c0 f26408Y;

    /* JADX WARN: Illegal instructions before constructor call */
    public C5874f0(C0726b0 c0726b0, C12108c0 javaTypeParameter, int i11, InterfaceC9211m interfaceC9211m) {
        AbstractC6405j.m14278f(javaTypeParameter, "javaTypeParameter");
        C5480a c5480a = (C5480a) c0726b0.f3519b;
        super(c5480a.f25230a, interfaceC9211m, new C5482c(c0726b0, javaTypeParameter, false), C10473f.m19773e(javaTypeParameter.f46036a.getName()), EnumC6981c1.INVARIANT, false, i11, c5480a.f25242m);
        this.f26407X = c0726b0;
        this.f26408Y = javaTypeParameter;
    }

    @Override // p488uv.AbstractC10437h
    /* JADX INFO: renamed from: Z0 */
    public final List mo13431Z0(List list) {
        C5874f0 c5874f0;
        C7376d c7376d;
        AbstractC7022x abstractC7022x;
        AbstractC7022x abstractC7022xM15801a;
        C0726b0 c0726b0 = this.f26407X;
        C7376d c7376d2 = ((C5480a) c0726b0.f3519b).f25247r;
        c7376d2.getClass();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC7022x abstractC7022x2 = (AbstractC7022x) it.next();
            C7387o c7387o = C7387o.f31004d;
            AbstractC6405j.m14278f(abstractC7022x2, "<this>");
            if (AbstractC7027z0.m15228c(abstractC7022x2, c7387o, null)) {
                c5874f0 = this;
                c7376d = c7376d2;
                abstractC7022x = abstractC7022x2;
            } else {
                c5874f0 = this;
                c7376d = c7376d2;
                abstractC7022x = abstractC7022x2;
                abstractC7022xM15801a = c7376d.m15801a(new C1832g6((InterfaceC9535a) c5874f0, false, c0726b0, EnumC4307a.TYPE_PARAMETER_BOUNDS, false), abstractC7022x, C7339v.f30921a, null, false);
                if (abstractC7022xM15801a == null) {
                }
                arrayList.add(abstractC7022xM15801a);
                this = c5874f0;
                c7376d2 = c7376d;
            }
            abstractC7022xM15801a = abstractC7022x;
            arrayList.add(abstractC7022xM15801a);
            this = c5874f0;
            c7376d2 = c7376d;
        }
        return arrayList;
    }

    @Override // p488uv.AbstractC10437h
    /* JADX INFO: renamed from: a1 */
    public final List mo13432a1() {
        Type[] bounds = this.f26408Y.f46036a.getBounds();
        AbstractC6405j.m14277e(bounds, "getBounds(...)");
        ArrayList arrayList = new ArrayList(bounds.length);
        for (Type type : bounds) {
            arrayList.add(new C12124q(type));
        }
        C12124q c12124q = (C12124q) AbstractC7332o.m15751m0(arrayList);
        Collection collection = arrayList;
        if (AbstractC6405j.m14274b(c12124q != null ? c12124q.f46060a : null, Object.class)) {
            collection = C7339v.f30921a;
        }
        boolean zIsEmpty = collection.isEmpty();
        C0726b0 c0726b0 = this.f26407X;
        if (zIsEmpty) {
            return AbstractC7333p.m15779i(AbstractC6979c.m15144f(((C5480a) c0726b0.f3519b).f25244o.mo16225e().m17084e(), ((C5480a) c0726b0.f3519b).f25244o.mo16225e().m17094o()));
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C0076d) c0726b0.f3522e).m203J((C12124q) it.next(), AbstractC11208nc.m20503a(EnumC7023x0.COMMON, false, this, 3)));
        }
        return arrayList2;
    }
}
