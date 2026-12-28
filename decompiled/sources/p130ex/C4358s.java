package p130ex;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6410o;
import kotlin.jvm.internal.C6417v;
import kotlin.reflect.KProperty;
import mu.AbstractC7332o;
import p251jx.C6216i;
import p257k3.AbstractC6317a;
import p271kx.C6449i;
import p271kx.C6452l;
import p432rv.EnumC9199g;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9212m0;
import p488uv.C10444k0;
import p489uw.C10473f;
import p490ux.C10482e;
import p522w9.AbstractC11190md;
import p622zv.InterfaceC13185a;

/* JADX INFO: renamed from: ex.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C4358s extends AbstractC4355p {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ KProperty[] f21724f;

    /* JADX INFO: renamed from: b */
    public final C6216i f21725b;

    /* JADX INFO: renamed from: c */
    public final boolean f21726c;

    /* JADX INFO: renamed from: d */
    public final C6449i f21727d;

    /* JADX INFO: renamed from: e */
    public final C6449i f21728e;

    static {
        C6410o c6410o = new C6410o(C4358s.class, "functions", "getFunctions()Ljava/util/List;", 0);
        C6417v c6417v = AbstractC6416u.f28156a;
        f21724f = new KProperty[]{c6417v.mo14292g(c6410o), AbstractC6317a.m14161e(C4358s.class, "properties", "getProperties()Ljava/util/List;", 0, c6417v)};
    }

    public C4358s(C6452l storageManager, C6216i c6216i, boolean z9) {
        AbstractC6405j.m14278f(storageManager, "storageManager");
        this.f21725b = c6216i;
        this.f21726c = z9;
        EnumC9199g enumC9199g = EnumC9199g.CLASS;
        this.f21727d = new C6449i(storageManager, new C4357r(this, 0));
        this.f21728e = new C6449i(storageManager, new C4357r(this, 1));
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4356q
    /* JADX INFO: renamed from: b */
    public final Collection mo11795b(C4345f kindFilter, Function1 function1) {
        AbstractC6405j.m14278f(kindFilter, "kindFilter");
        KProperty[] kPropertyArr = f21724f;
        return AbstractC7332o.m15744f0((List) AbstractC11190md.m20489a(this.f21727d, kPropertyArr[0]), (List) AbstractC11190md.m20489a(this.f21728e, kPropertyArr[1]));
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: c */
    public final Collection mo11796c(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        List list = (List) AbstractC11190md.m20489a(this.f21728e, f21724f[1]);
        C10482e c10482e = new C10482e();
        for (Object obj : list) {
            if (AbstractC6405j.m14274b(((InterfaceC9212m0) obj).getName(), name)) {
                c10482e.add(obj);
            }
        }
        return c10482e;
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4356q
    /* JADX INFO: renamed from: e */
    public final InterfaceC9203i mo11798e(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        return null;
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: f */
    public final Collection mo11799f(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        List list = (List) AbstractC11190md.m20489a(this.f21727d, f21724f[0]);
        C10482e c10482e = new C10482e();
        for (Object obj : list) {
            if (AbstractC6405j.m14274b(((C10444k0) obj).getName(), name)) {
                c10482e.add(obj);
            }
        }
        return c10482e;
    }
}
