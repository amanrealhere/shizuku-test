package lv;

import java.util.Collection;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KProperty;
import lu.C6867p;
import lu.EnumC6861j;
import mu.C7339v;
import p010a9.C0178c;
import p130ex.InterfaceC4354o;
import p432rv.InterfaceC9212m0;
import p448sw.AbstractC9559j;
import p489uw.C10473f;
import p511vw.C10838o;
import p522w9.AbstractC11248pe;
import p545x9.AbstractC11710e8;
import p564xv.AbstractC12109d;
import p622zv.EnumC13187c;
import pw.C8303f0;
import pw.C8314j0;
import pw.C8346z0;
import rw.C9243e;
import tw.C9898f;

/* JADX INFO: renamed from: lv.x0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6959x0 extends AbstractC6911i0 {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f30025d = 0;

    /* JADX INFO: renamed from: b */
    public final Class f30026b;

    /* JADX INFO: renamed from: c */
    public final Object f30027c;

    public C6959x0(Class jClass) {
        AbstractC6405j.m14278f(jClass, "jClass");
        this.f30026b = jClass;
        this.f30027c = AbstractC11248pe.m20528a(EnumC6861j.PUBLICATION, new C6947t0(this, 0));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6959x0) {
            return AbstractC6405j.m14274b(this.f30026b, ((C6959x0) obj).f30026b);
        }
        return false;
    }

    @Override // kotlin.jvm.internal.InterfaceC6399d
    /* JADX INFO: renamed from: f */
    public final Class mo14264f() {
        return this.f30026b;
    }

    public final int hashCode() {
        return this.f30026b.hashCode();
    }

    @Override // lv.AbstractC6911i0
    /* JADX INFO: renamed from: p */
    public final Collection mo15064p() {
        return C7339v.f30921a;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // lv.AbstractC6911i0
    /* JADX INFO: renamed from: q */
    public final Collection mo15065q(C10473f c10473f) {
        C6889c2 c6889c2 = ((C6956w0) this.f30027c.getValue()).f30019d;
        KProperty kProperty = C6956w0.f30017g[1];
        Object objInvoke = c6889c2.invoke();
        AbstractC6405j.m14277e(objInvoke, "getValue(...)");
        return ((InterfaceC4354o) objInvoke).mo11799f(c10473f, EnumC13187c.FROM_REFLECTION);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, kotlin.Lazy] */
    @Override // lv.AbstractC6911i0
    /* JADX INFO: renamed from: r */
    public final InterfaceC9212m0 mo15066r(int i11) {
        C6867p c6867p = (C6867p) ((C6956w0) this.f30027c.getValue()).f30021f.getValue();
        if (c6867p == null) {
            return null;
        }
        C9898f c9898f = (C9898f) c6867p.f29838a;
        C8303f0 c8303f0 = (C8303f0) c6867p.f29839b;
        C9243e c9243e = (C9243e) c6867p.f29840c;
        C10838o packageLocalVariable = AbstractC9559j.f39262n;
        AbstractC6405j.m14277e(packageLocalVariable, "packageLocalVariable");
        C8314j0 c8314j0 = (C8314j0) AbstractC11710e8.m20984b(c8303f0, packageLocalVariable, i11);
        if (c8314j0 == null) {
            return null;
        }
        C8346z0 c8346z0 = c8303f0.f35000s;
        AbstractC6405j.m14277e(c8346z0, "getTypeTable(...)");
        return (InterfaceC9212m0) AbstractC6917j2.m15090f(this.f30026b, c8314j0, c9898f, new C0178c(c8346z0), c9243e, C6955w.f30015c);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, kotlin.Lazy] */
    @Override // lv.AbstractC6911i0
    /* JADX INFO: renamed from: t */
    public final Class mo15082t() {
        Class cls = (Class) ((C6956w0) this.f30027c.getValue()).f30020e.getValue();
        return cls == null ? this.f30026b : cls;
    }

    public final String toString() {
        return "file class " + AbstractC12109d.m21542a(this.f30026b).m19754a();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // lv.AbstractC6911i0
    /* JADX INFO: renamed from: u */
    public final Collection mo15067u(C10473f c10473f) {
        C6889c2 c6889c2 = ((C6956w0) this.f30027c.getValue()).f30019d;
        KProperty kProperty = C6956w0.f30017g[1];
        Object objInvoke = c6889c2.invoke();
        AbstractC6405j.m14277e(objInvoke, "getValue(...)");
        return ((InterfaceC4354o) objInvoke).mo11796c(c10473f, EnumC13187c.FROM_REFLECTION);
    }
}
