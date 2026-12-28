package gw;

import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import mw.AbstractC7392t;
import mx.AbstractC7399g;
import p129ew.AbstractC4336w;
import p129ew.C4328o;
import p201hw.C5482c;
import p295lx.AbstractC7022x;
import p295lx.AbstractC7027z0;
import p358ov.AbstractC8039i;
import p358ov.AbstractC8051u;
import p432rv.EnumC9187c;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9181a;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9212m0;
import p432rv.InterfaceC9216o0;
import p488uv.C10438h0;
import p488uv.C10440i0;
import p488uv.C10442j0;
import p488uv.C10458r0;
import p489uw.C10470c;
import p489uw.C10473f;
import p532wv.C11528f;
import p565xw.AbstractC12149p;
import sv.C9541g;
import sv.C9543i;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: gw.g */
/* JADX INFO: loaded from: classes2.dex */
public class C5196g extends C10438h0 implements InterfaceC5190a {

    /* JADX INFO: renamed from: t2 */
    public final boolean f24238t2;

    /* JADX INFO: renamed from: u2 */
    public final Pair f24239u2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5196g(InterfaceC9209l interfaceC9209l, InterfaceC9542h interfaceC9542h, EnumC9237z enumC9237z, C4328o c4328o, boolean z9, C10473f c10473f, InterfaceC9216o0 interfaceC9216o0, InterfaceC9212m0 interfaceC9212m0, EnumC9187c enumC9187c, boolean z11, Pair pair) {
        super(interfaceC9209l, interfaceC9212m0, interfaceC9542h, enumC9237z, c4328o, z9, c10473f, enumC9187c, interfaceC9216o0, false, false, false, false, false);
        if (interfaceC9209l == null) {
            m12651E0(0);
            throw null;
        }
        if (interfaceC9542h == null) {
            m12651E0(1);
            throw null;
        }
        if (enumC9237z == null) {
            m12651E0(2);
            throw null;
        }
        if (c4328o == null) {
            m12651E0(3);
            throw null;
        }
        if (c10473f == null) {
            m12651E0(4);
            throw null;
        }
        if (interfaceC9216o0 == null) {
            m12651E0(5);
            throw null;
        }
        if (enumC9187c == null) {
            m12651E0(6);
            throw null;
        }
        this.f24238t2 = z11;
        this.f24239u2 = pair;
    }

