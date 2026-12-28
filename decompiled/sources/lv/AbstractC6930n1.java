package lv;

import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6410o;
import kotlin.reflect.KProperty;
import lu.EnumC6861j;
import mv.InterfaceC7353g;
import p224iv.InterfaceC5852p;
import p432rv.InterfaceC9190d;
import p432rv.InterfaceC9210l0;
import p488uv.C10440i0;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11377we;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: lv.n1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6930n1 extends AbstractC6924l1 implements InterfaceC5852p {

    /* JADX INFO: renamed from: M */
    public static final /* synthetic */ KProperty[] f29953M = {AbstractC6416u.f28156a.mo14292g(new C6410o(AbstractC6930n1.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;", 0))};

    /* JADX INFO: renamed from: H */
    public final C6889c2 f29954H = AbstractC11377we.m20634a(null, new C6927m1(this, 0));

    /* JADX INFO: renamed from: L */
    public final Object f29955L = AbstractC11248pe.m20528a(EnumC6861j.PUBLICATION, new C6927m1(this, 1));

    public final boolean equals(Object obj) {
        return (obj instanceof AbstractC6930n1) && AbstractC6405j.m14274b(mo15058v(), ((AbstractC6930n1) obj).mo15058v());
    }

    @Override // p224iv.InterfaceC5834c
    public final String getName() {
        return AbstractC8471a.m17550k(new StringBuilder("<get-"), mo15058v().f29976L, '>');
    }

    public final int hashCode() {
        return mo15058v().hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // lv.AbstractC6949u
    /* JADX INFO: renamed from: m */
    public final InterfaceC7353g mo15097m() {
        return (InterfaceC7353g) this.f29955L.getValue();
    }

    @Override // lv.AbstractC6949u
    /* JADX INFO: renamed from: q */
    public final InterfaceC9190d mo15100q() {
        KProperty kProperty = f29953M[0];
        Object objInvoke = this.f29954H.invoke();
        AbstractC6405j.m14277e(objInvoke, "getValue(...)");
        return (C10440i0) objInvoke;
    }

    public final String toString() {
        return "getter of " + mo15058v();
    }

    @Override // lv.AbstractC6924l1
    /* JADX INFO: renamed from: u */
    public final InterfaceC9210l0 mo15105u() {
        KProperty kProperty = f29953M[0];
        Object objInvoke = this.f29954H.invoke();
        AbstractC6405j.m14277e(objInvoke, "getValue(...)");
        return (C10440i0) objInvoke;
    }
}
