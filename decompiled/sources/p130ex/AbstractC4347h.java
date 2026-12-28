package p130ex;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6410o;
import kotlin.reflect.KProperty;
import mu.C7339v;
import p086d7.C3950h;
import p271kx.C6449i;
import p271kx.C6452l;
import p432rv.InterfaceC9212m0;
import p488uv.AbstractC10425b;
import p488uv.C10444k0;
import p489uw.C10473f;
import p490ux.C10482e;
import p522w9.AbstractC11190md;
import p622zv.InterfaceC13185a;

/* JADX INFO: renamed from: ex.h */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4347h extends AbstractC4355p {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ KProperty[] f21706d = {AbstractC6416u.f28156a.mo14292g(new C6410o(AbstractC4347h.class, "allDescriptors", "getAllDescriptors()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: b */
    public final AbstractC10425b f21707b;

    /* JADX INFO: renamed from: c */
    public final C6449i f21708c;

    public AbstractC4347h(C6452l storageManager, AbstractC10425b abstractC10425b) {
        AbstractC6405j.m14278f(storageManager, "storageManager");
        this.f21707b = abstractC10425b;
        this.f21708c = new C6449i(storageManager, new C3950h(2, this));
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4356q
    /* JADX INFO: renamed from: b */
    public final Collection mo11795b(C4345f kindFilter, Function1 function1) {
        AbstractC6405j.m14278f(kindFilter, "kindFilter");
        if (!kindFilter.m11802a(C4345f.f21696n.f21703b)) {
            return C7339v.f30921a;
        }
        return (List) AbstractC11190md.m20489a(this.f21708c, f21706d[0]);
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: c */
    public final Collection mo11796c(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        List list = (List) AbstractC11190md.m20489a(this.f21708c, f21706d[0]);
        if (list.isEmpty()) {
            return C7339v.f30921a;
        }
        C10482e c10482e = new C10482e();
        for (Object obj : list) {
            if ((obj instanceof InterfaceC9212m0) && AbstractC6405j.m14274b(((InterfaceC9212m0) obj).getName(), name)) {
                c10482e.add(obj);
            }
        }
        return c10482e;
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: f */
    public final Collection mo11799f(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        List list = (List) AbstractC11190md.m20489a(this.f21708c, f21706d[0]);
        if (list.isEmpty()) {
            return C7339v.f30921a;
        }
        C10482e c10482e = new C10482e();
        for (Object obj : list) {
            if ((obj instanceof C10444k0) && AbstractC6405j.m14274b(((C10444k0) obj).getName(), name)) {
                c10482e.add(obj);
            }
        }
        return c10482e;
    }

    /* JADX INFO: renamed from: h */
    public abstract List mo11805h();
}
