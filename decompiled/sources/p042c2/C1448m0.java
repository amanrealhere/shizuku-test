package p042c2;

import a10.C0009b;
import ac.C0222h;
import com.google.protobuf.EnumC1814f0;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import kotlin.jvm.internal.C6415t;
import p079d0.C3649i;
import p081d2.AbstractC3722a;
import p081d2.C3814x1;
import p081d2.ViewOnAttachStateChangeListenerC3802u;
import p108e0.C4114h;
import p108e0.C4120j;
import p108e0.C4143q1;
import p108e0.InterfaceC4102d;
import p180h0.C5203c;
import p180h0.C5206f;
import p180h0.C5209i;
import p180h0.C5222v;
import p200hv.C5479h;
import p206i0.C5582w;
import p229j0.C5973d;
import p274l1.C6519d;
import p299m1.C7048f0;
import p299m1.InterfaceC7062n;
import p364p1.C8100b;
import p450t0.C9618a0;
import p474u9.AbstractC10141h8;
import p492v0.C10626a;
import p492v0.C10629d;
import p494v2.C10648i;
import p513vy.C10851a;
import p513vy.C10863g;
import p513vy.C10879r;
import p522w9.AbstractC10952a2;

/* JADX INFO: renamed from: c2.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1448m0 extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f5835b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f5836c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f5837d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f5838e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1448m0(C5973d c5973d, AbstractC1440j1 abstractC1440j1, Function0 function0) {
        super(0);
        this.f5835b = 6;
        this.f5836c = c5973d;
        this.f5837d = abstractC1440j1;
        this.f5838e = (AbstractC6406k) function0;
    }

    /* JADX WARN: Type inference failed for: r4v15, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i11 = this.f5835b;
        int i12 = 0;
        Unit unit = Unit.f28134a;
        Object obj = this.f5838e;
        Object obj2 = this.f5837d;
        Object obj3 = this.f5836c;
        switch (i11) {
            case 0:
                C1466s0 c1466s0 = (C1466s0) obj;
                C1454o0 c1454o0 = (C1454o0) obj3;
                C1466s0 c1466s1 = c1454o0.f5861p2;
                c1466s1.f5918j = 0;
                C10629d c10629dM3187w = c1466s1.f5909a.m3187w();
                int i13 = c10629dM3187w.f42457c;
                if (i13 > 0) {
                    Object[] objArr = c10629dM3187w.f42455a;
                    int i14 = 0;
                    do {
                        C1454o0 c1454o1 = ((C1433h0) objArr[i14]).f5764q2.f5927s;
                        AbstractC6405j.m14275c(c1454o1);
                        c1454o1.f5862s = c1454o1.f5844H;
                        c1454o1.f5844H = EnumC1814f0.EDITION_MAX_VALUE;
                        if (c1454o1.f5845L == EnumC1427f0.InLayoutBlock) {
                            c1454o1.f5845L = EnumC1427f0.NotUsed;
                        }
                        i14++;
                    } while (i14 < i13);
                }
                C1433h0 c1433h0 = c1466s1.f5909a;
                C1433h0 c1433h1 = c1466s1.f5909a;
                C10629d c10629dM3187w2 = c1433h0.m3187w();
                int i15 = c10629dM3187w2.f42457c;
                if (i15 > 0) {
                    Object[] objArr2 = c10629dM3187w2.f42455a;
                    int i16 = 0;
                    do {
                        C1454o0 c1454o2 = ((C1433h0) objArr2[i16]).f5764q2.f5927s;
                        AbstractC6405j.m14275c(c1454o2);
                        c1454o2.f5854i2.f5789d = false;
                        i16++;
                    } while (i16 < i15);
                }
                C1468t c1468t = c1454o0.mo3070g().f5945B2;
                if (c1468t != null) {
                    boolean z9 = c1468t.f5949H;
                    C10626a c10626a = (C10626a) c1466s0.f5909a.m3179o();
                    int i17 = c10626a.f42449a.f42457c;
                    for (int i18 = 0; i18 < i17; i18++) {
                        AbstractC1478w0 abstractC1478w0Mo3078z0 = ((AbstractC1440j1) ((C1433h0) c10626a.get(i18)).f5763p2.f387d).mo3078z0();
                        if (abstractC1478w0Mo3078z0 != null) {
                            abstractC1478w0Mo3078z0.f5949H = z9;
                        }
                    }
                }
                ((AbstractC1478w0) obj2).mo3235k0().mo102b();
                if (c1454o0.mo3070g().f5945B2 != null) {
                    C10626a c10626a2 = (C10626a) c1466s0.f5909a.m3179o();
                    int i19 = c10626a2.f42449a.f42457c;
                    for (int i21 = 0; i21 < i19; i21++) {
                        AbstractC1478w0 abstractC1478w0Mo3078z1 = ((AbstractC1440j1) ((C1433h0) c10626a2.get(i21)).f5763p2.f387d).mo3078z0();
                        if (abstractC1478w0Mo3078z1 != null) {
                            abstractC1478w0Mo3078z1.f5949H = false;
                        }
                    }
                }
                C10629d c10629dM3187w3 = c1433h1.m3187w();
                int i22 = c10629dM3187w3.f42457c;
                if (i22 > 0) {
                    Object[] objArr3 = c10629dM3187w3.f42455a;
                    int i23 = 0;
                    do {
                        C1454o0 c1454o3 = ((C1433h0) objArr3[i23]).f5764q2.f5927s;
                        AbstractC6405j.m14275c(c1454o3);
                        int i24 = c1454o3.f5862s;
                        int i25 = c1454o3.f5844H;
                        if (i24 != i25 && i25 == Integer.MAX_VALUE) {
                            c1454o3.m3269f0();
                        }
                        i23++;
                    } while (i23 < i22);
                }
                C10629d c10629dM3187w4 = c1433h1.m3187w();
                int i26 = c10629dM3187w4.f42457c;
                if (i26 > 0) {
                    Object[] objArr4 = c10629dM3187w4.f42455a;
                    do {
                        C1454o0 c1454o4 = ((C1433h0) objArr4[i12]).f5764q2.f5927s;
                        AbstractC6405j.m14275c(c1454o4);
                        C1436i0 c1436i0 = c1454o4.f5854i2;
                        c1436i0.f5790e = c1436i0.f5789d;
                        i12++;
                    } while (i12 < i26);
                }
                return unit;
            case 1:
                C7048f0 c7048f0 = AbstractC1440j1.f5807w2;
                ((AbstractC1440j1) obj3).m3245v0((InterfaceC7062n) obj2, (C8100b) obj);
                return unit;
            case 2:
                C1439j0 c1439j0 = (C1439j0) obj;
                ((C6415t) obj3).f28155a = ((C3649i) obj2).f19658V1.mo10897a(c1439j0.f5805a.mo3204c(), c1439j0.getLayoutDirection(), c1439j0);
                return unit;
            case 3:
                AbstractC3722a abstractC3722a = (AbstractC3722a) obj3;
                abstractC3722a.removeOnAttachStateChangeListener((ViewOnAttachStateChangeListenerC3802u) obj2);
                C3814x1 listener = (C3814x1) obj;
                AbstractC6405j.m14278f(listener, "listener");
                AbstractC10141h8.m19388b(abstractC3722a).f22457a.remove(listener);
                return unit;
            case 4:
                C4120j c4120j = (C4120j) obj3;
                C0009b c0009b = c4120j.f21086i2;
                while (true) {
                    C10629d c10629d = (C10629d) c0009b.f33b;
                    if (c10629d.m19940m()) {
                        if (c10629d.m19939l()) {
                            throw new NoSuchElementException("MutableVector is empty.");
                        }
                        C6519d c6519d = (C6519d) ((C4114h) c10629d.f42455a[c10629d.f42457c - 1]).f21067a.invoke();
                        if (c6519d == null ? true : c4120j.m11554x0(c6519d, c4120j.f21090m2)) {
                            ((C4114h) c10629d.m19942o(c10629d.f42457c - 1)).f21068b.resumeWith(unit);
                        }
                    }
                }
                if (c4120j.f21089l2) {
                    C6519d c6519dM11553w0 = c4120j.m11553w0();
                    if (c6519dM11553w0 != null && c4120j.m11554x0(c6519dM11553w0, c4120j.f21090m2)) {
                        c4120j.f21089l2 = false;
                    }
                }
                ((C4143q1) obj2).f21161e = C4120j.m11552v0(c4120j, (InterfaceC4102d) obj);
                return unit;
            case 5:
                C5206f c5206f = (C5206f) ((C9618a0) obj3).getValue();
                C5222v c5222v = (C5222v) obj2;
                return new C5209i(c5222v, c5206f, (C5203c) obj, new C0222h((C5479h) ((C5582w) c5222v.f24399d.f23662f).getValue(), c5206f));
            case 6:
                C5973d c5973d = (C5973d) obj3;
                C6519d c6519dM13680v0 = C5973d.m13680v0(c5973d, (AbstractC1440j1) obj2, (AbstractC6406k) obj);
                if (c6519dM13680v0 == null) {
                    return null;
                }
                C4120j c4120j2 = c5973d.f26807Z;
                if (C10648i.m19975a(c4120j2.f21090m2, 0L)) {
                    throw new IllegalStateException("Expected BringIntoViewRequester to not be used before parents are placed.");
                }
                return c6519dM13680v0.m14533e(c4120j2.m11556z0(c6519dM13680v0, c4120j2.f21090m2) ^ (-9223372034707292160L));
            default:
                AbstractC10952a2 abstractC10952a2 = ((C10863g) obj3).f43255b;
                AbstractC6405j.m14275c(abstractC10952a2);
                return abstractC10952a2.mo11862a(((C10851a) obj).f43188h.f43334d, ((C10879r) obj2).m20259a());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1448m0(Object obj, Object obj2, Object obj3, int i11) {
        super(0);
        this.f5835b = i11;
        this.f5836c = obj;
        this.f5837d = obj2;
        this.f5838e = obj3;
    }
}
