package p130ex;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p432rv.InterfaceC9203i;
import p488uv.C10444k0;
import p489uw.C10473f;
import p490ux.C10479b;
import p622zv.InterfaceC13185a;

/* JADX INFO: renamed from: ex.p */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4355p implements InterfaceC4354o {
    @Override // p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: a */
    public Set mo11794a() {
        Collection collectionMo11795b = mo11795b(C4345f.f21698p, C10479b.f41930a);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionMo11795b) {
            if (obj instanceof C10444k0) {
                C10473f name = ((C10444k0) obj).getName();
                AbstractC6405j.m14277e(name, "getName(...)");
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // p130ex.InterfaceC4356q
    /* JADX INFO: renamed from: b */
    public Collection mo11795b(C4345f kindFilter, Function1 function1) {
        AbstractC6405j.m14278f(kindFilter, "kindFilter");
        return C7339v.f30921a;
    }

    @Override // p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: c */
    public Collection mo11796c(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        return C7339v.f30921a;
    }

    @Override // p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: d */
    public Set mo11797d() {
        return null;
    }

    @Override // p130ex.InterfaceC4356q
    /* JADX INFO: renamed from: e */
    public InterfaceC9203i mo11798e(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        return null;
    }

    @Override // p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: f */
    public Collection mo11799f(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        return C7339v.f30921a;
    }

    @Override // p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: g */
    public Set mo11800g() {
        Collection collectionMo11795b = mo11795b(C4345f.f21699q, C10479b.f41930a);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionMo11795b) {
            if (obj instanceof C10444k0) {
                C10473f name = ((C10444k0) obj).getName();
                AbstractC6405j.m14277e(name, "getName(...)");
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }
}
