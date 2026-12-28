package p180h0;

import androidx.compose.foundation.lazy.layout.C0291a;
import aq.C0725b;
import g10.C5020e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6419x;
import mu.AbstractC7332o;
import p004a3.C0076d;
import p021ay.AbstractC0878d0;
import p023b0.C0960d;
import p040c0.AbstractC1306u0;
import p040c0.C1291n;
import p040c0.C1293o;
import p041c1.AbstractC1329n;
import p041c1.C1319d;
import p042c2.C1433h0;
import p079d0.EnumC3670s0;
import p080d1.AbstractC3702h;
import p080d1.AbstractC3715u;
import p108e0.InterfaceC4157x0;
import p115e8.C4206c;
import p134f0.C4462i;
import p203hy.C5518c;
import p206i0.C5547b0;
import p206i0.C5550d;
import p206i0.C5556g;
import p206i0.C5567l0;
import p206i0.C5584y;
import p206i0.InterfaceC5545a0;
import p206i0.InterfaceC5571n0;
import p450t0.C9619a1;
import p450t0.C9629d;
import p450t0.C9664o0;
import p450t0.C9691x0;
import p450t0.InterfaceC9679t0;
import p494v2.InterfaceC10641b;
import p504vm.C10762a;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.AbstractC9534h;
import tm.C9809a;

/* JADX INFO: renamed from: h0.v */
/* JADX INFO: loaded from: classes.dex */
public final class C5222v implements InterfaceC4157x0 {

    /* JADX INFO: renamed from: o2 */
    public static final C0725b f24387o2;

    /* JADX INFO: renamed from: H */
    public final C10762a f24388H;

    /* JADX INFO: renamed from: L */
    public final boolean f24389L;

    /* JADX INFO: renamed from: M */
    public C1433h0 f24390M;

    /* JADX INFO: renamed from: Q */
    public final C5219s f24391Q;

    /* JADX INFO: renamed from: V1 */
    public final C5547b0 f24392V1;

    /* JADX INFO: renamed from: X */
    public final C5550d f24393X;

    /* JADX INFO: renamed from: Y */
    public final C0291a f24394Y;

    /* JADX INFO: renamed from: Z */
    public final C4206c f24395Z;

    /* JADX INFO: renamed from: a */
    public final C5201a f24396a;

    /* JADX INFO: renamed from: b */
    public boolean f24397b;

    /* JADX INFO: renamed from: c */
    public C5216p f24398c;

    /* JADX INFO: renamed from: d */
    public final C5020e f24399d;

    /* JADX INFO: renamed from: e */
    public final C9619a1 f24400e;

    /* JADX INFO: renamed from: f */
    public final C4462i f24401f;

    /* JADX INFO: renamed from: h2 */
    public final C9809a f24402h2;

    /* JADX INFO: renamed from: i2 */
    public final C5584y f24403i2;

    /* JADX INFO: renamed from: j2 */
    public final InterfaceC9679t0 f24404j2;

    /* JADX INFO: renamed from: k2 */
    public final C9619a1 f24405k2;

    /* JADX INFO: renamed from: l2 */
    public final C9619a1 f24406l2;

    /* JADX INFO: renamed from: m2 */
    public final InterfaceC9679t0 f24407m2;

    /* JADX INFO: renamed from: n2 */
    public C1291n f24408n2;

    /* JADX INFO: renamed from: s */
    public float f24409s;

    static {
        C5215o c5215o = C5215o.f24342d;
        int i11 = 2;
        C1319d c1319d = new C1319d(i11, i11);
        AbstractC6419x.m14300e(1, c5215o);
        C0725b c0725b = AbstractC1329n.f5463a;
        f24387o2 = new C0725b(c1319d, c5215o);
    }