    /* JADX INFO: renamed from: E0 */
    public static /* synthetic */ void m12651E0(int i11) {
        String str = i11 != 21 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i11 != 21 ? 3 : 2];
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
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = "name";
                break;
            case 5:
            case 12:
            case 18:
                objArr[0] = TextConst.KEY_PARAM_SOURCE;
                break;
            case 6:
            case 16:
                objArr[0] = "kind";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 13:
                objArr[0] = "newOwner";
                break;
            case 14:
                objArr[0] = "newModality";
                break;
            case 15:
                objArr[0] = "newVisibility";
                break;
            case 17:
                objArr[0] = "newName";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
                break;
            case 22:
                objArr[0] = "inType";
                break;
        }
        if (i11 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i11) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "create";
                break;
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            case 21:
                break;
            case 22:
                objArr[2] = "setInType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 == 21) {
            throw new IllegalStateException(str2);
        }
    }

    /* JADX INFO: renamed from: h1 */
    public static C5196g m12652h1(InterfaceC9209l interfaceC9209l, C5482c c5482c, EnumC9237z enumC9237z, C4328o c4328o, boolean z9, C10473f c10473f, C11528f c11528f, boolean z11) {
        if (interfaceC9209l == null) {
            m12651E0(7);
            throw null;
        }
        if (enumC9237z == null) {
            m12651E0(9);
            throw null;
        }
        if (c10473f != null) {
            return new C5196g(interfaceC9209l, c5482c, enumC9237z, c4328o, z9, c10473f, c11528f, null, EnumC9187c.DECLARATION, z11, null);
        }
        m12651E0(11);
        throw null;
    }

    @Override // p488uv.AbstractC10460s0, p432rv.InterfaceC9184b
    /* JADX INFO: renamed from: C */
    public final boolean mo12641C() {
        return false;
    }

    @Override // p488uv.C10438h0
    /* JADX INFO: renamed from: b1 */
    public final C10438h0 mo12653b1(InterfaceC9209l interfaceC9209l, EnumC9237z enumC9237z, C4328o c4328o, InterfaceC9212m0 interfaceC9212m0, EnumC9187c enumC9187c, C10473f c10473f) {
        if (interfaceC9209l == null) {
            m12651E0(13);
            throw null;
        }
        if (enumC9237z == null) {
            m12651E0(14);
            throw null;
        }
        if (c4328o == null) {
            m12651E0(15);
            throw null;
        }
        if (enumC9187c == null) {
            m12651E0(16);
            throw null;
        }
        if (c10473f == null) {
            m12651E0(17);
            throw null;
        }
        return new C5196g(interfaceC9209l, getAnnotations(), enumC9237z, c4328o, this.f41754s, c10473f, InterfaceC9216o0.f38079L0, interfaceC9212m0, enumC9187c, this.f24238t2, this.f24239u2);
    }

    @Override // p488uv.C10438h0
    /* JADX INFO: renamed from: f1 */
    public final void mo12654f1(AbstractC7022x abstractC7022x) {
    }

    @Override // p488uv.C10438h0, p432rv.InterfaceC9184b
    /* JADX INFO: renamed from: r */
    public final Object mo12655r(InterfaceC9181a interfaceC9181a) {
        Pair pair = this.f24239u2;
        if (pair == null || !((InterfaceC9181a) pair.f28131a).equals(interfaceC9181a)) {
            return null;
        }
        return pair.f28132b;
    }

    @Override // p488uv.C10438h0, p432rv.InterfaceC9230v0
    /* JADX INFO: renamed from: u */
    public final boolean mo12656u() {
        AbstractC7022x type = getType();
        if (!this.f24238t2) {
            return false;
        }
        AbstractC6405j.m14278f(type, "type");
        if (((!AbstractC8039i.m17071F(type) && !AbstractC8051u.m17116a(type)) || AbstractC7027z0.m15230e(type)) && !AbstractC8039i.m17072G(type)) {
            return false;
        }
        C9543i c9543i = AbstractC7392t.f31012a;
        C10470c ENHANCED_NULLABILITY_ANNOTATION = AbstractC4336w.f21657p;
        AbstractC6405j.m14277e(ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
        return !AbstractC7399g.m15932x(type, ENHANCED_NULLABILITY_ANNOTATION) || AbstractC8039i.m17072G(type);
    }

    @Override // gw.InterfaceC5190a
    /* JADX INFO: renamed from: w */
    public final InterfaceC5190a mo12638w(AbstractC7022x abstractC7022x, ArrayList arrayList, AbstractC7022x abstractC7022x2, Pair pair) {
        AbstractC7022x abstractC7022x3;
        C10440i0 c10440i0;
        C10442j0 c10442j0;
        InterfaceC9212m0 interfaceC9212m0Mo16224a = mo16224a() == this ? null : mo16224a();
        C5196g c5196g = new C5196g(mo14041j(), getAnnotations(), mo13445g(), getVisibility(), this.f41754s, getName(), mo13478o(), interfaceC9212m0Mo16224a, mo16238f(), this.f24238t2, pair);
        C10440i0 c10440i1 = this.f41751p2;
        if (c10440i1 != null) {
            C10440i0 c10440i2 = new C10440i0(c5196g, c10440i1.getAnnotations(), c10440i1.mo13445g(), c10440i1.getVisibility(), c10440i1.f41714f, c10440i1.f41715s, c10440i1.f41710M, mo16238f(), interfaceC9212m0Mo16224a == null ? null : interfaceC9212m0Mo16224a.mo16233b(), c10440i1.mo13478o());
            c10440i2.f41713Y = c10440i1.f41713Y;
            abstractC7022x3 = abstractC7022x2;
            c10440i2.f41758Z = abstractC7022x3;
            c10440i0 = c10440i2;
        } else {
            abstractC7022x3 = abstractC7022x2;
            c10440i0 = null;
        }
        C10442j0 c10442j1 = this.f41752q2;
        if (c10442j1 != null) {
            C10442j0 c10442j2 = c10442j1;
            c10442j0 = new C10442j0(c5196g, c10442j1.getAnnotations(), c10442j2.mo13445g(), c10442j2.getVisibility(), c10442j2.f41714f, c10442j2.f41715s, c10442j2.f41710M, mo16238f(), interfaceC9212m0Mo16224a == null ? null : interfaceC9212m0Mo16224a.mo16235c(), c10442j1.mo13478o());
            c10442j0.f41713Y = c10442j0.f41713Y;
            C10458r0 c10458r0 = (C10458r0) c10442j1.mo16231Q().get(0);
            if (c10458r0 == null) {
                C10442j0.m19709E0(6);
                throw null;
            }
            c10442j0.f41762Z = c10458r0;
        } else {
            c10442j0 = null;
        }
        c5196g.m19696d1(c10440i0, c10442j0, this.f41753r2, this.f41755s2);
        Function0 function0 = this.f41736L;
        if (function0 != null) {
            c5196g.m19697e1(this.f41735H, function0);
        }
        c5196g.mo16219p0(mo16242k());
        c5196g.m19698g1(abstractC7022x3, getTypeParameters(), this.f41748m2, abstractC7022x != null ? AbstractC12149p.m21624k(this, abstractC7022x, C9541g.f39176a) : null, C7339v.f30921a);
        return c5196g;
    }
}
