package p340o9;

import android.content.Context;
import androidx.lifecycle.C0559r;
import at.C0776a;
import at.C0778c;
import at.C0779d;
import ht.C5470a;
import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.InterfaceC5753h0;
import java.nio.charset.Charset;
import java.util.ArrayList;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import p086d7.C3952j;
import p131ey.AbstractC4374e1;
import p522w9.AbstractC11267qe;
import rs.C9151c;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: o9.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7835a {

    /* JADX INFO: renamed from: a */
    public static Context f32654a;

    /* JADX INFO: renamed from: b */
    public static Boolean f32655b;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m16566a(ArrayList arrayList, InterfaceC5753h0 interfaceC5753h0, C5470a c5470a, Charset charset, AbstractC9529c abstractC9529c) throws C0776a {
        C0779d c0779d;
        if (abstractC9529c instanceof C0779d) {
            c0779d = (C0779d) abstractC9529c;
            int i11 = c0779d.f3767H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c0779d.f3767H = i11 - Integer.MIN_VALUE;
            } else {
                c0779d = new C0779d(abstractC9529c);
            }
        } else {
            c0779d = new C0779d(abstractC9529c);
        }
        Object objM11848o = c0779d.f3770s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c0779d.f3767H;
        Continuation continuation = null;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM11848o);
            C0778c c0778c = new C0778c(new C3952j(1, arrayList), charset, c5470a, interfaceC5753h0);
            C0559r c0559r = new C0559r(interfaceC5753h0, continuation, 1);
            c0779d.f3768e = interfaceC5753h0;
            c0779d.f3769f = c5470a;
            c0779d.f3767H = 1;
            objM11848o = AbstractC4374e1.m11848o(c0778c, c0559r, c0779d);
            if (objM11848o == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5470a = c0779d.f3769f;
            interfaceC5753h0 = c0779d.f3768e;
            AbstractC11267qe.m20542b(objM11848o);
        }
        if (objM11848o != null) {
            return objM11848o;
        }
        C5743c0 c5743c0 = (C5743c0) interfaceC5753h0;
        if (!c5743c0.m13339v()) {
            return c5743c0;
        }
        if (c5470a.f25211c.mo13404a()) {
            return C9151c.f38010a;
        }
        String message = "No suitable converter found for " + c5470a;
        AbstractC6405j.m14278f(message, "message");
        throw new C0776a(message, (Throwable) null);
    }
}
