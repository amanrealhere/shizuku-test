package p433rx;

import gw.C5195f;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mx.InterfaceC7396d;
import p038bx.AbstractC1226e;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6979c;
import p295lx.AbstractC7022x;
import p295lx.AbstractC7027z0;
import p295lx.C6989g0;
import p295lx.C6993i0;
import p358ov.AbstractC8046p;
import p358ov.C8044n;
import p358ov.C8045o;
import p432rv.AbstractC9231w;
import p432rv.InterfaceC9182a0;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9224s0;
import p488uv.C10458r0;
import p545x9.AbstractC11758i8;

/* JADX INFO: renamed from: rx.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C9260k implements InterfaceC9254e {

    /* JADX INFO: renamed from: b */
    public static final C9260k f38196b = new C9260k(0);

    /* JADX INFO: renamed from: c */
    public static final C9260k f38197c = new C9260k(1);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f38198a;

    public /* synthetic */ C9260k(int i11) {
        this.f38198a = i11;
    }

    @Override // p433rx.InterfaceC9254e
    /* JADX INFO: renamed from: a */
    public final /* bridge */ String mo18495a(C5195f c5195f) {
        switch (this.f38198a) {
            case 0:
                break;
        }
        return AbstractC11758i8.m21072a(this, c5195f);
    }

    @Override // p433rx.InterfaceC9254e
    /* JADX INFO: renamed from: b */
    public final String mo18496b() {
        switch (this.f38198a) {
            case 0:
                return "second parameter must be of type KProperty<*> or its supertype";
            default:
                return "should not have varargs or parameters with default values";
        }
    }

    @Override // p433rx.InterfaceC9254e
    /* JADX INFO: renamed from: c */
    public final boolean mo18497c(C5195f c5195f) {
        AbstractC6977b0 abstractC6977b0M15158t;
        switch (this.f38198a) {
            case 0:
                C10458r0 c10458r0 = (C10458r0) c5195f.mo16231Q().get(1);
                C8044n c8044n = C8045o.f34024d;
                AbstractC6405j.m14275c(c10458r0);
                InterfaceC9182a0 interfaceC9182a0M2949j = AbstractC1226e.m2949j(c10458r0);
                c8044n.getClass();
                InterfaceC9196f interfaceC9196fM18477d = AbstractC9231w.m18477d(interfaceC9182a0M2949j, AbstractC8046p.f34046R);
                if (interfaceC9196fM18477d == null) {
                    abstractC6977b0M15158t = null;
                } else {
                    C6993i0.f30074b.getClass();
                    C6993i0 c6993i0 = C6993i0.f30075c;
                    List parameters = interfaceC9196fM18477d.mo13451s().getParameters();
                    AbstractC6405j.m14277e(parameters, "getParameters(...)");
                    Object objM15749k0 = AbstractC7332o.m15749k0(parameters);
                    AbstractC6405j.m14277e(objM15749k0, "single(...)");
                    abstractC6977b0M15158t = AbstractC6979c.m15158t(c6993i0, interfaceC9196fM18477d, AbstractC7333p.m15779i(new C6989g0((InterfaceC9224s0) objM15749k0)));
                }
                if (abstractC6977b0M15158t == null) {
                    return false;
                }
                AbstractC7022x type = c10458r0.getType();
                AbstractC6405j.m14277e(type, "getType(...)");
                return InterfaceC7396d.f31016a.m15938b(abstractC6977b0M15158t, AbstractC7027z0.m15232g(type, false));
            default:
                List<C10458r0> listMo16231Q = c5195f.mo16231Q();
                AbstractC6405j.m14277e(listMo16231Q, "getValueParameters(...)");
                if (!listMo16231Q.isEmpty()) {
                    for (C10458r0 c10458r1 : listMo16231Q) {
                        AbstractC6405j.m14275c(c10458r1);
                        if (AbstractC1226e.m2940a(c10458r1) || c10458r1.f41799Q != null) {
                            return false;
                        }
                    }
                }
                return true;
        }
    }
}
