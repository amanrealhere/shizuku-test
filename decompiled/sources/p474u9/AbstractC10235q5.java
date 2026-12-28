package p474u9;

import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.InterfaceC5753h0;
import io.ktor.utils.p222io.InterfaceC5793k0;
import java.io.Serializable;
import kotlin.jvm.internal.AbstractC6405j;
import lt.C6846d;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0932v0;
import p077ct.C3541b;
import p077ct.C3542c;
import p077ct.C3544e;
import p522w9.AbstractC11210ne;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: u9.q5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10235q5 {
    /* JADX INFO: renamed from: a */
    public static final void m19494a(InterfaceC5753h0 interfaceC5753h0, InterfaceC5793k0 first, C5743c0 c5743c0) {
        AbstractC6405j.m14278f(interfaceC5753h0, "<this>");
        AbstractC6405j.m14278f(first, "first");
        AbstractC0878d0.m2345C(C0932v0.f3988a, AbstractC0899k0.f3949b, null, new C3541b(interfaceC5753h0, first, c5743c0, null), 2).mo2405J(new C3542c(0, first, c5743c0));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v1, types: [byte[], java.io.Serializable] */
    /* JADX INFO: renamed from: b */
    public static final Serializable m19495b(InterfaceC5753h0 interfaceC5753h0, AbstractC9529c abstractC9529c) {
        C3544e c3544e;
        if (abstractC9529c instanceof C3544e) {
            c3544e = (C3544e) abstractC9529c;
            int i11 = c3544e.f19353f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3544e.f19353f = i11 - Integer.MIN_VALUE;
            } else {
                c3544e = new C3544e(abstractC9529c);
            }
        } else {
            c3544e = new C3544e(abstractC9529c);
        }
        Object objM13292P = c3544e.f19352e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3544e.f19353f;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM13292P);
            c3544e.f19353f = 1;
            objM13292P = ((C5743c0) interfaceC5753h0).m13292P(Long.MAX_VALUE, c3544e);
            if (objM13292P == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM13292P);
        }
        return AbstractC11210ne.m20507c((C6846d) objM13292P);
    }
}
