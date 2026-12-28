package p565xw;

import java.util.Comparator;
import p038bx.AbstractC1226e;
import p432rv.EnumC9199g;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9207k;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9212m0;
import p432rv.InterfaceC9222r0;
import p432rv.InterfaceC9227u;
import p545x9.AbstractC11726g0;

/* JADX INFO: renamed from: xw.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C12143j implements Comparator {

    /* JADX INFO: renamed from: b */
    public static final C12143j f46075b = new C12143j(0);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f46076a;

    public /* synthetic */ C12143j(int i11) {
        this.f46076a = i11;
    }

    /* JADX INFO: renamed from: a */
    public static int m21593a(InterfaceC9209l interfaceC9209l) {
        if (interfaceC9209l == null) {
            AbstractC12138e.m21566a(36);
            throw null;
        }
        int i11 = AbstractC12138e.f46073a;
        if (AbstractC12138e.m21578m(interfaceC9209l, EnumC9199g.ENUM_ENTRY)) {
            return 8;
        }
        if (interfaceC9209l instanceof InterfaceC9207k) {
            return 7;
        }
        if (interfaceC9209l instanceof InterfaceC9212m0) {
            return ((InterfaceC9212m0) interfaceC9209l).mo16236c0() == null ? 6 : 5;
        }
        if (interfaceC9209l instanceof InterfaceC9227u) {
            return ((InterfaceC9227u) interfaceC9209l).mo16236c0() == null ? 4 : 3;
        }
        if (interfaceC9209l instanceof InterfaceC9196f) {
            return 2;
        }
        return interfaceC9209l instanceof InterfaceC9222r0 ? 1 : 0;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Integer numValueOf;
        switch (this.f46076a) {
            case 0:
                InterfaceC9209l interfaceC9209l = (InterfaceC9209l) obj;
                InterfaceC9209l interfaceC9209l2 = (InterfaceC9209l) obj2;
                int iM21593a = m21593a(interfaceC9209l2) - m21593a(interfaceC9209l);
                if (iM21593a != 0) {
                    numValueOf = Integer.valueOf(iM21593a);
                } else {
                    EnumC9199g enumC9199g = EnumC9199g.ENUM_ENTRY;
                    if (AbstractC12138e.m21578m(interfaceC9209l, enumC9199g) && AbstractC12138e.m21578m(interfaceC9209l2, enumC9199g)) {
                        numValueOf = 0;
                    } else {
                        int iCompareTo = interfaceC9209l.getName().f41892a.compareTo(interfaceC9209l2.getName().f41892a);
                        numValueOf = iCompareTo != 0 ? Integer.valueOf(iCompareTo) : null;
                    }
                }
                if (numValueOf != null) {
                    return numValueOf.intValue();
                }
                return 0;
            default:
                return AbstractC11726g0.m21021b(AbstractC1226e.m2946g((InterfaceC9196f) obj).f41884a.f41887a, AbstractC1226e.m2946g((InterfaceC9196f) obj2).f41884a.f41887a);
        }
    }
}
