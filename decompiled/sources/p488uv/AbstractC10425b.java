package p488uv;

import java.util.Collections;
import java.util.List;
import mx.C7398f;
import p038bx.AbstractC1226e;
import p130ex.C4359t;
import p130ex.InterfaceC4354o;
import p271kx.C6449i;
import p271kx.C6452l;
import p271kx.InterfaceC6456p;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC7013s0;
import p295lx.C7021w0;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9213n;
import p489uw.C10473f;
import p565xw.AbstractC12138e;

/* JADX INFO: renamed from: uv.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10425b extends AbstractC10466y {

    /* JADX INFO: renamed from: a */
    public final C10473f f41692a;

    /* JADX INFO: renamed from: b */
    public final C6449i f41693b;

    /* JADX INFO: renamed from: c */
    public final C6449i f41694c;

    /* JADX INFO: renamed from: d */
    public final C6449i f41695d;

    public AbstractC10425b(InterfaceC6456p interfaceC6456p, C10473f c10473f) {
        if (interfaceC6456p == null) {
            m19681I(0);
            throw null;
        }
        if (c10473f == null) {
            m19681I(1);
            throw null;
        }
        this.f41692a = c10473f;
        C6452l c6452l = (C6452l) interfaceC6456p;
        this.f41693b = new C6449i(c6452l, new C10423a(this, 0));
        this.f41694c = new C6449i(c6452l, new C10423a(this, 1));
        this.f41695d = new C6449i(c6452l, new C10423a(this, 2));
    }

    /* JADX INFO: renamed from: I */
    public static /* synthetic */ void m19681I(int i11) {
        String str = (i11 == 2 || i11 == 3 || i11 == 4 || i11 == 5 || i11 == 6 || i11 == 9 || i11 == 12 || i11 == 14 || i11 == 16 || i11 == 17 || i11 == 19 || i11 == 20) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 2 || i11 == 3 || i11 == 4 || i11 == 5 || i11 == 6 || i11 == 9 || i11 == 12 || i11 == 14 || i11 == 16 || i11 == 17 || i11 == 19 || i11 == 20) ? 2 : 3];
        switch (i11) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
                break;
            case 7:
            case 13:
                objArr[0] = "typeArguments";
                break;
            case 8:
            case 11:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 10:
            case 15:
                objArr[0] = "typeSubstitution";
                break;
            case 18:
                objArr[0] = "substitutor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i11 == 2) {
            objArr[1] = "getName";
        } else if (i11 == 3) {
            objArr[1] = "getOriginal";
        } else if (i11 == 4) {
            objArr[1] = "getUnsubstitutedInnerClassesScope";
        } else if (i11 == 5) {
            objArr[1] = "getThisAsReceiverParameter";
        } else if (i11 == 6) {
            objArr[1] = "getContextReceivers";
        } else if (i11 == 9 || i11 == 12 || i11 == 14 || i11 == 16) {
            objArr[1] = "getMemberScope";
        } else if (i11 == 17) {
            objArr[1] = "getUnsubstitutedMemberScope";
        } else if (i11 == 19) {
            objArr[1] = "substitute";
        } else if (i11 != 20) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
        } else {
            objArr[1] = "getDefaultType";
        }
        switch (i11) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                break;
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
                objArr[2] = "getMemberScope";
                break;
            case 18:
                objArr[2] = "substitute";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 2 && i11 != 3 && i11 != 4 && i11 != 5 && i11 != 6 && i11 != 9 && i11 != 12 && i11 != 14 && i11 != 16 && i11 != 17 && i11 != 19 && i11 != 20) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: D0 */
    public final C10462u mo18460D0() {
        C10462u c10462u = (C10462u) this.f41695d.invoke();
        if (c10462u != null) {
            return c10462u;
        }
        m19681I(5);
        throw null;
    }

    @Override // p432rv.InterfaceC9220q0
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public InterfaceC9196f mo14054d(C7021w0 c7021w0) {
        if (c7021w0 != null) {
            return c7021w0.f30118a.mo15198e() ? this : new C10465x(this, c7021w0);
        }
        m19681I(18);
        throw null;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: V */
    public final InterfaceC4354o mo18461V(AbstractC7013s0 abstractC7013s0) {
        AbstractC1226e.m2948i(AbstractC12138e.m21569d(this));
        InterfaceC4354o interfaceC4354oMo16215l = mo16215l(abstractC7013s0, C7398f.f31018a);
        if (interfaceC4354oMo16215l != null) {
            return interfaceC4354oMo16215l;
        }
        m19681I(16);
        throw null;
    }

    @Override // p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: Z */
    public final Object mo16223Z(InterfaceC9213n interfaceC9213n, Object obj) {
        return interfaceC9213n.mo45o(this, obj);
    }

    @Override // p488uv.AbstractC10466y, p432rv.InterfaceC9196f, p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: a */
    public final InterfaceC9203i mo16224a() {
        return this;
    }

    @Override // p432rv.InterfaceC9209l
    public final C10473f getName() {
        C10473f c10473f = this.f41692a;
        if (c10473f != null) {
            return c10473f;
        }
        m19681I(2);
        throw null;
    }

    @Override // p488uv.AbstractC10466y
    /* JADX INFO: renamed from: l */
    public InterfaceC4354o mo16215l(AbstractC7013s0 abstractC7013s0, C7398f c7398f) {
        if (!abstractC7013s0.mo15198e()) {
            return new C4359t(mo13447m(c7398f), new C7021w0(abstractC7013s0));
        }
        InterfaceC4354o interfaceC4354oMo13447m = mo13447m(c7398f);
        if (interfaceC4354oMo13447m != null) {
            return interfaceC4354oMo13447m;
        }
        m19681I(12);
        throw null;
    }

    @Override // p432rv.InterfaceC9196f, p432rv.InterfaceC9203i
    /* JADX INFO: renamed from: n */
    public final AbstractC6977b0 mo14055n() {
        AbstractC6977b0 abstractC6977b0 = (AbstractC6977b0) this.f41693b.invoke();
        if (abstractC6977b0 != null) {
            return abstractC6977b0;
        }
        m19681I(20);
        throw null;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: q0 */
    public InterfaceC4354o mo13449q0() {
        InterfaceC4354o interfaceC4354o = (InterfaceC4354o) this.f41694c.invoke();
        if (interfaceC4354o != null) {
            return interfaceC4354o;
        }
        m19681I(4);
        throw null;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: w0 */
    public InterfaceC4354o mo13454w0() {
        AbstractC1226e.m2948i(AbstractC12138e.m21569d(this));
        InterfaceC4354o interfaceC4354oMo13447m = mo13447m(C7398f.f31018a);
        if (interfaceC4354oMo13447m != null) {
            return interfaceC4354oMo13447m;
        }
        m19681I(17);
        throw null;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: y0 */
    public List mo14042y0() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m19681I(6);
        throw null;
    }

    @Override // p488uv.AbstractC10466y, p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: a */
    public final InterfaceC9209l mo16224a() {
        return this;
    }

    @Override // p488uv.AbstractC10466y, p432rv.InterfaceC9196f, p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: a */
    public final InterfaceC9196f mo16224a() {
        return this;
    }
}
