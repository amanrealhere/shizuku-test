package lv;

import aw.AbstractC0840o;
import aw.C0839n0;
import aw.EnumC0842p;
import bw.C1218h;
import cx.EnumC3577c;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6419x;
import kotlin.jvm.internal.C6407l;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import lu.EnumC6861j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import mu.C7341x;
import p004a3.C0080h;
import p010a9.C0178c;
import p130ex.InterfaceC4354o;
import p202hx.C5500k;
import p202hx.C5502m;
import p251jx.C6216i;
import p271kx.C6452l;
import p327nv.AbstractC7661a;
import p358ov.AbstractC8046p;
import p358ov.AbstractC8047q;
import p358ov.EnumC8042l;
import p406qv.C8708d;
import p406qv.C8719o;
import p432rv.EnumC9199g;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9212m0;
import p448sw.AbstractC9559j;
import p488uv.C10443k;
import p489uw.C10469b;
import p489uw.C10470c;
import p489uw.C10473f;
import p511vw.C10838o;
import p522w9.AbstractC11248pe;
import p532wv.C11527e;
import p545x9.AbstractC11710e8;
import p564xv.AbstractC12109d;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12670uf;
import p622zv.EnumC13187c;
import pw.C8314j0;
import pw.C8315k;
import q00.AbstractC8471a;
import rw.InterfaceC9244f;

