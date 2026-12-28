package p295lx;

import kotlin.jvm.internal.AbstractC6405j;
import p038bx.AbstractC1226e;
import p271kx.InterfaceC6456p;
import p358ov.AbstractC8039i;
import p358ov.AbstractC8046p;
import p432rv.InterfaceC9182a0;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9197f0;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9209l;
import p488uv.AbstractC10426b0;
import p489uw.C10473f;

/* JADX INFO: renamed from: lx.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6976b extends AbstractC6988g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC6976b(InterfaceC6456p interfaceC6456p) {
        super(interfaceC6456p);
        if (interfaceC6456p != null) {
        } else {
            m15127l(0);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002f  */
    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m15127l(int i11) {
        String str = (i11 == 1 || i11 == 3 || i11 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 1 || i11 == 3 || i11 == 4) ? 2 : 3];
        if (i11 == 1) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        } else if (i11 == 2) {
            objArr[0] = "classifier";
        } else if (i11 == 3 || i11 == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        } else {
            objArr[0] = "storageManager";
        }
        if (i11 == 1) {
            objArr[1] = "getBuiltIns";
        } else if (i11 == 3 || i11 == 4) {
            objArr[1] = "getAdditionalNeighboursInSupertypeGraph";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        }
        if (i11 != 1) {
            if (i11 == 2) {
                objArr[2] = "isSameClassifier";
            } else if (i11 != 3 && i11 != 4) {
                objArr[2] = "<init>";
            }
        }
        String str2 = String.format(str, objArr);
        if (i11 != 1 && i11 != 3 && i11 != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p295lx.AbstractC6988g
    /* JADX INFO: renamed from: c */
    public final AbstractC7022x mo15128c() {
        InterfaceC9196f interfaceC9196fMo13435f = mo13435f();
        if (interfaceC9196fMo13435f == null) {
            AbstractC8039i.m17075a(107);
            throw null;
        }
        C10473f c10473f = AbstractC8039i.f34015e;
        if (AbstractC8039i.m17076b(interfaceC9196fMo13435f, AbstractC8046p.f34055a) || AbstractC8039i.m17076b(interfaceC9196fMo13435f, AbstractC8046p.f34057b)) {
            return null;
        }
        return mo15129e().m17084e();
    }

    @Override // p295lx.InterfaceC7001m0
    /* JADX INFO: renamed from: e */
    public final AbstractC8039i mo15129e() {
        AbstractC8039i abstractC8039iM2944e = AbstractC1226e.m2944e(mo13435f());
        if (abstractC8039iM2944e != null) {
            return abstractC8039iM2944e;
        }
        m15127l(1);
        throw null;
    }

    @Override // p295lx.AbstractC6988g
    /* JADX INFO: renamed from: j */
    public final boolean mo15130j(InterfaceC9203i interfaceC9203i) {
        boolean z9;
        if (interfaceC9203i instanceof InterfaceC9196f) {
            InterfaceC9196f first = mo13435f();
            AbstractC6405j.m14278f(first, "first");
            if (!AbstractC6405j.m14274b(first.getName(), interfaceC9203i.getName())) {
                z9 = false;
                break;
            }
            InterfaceC9209l interfaceC9209lMo14041j = first.mo14041j();
            InterfaceC9209l interfaceC9209lMo14041j2 = interfaceC9203i.mo14041j();
            while (true) {
                if (interfaceC9209lMo14041j != null && interfaceC9209lMo14041j2 != null) {
                    if (!(interfaceC9209lMo14041j instanceof InterfaceC9182a0)) {
                        if (!(interfaceC9209lMo14041j2 instanceof InterfaceC9182a0)) {
                            if (interfaceC9209lMo14041j instanceof InterfaceC9197f0) {
                                if (!(interfaceC9209lMo14041j2 instanceof InterfaceC9197f0) || !AbstractC6405j.m14274b(((AbstractC10426b0) ((InterfaceC9197f0) interfaceC9209lMo14041j)).f41696f, ((AbstractC10426b0) ((InterfaceC9197f0) interfaceC9209lMo14041j2)).f41696f)) {
                                    break;
                                }
                            } else if (!(interfaceC9209lMo14041j2 instanceof InterfaceC9197f0) && AbstractC6405j.m14274b(interfaceC9209lMo14041j.getName(), interfaceC9209lMo14041j2.getName())) {
                                interfaceC9209lMo14041j = interfaceC9209lMo14041j.mo14041j();
                                interfaceC9209lMo14041j2 = interfaceC9209lMo14041j2.mo14041j();
                            }
                        }
                        z9 = false;
                        break;
                    }
                    z9 = interfaceC9209lMo14041j2 instanceof InterfaceC9182a0;
                    break;
                }
                z9 = true;
                break;
            }
            if (z9) {
                return true;
            }
        }
        return false;
    }

    @Override // p295lx.InterfaceC7001m0
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public abstract InterfaceC9196f mo13435f();
}