    public C5222v(int i11, int i12) {
        C5201a c5201a = new C5201a(0);
        c5201a.f24284b = -1;
        this.f24396a = c5201a;
        this.f24399d = new C5020e(i11, i12);
        C5216p c5216p = AbstractC5225y.f24411b;
        C9664o0 c9664o0 = C9664o0.f39921c;
        this.f24400e = C9629d.m18748F(c5216p, c9664o0);
        this.f24401f = new C4462i();
        this.f24388H = new C10762a(new C0960d(19, this));
        this.f24389L = true;
        this.f24391Q = new C5219s(this);
        this.f24393X = new C5550d();
        this.f24394Y = new C0291a();
        this.f24395Z = new C4206c((byte) 0, 13);
        this.f24392V1 = new C5547b0(new C5218r(this, i11));
        this.f24402h2 = new C9809a(13, this);
        this.f24403i2 = new C5584y();
        Unit unit = Unit.f28134a;
        this.f24404j2 = C9629d.m18748F(unit, c9664o0);
        Boolean bool = Boolean.FALSE;
        C9664o0 c9664o1 = C9664o0.f39924f;
        this.f24405k2 = C9629d.m18748F(bool, c9664o1);
        this.f24406l2 = C9629d.m18748F(bool, c9664o1);
        this.f24407m2 = C9629d.m18748F(unit, c9664o0);
        this.f24408n2 = new C1291n(AbstractC1306u0.f5397a, Float.valueOf(0.0f), new C1293o(0.0f), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, java.util.Collection, java.util.List] */
    /* JADX INFO: renamed from: a */
    public final void m12681a(C5216p c5216p, boolean z9, boolean z11) {
        C5217q c5217q = c5216p.f24344a;
        if (!z9 && this.f24397b) {
            this.f24398c = c5216p;
            return;
        }
        if (z9) {
            this.f24397b = true;
        }
        ?? r5 = c5216p.f24353j;
        this.f24406l2.setValue(Boolean.valueOf(((c5217q != null ? c5217q.f24361a : 0) == 0 && c5216p.f24345b == 0) ? false : true));
        this.f24405k2.setValue(Boolean.valueOf(c5216p.f24346c));
        this.f24409s -= c5216p.f24347d;
        this.f24400e.setValue(c5216p);
        C5020e c5020e = this.f24399d;
        Continuation continuation = null;
        if (z11) {
            int i11 = c5216p.f24345b;
            if (i11 < 0.0f) {
                c5020e.getClass();
                throw new IllegalStateException(("scrollOffset should be non-negative (" + i11 + ')').toString());
            }
            ((C9691x0) c5020e.f23658b).m18966g(i11);
        } else {
            c5020e.getClass();
            c5020e.f23661e = c5217q != null ? c5217q.f24367g : null;
            if (c5020e.f23659c || c5216p.f24356m > 0) {
                c5020e.f23659c = true;
                int i12 = c5216p.f24345b;
                if (i12 < 0.0f) {
                    throw new IllegalStateException(("scrollOffset should be non-negative (" + i12 + ')').toString());
                }
                c5020e.m12460q(c5217q != null ? c5217q.f24361a : 0, i12);
            }
            if (this.f24389L) {
                C5201a c5201a = this.f24396a;
                if (c5201a.f24284b != -1 && !r5.isEmpty()) {
                    if (c5201a.f24284b != (c5201a.f24285c ? ((C5217q) AbstractC7332o.m15729Q(r5)).f24361a + 1 : ((C5217q) AbstractC7332o.m15720H(r5)).f24361a - 1)) {
                        c5201a.f24284b = -1;
                        InterfaceC5545a0 interfaceC5545a0 = (InterfaceC5545a0) c5201a.f24286d;
                        if (interfaceC5545a0 != null) {
                            interfaceC5545a0.cancel();
                        }
                        c5201a.f24286d = null;
                    }
                }
            }
        }
        if (z9) {
            float f11 = c5216p.f24348e;
            InterfaceC10641b interfaceC10641b = c5216p.f24351h;
            C5518c c5518c = c5216p.f24350g;
            if (f11 <= interfaceC10641b.mo118N(AbstractC5225y.f24410a)) {
                return;
            }
            AbstractC3702h abstractC3702hM10991c = AbstractC3715u.m10991c();
            Function1 function1Mo10929f = abstractC3702hM10991c != null ? abstractC3702hM10991c.mo10929f() : null;
            AbstractC3702h abstractC3702hM10992d = AbstractC3715u.m10992d(abstractC3702hM10991c);
            try {
                float fFloatValue = ((Number) this.f24408n2.f5333b.getValue()).floatValue();
                C1291n c1291n = this.f24408n2;
                boolean z12 = c1291n.f5337f;
                if (z12) {
                    this.f24408n2 = new C1291n(c1291n.f5332a, Float.valueOf(fFloatValue - f11), new C1293o(((C1293o) c1291n.f5334c).f5345a), c1291n.f5335d, c1291n.f5336e, z12);
                    AbstractC0878d0.m2345C(c5518c, null, null, new C5221u(this, continuation, 1), 3);
                } else {
                    this.f24408n2 = new C1291n(AbstractC1306u0.f5397a, Float.valueOf(-f11), null, 60);
                    AbstractC0878d0.m2345C(c5518c, null, null, new C5221u(this, continuation, 2), 3);
                }
            } finally {
                AbstractC3715u.m10994f(abstractC3702hM10991c, abstractC3702hM10992d, function1Mo10929f);
            }
        }
    }

    @Override // p108e0.InterfaceC4157x0
    /* JADX INFO: renamed from: b */
    public final boolean mo10865b() {
        return this.f24388H.mo10865b();
    }

    /* JADX INFO: renamed from: c */
    public final C5216p m12682c() {
        return (C5216p) this.f24400e.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    /* JADX INFO: renamed from: d */
    public final void m12683d(float f11, C5216p c5216p) {
        InterfaceC5545a0 interfaceC5545a0;
        InterfaceC5545a0 interfaceC5545a1;
        Object obj;
        InterfaceC5545a0 interfaceC5545a2;
        if (this.f24389L) {
            ?? r1 = c5216p.f24353j;
            ?? r5 = c5216p.f24353j;
            if (r1.isEmpty()) {
                return;
            }
            boolean z9 = f11 < 0.0f;
            int i11 = z9 ? ((C5217q) AbstractC7332o.m15729Q(r5)).f24361a + 1 : ((C5217q) AbstractC7332o.m15720H(r5)).f24361a - 1;
            if (i11 < 0 || i11 >= c5216p.f24356m) {
                return;
            }
            C5201a c5201a = this.f24396a;
            if (i11 != c5201a.f24284b) {
                if (c5201a.f24285c != z9 && (interfaceC5545a2 = (InterfaceC5545a0) c5201a.f24286d) != null) {
                    interfaceC5545a2.cancel();
                }
                c5201a.f24285c = z9;
                c5201a.f24284b = i11;
                C5222v c5222v = (C5222v) this.f24402h2.f40245b;
                AbstractC3702h abstractC3702hM10991c = AbstractC3715u.m10991c();
                Function1 function1Mo10929f = abstractC3702hM10991c != null ? abstractC3702hM10991c.mo10929f() : null;
                AbstractC3702h abstractC3702hM10992d = AbstractC3715u.m10992d(abstractC3702hM10991c);
                try {
                    long j11 = ((C5216p) c5222v.f24400e.getValue()).f24352i;
                    AbstractC3715u.m10994f(abstractC3702hM10991c, abstractC3702hM10992d, function1Mo10929f);
                    C5547b0 c5547b0 = c5222v.f24392V1;
                    C0076d c0076d = c5547b0.f25433c;
                    if (c0076d != null) {
                        C5567l0 c5567l0 = new C5567l0(c0076d, i11, j11, c5547b0.f25432b);
                        ((InterfaceC5571n0) c0076d.f180d).mo13090a(c5567l0);
                        obj = c5567l0;
                    } else {
                        obj = C5556g.f25451a;
                    }
                    c5201a.f24286d = obj;
                } catch (Throwable th2) {
                    AbstractC3715u.m10994f(abstractC3702hM10991c, abstractC3702hM10992d, function1Mo10929f);
                    throw th2;
                }
            }
            if (!z9) {
                if (c5216p.f24354k - ((C5217q) AbstractC7332o.m15720H(r5)).f24370j >= f11 || (interfaceC5545a0 = (InterfaceC5545a0) c5201a.f24286d) == null) {
                    return;
                }
                interfaceC5545a0.mo13089b();
                return;
            }
            C5217q c5217q = (C5217q) AbstractC7332o.m15729Q(r5);
            if (((c5217q.f24370j + c5217q.f24371k) + c5216p.f24359p) - c5216p.f24355l >= (-f11) || (interfaceC5545a1 = (InterfaceC5545a0) c5201a.f24286d) == null) {
                return;
            }
            interfaceC5545a1.mo13089b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0065, code lost:
    
        if (r5.mo10866f(r6, r7, r0) == r1) goto L21;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p108e0.InterfaceC4157x0
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo10866f(EnumC3670s0 enumC3670s0, Function2 function2, AbstractC9529c abstractC9529c) {
        C5220t c5220t;
        Function2 function3;
        if (abstractC9529c instanceof C5220t) {
            c5220t = (C5220t) abstractC9529c;
            int i11 = c5220t.f24380M;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c5220t.f24380M = i11 - Integer.MIN_VALUE;
            } else {
                c5220t = new C5220t(this, abstractC9529c);
            }
        } else {
            c5220t = new C5220t(this, abstractC9529c);
        }
        Object obj = c5220t.f24378H;
        Object obj2 = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c5220t.f24380M;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            c5220t.f24381e = this;
            c5220t.f24382f = enumC3670s0;
            c5220t.f24383s = (AbstractC9534h) function2;
            c5220t.f24380M = 1;
            function3 = function2;
            if (this.f24393X.m13091f(c5220t) != obj2) {
            }
            return obj2;
        }
        if (i12 == 1) {
            Function2 function4 = (Function2) c5220t.f24383s;
            enumC3670s0 = c5220t.f24382f;
            this = c5220t.f24381e;
            AbstractC11267qe.m20542b(obj);
            function3 = function4;
        } else {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        return Unit.f28134a;
        C10762a c10762a = this.f24388H;
        c5220t.f24381e = null;
        c5220t.f24382f = null;
        c5220t.f24383s = null;
        c5220t.f24380M = 2;
    }

    @Override // p108e0.InterfaceC4157x0
    /* JADX INFO: renamed from: k */
    public final boolean mo10867k() {
        return ((Boolean) this.f24406l2.getValue()).booleanValue();
    }

    @Override // p108e0.InterfaceC4157x0
    /* JADX INFO: renamed from: l */
    public final boolean mo10868l() {
        return ((Boolean) this.f24405k2.getValue()).booleanValue();
    }

    @Override // p108e0.InterfaceC4157x0
    /* JADX INFO: renamed from: m */
    public final float mo10869m(float f11) {
        return this.f24388H.mo10869m(f11);
    }
}
