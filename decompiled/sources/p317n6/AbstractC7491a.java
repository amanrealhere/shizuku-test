package p317n6;

import as.C0770b;
import as.C0772d;
import as.C0773e;
import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.InterfaceC5753h0;
import lt.C6846d;
import p522w9.AbstractC11210ne;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: n6.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7491a {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m16034a(C0770b c0770b, AbstractC9529c abstractC9529c) {
        C0772d c0772d;
        if (abstractC9529c instanceof C0772d) {
            c0772d = (C0772d) abstractC9529c;
            int i11 = c0772d.f3745s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c0772d.f3745s = i11 - Integer.MIN_VALUE;
            } else {
                c0772d = new C0772d(abstractC9529c);
            }
        } else {
            c0772d = new C0772d(abstractC9529c);
        }
        Object objM13292P = c0772d.f3744f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c0772d.f3745s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM13292P);
            InterfaceC5753h0 interfaceC5753h0Mo2304c = c0770b.m2298e().mo2304c();
            c0772d.f3743e = c0770b;
            c0772d.f3745s = 1;
            objM13292P = ((C5743c0) interfaceC5753h0Mo2304c).m13292P(Long.MAX_VALUE, c0772d);
            if (objM13292P == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0770b = c0772d.f3743e;
            AbstractC11267qe.m20542b(objM13292P);
        }
        return new C0773e(c0770b.f3738a, c0770b.m2297c(), c0770b.m2298e(), AbstractC11210ne.m20507c((C6846d) objM13292P));
    }
}
