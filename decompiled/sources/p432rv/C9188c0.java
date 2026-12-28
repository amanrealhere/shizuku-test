package p432rv;

import aq.C0726b0;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p271kx.C6445e;
import p271kx.C6452l;
import p406qv.C8719o;
import p489uw.C10469b;
import p489uw.C10470c;
import p489uw.C10473f;

/* JADX INFO: renamed from: rv.c0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9188c0 implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f38057a;

    /* JADX INFO: renamed from: b */
    public final C0726b0 f38058b;

    public /* synthetic */ C9188c0(C0726b0 c0726b0, int i11) {
        this.f38057a = i11;
        this.f38058b = c0726b0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f38057a) {
            case 0:
                C10470c fqName = (C10470c) obj;
                AbstractC6405j.m14278f(fqName, "fqName");
                return new C8719o((InterfaceC9182a0) this.f38058b.f3520c, fqName, 1);
            default:
                C9191d0 c9191d0 = (C9191d0) obj;
                AbstractC6405j.m14278f(c9191d0, "<destruct>");
                C10469b c10469b = c9191d0.f38060a;
                List list = c9191d0.f38061b;
                if (c10469b.f41882c) {
                    throw new UnsupportedOperationException("Unresolved local class: " + c10469b);
                }
                C10469b c10469bM19757e = c10469b.m19757e();
                C0726b0 c0726b0 = this.f38058b;
                InterfaceC9201h interfaceC9201hM2235U = c10469bM19757e != null ? c0726b0.m2235U(c10469bM19757e, AbstractC7332o.m15714C(list, 1)) : (InterfaceC9201h) ((C6445e) c0726b0.f3521d).invoke(c10469b.f41880a);
                boolean zM19759g = c10469b.m19759g();
                C6452l c6452l = (C6452l) c0726b0.f3519b;
                C10473f c10473fM19758f = c10469b.m19758f();
                Integer num = (Integer) AbstractC7332o.m15722J(list);
                return new C9194e0(c6452l, interfaceC9201hM2235U, c10473fM19758f, zM19759g, num != null ? num.intValue() : 0);
        }
    }
}
