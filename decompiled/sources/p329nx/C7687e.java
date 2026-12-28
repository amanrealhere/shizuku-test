package p329nx;

import bd.C1106b;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import mu.C7339v;
import p358ov.AbstractC8039i;
import p432rv.InterfaceC9182a0;
import p432rv.InterfaceC9206j0;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9213n;
import p489uw.C10470c;
import p489uw.C10473f;
import p522w9.AbstractC11248pe;
import sv.C9541g;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: nx.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C7687e implements InterfaceC9182a0 {

    /* JADX INFO: renamed from: a */
    public static final C7687e f32154a = new C7687e();

    /* JADX INFO: renamed from: b */
    public static final C10473f f32155b = C10473f.m19775g(EnumC7684b.ERROR_MODULE.m16216a());

    /* JADX INFO: renamed from: c */
    public static final C7339v f32156c = C7339v.f30921a;

    /* JADX INFO: renamed from: d */
    public static final C6866o f32157d = AbstractC11248pe.m20529b(C7686d.f32153a);

    @Override // p432rv.InterfaceC9182a0
    /* JADX INFO: renamed from: E */
    public final InterfaceC9206j0 mo16221E(C10470c fqName) {
        AbstractC6405j.m14278f(fqName, "fqName");
        throw new IllegalStateException("Should not be called!");
    }

    @Override // p432rv.InterfaceC9182a0
    /* JADX INFO: renamed from: T */
    public final Object mo16222T(C1106b capability) {
        AbstractC6405j.m14278f(capability, "capability");
        return null;
    }

    @Override // p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: Z */
    public final Object mo16223Z(InterfaceC9213n interfaceC9213n, Object obj) {
        return null;
    }

    @Override // p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: a */
    public final InterfaceC9209l mo16224a() {
        return this;
    }

    @Override // p432rv.InterfaceC9182a0
    /* JADX INFO: renamed from: e */
    public final AbstractC8039i mo16225e() {
        return (AbstractC8039i) f32157d.getValue();
    }

    @Override // p432rv.InterfaceC9182a0
    /* JADX INFO: renamed from: f0 */
    public final boolean mo16226f0(InterfaceC9182a0 targetModule) {
        AbstractC6405j.m14278f(targetModule, "targetModule");
        return false;
    }

    @Override // sv.InterfaceC9535a
    public final InterfaceC9542h getAnnotations() {
        return C9541g.f39176a;
    }

    @Override // p432rv.InterfaceC9209l
    public final C10473f getName() {
        return f32155b;
    }

    @Override // p432rv.InterfaceC9182a0
    /* JADX INFO: renamed from: i */
    public final Collection mo16227i(C10470c fqName, Function1 function1) {
        AbstractC6405j.m14278f(fqName, "fqName");
        return C7339v.f30921a;
    }

    @Override // p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: j */
    public final InterfaceC9209l mo14041j() {
        return null;
    }

    @Override // p432rv.InterfaceC9182a0
    /* JADX INFO: renamed from: l0 */
    public final List mo16228l0() {
        return f32156c;
    }
}
