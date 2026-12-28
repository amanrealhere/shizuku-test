package p251jx;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6410o;
import kotlin.jvm.internal.C6417v;
import kotlin.reflect.KProperty;
import mu.AbstractC7315c0;
import mu.AbstractC7333p;
import mu.C7339v;
import p036bq.C1192c;
import p202hx.C5500k;
import p257k3.AbstractC6317a;
import p271kx.C6445e;
import p271kx.C6449i;
import p271kx.C6450j;
import p271kx.C6452l;
import p489uw.C10473f;
import p511vw.AbstractC10811a;
import p522w9.AbstractC11190md;
import p522w9.AbstractC11400y1;
import p622zv.InterfaceC13185a;
import pw.C8291b0;
import pw.C8314j0;
import pw.C8338v0;
import rw.InterfaceC9244f;

/* JADX INFO: renamed from: jx.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C6223p {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ KProperty[] f27605j;

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f27606a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f27607b;

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f27608c;

    /* JADX INFO: renamed from: d */
    public final C6445e f27609d;

    /* JADX INFO: renamed from: e */
    public final C6445e f27610e;

    /* JADX INFO: renamed from: f */
    public final C6450j f27611f;

    /* JADX INFO: renamed from: g */
    public final C6449i f27612g;

    /* JADX INFO: renamed from: h */
    public final C6449i f27613h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ AbstractC6224q f27614i;

    static {
        C6410o c6410o = new C6410o(C6223p.class, "functionNames", "getFunctionNames()Ljava/util/Set;", 0);
        C6417v c6417v = AbstractC6416u.f28156a;
        f27605j = new KProperty[]{c6417v.mo14292g(c6410o), AbstractC6317a.m14161e(C6223p.class, "variableNames", "getVariableNames()Ljava/util/Set;", 0, c6417v)};
    }

    public C6223p(AbstractC6224q abstractC6224q, List functionList, List propertyList, List typeAliasList) {
        AbstractC6405j.m14278f(functionList, "functionList");
        AbstractC6405j.m14278f(propertyList, "propertyList");
        AbstractC6405j.m14278f(typeAliasList, "typeAliasList");
        this.f27614i = abstractC6224q;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : functionList) {
            C10473f c10473fM20676b = AbstractC11400y1.m20676b((InterfaceC9244f) abstractC6224q.f27616b.f25309b, ((C8291b0) ((AbstractC10811a) obj)).f34915f);
            Object arrayList = linkedHashMap.get(c10473fM20676b);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(c10473fM20676b, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.f27606a = m14044c(linkedHashMap);
        AbstractC6224q abstractC6224q2 = this.f27614i;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj2 : propertyList) {
            C10473f c10473fM20676b2 = AbstractC11400y1.m20676b((InterfaceC9244f) abstractC6224q2.f27616b.f25309b, ((C8314j0) ((AbstractC10811a) obj2)).f35107f);
            Object arrayList2 = linkedHashMap2.get(c10473fM20676b2);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap2.put(c10473fM20676b2, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        this.f27607b = m14044c(linkedHashMap2);
        ((C5500k) this.f27614i.f27616b.f25308a).f25283c.getClass();
        AbstractC6224q abstractC6224q3 = this.f27614i;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Object obj3 : typeAliasList) {
            C10473f c10473fM20676b3 = AbstractC11400y1.m20676b((InterfaceC9244f) abstractC6224q3.f27616b.f25309b, ((C8338v0) ((AbstractC10811a) obj3)).f35308e);
            Object arrayList3 = linkedHashMap3.get(c10473fM20676b3);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap3.put(c10473fM20676b3, arrayList3);
            }
            ((List) arrayList3).add(obj3);
        }
        this.f27608c = m14044c(linkedHashMap3);
        this.f27609d = ((C5500k) this.f27614i.f27616b.f25308a).f25281a.m14338b(new C6220m(this, 0));
        this.f27610e = ((C5500k) this.f27614i.f27616b.f25308a).f25281a.m14338b(new C6220m(this, 1));
        this.f27611f = ((C5500k) this.f27614i.f27616b.f25308a).f25281a.m14339c(new C6220m(this, 2));
        AbstractC6224q abstractC6224q4 = this.f27614i;
        C6452l c6452l = ((C5500k) abstractC6224q4.f27616b.f25308a).f25281a;
        C6221n c6221n = new C6221n(this, abstractC6224q4, 0);
        c6452l.getClass();
        this.f27612g = new C6449i(c6452l, c6221n);
        AbstractC6224q abstractC6224q5 = this.f27614i;
        C6452l c6452l2 = ((C5500k) abstractC6224q5.f27616b.f25308a).f25281a;
        C6221n c6221n2 = new C6221n(this, abstractC6224q5, 1);
        c6452l2.getClass();
        this.f27613h = new C6449i(c6452l2, c6221n2);
    }

    /* JADX INFO: renamed from: c */
    public static LinkedHashMap m14044c(LinkedHashMap linkedHashMap) throws IOException {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(AbstractC7315c0.m15647a(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Iterable<AbstractC10811a> iterable = (Iterable) entry.getValue();
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(iterable, 10));
            for (AbstractC10811a abstractC10811a : iterable) {
                int iMo17392c = abstractC10811a.mo17392c();
                int iM2868h = C1192c.m2868h(iMo17392c) + iMo17392c;
                if (iM2868h > 4096) {
                    iM2868h = 4096;
                }
                C1192c c1192cM2871p = C1192c.m2871p(byteArrayOutputStream, iM2868h);
                c1192cM2871p.m2874C(iMo17392c);
                abstractC10811a.mo17395f(c1192cM2871p);
                c1192cM2871p.m2880l();
                arrayList.add(Unit.f28134a);
            }
            linkedHashMap2.put(key, byteArrayOutputStream.toByteArray());
        }
        return linkedHashMap2;
    }

    /* JADX INFO: renamed from: a */
    public final Collection m14045a(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        return !((Set) AbstractC11190md.m20489a(this.f27612g, f27605j[0])).contains(name) ? C7339v.f30921a : (Collection) this.f27609d.invoke(name);
    }

    /* JADX INFO: renamed from: b */
    public final Collection m14046b(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        return !((Set) AbstractC11190md.m20489a(this.f27613h, f27605j[1])).contains(name) ? C7339v.f30921a : (Collection) this.f27610e.invoke(name);
    }
}
