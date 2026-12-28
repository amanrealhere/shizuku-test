package p488uv;

import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.lib.episode.EpisodeConstant;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function0;
import p129ew.C4328o;
import p271kx.C6448h;
import p295lx.AbstractC7013s0;
import p295lx.AbstractC7022x;
import p295lx.C7021w0;
import p432rv.EnumC9187c;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9181a;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9210l0;
import p432rv.InterfaceC9212m0;
import p432rv.InterfaceC9213n;
import p432rv.InterfaceC9216o0;
import p432rv.InterfaceC9227u;
import p489uw.C10473f;
import sv.C9541g;
import sv.InterfaceC9542h;
import zw.AbstractC13195g;

/* JADX INFO: renamed from: uv.h0 */
/* JADX INFO: loaded from: classes2.dex */
public class C10438h0 extends AbstractC10460s0 implements InterfaceC9212m0 {

    /* JADX INFO: renamed from: H */
    public C6448h f41735H;

    /* JADX INFO: renamed from: L */
    public Function0 f41736L;

    /* JADX INFO: renamed from: M */
    public final EnumC9237z f41737M;

    /* JADX INFO: renamed from: Q */
    public C4328o f41738Q;

    /* JADX INFO: renamed from: V1 */
    public final boolean f41739V1;

    /* JADX INFO: renamed from: X */
    public Collection f41740X;

    /* JADX INFO: renamed from: Y */
    public final InterfaceC9212m0 f41741Y;

    /* JADX INFO: renamed from: Z */
    public final EnumC9187c f41742Z;

    /* JADX INFO: renamed from: h2 */
    public final boolean f41743h2;

    /* JADX INFO: renamed from: i2 */
    public final boolean f41744i2;

    /* JADX INFO: renamed from: j2 */
    public final boolean f41745j2;

    /* JADX INFO: renamed from: k2 */
    public final boolean f41746k2;

    /* JADX INFO: renamed from: l2 */
    public List f41747l2;

    /* JADX INFO: renamed from: m2 */
    public C10462u f41748m2;

    /* JADX INFO: renamed from: n2 */
    public C10462u f41749n2;

    /* JADX INFO: renamed from: o2 */
    public ArrayList f41750o2;

    /* JADX INFO: renamed from: p2 */
    public C10440i0 f41751p2;

    /* JADX INFO: renamed from: q2 */
    public C10442j0 f41752q2;

    /* JADX INFO: renamed from: r2 */
    public C10457r f41753r2;

    /* JADX INFO: renamed from: s */
    public final boolean f41754s;

