package p038bx;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p432rv.InterfaceC9190d;
import p432rv.InterfaceC9209l;

/* JADX INFO: renamed from: bx.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C1223b implements Function1 {

    /* JADX INFO: renamed from: b */
    public static final C1223b f5135b = new C1223b(0);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5136a;

    public /* synthetic */ C1223b(int i11) {
        this.f5136a = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f5136a) {
            case 0:
                InterfaceC9209l it = (InterfaceC9209l) obj;
                int i11 = AbstractC1226e.f5141a;
                AbstractC6405j.m14278f(it, "it");
                return it.mo14041j();
            default:
                InterfaceC9190d interfaceC9190d = (InterfaceC9190d) obj;
                AbstractC6405j.m14275c(interfaceC9190d);
                return AbstractC1226e.m2951l(interfaceC9190d);
        }
    }
}
