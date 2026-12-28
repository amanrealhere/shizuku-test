package cd;

import ad.InterfaceC0240a;
import gd.C5130a;
import java.util.concurrent.ConcurrentHashMap;
import p016an.C0275a;
import p610zc.AbstractC13102g0;
import p610zc.C13107k;
import p610zc.InterfaceC13104h0;
import p610zc.InterfaceC13110n;
import p610zc.InterfaceC13116t;

/* JADX INFO: renamed from: cd.p */
/* JADX INFO: loaded from: classes.dex */
public final class C1671p implements InterfaceC13104h0 {

    /* JADX INFO: renamed from: c */
    public static final C1668o f6660c;

    /* JADX INFO: renamed from: d */
    public static final C1668o f6661d;

    /* JADX INFO: renamed from: a */
    public final C0275a f6662a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f6663b = new ConcurrentHashMap();

    static {
        int i11 = 0;
        f6660c = new C1668o(i11);
        f6661d = new C1668o(i11);
    }

    public C1671p(C0275a c0275a) {
        this.f6662a = c0275a;
    }

    @Override // p610zc.InterfaceC13104h0
    /* JADX INFO: renamed from: a */
    public final AbstractC13102g0 mo2773a(C13107k c13107k, C5130a c5130a) {
        InterfaceC0240a interfaceC0240a = (InterfaceC0240a) c5130a.getRawType().getAnnotation(InterfaceC0240a.class);
        if (interfaceC0240a == null) {
            return null;
        }
        return m3493b(this.f6662a, c13107k, c5130a, interfaceC0240a, true);
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC13102g0 m3493b(C0275a c0275a, C13107k c13107k, C5130a c5130a, InterfaceC0240a interfaceC0240a, boolean z9) {
        AbstractC13102g0 abstractC13102g0Mo2773a;
        Object objMo571b = c0275a.m586i(C5130a.get(interfaceC0240a.value()), true).mo571b();
        boolean zNullSafe = interfaceC0240a.nullSafe();
        if (objMo571b instanceof AbstractC13102g0) {
            abstractC13102g0Mo2773a = (AbstractC13102g0) objMo571b;
        } else if (objMo571b instanceof InterfaceC13104h0) {
            InterfaceC13104h0 interfaceC13104h0 = (InterfaceC13104h0) objMo571b;
            if (z9) {
                InterfaceC13104h0 interfaceC13104h1 = (InterfaceC13104h0) this.f6663b.putIfAbsent(c5130a.getRawType(), interfaceC13104h0);
                if (interfaceC13104h1 != null) {
                    interfaceC13104h0 = interfaceC13104h1;
                }
            }
            abstractC13102g0Mo2773a = interfaceC13104h0.mo2773a(c13107k, c5130a);
        } else {
            boolean z11 = objMo571b instanceof InterfaceC13116t;
            if (!z11 && !(objMo571b instanceof InterfaceC13110n)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objMo571b.getClass().getName() + " as a @JsonAdapter for " + c5130a.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            C1660l0 c1660l0 = new C1660l0(z11 ? (InterfaceC13116t) objMo571b : null, objMo571b instanceof InterfaceC13110n ? (InterfaceC13110n) objMo571b : null, c13107k, c5130a, z9 ? f6660c : f6661d, zNullSafe);
            zNullSafe = false;
            abstractC13102g0Mo2773a = c1660l0;
        }
        return (abstractC13102g0Mo2773a == null || !zNullSafe) ? abstractC13102g0Mo2773a : abstractC13102g0Mo2773a.m22565a();
    }
}