    /* JADX INFO: renamed from: s2 */
    public C10457r f41755s2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10438h0(InterfaceC9209l interfaceC9209l, InterfaceC9212m0 interfaceC9212m0, InterfaceC9542h interfaceC9542h, EnumC9237z enumC9237z, C4328o c4328o, boolean z9, C10473f c10473f, EnumC9187c enumC9187c, InterfaceC9216o0 interfaceC9216o0, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        super(interfaceC9209l, interfaceC9542h, c10473f, null, interfaceC9216o0);
        if (interfaceC9209l == null) {
            m19692E0(0);
            throw null;
        }
        if (interfaceC9542h == null) {
            m19692E0(1);
            throw null;
        }
        if (enumC9237z == null) {
            m19692E0(2);
            throw null;
        }
        if (c4328o == null) {
            m19692E0(3);
            throw null;
        }
        if (c10473f == null) {
            m19692E0(4);
            throw null;
        }
        if (enumC9187c == null) {
            m19692E0(5);
            throw null;
        }
        if (interfaceC9216o0 == null) {
            m19692E0(6);
            throw null;
        }
        this.f41754s = z9;
        this.f41740X = null;
        this.f41747l2 = Collections.EMPTY_LIST;
        this.f41737M = enumC9237z;
        this.f41738Q = c4328o;
        this.f41741Y = interfaceC9212m0 == null ? this : interfaceC9212m0;
        this.f41742Z = enumC9187c;
        this.f41739V1 = z11;
        this.f41743h2 = z12;
        this.f41744i2 = z13;
        this.f41745j2 = z14;
        this.f41746k2 = z15;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    /* JADX INFO: renamed from: E0 */
    public static /* synthetic */ void m19692E0(int i11) {
        String str;
        int i12;
        if (i11 != 28 && i11 != 38 && i11 != 39 && i11 != 41 && i11 != 42) {
            switch (i11) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i11 != 28 && i11 != 38 && i11 != 39 && i11 != 41 && i11 != 42) {
            switch (i11) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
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
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case 3:
            case 10:
            case 20:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = "name";
                break;
            case 5:
            case 12:
            case 35:
                objArr[0] = "kind";
                break;
            case 6:
            case 13:
            case 37:
                objArr[0] = TextConst.KEY_PARAM_SOURCE;
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 14:
                objArr[0] = "inType";
                break;
            case 15:
            case 17:
                objArr[0] = "outType";
                break;
            case 16:
            case 18:
                objArr[0] = "typeParameters";
                break;
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 28:
            case 38:
            case 39:
            case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                break;
            case 27:
                objArr[0] = "originalSubstitutor";
                break;
            case 29:
                objArr[0] = "copyConfiguration";
                break;
            case 30:
                objArr[0] = "substitutor";
                break;
            case 31:
                objArr[0] = "accessorDescriptor";
                break;
            case 32:
                objArr[0] = "newOwner";
                break;
            case 33:
                objArr[0] = "newModality";
                break;
            case 34:
                objArr[0] = "newVisibility";
                break;
            case EpisodeConstant.B_VERSION_CODE /* 36 */:
                objArr[0] = "newName";
                break;
            case MOCRLang.KOREAN /* 40 */:
                objArr[0] = "overriddenDescriptors";
                break;
        }
        if (i11 == 28) {
            objArr[1] = "getSourceToUseForCopy";
        } else if (i11 == 38) {
            objArr[1] = "getOriginal";
        } else if (i11 == 39) {
            objArr[1] = "getKind";
        } else if (i11 == 41) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i11 != 42) {
            switch (i11) {
                case 21:
                    objArr[1] = "getTypeParameters";
                    break;
                case 22:
                    objArr[1] = "getContextReceiverParameters";
                    break;
                case 23:
                    objArr[1] = "getReturnType";
                    break;
                case 24:
                    objArr[1] = "getModality";
                    break;
                case 25:
                    objArr[1] = "getVisibility";
                    break;
                case 26:
                    objArr[1] = "getAccessors";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i11) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[2] = "create";
                break;
            case 14:
                objArr[2] = "setInType";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "setType";
                break;
            case 20:
                objArr[2] = "setVisibility";
                break;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 28:
            case 38:
            case 39:
            case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                break;
            case 27:
                objArr[2] = "substitute";
                break;
            case 29:
                objArr[2] = "doSubstitute";
                break;
            case 30:
            case 31:
                objArr[2] = "getSubstitutedInitialSignatureDescriptor";
                break;
            case 32:
            case 33:
            case 34:
            case 35:
            case EpisodeConstant.B_VERSION_CODE /* 36 */:
            case 37:
                objArr[2] = "createSubstitutedCopy";
                break;
            case MOCRLang.KOREAN /* 40 */:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 28 && i11 != 38 && i11 != 39 && i11 != 41 && i11 != 42) {
            switch (i11) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: a1 */
    public static C10438h0 m19693a1(InterfaceC9209l interfaceC9209l, EnumC9237z enumC9237z, C4328o c4328o, boolean z9, C10473f c10473f, EnumC9187c enumC9187c, InterfaceC9216o0 interfaceC9216o0) {
        if (interfaceC9209l == null) {
            m19692E0(7);
            throw null;
        }
        if (enumC9237z == null) {
            m19692E0(9);
            throw null;
        }
        if (c4328o == null) {
            m19692E0(10);
            throw null;
        }
        if (c10473f == null) {
            m19692E0(11);
            throw null;
        }
        if (enumC9187c == null) {
            m19692E0(12);
            throw null;
        }
        if (interfaceC9216o0 != null) {
            return new C10438h0(interfaceC9209l, null, C9541g.f39176a, enumC9237z, c4328o, z9, c10473f, enumC9187c, interfaceC9216o0, false, false, false, false, false);
        }
        m19692E0(13);
        throw null;
    }

    /* JADX INFO: renamed from: c1 */
    public static InterfaceC9227u m19694c1(C7021w0 c7021w0, InterfaceC9210l0 interfaceC9210l0) {
        if (interfaceC9210l0 == null) {
            m19692E0(31);
            throw null;
        }
        InterfaceC9227u interfaceC9227u = ((AbstractC10434f0) interfaceC9210l0).f41713Y;
        if (interfaceC9227u != null) {
            return interfaceC9227u.mo14054d(c7021w0);
        }
        return null;
    }

    @Override // p432rv.InterfaceC9233x
    /* JADX INFO: renamed from: D */
    public final boolean mo13439D() {
        return this.f41744i2;
    }

    @Override // p432rv.InterfaceC9212m0
    /* JADX INFO: renamed from: H */
    public final boolean mo16229H() {
        return this.f41746k2;
    }

    @Override // p432rv.InterfaceC9230v0
    /* JADX INFO: renamed from: N */
    public final AbstractC13195g mo16230N() {
        C6448h c6448h = this.f41735H;
        if (c6448h != null) {
            return (AbstractC13195g) c6448h.invoke();
        }
        return null;
    }

    @Override // p488uv.AbstractC10460s0, p432rv.InterfaceC9184b
    /* JADX INFO: renamed from: X */
    public final C10462u mo16232X() {
        return this.f41748m2;
    }

    @Override // p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: Z */
    public final Object mo16223Z(InterfaceC9213n interfaceC9213n, Object obj) {
        return interfaceC9213n.mo46p(this, obj);
    }

    @Override // p432rv.InterfaceC9190d
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public final C10438h0 mo16218m0(InterfaceC9209l interfaceC9209l, EnumC9237z enumC9237z, C4328o c4328o, EnumC9187c enumC9187c) {
        C10436g0 c10436g0 = new C10436g0(this);
        if (interfaceC9209l == null) {
            C10436g0.m19689a(0);
            throw null;
        }
        c10436g0.f41718a = interfaceC9209l;
        c10436g0.f41721d = null;
        c10436g0.f41719b = enumC9237z;
        if (c4328o == null) {
            C10436g0.m19689a(8);
            throw null;
        }
        c10436g0.f41720c = c4328o;
        if (enumC9187c == null) {
            C10436g0.m19689a(10);
            throw null;
        }
        c10436g0.f41722e = enumC9187c;
        c10436g0.f41724g = false;
        C10438h0 c10438h0M19690b = c10436g0.m19690b();
        if (c10438h0M19690b != null) {
            return c10438h0M19690b;
        }
        m19692E0(42);
        throw null;
    }

    @Override // p432rv.InterfaceC9212m0
    /* JADX INFO: renamed from: b */
    public final C10440i0 mo16233b() {
        return this.f41751p2;
    }

    @Override // p432rv.InterfaceC9230v0
    /* JADX INFO: renamed from: b0 */
    public final boolean mo16234b0() {
        return this.f41754s;
    }

    /* JADX INFO: renamed from: b1 */
    public C10438h0 mo12653b1(InterfaceC9209l interfaceC9209l, EnumC9237z enumC9237z, C4328o c4328o, InterfaceC9212m0 interfaceC9212m0, EnumC9187c enumC9187c, C10473f c10473f) {
        if (interfaceC9209l == null) {
            m19692E0(32);
            throw null;
        }
        if (enumC9237z == null) {
            m19692E0(33);
            throw null;
        }
        if (c4328o == null) {
            m19692E0(34);
            throw null;
        }
        if (enumC9187c == null) {
            m19692E0(35);
            throw null;
        }
        if (c10473f == null) {
            m19692E0(36);
            throw null;
        }
        return new C10438h0(interfaceC9209l, interfaceC9212m0, getAnnotations(), enumC9237z, c4328o, this.f41754s, c10473f, enumC9187c, InterfaceC9216o0.f38079L0, this.f41739V1, mo12656u(), this.f41744i2, isExternal(), this.f41746k2);
    }

    @Override // p432rv.InterfaceC9212m0
    /* JADX INFO: renamed from: c */
    public final C10442j0 mo16235c() {
        return this.f41752q2;
    }

    @Override // p488uv.AbstractC10460s0, p432rv.InterfaceC9184b
    /* JADX INFO: renamed from: c0 */
    public final C10462u mo16236c0() {
        return this.f41749n2;
    }

    @Override // p432rv.InterfaceC9212m0
    /* JADX INFO: renamed from: d0 */
    public final C10457r mo16237d0() {
        return this.f41755s2;
    }

    /* JADX INFO: renamed from: d1 */
    public final void m19696d1(C10440i0 c10440i0, C10442j0 c10442j0, C10457r c10457r, C10457r c10457r2) {
        this.f41751p2 = c10440i0;
        this.f41752q2 = c10442j0;
        this.f41753r2 = c10457r;
        this.f41755s2 = c10457r2;
    }

    /* JADX INFO: renamed from: e1 */
    public final void m19697e1(C6448h c6448h, Function0 function0) {
        if (function0 == null) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "compileTimeInitializerFactory", "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorWithInitializerImpl", "setCompileTimeInitializer"));
        }
        this.f41736L = function0;
        if (c6448h == null) {
            c6448h = (C6448h) function0.invoke();
        }
        this.f41735H = c6448h;
    }

    @Override // p432rv.InterfaceC9190d
    /* JADX INFO: renamed from: f */
    public final EnumC9187c mo16238f() {
        EnumC9187c enumC9187c = this.f41742Z;
        if (enumC9187c != null) {
            return enumC9187c;
        }
        m19692E0(39);
        throw null;
    }

    /* JADX INFO: renamed from: f1 */
    public void mo12654f1(AbstractC7022x abstractC7022x) {
    }

    @Override // p432rv.InterfaceC9233x
    /* JADX INFO: renamed from: g */
    public final EnumC9237z mo13445g() {
        EnumC9237z enumC9237z = this.f41737M;
        if (enumC9237z != null) {
            return enumC9237z;
        }
        m19692E0(24);
        throw null;
    }

    @Override // p432rv.InterfaceC9212m0
    /* JADX INFO: renamed from: g0 */
    public final C10457r mo16239g0() {
        return this.f41753r2;
    }

    /* JADX INFO: renamed from: g1 */
    public final void m19698g1(AbstractC7022x abstractC7022x, List list, C10462u c10462u, C10462u c10462u2, List list2) {
        if (abstractC7022x == null) {
            m19692E0(17);
            throw null;
        }
        if (list == null) {
            m19692E0(18);
            throw null;
        }
        if (list2 == null) {
            m19692E0(19);
            throw null;
        }
        this.f41826f = abstractC7022x;
        this.f41750o2 = new ArrayList(list);
        this.f41749n2 = c10462u2;
        this.f41748m2 = c10462u;
        this.f41747l2 = list2;
    }

    @Override // p488uv.AbstractC10460s0, p432rv.InterfaceC9184b
    public final AbstractC7022x getReturnType() {
        AbstractC7022x type = getType();
        if (type != null) {
            return type;
        }
        m19692E0(23);
        throw null;
    }

    @Override // p488uv.AbstractC10460s0, p432rv.InterfaceC9184b
    public final List getTypeParameters() {
        ArrayList arrayList = this.f41750o2;
        if (arrayList != null) {
            return arrayList;
        }
        throw new IllegalStateException("typeParameters == null for " + this);
    }

    @Override // p432rv.InterfaceC9215o
    public final C4328o getVisibility() {
        C4328o c4328o = this.f41738Q;
        if (c4328o != null) {
            return c4328o;
        }
        m19692E0(25);
        throw null;
    }

    @Override // p432rv.InterfaceC9184b
    /* JADX INFO: renamed from: h0 */
    public final List mo16240h0() {
        List list = this.f41747l2;
        if (list != null) {
            return list;
        }
        m19692E0(22);
        throw null;
    }

    public boolean isExternal() {
        return this.f41745j2;
    }

    @Override // p432rv.InterfaceC9230v0
    /* JADX INFO: renamed from: j0 */
    public final boolean mo16241j0() {
        return this.f41739V1;
    }

    @Override // p432rv.InterfaceC9184b
    /* JADX INFO: renamed from: k */
    public final Collection mo16242k() {
        Collection collection = this.f41740X;
        if (collection == null) {
            collection = Collections.EMPTY_LIST;
        }
        if (collection != null) {
            return collection;
        }
        m19692E0(41);
        throw null;
    }

    @Override // p432rv.InterfaceC9190d
    /* JADX INFO: renamed from: p0 */
    public final void mo16219p0(Collection collection) {
        if (collection != null) {
            this.f41740X = collection;
        } else {
            m19692E0(40);
            throw null;
        }
    }

    @Override // p432rv.InterfaceC9212m0
    /* JADX INFO: renamed from: q */
    public final ArrayList mo16243q() {
        ArrayList arrayList = new ArrayList(2);
        C10440i0 c10440i0 = this.f41751p2;
        if (c10440i0 != null) {
            arrayList.add(c10440i0);
        }
        C10442j0 c10442j0 = this.f41752q2;
        if (c10442j0 != null) {
            arrayList.add(c10442j0);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: r */
    public Object mo12655r(InterfaceC9181a interfaceC9181a) {
        return null;
    }

    /* JADX INFO: renamed from: u */
    public boolean mo12656u() {
        return this.f41743h2;
    }

    @Override // p432rv.InterfaceC9233x
    /* JADX INFO: renamed from: x0 */
    public final boolean mo13455x0() {
        return false;
    }

    @Override // p432rv.InterfaceC9220q0
    /* JADX INFO: renamed from: d */
    public final InterfaceC9212m0 mo14054d(C7021w0 c7021w0) {
        if (c7021w0 == null) {
            m19692E0(27);
            throw null;
        }
        if (c7021w0.f30118a.mo15198e()) {
            return this;
        }
        C10436g0 c10436g0 = new C10436g0(this);
        AbstractC7013s0 abstractC7013s0M15220f = c7021w0.m15220f();
        if (abstractC7013s0M15220f == null) {
            C10436g0.m19689a(15);
            throw null;
        }
        c10436g0.f41723f = abstractC7013s0M15220f;
        c10436g0.f41721d = mo16224a();
        return c10436g0.m19690b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [rv.m0] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    @Override // p488uv.AbstractC10449n, p488uv.AbstractC10447m, p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: a */
    public final InterfaceC9212m0 mo16224a() {
        InterfaceC9212m0 interfaceC9212m0 = this.f41741Y;
        ?? Mo16224a = this;
        if (interfaceC9212m0 != this) {
            Mo16224a = interfaceC9212m0.mo16224a();
        }
        if (Mo16224a != 0) {
            return Mo16224a;
        }
        m19692E0(38);
        throw null;
    }
}
