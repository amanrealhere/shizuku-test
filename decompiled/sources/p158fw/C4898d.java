package p158fw;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p295lx.AbstractC7022x;
import p329nx.C7694l;
import p329nx.EnumC7693k;
import p358ov.AbstractC8046p;
import p432rv.InterfaceC9182a0;
import p474u9.AbstractC10308x8;
import p488uv.C10458r0;

/* JADX INFO: renamed from: fw.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C4898d implements Function1 {

    /* JADX INFO: renamed from: a */
    public static final C4898d f23340a = new C4898d();

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AbstractC7022x type;
        InterfaceC9182a0 module = (InterfaceC9182a0) obj;
        Object obj2 = AbstractC4899e.f23341a;
        AbstractC6405j.m14278f(module, "module");
        C10458r0 c10458r0M19566b = AbstractC10308x8.m19566b(AbstractC4897c.f23337b, module.mo16225e().m17089j(AbstractC8046p.f34081t));
        return (c10458r0M19566b == null || (type = c10458r0M19566b.getType()) == null) ? C7694l.m16251c(EnumC7693k.UNMAPPED_ANNOTATION_TARGET_TYPE, new String[0]) : type;
    }
}
