package p488uv;

import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import p129ew.C4328o;
import p295lx.C7021w0;
import p432rv.EnumC9187c;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9190d;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9207k;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9213n;
import p432rv.InterfaceC9216o0;
import p432rv.InterfaceC9227u;
import p489uw.AbstractC10475h;
import p489uw.C10473f;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: uv.i */
/* JADX INFO: loaded from: classes2.dex */
public class C10439i extends AbstractC10461t implements InterfaceC9207k {

    /* JADX INFO: renamed from: w2 */
    public final boolean f41756w2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10439i(InterfaceC9196f interfaceC9196f, InterfaceC9207k interfaceC9207k, InterfaceC9542h interfaceC9542h, boolean z9, EnumC9187c enumC9187c, InterfaceC9216o0 interfaceC9216o0) {
        super(enumC9187c, interfaceC9196f, interfaceC9207k, interfaceC9216o0, interfaceC9542h, AbstractC10475h.f41900e);
        if (interfaceC9196f == null) {
            m19699E0(0);
            throw null;
        }
        if (interfaceC9542h == null) {
            m19699E0(1);
            throw null;
        }
        if (enumC9187c == null) {
            m19699E0(2);
            throw null;
        }
        if (interfaceC9216o0 == null) {
            m19699E0(3);
            throw null;
        }
        this.f41756w2 = z9;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000e  */
    /* JADX INFO: renamed from: E0 */
    public static /* synthetic */ void m19699E0(int i11) {
        String str;
        int i12;
        if (i11 != 21 && i11 != 27) {
            switch (i11) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i11 != 21 && i11 != 27) {
            switch (i11) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    i12 = 2;
                    break;
                default:
                    i12 = 3;
                    break;
            }
        } else {
            i12 = 2;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 1:
            case 5:
            case 8:
            case 25:
                objArr[0] = "annotations";
                break;
            case 2:
            case 24:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 9:
            case 26:
                objArr[0] = TextConst.KEY_PARAM_SOURCE;
                break;
            case 4:
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 13:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 11:
            case 14:
                objArr[0] = "visibility";
                break;
            case 12:
                objArr[0] = "typeParameterDescriptors";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                break;
            case 20:
                objArr[0] = "originalSubstitutor";
                break;
            case 22:
                objArr[0] = "overriddenDescriptors";
                break;
            case 23:
                objArr[0] = "newOwner";
                break;
        }
        if (i11 == 21) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i11 != 27) {
            switch (i11) {
                case 15:
                case 16:
                    objArr[1] = "calculateContextReceiverParameters";
                    break;
                case 17:
                    objArr[1] = "getContainingDeclaration";
                    break;
                case 18:
                    objArr[1] = "getConstructedClass";
                    break;
                case 19:
                    objArr[1] = "getOriginal";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i11) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "create";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "createSynthesized";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                objArr[2] = ScpmApiContract.Method.INITIALIZE;
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 27:
                break;
            case 20:
                objArr[2] = "substitute";
                break;
            case 22:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 23:
            case 24:
            case 25:
            case 26:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 21 && i11 != 27) {
            switch (i11) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    @Override // p488uv.AbstractC10461t, p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: Z */
    public final Object mo16223Z(InterfaceC9213n interfaceC9213n, Object obj) {
        return interfaceC9213n.mo22G(this, obj);
    }

    @Override // p488uv.AbstractC10461t, p432rv.InterfaceC9190d, p432rv.InterfaceC9184b
    /* JADX INFO: renamed from: k */
    public final Collection mo16242k() {
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            return set;
        }
        m19699E0(21);
        throw null;
    }

