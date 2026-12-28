package p533ww;

import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7319e0;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9197f0;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9224s0;
import p488uv.AbstractC10426b0;
import p489uw.C10471d;
import p489uw.C10473f;
import p565xw.AbstractC12138e;
import p578y9.AbstractC12577pc;

/* JADX INFO: renamed from: ww.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C11530b implements InterfaceC11531c {

    /* JADX INFO: renamed from: b */
    public static final C11530b f44564b = new C11530b(0);

    /* JADX INFO: renamed from: c */
    public static final C11530b f44565c = new C11530b(1);

    /* JADX INFO: renamed from: d */
    public static final C11530b f44566d = new C11530b(2);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f44567a;

    public /* synthetic */ C11530b(int i11) {
        this.f44567a = i11;
    }

    /* JADX INFO: renamed from: b */
    public static String m20737b(InterfaceC9203i interfaceC9203i) {
        String strM22095c;
        C10473f name = interfaceC9203i.getName();
        AbstractC6405j.m14277e(name, "getName(...)");
        String strM22093a = AbstractC12577pc.m22093a(name);
        if (!(interfaceC9203i instanceof InterfaceC9224s0)) {
            InterfaceC9209l interfaceC9209lMo14041j = interfaceC9203i.mo14041j();
            AbstractC6405j.m14277e(interfaceC9209lMo14041j, "getContainingDeclaration(...)");
            if (interfaceC9209lMo14041j instanceof InterfaceC9196f) {
                strM22095c = m20737b((InterfaceC9203i) interfaceC9209lMo14041j);
            } else if (interfaceC9209lMo14041j instanceof InterfaceC9197f0) {
                C10471d c10471d = ((AbstractC10426b0) ((InterfaceC9197f0) interfaceC9209lMo14041j)).f41696f.f41884a;
                AbstractC6405j.m14278f(c10471d, "<this>");
                strM22095c = AbstractC12577pc.m22095c(C10471d.m19762f(c10471d));
            } else {
                strM22095c = null;
            }
            if (strM22095c != null && !strM22095c.equals("")) {
                return strM22095c + '.' + strM22093a;
            }
        }
        return strM22093a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [rv.i, rv.l] */
    /* JADX WARN: Type inference failed for: r1v5, types: [rv.l] */
    /* JADX WARN: Type inference failed for: r1v6, types: [rv.l] */
    @Override // p533ww.InterfaceC11531c
    /* JADX INFO: renamed from: a */
    public final String mo20738a(InterfaceC9203i interfaceC9203i, C11539k c11539k) {
        switch (this.f44567a) {
            case 0:
                if (interfaceC9203i instanceof InterfaceC9224s0) {
                    C10473f name = ((InterfaceC9224s0) interfaceC9203i).getName();
                    AbstractC6405j.m14277e(name, "getName(...)");
                    return c11539k.m20758O(name, false);
                }
                C10471d c10471dM21572g = AbstractC12138e.m21572g(interfaceC9203i);
                AbstractC6405j.m14277e(c10471dM21572g, "getFqName(...)");
                return c11539k.m20790o(AbstractC12577pc.m22095c(C10471d.m19762f(c10471dM21572g)));
            case 1:
                if (interfaceC9203i instanceof InterfaceC9224s0) {
                    C10473f name2 = ((InterfaceC9224s0) interfaceC9203i).getName();
                    AbstractC6405j.m14277e(name2, "getName(...)");
                    return c11539k.m20758O(name2, false);
                }
                ArrayList arrayList = new ArrayList();
                do {
                    arrayList.add(interfaceC9203i.getName());
                    interfaceC9203i = interfaceC9203i.mo14041j();
                } while (interfaceC9203i instanceof InterfaceC9196f);
                return AbstractC12577pc.m22095c(new C7319e0(arrayList));
            default:
                return m20737b(interfaceC9203i);
        }
    }
}