/* JADX INFO: renamed from: lv.d0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6891d0 extends AbstractC6911i0 implements KClass, InterfaceC6895e0, InterfaceC6881a2 {

    /* JADX INFO: renamed from: d */
    public static final HashSet f29899d;

    /* JADX INFO: renamed from: b */
    public final Class f29900b;

    /* JADX INFO: renamed from: c */
    public final Object f29901c;

    static {
        LinkedHashSet linkedHashSet = AbstractC7661a.f32107a;
        HashSet hashSet = new HashSet();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            hashSet.add(((C10469b) it.next()).m19754a().f41884a.toString());
        }
        f29899d = hashSet;
    }

    public C6891d0(Class jClass) {
        AbstractC6405j.m14278f(jClass, "jClass");
        this.f29900b = jClass;
        this.f29901c = AbstractC11248pe.m20528a(EnumC6861j.PUBLICATION, new C6952v(this, 0));
    }

    /* JADX INFO: renamed from: z */
    public static C10443k m15060z(C10469b c10469b, C11527e c11527e) {
        C5500k c5500k = c11527e.f44561a;
        C8719o c8719o = new C8719o(c5500k.f25282b, c10469b.f41880a, 1);
        C10473f c10473fM19758f = c10469b.m19758f();
        EnumC9237z enumC9237z = EnumC9237z.FINAL;
        EnumC9199g enumC9199g = EnumC9199g.CLASS;
        List listM15779i = AbstractC7333p.m15779i(c5500k.f25282b.mo16225e().m17090k("Any").mo14055n());
        C6452l c6452l = c5500k.f25281a;
        C10443k c10443k = new C10443k(c8719o, c10473fM19758f, enumC9237z, enumC9199g, listM15779i, c6452l);
        c10443k.m19713R(new C6887c0(c6452l, c10443k), C7341x.f30923a, null);
        return c10443k;
    }

    /* JADX INFO: renamed from: A */
    public final C10469b m15061A() {
        EnumC8042l enumC8042lM10798f;
        C10469b c10469b = AbstractC6909h2.f29920a;
        Class klass = this.f29900b;
        AbstractC6405j.m14278f(klass, "klass");
        if (klass.isArray()) {
            Class<?> componentType = klass.getComponentType();
            AbstractC6405j.m14277e(componentType, "getComponentType(...)");
            enumC8042lM10798f = componentType.isPrimitive() ? EnumC3577c.m10794b(componentType.getSimpleName()).m10798f() : null;
            if (enumC8042lM10798f != null) {
                return new C10469b(AbstractC8047q.f34099l, enumC8042lM10798f.m17104d());
            }
            C10470c c10470cM19770i = AbstractC8046p.f34067g.m19770i();
            return new C10469b(c10470cM19770i.m19761b(), c10470cM19770i.f41884a.m19768g());
        }
        if (klass.equals(Void.TYPE)) {
            return AbstractC6909h2.f29920a;
        }
        enumC8042lM10798f = klass.isPrimitive() ? EnumC3577c.m10794b(klass.getSimpleName()).m10798f() : null;
        if (enumC8042lM10798f != null) {
            return new C10469b(AbstractC8047q.f34099l, enumC8042lM10798f.m17106f());
        }
        C10469b c10469bM21542a = AbstractC12109d.m21542a(klass);
        if (!c10469bM21542a.f41882c) {
            String str = C8708d.f36538a;
            C10470c fqName = c10469bM21542a.m19754a();
            AbstractC6405j.m14278f(fqName, "fqName");
            C10469b c10469b2 = (C10469b) C8708d.f36545h.get(fqName.f41884a);
            if (c10469b2 != null) {
                return c10469b2;
            }
        }
        return c10469bM21542a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX INFO: renamed from: B */
    public final EnumC0842p m15062B() {
        EnumC0842p enumC0842pM2323a;
        C0839n0 c0839n0 = (C0839n0) ((C6879a0) this.f29901c.getValue()).f29853c.getValue();
        if (c0839n0 != null && (enumC0842pM2323a = AbstractC0840o.m2323a(c0839n0)) != null) {
            return enumC0842pM2323a;
        }
        Class cls = this.f29900b;
        if (cls.isAnnotation()) {
            return EnumC0842p.ANNOTATION_CLASS;
        }
        if (cls.isInterface()) {
            return EnumC0842p.INTERFACE;
        }
        if (cls.isEnum()) {
            return EnumC0842p.ENUM_CLASS;
        }
        return cls.getSuperclass().isEnum() ? EnumC0842p.ENUM_ENTRY : EnumC0842p.CLASS;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // lv.InterfaceC6895e0
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public final InterfaceC9196f getDescriptor() {
        return ((C6879a0) this.f29901c.getValue()).m15052a();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C6891d0) && AbstractC12670uf.m22193c(this).equals(AbstractC12670uf.m22193c((KClass) obj));
    }

    @Override // kotlin.jvm.internal.InterfaceC6399d
    /* JADX INFO: renamed from: f */
    public final Class mo14264f() {
        return this.f29900b;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.KClass
    public final List getTypeParameters() {
        C6889c2 c6889c2 = ((C6879a0) this.f29901c.getValue()).f29858h;
        KProperty kProperty = C6879a0.f29852p[6];
        Object objInvoke = c6889c2.invoke();
        AbstractC6405j.m14277e(objInvoke, "getValue(...)");
        return (List) objInvoke;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.KClass
    /* JADX INFO: renamed from: h */
    public final boolean mo14265h() {
        C0839n0 c0839n0 = (C0839n0) ((C6879a0) this.f29901c.getValue()).f29853c.getValue();
        if (c0839n0 == null) {
            return false;
        }
        C0080h c0080h = AbstractC0840o.f3836c;
        KProperty property = AbstractC0840o.f3834a[14];
        c0080h.getClass();
        AbstractC6405j.m14278f(property, "property");
        C1218h c1218h = (C1218h) c0080h.f203c;
        return ((((Number) ((C6407l) c0080h.f202b).get(c0839n0)).intValue() >>> c1218h.f5114a) & ((1 << c1218h.f5115b) - 1)) == c1218h.f5116c;
    }

    @Override // kotlin.reflect.KClass
    public final int hashCode() {
        return AbstractC12670uf.m22193c(this).hashCode();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.KClass
    /* JADX INFO: renamed from: i */
    public final String mo14266i() {
        C6889c2 c6889c2 = ((C6879a0) this.f29901c.getValue()).f29856f;
        KProperty kProperty = C6879a0.f29852p[3];
        return (String) c6889c2.invoke();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.KClass
    /* JADX INFO: renamed from: j */
    public final List mo14267j() {
        C6889c2 c6889c2 = ((C6879a0) this.f29901c.getValue()).f29859i;
        KProperty kProperty = C6879a0.f29852p[8];
        Object objInvoke = c6889c2.invoke();
        AbstractC6405j.m14277e(objInvoke, "getValue(...)");
        return (List) objInvoke;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.KClass
    /* JADX INFO: renamed from: k */
    public final String mo14268k() {
        C6889c2 c6889c2 = ((C6879a0) this.f29901c.getValue()).f29855e;
        KProperty kProperty = C6879a0.f29852p[2];
        return (String) c6889c2.invoke();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.KClass
    /* JADX INFO: renamed from: l */
    public final Object mo14269l() {
        return ((C6879a0) this.f29901c.getValue()).f29857g.getValue();
    }

    @Override // kotlin.reflect.KClass
    /* JADX INFO: renamed from: n */
    public final boolean mo14270n(Object obj) {
        List list = AbstractC12109d.f46037a;
        Class cls = this.f29900b;
        AbstractC6405j.m14278f(cls, "<this>");
        Integer num = (Integer) AbstractC12109d.f46040d.get(cls);
        if (num != null) {
            return AbstractC6419x.m14302g(num.intValue(), obj);
        }
        Class cls2 = (Class) AbstractC12109d.f46039c.get(cls);
        if (cls2 != null) {
            cls = cls2;
        }
        return cls.isInstance(obj);
    }

    @Override // lv.AbstractC6911i0
    /* JADX INFO: renamed from: p */
    public final Collection mo15064p() {
        InterfaceC9196f descriptor = getDescriptor();
        if (descriptor.mo13444f() == EnumC9199g.INTERFACE || descriptor.mo13444f() == EnumC9199g.OBJECT) {
            return C7339v.f30921a;
        }
        Collection collectionMo13453v = descriptor.mo13453v();
        AbstractC6405j.m14277e(collectionMo13453v, "getConstructors(...)");
        return collectionMo13453v;
    }

    @Override // lv.AbstractC6911i0
    /* JADX INFO: renamed from: q */
    public final Collection mo15065q(C10473f c10473f) {
        InterfaceC4354o interfaceC4354oMo14019O = getDescriptor().mo14055n().mo14019O();
        EnumC13187c enumC13187c = EnumC13187c.FROM_REFLECTION;
        Collection collectionMo11799f = interfaceC4354oMo14019O.mo11799f(c10473f, enumC13187c);
        InterfaceC4354o interfaceC4354oMo13442L = getDescriptor().mo13442L();
        AbstractC6405j.m14277e(interfaceC4354oMo13442L, "getStaticScope(...)");
        return AbstractC7332o.m15744f0(collectionMo11799f, interfaceC4354oMo13442L.mo11799f(c10473f, enumC13187c));
    }

    @Override // lv.AbstractC6911i0
    /* JADX INFO: renamed from: r */
    public final InterfaceC9212m0 mo15066r(int i11) {
        Class<?> declaringClass;
        Class cls = this.f29900b;
        if (cls.getSimpleName().equals("DefaultImpls") && (declaringClass = cls.getDeclaringClass()) != null && declaringClass.isInterface()) {
            return ((C6891d0) AbstractC12670uf.m22195e(declaringClass)).mo15066r(i11);
        }
        InterfaceC9196f descriptor = getDescriptor();
        C6216i c6216i = descriptor instanceof C6216i ? (C6216i) descriptor : null;
        if (c6216i != null) {
            C8315k c8315k = c6216i.f27586e;
            C10838o classLocalVariable = AbstractC9559j.f39258j;
            AbstractC6405j.m14277e(classLocalVariable, "classLocalVariable");
            C8314j0 c8314j0 = (C8314j0) AbstractC11710e8.m20984b(c8315k, classLocalVariable, i11);
            if (c8314j0 != null) {
                C5502m c5502m = c6216i.f27583X;
                return (InterfaceC9212m0) AbstractC6917j2.m15090f(this.f29900b, c8314j0, (InterfaceC9244f) c5502m.f25309b, (C0178c) c5502m.f25311d, c6216i.f27587f, C6955w.f30014b);
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("class ");
        C10469b c10469bM15061A = m15061A();
        C10470c c10470c = c10469bM15061A.f41880a;
        String strM17550k = c10470c.f41884a.m19765c() ? "" : AbstractC8471a.m17550k(new StringBuilder(), c10470c.f41884a.f41887a, '.');
        sb2.append(strM17550k + AbstractC12172v.m21692m(c10469bM15061A.f41881b.f41884a.f41887a, '.', '$'));
        return sb2.toString();
    }

    @Override // lv.AbstractC6911i0
    /* JADX INFO: renamed from: u */
    public final Collection mo15067u(C10473f c10473f) {
        InterfaceC4354o interfaceC4354oMo14019O = getDescriptor().mo14055n().mo14019O();
        EnumC13187c enumC13187c = EnumC13187c.FROM_REFLECTION;
        Collection collectionMo11796c = interfaceC4354oMo14019O.mo11796c(c10473f, enumC13187c);
        InterfaceC4354o interfaceC4354oMo13442L = getDescriptor().mo13442L();
        AbstractC6405j.m14277e(interfaceC4354oMo13442L, "getStaticScope(...)");
        return AbstractC7332o.m15744f0(collectionMo11796c, interfaceC4354oMo13442L.mo11796c(c10473f, enumC13187c));
    }
}
