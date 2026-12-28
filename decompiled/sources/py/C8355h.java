package py;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import mu.AbstractC7313b0;
import mu.AbstractC7315c0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7311a0;
import mu.C7331n;
import mu.C7343z;
import p195hi.C5422b;
import p233j4.C6078q0;
import p434ry.AbstractC9354z0;
import p434ry.InterfaceC9311l;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11346v1;
import p545x9.AbstractC11768j6;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: py.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C8355h implements InterfaceC8354g, InterfaceC9311l {

    /* JADX INFO: renamed from: a */
    public final String f35393a;

    /* JADX INFO: renamed from: b */
    public final AbstractC11768j6 f35394b;

    /* JADX INFO: renamed from: c */
    public final int f35395c;

    /* JADX INFO: renamed from: d */
    public final List f35396d;

    /* JADX INFO: renamed from: e */
    public final HashSet f35397e;

    /* JADX INFO: renamed from: f */
    public final String[] f35398f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC8354g[] f35399g;

    /* JADX INFO: renamed from: h */
    public final List[] f35400h;

    /* JADX INFO: renamed from: i */
    public final boolean[] f35401i;

    /* JADX INFO: renamed from: j */
    public final Map f35402j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC8354g[] f35403k;

    /* JADX INFO: renamed from: l */
    public final C6866o f35404l;

    public C8355h(String serialName, AbstractC11768j6 abstractC11768j6, int i11, List list, C8348a c8348a) {
        AbstractC6405j.m14278f(serialName, "serialName");
        this.f35393a = serialName;
        this.f35394b = abstractC11768j6;
        this.f35395c = i11;
        this.f35396d = c8348a.f35373b;
        ArrayList arrayList = c8348a.f35374c;
        AbstractC6405j.m14278f(arrayList, "<this>");
        HashSet hashSet = new HashSet(AbstractC7315c0.m15647a(AbstractC7333p.m15774d(arrayList, 12)));
        AbstractC7332o.m15757s0(arrayList, hashSet);
        this.f35397e = hashSet;
        int i12 = 0;
        this.f35398f = (String[]) arrayList.toArray(new String[0]);
        this.f35399g = AbstractC9354z0.m18516c(c8348a.f35376e);
        this.f35400h = (List[]) c8348a.f35377f.toArray(new List[0]);
        ArrayList arrayList2 = c8348a.f35378g;
        AbstractC6405j.m14278f(arrayList2, "<this>");
        boolean[] zArr = new boolean[arrayList2.size()];
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            zArr[i12] = ((Boolean) it.next()).booleanValue();
            i12++;
        }
        this.f35401i = zArr;
        String[] strArr = this.f35398f;
        AbstractC6405j.m14278f(strArr, "<this>");
        C7331n c7331n = new C7331n(1, new C6078q0(5, strArr));
        ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(c7331n, 10));
        Iterator it2 = c7331n.iterator();
        while (true) {
            C7311a0 c7311a0 = (C7311a0) it2;
            if (!c7311a0.f30896b.hasNext()) {
                this.f35402j = AbstractC7313b0.m15645l(arrayList3);
                this.f35403k = AbstractC9354z0.m18516c(list);
                this.f35404l = AbstractC11248pe.m20529b(new C6078q0(10, this));
                return;
            }
            C7343z c7343z = (C7343z) c7311a0.next();
            arrayList3.add(new Pair(c7343z.f30925b, Integer.valueOf(c7343z.f30924a)));
        }
    }

    @Override // p434ry.InterfaceC9311l
    /* JADX INFO: renamed from: a */
    public final Set mo17481a() {
        return this.f35397e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8355h) {
            InterfaceC8354g interfaceC8354g = (InterfaceC8354g) obj;
            if (AbstractC6405j.m14274b(this.f35393a, interfaceC8354g.mo17473g()) && Arrays.equals(this.f35403k, ((C8355h) obj).f35403k)) {
                int iMo17476j = interfaceC8354g.mo17476j();
                int i11 = this.f35395c;
                if (i11 == iMo17476j) {
                    for (int i12 = 0; i12 < i11; i12++) {
                        InterfaceC8354g[] interfaceC8354gArr = this.f35399g;
                        if (AbstractC6405j.m14274b(interfaceC8354gArr[i12].mo17473g(), interfaceC8354g.mo17479m(i12).mo17473g()) && AbstractC6405j.m14274b(interfaceC8354gArr[i12].mo17472f(), interfaceC8354g.mo17479m(i12).mo17472f())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: f */
    public final AbstractC11768j6 mo17472f() {
        return this.f35394b;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: g */
    public final String mo17473g() {
        return this.f35393a;
    }

    @Override // py.InterfaceC8354g
    public final List getAnnotations() {
        return this.f35396d;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: h */
    public final boolean mo17474h() {
        return false;
    }

    public final int hashCode() {
        return ((Number) this.f35404l.getValue()).intValue();
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: i */
    public final int mo17475i(String name) {
        AbstractC6405j.m14278f(name, "name");
        Integer num = (Integer) this.f35402j.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // py.InterfaceC8354g
    public final boolean isInline() {
        return false;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: j */
    public final int mo17476j() {
        return this.f35395c;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: k */
    public final String mo17477k(int i11) {
        return this.f35398f[i11];
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: l */
    public final List mo17478l(int i11) {
        return this.f35400h[i11];
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: m */
    public final InterfaceC8354g mo17479m(int i11) {
        return this.f35399g[i11];
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: n */
    public final boolean mo17480n(int i11) {
        return this.f35401i[i11];
    }

    public final String toString() {
        return AbstractC7332o.m15727O(AbstractC11346v1.m20600g(0, this.f35395c), ArcCommonLog.TAG_COMMA, AbstractC8471a.m17550k(new StringBuilder(), this.f35393a, '('), ")", new C5422b(17, this), 24);
    }
}
