package zw;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p295lx.AbstractC7022x;
import p358ov.AbstractC8039i;
import p358ov.AbstractC8046p;
import p432rv.InterfaceC9182a0;
import p432rv.InterfaceC9203i;

/* JADX INFO: renamed from: zw.b */
/* JADX INFO: loaded from: classes2.dex */
public class C13190b extends AbstractC13195g {

    /* JADX INFO: renamed from: b */
    public final Function1 f48426b;

    public C13190b(List list, Function1 function1) {
        super(list);
        this.f48426b = function1;
    }

    @Override // zw.AbstractC13195g
    /* JADX INFO: renamed from: a */
    public final AbstractC7022x mo22665a(InterfaceC9182a0 module) {
        InterfaceC9203i interfaceC9203iMo13435f;
        AbstractC6405j.m14278f(module, "module");
        AbstractC7022x abstractC7022x = (AbstractC7022x) this.f48426b.invoke(module);
        if (!AbstractC8039i.m17080y(abstractC7022x) && (((interfaceC9203iMo13435f = abstractC7022x.mo15168i0().mo13435f()) == null || AbstractC8039i.m17077r(interfaceC9203iMo13435f) == null) && !AbstractC8039i.m17067B(abstractC7022x, AbstractC8046p.f34051W.f41884a) && !AbstractC8039i.m17067B(abstractC7022x, AbstractC8046p.f34052X.f41884a) && !AbstractC8039i.m17067B(abstractC7022x, AbstractC8046p.f34053Y.f41884a))) {
            AbstractC8039i.m17067B(abstractC7022x, AbstractC8046p.f34054Z.f41884a);
        }
        return abstractC7022x;
    }
}
