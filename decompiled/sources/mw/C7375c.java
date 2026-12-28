package mw;

import java.util.Map;
import p038bx.AbstractC1226e;
import p295lx.AbstractC7022x;
import p329nx.C7694l;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9216o0;
import p489uw.C10470c;
import sv.InterfaceC9536b;

/* JADX INFO: renamed from: mw.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C7375c implements InterfaceC9536b {

    /* JADX INFO: renamed from: a */
    public static final C7375c f30978a = new C7375c();

    @Override // sv.InterfaceC9536b
    /* JADX INFO: renamed from: a */
    public final C10470c mo12356a() {
        InterfaceC9196f interfaceC9196fM2943d = AbstractC1226e.m2943d(this);
        if (interfaceC9196fM2943d != null) {
            if (C7694l.m16254f(interfaceC9196fM2943d)) {
                interfaceC9196fM2943d = null;
            }
            if (interfaceC9196fM2943d != null) {
                return AbstractC1226e.m2942c(interfaceC9196fM2943d);
            }
        }
        return null;
    }

    @Override // sv.InterfaceC9536b
    /* JADX INFO: renamed from: b */
    public final Map mo12357b() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    @Override // sv.InterfaceC9536b
    public final AbstractC7022x getType() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    @Override // sv.InterfaceC9536b
    /* JADX INFO: renamed from: o */
    public final InterfaceC9216o0 mo12358o() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    public final String toString() {
        return "[EnhancedType]";
    }
}
