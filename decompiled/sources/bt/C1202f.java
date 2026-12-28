package bt;

import at.C0780e;
import ht.C5470a;
import io.ktor.utils.p222io.InterfaceC5753h0;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KClass;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p131ey.InterfaceC4387j;
import p131ey.InterfaceC4390k;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p522w9.AbstractC11267qe;
import p578y9.AbstractC12670uf;
import p610zc.C13107k;
import p610zc.C13117u;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: bt.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C1202f {

    /* JADX INFO: renamed from: a */
    public final C13107k f5104a;

    public C1202f(C13107k c13107k) {
        this.f5104a = c13107k;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m2904a(C1202f c1202f, InterfaceC4387j interfaceC4387j, OutputStreamWriter outputStreamWriter, AbstractC9529c abstractC9529c) throws IOException {
        C1201e c1201e;
        if (abstractC9529c instanceof C1201e) {
            c1201e = (C1201e) abstractC9529c;
            int i11 = c1201e.f5100H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c1201e.f5100H = i11 - Integer.MIN_VALUE;
            } else {
                c1201e = new C1201e(c1202f, abstractC9529c);
            }
        } else {
            c1201e = new C1201e(c1202f, abstractC9529c);
        }
        Object obj = c1201e.f5102f;
        Object obj2 = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c1201e.f5100H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            outputStreamWriter.write(91);
            InterfaceC4390k c1200d = new C1200d(outputStreamWriter, c1202f);
            c1201e.f5101e = outputStreamWriter;
            c1201e.f5100H = 1;
            if (interfaceC4387j.mo2086c(c1200d, c1201e) == obj2) {
                return obj2;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            outputStreamWriter = c1201e.f5101e;
            AbstractC11267qe.m20542b(obj);
        }
        outputStreamWriter.write(93);
        outputStreamWriter.flush();
        return Unit.f28134a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m2905b(Charset charset, C5470a c5470a, InterfaceC5753h0 interfaceC5753h0, AbstractC9529c abstractC9529c) throws Throwable {
        C1198b c1198b;
        if (abstractC9529c instanceof C1198b) {
            c1198b = (C1198b) abstractC9529c;
            int i11 = c1198b.f5091s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c1198b.f5091s = i11 - Integer.MIN_VALUE;
            } else {
                c1198b = new C1198b(this, abstractC9529c);
            }
        } else {
            c1198b = new C1198b(this, abstractC9529c);
        }
        Object obj = c1198b.f5089e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c1198b.f5091s;
        try {
            if (i12 != 0) {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                return obj;
            }
            AbstractC11267qe.m20542b(obj);
            KClass type = c5470a.f25209a;
            AbstractC6405j.m14278f(type, "type");
            if (this.f5104a.f48285f.m2774b(AbstractC12670uf.m22192b(type), false)) {
                throw new C1197a(c5470a.f25209a);
            }
            C6237f c6237f = AbstractC0899k0.f3948a;
            ExecutorC6236e executorC6236e = ExecutorC6236e.f27668c;
            C1199c c1199c = new C1199c(interfaceC5753h0, charset, this, c5470a, null);
            c1198b.f5091s = 1;
            Object objM2355M = AbstractC0878d0.m2355M(executorC6236e, c1199c, c1198b);
            return objM2355M == enumC9174a ? enumC9174a : objM2355M;
        } catch (C13117u e2) {
            String message = "Illegal json parameter found: " + e2.getMessage();
            AbstractC6405j.m14278f(message, "message");
            throw new C0780e(message, e2);
        }
    }
}
