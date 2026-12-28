package mx;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import lu.EnumC6861j;
import mu.C7339v;
import p086d7.C3950h;
import p251jx.C6212e;
import p295lx.AbstractC7007p0;
import p295lx.AbstractC7022x;
import p358ov.AbstractC8039i;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9224s0;
import p522w9.AbstractC11248pe;
import p545x9.AbstractC11732g6;
import p596yw.InterfaceC12894b;

/* JADX INFO: renamed from: mx.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C7401i implements InterfaceC12894b {

    /* JADX INFO: renamed from: a */
    public final AbstractC7007p0 f31026a;

    /* JADX INFO: renamed from: b */
    public Function0 f31027b;

    /* JADX INFO: renamed from: c */
    public final C7401i f31028c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC9224s0 f31029d;

    /* JADX INFO: renamed from: e */
    public final Object f31030e;

    public /* synthetic */ C7401i(AbstractC7007p0 abstractC7007p0, C6212e c6212e, InterfaceC9224s0 interfaceC9224s0, int i11) {
        this(abstractC7007p0, (i11 & 2) != 0 ? null : c6212e, (C7401i) null, (i11 & 8) != 0 ? null : interfaceC9224s0);
    }

    @Override // p596yw.InterfaceC12894b
    /* JADX INFO: renamed from: a */
    public final AbstractC7007p0 mo15936a() {
        return this.f31026a;
    }

    @Override // p295lx.InterfaceC7001m0
    /* JADX INFO: renamed from: e */
    public final AbstractC8039i mo15129e() {
        AbstractC7022x abstractC7022xMo15190b = this.f31026a.mo15190b();
        AbstractC6405j.m14277e(abstractC7022xMo15190b, "getType(...)");
        return AbstractC11732g6.m21027e(abstractC7022xMo15190b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C7401i.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedTypeConstructor");
        C7401i c7401i = (C7401i) obj;
        C7401i c7401i2 = this.f31028c;
        if (c7401i2 != null) {
            this = c7401i2;
        }
        C7401i c7401i3 = c7401i.f31028c;
        if (c7401i3 != null) {
            obj = c7401i3;
        }
        return this == obj;
    }

    @Override // p295lx.InterfaceC7001m0
    /* JADX INFO: renamed from: f */
    public final InterfaceC9203i mo13435f() {
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p295lx.InterfaceC7001m0
    /* JADX INFO: renamed from: g */
    public final Collection mo15193g() {
        List list = (List) this.f31030e.getValue();
        return list == null ? C7339v.f30921a : list;
    }

    @Override // p295lx.InterfaceC7001m0
    public final List getParameters() {
        return C7339v.f30921a;
    }

    @Override // p295lx.InterfaceC7001m0
    /* JADX INFO: renamed from: h */
    public final boolean mo13436h() {
        return false;
    }

    public final int hashCode() {
        C7401i c7401i = this.f31028c;
        return c7401i != null ? c7401i.hashCode() : super.hashCode();
    }

    public final String toString() {
        return "CapturedType(" + this.f31026a + ')';
    }

    public C7401i(AbstractC7007p0 projection, Function0 function0, C7401i c7401i, InterfaceC9224s0 interfaceC9224s0) {
        AbstractC6405j.m14278f(projection, "projection");
        this.f31026a = projection;
        this.f31027b = function0;
        this.f31028c = c7401i;
        this.f31029d = interfaceC9224s0;
        this.f31030e = AbstractC11248pe.m20528a(EnumC6861j.PUBLICATION, new C3950h(23, this));
    }
}
