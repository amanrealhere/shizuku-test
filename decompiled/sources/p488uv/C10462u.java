package p488uv;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import p031b8.AbstractC1084g;
import p129ew.C4328o;
import p159fx.C4907c;
import p159fx.C4909e;
import p159fx.InterfaceC4908d;
import p295lx.AbstractC7022x;
import p295lx.C7021w0;
import p295lx.EnumC6981c1;
import p432rv.AbstractC9217p;
import p432rv.InterfaceC9184b;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9208k0;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9213n;
import p432rv.InterfaceC9216o0;
import p489uw.AbstractC10475h;
import p489uw.C10473f;
import sv.C9541g;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: uv.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C10462u extends AbstractC10447m implements InterfaceC9208k0 {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f41852d = 0;

    /* JADX INFO: renamed from: e */
    public final InterfaceC9209l f41853e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC4908d f41854f;

    public C10462u(InterfaceC9196f interfaceC9196f) {
        super(C9541g.f39176a, AbstractC10475h.f41899d);
        this.f41853e = interfaceC9196f;
        this.f41854f = new C4907c(interfaceC9196f);
    }

    /* JADX INFO: renamed from: E0 */
    public static /* synthetic */ void m19745E0(int i11) {
        String str = (i11 == 1 || i11 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 1 || i11 == 2) ? 2 : 3];
        if (i11 == 1 || i11 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else if (i11 != 3) {
            objArr[0] = "descriptor";
        } else {
            objArr[0] = "newOwner";
        }
        if (i11 == 1) {
            objArr[1] = "getValue";
        } else if (i11 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        if (i11 != 1 && i11 != 2) {
            if (i11 != 3) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "copy";
            }
        }
        String str2 = String.format(str, objArr);
        if (i11 != 1 && i11 != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: F0 */
    public static /* synthetic */ void m19746F0(int i11) {
        String str = (i11 == 7 || i11 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 7 || i11 == 8) ? 2 : 3];
        switch (i11) {
            case 1:
            case 4:
                objArr[0] = "value";
                break;
            case 2:
            case 5:
                objArr[0] = "annotations";
                break;
            case 3:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 6:
                objArr[0] = "name";
                break;
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
                break;
            case 9:
                objArr[0] = "newOwner";
                break;
            case 10:
                objArr[0] = "outType";
                break;
        }
        if (i11 == 7) {
            objArr[1] = "getValue";
        } else if (i11 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        switch (i11) {
            case 7:
            case 8:
                break;
            case 9:
                objArr[2] = "copy";
                break;
            case 10:
                objArr[2] = "setOutType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 7 && i11 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: Y0 */
    public static /* synthetic */ void m19747Y0(int i11) {
        String str;
        int i12;
        switch (i11) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i11) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                i12 = 2;
                break;
            default:
                i12 = 3;
                break;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "substitutor";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        switch (i11) {
            case 4:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 5:
                objArr[1] = "getTypeParameters";
                break;
            case 6:
                objArr[1] = "getType";
                break;
            case 7:
                objArr[1] = "getValueParameters";
                break;
            case 8:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 9:
                objArr[1] = "getVisibility";
                break;
            case 10:
                objArr[1] = "getOriginal";
                break;
            case 11:
                objArr[1] = "getSource";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
        }
        switch (i11) {
            case 3:
                objArr[2] = "substitute";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i11) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // p432rv.InterfaceC9184b
    /* JADX INFO: renamed from: C */
    public final boolean mo12641C() {
        return false;
    }

    @Override // p432rv.InterfaceC9184b
    /* JADX INFO: renamed from: Q */
    public final List mo16231Q() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m19747Y0(7);
        throw null;
    }

    @Override // p432rv.InterfaceC9184b
    /* JADX INFO: renamed from: X */
    public final C10462u mo16232X() {
        return null;
    }

    @Override // p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: Z */
    public final Object mo16223Z(InterfaceC9213n interfaceC9213n, Object obj) {
        return interfaceC9213n.mo47q(this, obj);
    }

    /* JADX INFO: renamed from: Z0 */
    public final InterfaceC4908d m19748Z0() {
        switch (this.f41852d) {
            case 0:
                C4907c c4907c = (C4907c) this.f41854f;
                if (c4907c != null) {
                    return c4907c;
                }
                m19745E0(1);
                throw null;
            default:
                AbstractC1084g abstractC1084g = (AbstractC1084g) this.f41854f;
                if (abstractC1084g != null) {
                    return abstractC1084g;
                }
                m19746F0(7);
                throw null;
        }
    }

    @Override // p488uv.AbstractC10447m, p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: a */
    public final InterfaceC9184b mo16224a() {
        return this;
    }

    @Override // p432rv.InterfaceC9220q0
    /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
    public final C10462u mo14054d(C7021w0 c7021w0) {
        if (c7021w0 == null) {
            m19747Y0(3);
            throw null;
        }
        if (!c7021w0.f30118a.mo15198e()) {
            AbstractC7022x abstractC7022xM15222i = mo14041j() instanceof InterfaceC9196f ? c7021w0.m15222i(getType(), EnumC6981c1.OUT_VARIANCE) : c7021w0.m15222i(getType(), EnumC6981c1.INVARIANT);
            if (abstractC7022xM15222i == null) {
                return null;
            }
            if (abstractC7022xM15222i != getType()) {
                return new C10462u(mo14041j(), new C4909e(abstractC7022xM15222i), getAnnotations());
            }
        }
        return this;
    }

    @Override // p432rv.InterfaceC9184b
    /* JADX INFO: renamed from: c0 */
    public final C10462u mo16236c0() {
        return null;
    }

    @Override // p432rv.InterfaceC9184b
    public final AbstractC7022x getReturnType() {
        return getType();
    }

    @Override // p031b8.AbstractC1084g, p159fx.InterfaceC4908d
    public final AbstractC7022x getType() {
        AbstractC7022x type = m19748Z0().getType();
        if (type != null) {
            return type;
        }
        m19747Y0(6);
        throw null;
    }

    @Override // p432rv.InterfaceC9184b
    public final List getTypeParameters() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m19747Y0(5);
        throw null;
    }

    @Override // p432rv.InterfaceC9215o
    public final C4328o getVisibility() {
        C4328o c4328o = AbstractC9217p.f38085f;
        if (c4328o != null) {
            return c4328o;
        }
        m19747Y0(9);
        throw null;
    }

    @Override // p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: j */
    public final InterfaceC9209l mo14041j() {
        switch (this.f41852d) {
            case 0:
                InterfaceC9196f interfaceC9196f = (InterfaceC9196f) this.f41853e;
                if (interfaceC9196f != null) {
                    return interfaceC9196f;
                }
                m19745E0(2);
                throw null;
            default:
                InterfaceC9209l interfaceC9209l = this.f41853e;
                if (interfaceC9209l != null) {
                    return interfaceC9209l;
                }
                m19746F0(8);
                throw null;
        }
    }

    @Override // p432rv.InterfaceC9184b
    /* JADX INFO: renamed from: k */
    public final Collection mo16242k() {
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            return set;
        }
        m19747Y0(8);
        throw null;
    }

    @Override // p432rv.InterfaceC9211m
    /* JADX INFO: renamed from: o */
    public final InterfaceC9216o0 mo13478o() {
        return InterfaceC9216o0.f38079L0;
    }

    @Override // p488uv.AbstractC10447m, p031b8.AbstractC1084g
    public String toString() {
        switch (this.f41852d) {
            case 0:
                return "class " + ((InterfaceC9196f) this.f41853e).getName() + "::this";
            default:
                return super.toString();
        }
    }

    @Override // p488uv.AbstractC10447m, p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: a */
    public final InterfaceC9209l mo16224a() {
        return this;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C10462u(InterfaceC9209l interfaceC9209l, AbstractC1084g abstractC1084g, InterfaceC9542h interfaceC9542h) {
        this(interfaceC9209l, abstractC1084g, interfaceC9542h, AbstractC10475h.f41899d);
        if (interfaceC9209l == null) {
            m19746F0(0);
            throw null;
        }
        if (interfaceC9542h != null) {
        } else {
            m19746F0(2);
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10462u(InterfaceC9209l interfaceC9209l, AbstractC1084g abstractC1084g, InterfaceC9542h interfaceC9542h, C10473f c10473f) {
        super(interfaceC9542h, c10473f);
        if (interfaceC9209l == null) {
            m19746F0(3);
            throw null;
        }
        if (interfaceC9542h == null) {
            m19746F0(5);
            throw null;
        }
        if (c10473f != null) {
            this.f41853e = interfaceC9209l;
            this.f41854f = abstractC1084g;
            return;
        }
        m19746F0(6);
        throw null;
    }
}
