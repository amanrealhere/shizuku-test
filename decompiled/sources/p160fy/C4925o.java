package p160fy;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import mu.C7343z;
import p106dy.C4061j;
import p131ey.InterfaceC4390k;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;

/* JADX INFO: renamed from: fy.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C4925o implements InterfaceC4390k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C4061j f23393a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f23394b;

    public C4925o(C4061j c4061j, int i11) {
        this.f23393a = c4061j;
        this.f23394b = i11;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
    
        if (p021ay.AbstractC0878d0.m2358P(r0) == r1) goto L21;
     */
    @Override // p131ey.InterfaceC4390k
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo2071h(Object obj, Continuation continuation) {
        C4924n c4924n;
        if (continuation instanceof C4924n) {
            c4924n = (C4924n) continuation;
            int i11 = c4924n.f23392s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4924n.f23392s = i11 - Integer.MIN_VALUE;
            } else {
                c4924n = new C4924n(this, continuation);
            }
        } else {
            c4924n = new C4924n(this, continuation);
        }
        Object obj2 = c4924n.f23390e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4924n.f23392s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj2);
            C7343z c7343z = new C7343z(this.f23394b, obj);
            c4924n.f23392s = 1;
            if (this.f23393a.mo11474k(c7343z, c4924n) != enumC9174a) {
            }
            return enumC9174a;
        }
        if (i12 == 1) {
            AbstractC11267qe.m20542b(obj2);
        } else {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj2);
        }
        return Unit.f28134a;
        c4924n.f23392s = 2;
    }
}
