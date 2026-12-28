package p379px;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p295lx.AbstractC6978b1;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9222r0;
import p432rv.InterfaceC9224s0;

/* JADX INFO: renamed from: px.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C8347a implements Function1 {

    /* JADX INFO: renamed from: b */
    public static final C8347a f35369b = new C8347a(0);

    /* JADX INFO: renamed from: c */
    public static final C8347a f35370c = new C8347a(1);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f35371a;

    public /* synthetic */ C8347a(int i11) {
        this.f35371a = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AbstractC6978b1 it = (AbstractC6978b1) obj;
        switch (this.f35371a) {
            case 0:
                AbstractC6405j.m14278f(it, "it");
                InterfaceC9203i interfaceC9203iMo13435f = it.mo15168i0().mo13435f();
                return Boolean.valueOf(interfaceC9203iMo13435f != null && (interfaceC9203iMo13435f instanceof InterfaceC9224s0) && (((InterfaceC9224s0) interfaceC9203iMo13435f).mo14041j() instanceof InterfaceC9222r0));
            default:
                AbstractC6405j.m14278f(it, "it");
                InterfaceC9203i interfaceC9203iMo13435f2 = it.mo15168i0().mo13435f();
                return Boolean.valueOf(interfaceC9203iMo13435f2 != null && ((interfaceC9203iMo13435f2 instanceof InterfaceC9222r0) || (interfaceC9203iMo13435f2 instanceof InterfaceC9224s0)));
        }
    }
}
