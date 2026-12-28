package p131ey;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p086d7.C3952j;
import p160fy.C4932v;
import p233j4.C6071n;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;

/* JADX INFO: renamed from: ey.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C4411r implements InterfaceC4387j {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3952j f21893a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6071n f21894b;

    public C4411r(C3952j c3952j, C6071n c6071n) {
        this.f21893a = c3952j;
        this.f21894b = c6071n;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p131ey.InterfaceC4387j
    /* JADX INFO: renamed from: c */
    public final Object mo2086c(InterfaceC4390k interfaceC4390k, Continuation continuation) {
        C4408q c4408q;
        C4932v c4932v;
        C4932v c4932v2;
        if (continuation instanceof C4408q) {
            c4408q = (C4408q) continuation;
            int i11 = c4408q.f21885f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4408q.f21885f = i11 - Integer.MIN_VALUE;
            } else {
                c4408q = new C4408q(this, continuation);
            }
        } else {
            c4408q = new C4408q(this, continuation);
        }
        Object obj = c4408q.f21884e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4408q.f21885f;
        try {
            try {
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C3952j c3952j = this.f21893a;
                    c4408q.f21882H = this;
                    c4408q.f21883L = interfaceC4390k;
                    c4408q.f21885f = 1;
                    if (c3952j.mo2086c(interfaceC4390k, c4408q) != enumC9174a) {
                    }
                    return enumC9174a;
                }
                if (i12 != 1) {
                    if (i12 == 2) {
                        Throwable th2 = (Throwable) c4408q.f21882H;
                        AbstractC11267qe.m20542b(obj);
                        throw th2;
                    }
                    if (i12 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c4932v2 = (C4932v) c4408q.f21882H;
                    try {
                        AbstractC11267qe.m20542b(obj);
                        c4932v2.releaseIntercepted();
                        return Unit.f28134a;
                    } catch (Throwable th3) {
                        th = th3;
                        c4932v2.releaseIntercepted();
                        throw th;
                    }
                }
                interfaceC4390k = c4408q.f21883L;
                this = (C4411r) c4408q.f21882H;
                AbstractC11267qe.m20542b(obj);
                C6071n c6071n = this.f21894b;
                c4408q.f21882H = c4932v;
                c4408q.f21883L = null;
                c4408q.f21885f = 3;
                if (c6071n.invoke(c4932v, null, c4408q) != enumC9174a) {
                    c4932v2 = c4932v;
                    c4932v2.releaseIntercepted();
                    return Unit.f28134a;
                }
            } catch (Throwable th4) {
                th = th4;
                c4932v2 = c4932v;
                c4932v2.releaseIntercepted();
                throw th;
            }
            c4932v = new C4932v(interfaceC4390k, c4408q.getContext());
        } catch (Throwable th5) {
            C4411r c4411r = this;
            C4416s1 c4416s1 = new C4416s1(th5);
            C6071n c6071n2 = c4411r.f21894b;
            c4408q.f21882H = th5;
            c4408q.f21883L = null;
            c4408q.f21885f = 2;
            if (AbstractC4374e1.m11837d(c4416s1, c6071n2, th5, c4408q) != enumC9174a) {
                throw th5;
            }
        }
        return enumC9174a;
    }
}
