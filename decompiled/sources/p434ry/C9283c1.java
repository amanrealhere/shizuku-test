package p434ry;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import lu.EnumC6861j;
import mu.AbstractC7332o;
import mu.C7339v;
import mu.C7340w;
import p330ny.InterfaceC7696a;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11346v1;
import p545x9.AbstractC11768j6;
import py.C8358k;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ry.c1 */
/* JADX INFO: loaded from: classes2.dex */
public class C9283c1 implements InterfaceC8354g, InterfaceC9311l {

    /* JADX INFO: renamed from: a */
    public final String f38249a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC9282c0 f38250b;

    /* JADX INFO: renamed from: c */
    public final int f38251c;

    /* JADX INFO: renamed from: d */
    public int f38252d = -1;

    /* JADX INFO: renamed from: e */
    public final String[] f38253e;

    /* JADX INFO: renamed from: f */
    public final List[] f38254f;

    /* JADX INFO: renamed from: g */
    public final boolean[] f38255g;

    /* JADX INFO: renamed from: h */
    public Object f38256h;

    /* JADX INFO: renamed from: i */
    public final Object f38257i;

    /* JADX INFO: renamed from: j */
    public final Object f38258j;

    /* JADX INFO: renamed from: k */
    public final Object f38259k;

    public C9283c1(String str, InterfaceC9282c0 interfaceC9282c0, int i11) {
        this.f38249a = str;
        this.f38250b = interfaceC9282c0;
        this.f38251c = i11;
        String[] strArr = new String[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            strArr[i12] = "[UNINITIALIZED]";
        }
        this.f38253e = strArr;
        int i13 = this.f38251c;
        this.f38254f = new List[i13];
        this.f38255g = new boolean[i13];
        this.f38256h = C7340w.f30922a;
        EnumC6861j enumC6861j = EnumC6861j.PUBLICATION;
        final int i14 = 0;
        this.f38257i = AbstractC11248pe.m20528a(enumC6861j, new Function0(this) { // from class: ry.b1

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C9283c1 f38246b;

            {
                this.f38246b = this;
            }

            /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, kotlin.Lazy] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                InterfaceC7696a[] interfaceC7696aArrChildSerializers;
                ArrayList arrayList;
                InterfaceC7696a[] interfaceC7696aArrTypeParametersSerializers;
                switch (i14) {
                    case 0:
                        InterfaceC9282c0 interfaceC9282c1 = this.f38246b.f38250b;
                        return (interfaceC9282c1 == null || (interfaceC7696aArrChildSerializers = interfaceC9282c1.childSerializers()) == null) ? AbstractC9354z0.f38377b : interfaceC7696aArrChildSerializers;
                    case 1:
                        InterfaceC9282c0 interfaceC9282c2 = this.f38246b.f38250b;
                        if (interfaceC9282c2 == null || (interfaceC7696aArrTypeParametersSerializers = interfaceC9282c2.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(interfaceC7696aArrTypeParametersSerializers.length);
                            for (InterfaceC7696a interfaceC7696a : interfaceC7696aArrTypeParametersSerializers) {
                                arrayList.add(interfaceC7696a.getDescriptor());
                            }
                        }
                        return AbstractC9354z0.m18516c(arrayList);
                    default:
                        C9283c1 c9283c1 = this.f38246b;
                        return Integer.valueOf(AbstractC9354z0.m18518e(c9283c1, (InterfaceC8354g[]) c9283c1.f38258j.getValue()));
                }
            }
        });
        final int i15 = 1;
        this.f38258j = AbstractC11248pe.m20528a(enumC6861j, new Function0(this) { // from class: ry.b1

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C9283c1 f38246b;

            {
                this.f38246b = this;
            }

            /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, kotlin.Lazy] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                InterfaceC7696a[] interfaceC7696aArrChildSerializers;
                ArrayList arrayList;
                InterfaceC7696a[] interfaceC7696aArrTypeParametersSerializers;
                switch (i15) {
                    case 0:
                        InterfaceC9282c0 interfaceC9282c1 = this.f38246b.f38250b;
                        return (interfaceC9282c1 == null || (interfaceC7696aArrChildSerializers = interfaceC9282c1.childSerializers()) == null) ? AbstractC9354z0.f38377b : interfaceC7696aArrChildSerializers;
                    case 1:
                        InterfaceC9282c0 interfaceC9282c2 = this.f38246b.f38250b;
                        if (interfaceC9282c2 == null || (interfaceC7696aArrTypeParametersSerializers = interfaceC9282c2.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(interfaceC7696aArrTypeParametersSerializers.length);
                            for (InterfaceC7696a interfaceC7696a : interfaceC7696aArrTypeParametersSerializers) {
                                arrayList.add(interfaceC7696a.getDescriptor());
                            }
                        }
                        return AbstractC9354z0.m18516c(arrayList);
                    default:
                        C9283c1 c9283c1 = this.f38246b;
                        return Integer.valueOf(AbstractC9354z0.m18518e(c9283c1, (InterfaceC8354g[]) c9283c1.f38258j.getValue()));
                }
            }
        });
        final int i16 = 2;
        this.f38259k = AbstractC11248pe.m20528a(enumC6861j, new Function0(this) { // from class: ry.b1

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C9283c1 f38246b;

            {
                this.f38246b = this;
            }

            /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, kotlin.Lazy] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                InterfaceC7696a[] interfaceC7696aArrChildSerializers;
                ArrayList arrayList;
                InterfaceC7696a[] interfaceC7696aArrTypeParametersSerializers;
                switch (i16) {
                    case 0:
                        InterfaceC9282c0 interfaceC9282c1 = this.f38246b.f38250b;
                        return (interfaceC9282c1 == null || (interfaceC7696aArrChildSerializers = interfaceC9282c1.childSerializers()) == null) ? AbstractC9354z0.f38377b : interfaceC7696aArrChildSerializers;
                    case 1:
                        InterfaceC9282c0 interfaceC9282c2 = this.f38246b.f38250b;
                        if (interfaceC9282c2 == null || (interfaceC7696aArrTypeParametersSerializers = interfaceC9282c2.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(interfaceC7696aArrTypeParametersSerializers.length);
                            for (InterfaceC7696a interfaceC7696a : interfaceC7696aArrTypeParametersSerializers) {
                                arrayList.add(interfaceC7696a.getDescriptor());
                            }
                        }
                        return AbstractC9354z0.m18516c(arrayList);
                    default:
                        C9283c1 c9283c1 = this.f38246b;
                        return Integer.valueOf(AbstractC9354z0.m18518e(c9283c1, (InterfaceC8354g[]) c9283c1.f38258j.getValue()));
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @Override // p434ry.InterfaceC9311l
    /* JADX INFO: renamed from: a */
    public final Set mo17481a() {
        return this.f38256h.keySet();
    }

    /* JADX INFO: renamed from: b */
    public final void m18511b(String name, boolean z9) {
        AbstractC6405j.m14278f(name, "name");
        int i11 = this.f38252d + 1;
        this.f38252d = i11;
        String[] strArr = this.f38253e;
        strArr[i11] = name;
        this.f38255g[i11] = z9;
        this.f38254f[i11] = null;
        if (i11 == this.f38251c - 1) {
            HashMap map = new HashMap();
            int length = strArr.length;
            for (int i12 = 0; i12 < length; i12++) {
                map.put(strArr[i12], Integer.valueOf(i12));
            }
            this.f38256h = map;
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, kotlin.Lazy] */
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C9283c1) {
            InterfaceC8354g interfaceC8354g = (InterfaceC8354g) obj;
            if (this.f38249a.equals(interfaceC8354g.mo17473g()) && Arrays.equals((InterfaceC8354g[]) this.f38258j.getValue(), (InterfaceC8354g[]) ((C9283c1) obj).f38258j.getValue())) {
                int iMo17476j = interfaceC8354g.mo17476j();
                int i11 = this.f38251c;
                if (i11 == iMo17476j) {
                    for (int i12 = 0; i12 < i11; i12++) {
                        if (AbstractC6405j.m14274b(mo17479m(i12).mo17473g(), interfaceC8354g.mo17479m(i12).mo17473g()) && AbstractC6405j.m14274b(mo17479m(i12).mo17472f(), interfaceC8354g.mo17479m(i12).mo17472f())) {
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
    public AbstractC11768j6 mo17472f() {
        return C8358k.f35407b;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: g */
    public final String mo17473g() {
        return this.f38249a;
    }

    @Override // py.InterfaceC8354g
    public final List getAnnotations() {
        return C7339v.f30921a;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: h */
    public final boolean mo17474h() {
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    public int hashCode() {
        return ((Number) this.f38259k.getValue()).intValue();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Map] */
    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: i */
    public final int mo17475i(String name) {
        AbstractC6405j.m14278f(name, "name");
        Integer num = (Integer) this.f38256h.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // py.InterfaceC8354g
    public boolean isInline() {
        return false;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: j */
    public final int mo17476j() {
        return this.f38251c;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: k */
    public final String mo17477k(int i11) {
        return this.f38253e[i11];
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: l */
    public final List mo17478l(int i11) {
        List list = this.f38254f[i11];
        return list == null ? C7339v.f30921a : list;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: m */
    public InterfaceC8354g mo17479m(int i11) {
        return ((InterfaceC7696a[]) this.f38257i.getValue())[i11].getDescriptor();
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: n */
    public final boolean mo17480n(int i11) {
        return this.f38255g[i11];
    }

    public String toString() {
        return AbstractC7332o.m15727O(AbstractC11346v1.m20600g(0, this.f38251c), ArcCommonLog.TAG_COMMA, this.f38249a.concat("("), ")", new C9275a1(0, this), 24);
    }
}
