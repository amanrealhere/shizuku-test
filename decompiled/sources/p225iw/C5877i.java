package p225iw;

import aq.C0726b0;
import gw.InterfaceC5192c;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import mu.AbstractC7329l;
import mx.C7398f;
import mx.C7404l;
import o00.AbstractC7729g0;
import p038bx.AbstractC1226e;
import p106dy.C4075x;
import p129ew.AbstractC4329p;
import p129ew.C4328o;
import p130ex.C4348i;
import p130ex.InterfaceC4354o;
import p201hw.C5480a;
import p201hw.C5482c;
import p271kx.C6449i;
import p271kx.C6452l;
import p271kx.InterfaceC6456p;
import p295lx.InterfaceC7001m0;
import p432rv.AbstractC9217p;
import p432rv.AbstractC9226t0;
import p432rv.C9183a1;
import p432rv.C9192d1;
import p432rv.C9214n0;
import p432rv.C9218p0;
import p432rv.C9235y;
import p432rv.EnumC9199g;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9209l;
import p474u9.AbstractC10064a8;
import p488uv.AbstractC10441j;
import p488uv.C10439i;
import p510vv.C10808a;
import p510vv.C10809b;
import p510vv.C10810c;
import p522w9.AbstractC11190md;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11364w1;
import p522w9.AbstractC11382x1;
import p564xv.C12122o;
import p578y9.AbstractC12488kd;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: iw.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C5877i extends AbstractC10441j implements InterfaceC5192c {

    /* JADX INFO: renamed from: H */
    public final C12122o f26414H;

    /* JADX INFO: renamed from: L */
    public final InterfaceC9196f f26415L;

    /* JADX INFO: renamed from: M */
    public final C0726b0 f26416M;

    /* JADX INFO: renamed from: Q */
    public final C6866o f26417Q;

    /* JADX INFO: renamed from: V1 */
    public final boolean f26418V1;

    /* JADX INFO: renamed from: X */
    public final EnumC9199g f26419X;

    /* JADX INFO: renamed from: Y */
    public final EnumC9237z f26420Y;

    /* JADX INFO: renamed from: Z */
    public final AbstractC7729g0 f26421Z;

    /* JADX INFO: renamed from: h2 */
    public final C5876h f26422h2;

    /* JADX INFO: renamed from: i2 */
    public final C5882n f26423i2;

    /* JADX INFO: renamed from: j2 */
    public final C9214n0 f26424j2;

    /* JADX INFO: renamed from: k2 */
    public final C4348i f26425k2;

    /* JADX INFO: renamed from: l2 */
    public final C5870d0 f26426l2;

    /* JADX INFO: renamed from: m2 */
    public final C5482c f26427m2;

    /* JADX INFO: renamed from: n2 */
    public final C6449i f26428n2;

    /* JADX INFO: renamed from: s */
    public final C0726b0 f26429s;

    static {
        AbstractC7329l.m15683Q(new String[]{"equals", "hashCode", "getClass", "wait", "notify", "notifyAll", "toString"});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5877i(C0726b0 outerContext, InterfaceC9209l containingDeclaration, C12122o jClass, InterfaceC9196f interfaceC9196f) throws IllegalAccessException, InvocationTargetException {
        EnumC9199g enumC9199g;
        EnumC9237z enumC9237z;
        AbstractC7729g0 abstractC7729g0;
        Boolean bool;
        Boolean bool2;
        AbstractC6405j.m14278f(outerContext, "outerContext");
        AbstractC6405j.m14278f(containingDeclaration, "containingDeclaration");
        AbstractC6405j.m14278f(jClass, "jClass");
        C5480a c5480a = (C5480a) outerContext.f3519b;
        super(c5480a.f25230a, containingDeclaration, jClass.m21552e(), c5480a.f25239j.m20734b(jClass));
        this.f26429s = outerContext;
        this.f26414H = jClass;
        this.f26415L = interfaceC9196f;
        C0726b0 c0726b0M20611a = AbstractC11364w1.m20611a(outerContext, this, jClass, 4);
        this.f26416M = c0726b0M20611a;
        C5480a c5480a2 = (C5480a) c0726b0M20611a.f3519b;
        InterfaceC6456p storageManager = c5480a2.f25230a;
        c5480a2.f25236g.getClass();
        this.f26417Q = AbstractC11248pe.m20529b(new C5875g(this, 0));
        Class clazz = jClass.f46058a;
        if (clazz.isAnnotation()) {
            enumC9199g = EnumC9199g.ANNOTATION_CLASS;
        } else if (clazz.isInterface()) {
            enumC9199g = EnumC9199g.INTERFACE;
        } else {
            enumC9199g = clazz.isEnum() ? EnumC9199g.ENUM_CLASS : EnumC9199g.CLASS;
        }
        this.f26419X = enumC9199g;
        if (clazz.isAnnotation() || clazz.isEnum()) {
            enumC9237z = EnumC9237z.FINAL;
        } else {
            C9235y c9235y = EnumC9237z.Companion;
            AbstractC6405j.m14278f(clazz, "clazz");
            Method method = (Method) AbstractC12488kd.m21998a().f41256a;
            if (method == null) {
                bool = null;
            } else {
                Object objInvoke = method.invoke(clazz, null);
                AbstractC6405j.m14276d(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
                bool = (Boolean) objInvoke;
            }
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            AbstractC6405j.m14278f(clazz, "clazz");
            Method method2 = (Method) AbstractC12488kd.m21998a().f41256a;
            if (method2 == null) {
                bool2 = null;
            } else {
                Object objInvoke2 = method2.invoke(clazz, null);
                AbstractC6405j.m14276d(objInvoke2, "null cannot be cast to non-null type kotlin.Boolean");
                bool2 = (Boolean) objInvoke2;
            }
            boolean z9 = (bool2 != null ? bool2.booleanValue() : false) || Modifier.isAbstract(clazz.getModifiers()) || clazz.isInterface();
            boolean zIsFinal = Modifier.isFinal(clazz.getModifiers());
            c9235y.getClass();
            if (zBooleanValue) {
                enumC9237z = EnumC9237z.SEALED;
            } else if (z9) {
                enumC9237z = EnumC9237z.ABSTRACT;
            } else {
                enumC9237z = !zIsFinal ? EnumC9237z.OPEN : EnumC9237z.FINAL;
            }
        }
        this.f26420Y = enumC9237z;
        int modifiers = clazz.getModifiers();
        if (Modifier.isPublic(modifiers)) {
            abstractC7729g0 = C9192d1.f38062d;
        } else if (Modifier.isPrivate(modifiers)) {
            abstractC7729g0 = C9183a1.f38053d;
        } else if (Modifier.isProtected(modifiers)) {
            abstractC7729g0 = Modifier.isStatic(modifiers) ? C10810c.f43115d : C10809b.f43114d;
        } else {
            abstractC7729g0 = C10808a.f43113d;
        }
        this.f26421Z = abstractC7729g0;
        Class<?> declaringClass = clazz.getDeclaringClass();
        this.f26418V1 = ((declaringClass != null ? new C12122o(declaringClass) : null) == null || Modifier.isStatic(clazz.getModifiers())) ? false : true;
        this.f26422h2 = new C5876h(this);
        C5882n c5882n = new C5882n(c0726b0M20611a, this, jClass, interfaceC9196f != null, null);
        this.f26423i2 = c5882n;
        C9218p0 c9218p0 = C9214n0.f38074d;
        ((C7404l) c5480a2.f25250u).getClass();
        C4075x c4075x = new C4075x(10, this);
        c9218p0.getClass();
        AbstractC6405j.m14278f(storageManager, "storageManager");
        this.f26424j2 = new C9214n0(this, storageManager, c4075x);
        this.f26425k2 = new C4348i(c5882n);
        this.f26426l2 = new C5870d0(c0726b0M20611a, jClass, this);
        this.f26427m2 = AbstractC11382x1.m20650a(c0726b0M20611a, jClass);
        C5875g c5875g = new C5875g(this, 1);
        C6452l c6452l = (C6452l) storageManager;
        c6452l.getClass();
        this.f26428n2 = new C6449i(c6452l, c5875g);
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: B0 */
    public final boolean mo13438B0() {
        return false;
    }

    @Override // p432rv.InterfaceC9233x
    /* JADX INFO: renamed from: D */
    public final boolean mo13439D() {
        return false;
    }

    @Override // p432rv.InterfaceC9205j
    /* JADX INFO: renamed from: F */
    public final boolean mo13440F() {
        return this.f26418V1;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: K */
    public final C10439i mo13441K() {
        return null;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: L */
    public final InterfaceC4354o mo13442L() {
        return this.f26426l2;
    }

    /* JADX INFO: renamed from: R */
    public final C5882n m13443R() {
        return (C5882n) super.mo13454w0();
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: f */
    public final EnumC9199g mo13444f() {
        return this.f26419X;
    }

    @Override // p432rv.InterfaceC9196f, p432rv.InterfaceC9233x
    /* JADX INFO: renamed from: g */
    public final EnumC9237z mo13445g() {
        return this.f26420Y;
    }

    @Override // sv.InterfaceC9535a
    public final InterfaceC9542h getAnnotations() {
        return this.f26427m2;
    }

    @Override // p432rv.InterfaceC9196f, p432rv.InterfaceC9233x, p432rv.InterfaceC9215o
    public final C4328o getVisibility() {
        C4328o c4328o = AbstractC9217p.f38080a;
        AbstractC7729g0 abstractC7729g0 = this.f26421Z;
        if (AbstractC6405j.m14274b(abstractC7729g0, c4328o)) {
            Class<?> declaringClass = this.f26414H.f46058a.getDeclaringClass();
            if ((declaringClass != null ? new C12122o(declaringClass) : null) == null) {
                C4328o c4328o2 = AbstractC4329p.f21623a;
                AbstractC6405j.m14275c(c4328o2);
                return c4328o2;
            }
        }
        return AbstractC10064a8.m19325a(abstractC7729g0);
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: h */
    public final boolean mo13446h() {
        return false;
    }

    @Override // p432rv.InterfaceC9196f
    public final boolean isInline() {
        return false;
    }

    @Override // p488uv.AbstractC10466y
    /* JADX INFO: renamed from: m */
    public final InterfaceC4354o mo13447m(C7398f c7398f) {
        C9214n0 c9214n0 = this.f26424j2;
        AbstractC1226e.m2949j(c9214n0.f38076a);
        return (C5882n) ((InterfaceC4354o) AbstractC11190md.m20489a(c9214n0.f38078c, C9214n0.f38075e[0]));
    }

    @Override // p432rv.InterfaceC9196f, p432rv.InterfaceC9205j
    /* JADX INFO: renamed from: p */
    public final List mo13448p() {
        return (List) this.f26428n2.invoke();
    }

    @Override // p488uv.AbstractC10425b, p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: q0 */
    public final InterfaceC4354o mo13449q0() {
        return this.f26425k2;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: r0 */
    public final AbstractC9226t0 mo13450r0() {
        return null;
    }

    @Override // p432rv.InterfaceC9203i
    /* JADX INFO: renamed from: s */
    public final InterfaceC7001m0 mo13451s() {
        return this.f26422h2;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: t */
    public final boolean mo13452t() {
        return false;
    }

    public final String toString() {
        return "Lazy Java class " + AbstractC1226e.m2947h(this);
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: v */
    public final Collection mo13453v() {
        return (List) this.f26423i2.f26447q.invoke();
    }

    @Override // p488uv.AbstractC10425b, p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: w0 */
    public final InterfaceC4354o mo13454w0() {
        return (C5882n) super.mo13454w0();
    }

    @Override // p432rv.InterfaceC9233x
    /* JADX INFO: renamed from: x0 */
    public final boolean mo13455x0() {
        return false;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: z */
    public final boolean mo13456z() {
        return false;
    }
}
