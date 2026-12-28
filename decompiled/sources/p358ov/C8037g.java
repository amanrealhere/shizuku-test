package p358ov;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p130ex.C4350k;
import p295lx.EnumC6981c1;
import p432rv.InterfaceC9182a0;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p488uv.C10464w;
import p488uv.C10467z;
import p489uw.C10470c;
import p489uw.C10473f;
import p622zv.EnumC13187c;

/* JADX INFO: renamed from: ov.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C8037g implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f34011a;

    /* JADX INFO: renamed from: b */
    public final AbstractC8039i f34012b;

    public /* synthetic */ C8037g(AbstractC8039i abstractC8039i, int i11) {
        this.f34011a = i11;
        this.f34012b = abstractC8039i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f34011a) {
            case 0:
                C10473f c10473f = (C10473f) obj;
                C10467z c10467zM17091l = this.f34012b.m17091l();
                C10470c c10470c = AbstractC8047q.f34099l;
                C4350k c4350k = ((C10464w) c10467zM17091l.mo16221E(c10470c)).f41858H;
                if (c4350k == null) {
                    AbstractC8039i.m17075a(11);
                    throw null;
                }
                InterfaceC9203i interfaceC9203iMo11798e = c4350k.mo11798e(c10473f, EnumC13187c.FROM_BUILTINS);
                if (interfaceC9203iMo11798e == null) {
                    throw new AssertionError("Built-in class " + c10470c.m19760a(c10473f) + " is not found");
                }
                if (interfaceC9203iMo11798e instanceof InterfaceC9196f) {
                    return (InterfaceC9196f) interfaceC9203iMo11798e;
                }
                throw new AssertionError("Must be a class descriptor " + c10473f + ", but was " + interfaceC9203iMo11798e);
            default:
                InterfaceC9182a0 module = (InterfaceC9182a0) obj;
                AbstractC6405j.m14278f(module, "module");
                return module.mo16225e().m17087h(this.f34012b.m17098u(), EnumC6981c1.INVARIANT);
        }
    }
}
