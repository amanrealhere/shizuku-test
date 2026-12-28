package p233j4;

import io.ktor.client.engine.cio.C5732t;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.sync.Mutex;
import my.C7414b;
import p081d2.C3791r0;
import p086d7.C3952j;
import p115e8.C4206c;
import p131ey.InterfaceC4387j;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: j4.b1 */
/* JADX INFO: loaded from: classes.dex */
public final class C6044b1 implements InterfaceC6062i0 {

    /* JADX INFO: renamed from: a */
    public final C7414b f26995a = new C7414b();

    /* JADX INFO: renamed from: b */
    public final C4206c f26996b = new C4206c((byte) 0, 18);

    /* JADX INFO: renamed from: c */
    public final C3952j f26997c = new C3952j(new C3791r0(2, null, 1));

    public C6044b1(String str) {
    }

    @Override // p233j4.InterfaceC6062i0
    /* JADX INFO: renamed from: a */
    public final Object mo13851a(C5732t c5732t) {
        return new Integer(((AtomicInteger) this.f26996b.f21320b).incrementAndGet());
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    /* JADX WARN: Code duplicated, block: B:29:0x0061  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p233j4.InterfaceC6062i0
    /* JADX INFO: renamed from: b */
    public final Object mo13852b(Function2 function2, AbstractC9529c abstractC9529c) throws Throwable {
        C6041a1 c6041a1;
        C7414b c7414b;
        boolean z9;
        Throwable th2;
        if (abstractC9529c instanceof C6041a1) {
            c6041a1 = (C6041a1) abstractC9529c;
            int i11 = c6041a1.f26986L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6041a1.f26986L = i11 - Integer.MIN_VALUE;
            } else {
                c6041a1 = new C6041a1(this, abstractC9529c);
            }
        } else {
            c6041a1 = new C6041a1(this, abstractC9529c);
        }
        Object obj = c6041a1.f26989s;
        Object obj2 = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6041a1.f26986L;
        if (i12 != 0) {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z9 = c6041a1.f26988f;
            c7414b = c6041a1.f26987e;
            try {
                AbstractC11267qe.m20542b(obj);
                if (z9) {
                    c7414b.mo14315d(null);
                }
                return obj;
            } catch (Throwable th3) {
                th2 = th3;
                if (z9) {
                    c7414b.mo14315d(null);
                }
                throw th2;
            }
        }
        AbstractC11267qe.m20542b(obj);
        C7414b c7414b2 = this.f26995a;
        boolean zM15945f = c7414b2.m15945f();
        try {
            Object objValueOf = Boolean.valueOf(zM15945f);
            c6041a1.f26987e = c7414b2;
            c6041a1.f26988f = zM15945f;
            c6041a1.f26986L = 1;
            Object objInvoke = function2.invoke(objValueOf, c6041a1);
            if (objInvoke == obj2) {
                return obj2;
            }
            c7414b = c7414b2;
            z9 = zM15945f;
            obj = objInvoke;
            if (z9) {
                c7414b.mo14315d(null);
            }
            return obj;
        } catch (Throwable th4) {
            c7414b = c7414b2;
            z9 = zM15945f;
            th2 = th4;
            if (z9) {
                c7414b.mo14315d(null);
            }
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005f, code lost:
    
        if (r8 == r1) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [j4.b1] */
    /* JADX WARN: Type inference failed for: r6v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v4, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // p233j4.InterfaceC6062i0
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo13853c(Function1 function1, AbstractC9529c abstractC9529c) {
        C6096z0 c6096z0;
        C7414b c7414b;
        if (abstractC9529c instanceof C6096z0) {
            c6096z0 = (C6096z0) abstractC9529c;
            int i11 = c6096z0.f27176L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6096z0.f27176L = i11 - Integer.MIN_VALUE;
            } else {
                c6096z0 = new C6096z0(this, abstractC9529c);
            }
        } else {
            c6096z0 = new C6096z0(this, abstractC9529c);
        }
        Object objInvoke = c6096z0.f27179s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6096z0.f27176L;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(objInvoke);
                c6096z0.f27177e = function1;
                C7414b c7414b2 = this.f26995a;
                c6096z0.f27178f = c7414b2;
                c6096z0.f27176L = 1;
                Object objMo14314a = c7414b2.mo14314a(c6096z0);
                c7414b = c7414b2;
                if (objMo14314a != enumC9174a) {
                }
                return enumC9174a;
            }
            if (i12 == 1) {
                C7414b c7414b3 = c6096z0.f27178f;
                function1 = (Function1) c6096z0.f27177e;
                AbstractC11267qe.m20542b(objInvoke);
                c7414b = c7414b3;
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Mutex mutex = (Mutex) c6096z0.f27177e;
                AbstractC11267qe.m20542b(objInvoke);
                this = mutex;
            }
            this.mo14315d(null);
            return objInvoke;
            c6096z0.f27177e = c7414b;
            c6096z0.f27178f = null;
            c6096z0.f27176L = 2;
            objInvoke = function1.invoke(c6096z0);
            this = c7414b;
        } catch (Throwable th2) {
            this.mo14315d(null);
            throw th2;
        }
    }

    @Override // p233j4.InterfaceC6062i0
    /* JADX INFO: renamed from: d */
    public final Object mo13854d(AbstractC9529c abstractC9529c) {
        return new Integer(((AtomicInteger) this.f26996b.f21320b).get());
    }

    @Override // p233j4.InterfaceC6062i0
    /* JADX INFO: renamed from: e */
    public final InterfaceC4387j mo13855e() {
        return this.f26997c;
    }
}
