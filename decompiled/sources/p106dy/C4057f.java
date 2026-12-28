package p106dy;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6403h;
import ky.C6461e;
import ky.InterfaceC6462f;
import p021ay.InterfaceC0945z1;

/* JADX INFO: renamed from: dy.f */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4057f extends AbstractC6403h implements Function3 {

    /* JADX INFO: renamed from: a */
    public static final C4057f f20914a = new C4057f(3, C4061j.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        C4069r c4069r;
        C4061j c4061j = (C4061j) obj;
        InterfaceC6462f interfaceC6462f = (InterfaceC6462f) obj2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = C4061j.f20925b;
        c4061j.getClass();
        C4069r c4069r2 = (C4069r) C4061j.f20930s.get(c4061j);
        while (!c4061j.m11503w()) {
            long andIncrement = C4061j.f20926c.getAndIncrement(c4061j);
            long j11 = AbstractC4063l.f20934b;
            long j12 = andIncrement / j11;
            int i11 = (int) (andIncrement % j11);
            if (c4069r2.f25396c != j12) {
                C4069r c4069rM11497p = c4061j.m11497p(j12, c4069r2);
                if (c4069rM11497p == null) {
                    continue;
                } else {
                    c4069r = c4069rM11497p;
                }
            } else {
                c4069r = c4069r2;
            }
            Object objM11489I = c4061j.m11489I(c4069r, i11, andIncrement, interfaceC6462f);
            C4069r c4069r3 = c4069r;
            if (objM11489I == AbstractC4063l.f20945m) {
                InterfaceC0945z1 interfaceC0945z1 = interfaceC6462f instanceof InterfaceC0945z1 ? (InterfaceC0945z1) interfaceC6462f : null;
                if (interfaceC0945z1 != null) {
                    interfaceC0945z1.mo2452b(c4069r3, i11);
                }
            } else if (objM11489I == AbstractC4063l.f20947o) {
                if (andIncrement < c4061j.m11501t()) {
                    c4069r3.m13055b();
                }
                c4069r2 = c4069r3;
            } else {
                if (objM11489I == AbstractC4063l.f20946n) {
                    throw new IllegalStateException("unexpected");
                }
                c4069r3.m13055b();
                ((C6461e) interfaceC6462f).f28264e = objM11489I;
            }
            return Unit.f28134a;
        }
        ((C6461e) interfaceC6462f).f28264e = AbstractC4063l.f20944l;
        return Unit.f28134a;
    }
}