    @Override // p488uv.AbstractC10461t
    /* JADX INFO: renamed from: k1, reason: merged with bridge method [inline-methods] */
    public C10439i mo12642b1(EnumC9187c enumC9187c, InterfaceC9209l interfaceC9209l, InterfaceC9227u interfaceC9227u, InterfaceC9216o0 interfaceC9216o0, InterfaceC9542h interfaceC9542h, C10473f c10473f) {
        if (interfaceC9209l == null) {
            m19699E0(23);
            throw null;
        }
        if (enumC9187c == null) {
            m19699E0(24);
            throw null;
        }
        if (interfaceC9542h == null) {
            m19699E0(25);
            throw null;
        }
        EnumC9187c enumC9187c2 = EnumC9187c.DECLARATION;
        if (enumC9187c == enumC9187c2 || enumC9187c == EnumC9187c.SYNTHESIZED) {
            return new C10439i((InterfaceC9196f) interfaceC9209l, this, interfaceC9542h, this.f41756w2, enumC9187c2, interfaceC9216o0);
        }
        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + interfaceC9209l + "\nkind: " + enumC9187c);
    }

    @Override // p488uv.AbstractC10449n, p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: l1, reason: merged with bridge method [inline-methods] */
    public final InterfaceC9196f mo14041j() {
        InterfaceC9196f interfaceC9196f = (InterfaceC9196f) super.mo14041j();
        if (interfaceC9196f != null) {
            return interfaceC9196f;
        }
        m19699E0(17);
        throw null;
    }

    @Override // p488uv.AbstractC10461t, p432rv.InterfaceC9190d
    /* JADX INFO: renamed from: m0 */
    public final InterfaceC9190d mo16218m0(InterfaceC9196f interfaceC9196f, EnumC9237z enumC9237z, C4328o c4328o, EnumC9187c enumC9187c) {
        return (C10439i) m19741Z0(interfaceC9196f, enumC9237z, c4328o, enumC9187c);
    }

    @Override // p488uv.AbstractC10461t, p488uv.AbstractC10449n, p488uv.AbstractC10447m, p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: m1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final C10439i mo16224a() {
        C10439i c10439i = (C10439i) super.mo16224a();
        if (c10439i != null) {
            return c10439i;
        }
        m19699E0(19);
        throw null;
    }

    /* JADX INFO: renamed from: n1 */
    public final void m19702n1(List list, C4328o c4328o) {
        if (list == null) {
            m19699E0(13);
            throw null;
        }
        if (c4328o != null) {
            m19703o1(list, c4328o, mo14041j().mo13448p());
        } else {
            m19699E0(14);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    /* JADX INFO: renamed from: o1 */
    public final void m19703o1(List list, C4328o c4328o, List list2) {
        C10462u c10462uMo18460D0;
        List listMo14042y0;
        if (list == null) {
            m19699E0(10);
            throw null;
        }
        if (c4328o == null) {
            m19699E0(11);
            throw null;
        }
        if (list2 == null) {
            m19699E0(12);
            throw null;
        }
        InterfaceC9196f interfaceC9196fMo14041j = mo14041j();
        if (interfaceC9196fMo14041j.mo13440F()) {
            InterfaceC9209l interfaceC9209lMo14041j = interfaceC9196fMo14041j.mo14041j();
            if (interfaceC9209lMo14041j instanceof InterfaceC9196f) {
                c10462uMo18460D0 = ((InterfaceC9196f) interfaceC9209lMo14041j).mo18460D0();
            } else {
                c10462uMo18460D0 = null;
            }
        } else {
            c10462uMo18460D0 = null;
        }
        InterfaceC9196f interfaceC9196fMo14041j2 = mo14041j();
        if (interfaceC9196fMo14041j2.mo14042y0().isEmpty()) {
            listMo14042y0 = Collections.EMPTY_LIST;
            if (listMo14042y0 == null) {
                m19699E0(16);
                throw null;
            }
        } else {
            listMo14042y0 = interfaceC9196fMo14041j2.mo14042y0();
            if (listMo14042y0 == null) {
                m19699E0(15);
                throw null;
            }
        }
        mo19716e1(null, c10462uMo18460D0, listMo14042y0, list2, list, null, EnumC9237z.FINAL, c4328o);
    }

    @Override // p488uv.AbstractC10461t, p432rv.InterfaceC9190d
    /* JADX INFO: renamed from: p0 */
    public final void mo16219p0(Collection collection) {
        if (collection != null) {
            return;
        }
        m19699E0(22);
        throw null;
    }

    @Override // p488uv.AbstractC10461t, p432rv.InterfaceC9227u, p432rv.InterfaceC9220q0
    /* JADX INFO: renamed from: p1, reason: merged with bridge method [inline-methods] */
    public final C10439i mo14054d(C7021w0 c7021w0) {
        if (c7021w0 != null) {
            return (C10439i) super.mo14054d(c7021w0);
        }
        m19699E0(20);
        throw null;
    }

    @Override // p432rv.InterfaceC9207k
    /* JADX INFO: renamed from: x */
    public final boolean mo18463x() {
        return this.f41756w2;
    }

    @Override // p432rv.InterfaceC9207k
    /* JADX INFO: renamed from: y */
    public final InterfaceC9196f mo18464y() {
        InterfaceC9196f interfaceC9196fMo14041j = mo14041j();
        if (interfaceC9196fMo14041j != null) {
            return interfaceC9196fMo14041j;
        }
        m19699E0(18);
        throw null;
    }
}
