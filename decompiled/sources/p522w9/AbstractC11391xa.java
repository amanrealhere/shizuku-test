package p522w9;

import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.C5811t0;
import io.ktor.utils.p222io.C5813u0;
import io.ktor.utils.p222io.InterfaceC5753h0;
import io.ktor.utils.p222io.InterfaceC5807r0;
import io.ktor.utils.p222io.internal.C5764i;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import lt.AbstractC6843a;
import lt.AbstractC6844b;
import mt.C7308b;
import ps.C8257c;
import q00.AbstractC8471a;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: w9.xa */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11391xa {
    /* JADX INFO: renamed from: a */
    public static final Object m20651a(InterfaceC5753h0 interfaceC5753h0, AbstractC6843a abstractC6843a, int i11, C8257c c8257c) {
        if (i11 < 0) {
            throw new IllegalStateException(AbstractC8471a.m17545f(i11, "bytesRead shouldn't be negative: ").toString());
        }
        boolean z9 = interfaceC5753h0 instanceof InterfaceC5807r0;
        C5764i c5764i = z9 ? ((C5743c0) ((InterfaceC5807r0) interfaceC5753h0)).f26058g : null;
        Unit unit = Unit.f28134a;
        if (c5764i != null) {
            c5764i.m13353a(C7308b.f30891l);
            C5743c0 c5743c0 = c5764i.f26124a;
            c5743c0.mo13309d(Math.min(c5743c0.m13336t(), i11));
            if (z9) {
                ((C5743c0) ((InterfaceC5807r0) interfaceC5753h0)).m13332r();
                return unit;
            }
        } else if ((abstractC6843a instanceof C7308b) && abstractC6843a != C7308b.f30891l) {
            ((C7308b) abstractC6843a).m15626k(AbstractC6844b.f29800a);
            Object objM13328p = ((C5743c0) interfaceC5753h0).m13328p(i11, c8257c);
            if (objM13328p == EnumC9174a.COROUTINE_SUSPENDED) {
                return objM13328p;
            }
        }
        return unit;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: b */
    public static final Object m20652b(C5743c0 c5743c0, int i11, AbstractC9529c abstractC9529c) {
        C5811t0 c5811t0;
        C7308b c7308b;
        if (abstractC9529c instanceof C5811t0) {
            c5811t0 = (C5811t0) abstractC9529c;
            int i12 = c5811t0.f26285s;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c5811t0.f26285s = i12 - Integer.MIN_VALUE;
            } else {
                c5811t0 = new C5811t0(abstractC9529c);
            }
        } else {
            c5811t0 = new C5811t0(abstractC9529c);
        }
        C5811t0 c5811t1 = c5811t0;
        Object obj = c5811t1.f26284f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i13 = c5811t1.f26285s;
        if (i13 == 0) {
            AbstractC11267qe.m20542b(obj);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C7308b.f30888i;
            C7308b c7308b2 = (C7308b) AbstractC6844b.f29800a.mo13350k();
            ByteBuffer byteBuffer = c7308b2.f29794a;
            int i14 = c7308b2.f29796c;
            long j11 = c7308b2.f29798e - i14;
            c5811t1.f26283e = c7308b2;
            c5811t1.f26285s = 1;
            c5743c0.getClass();
            Object objM13277y = C5743c0.m13277y(c5743c0, byteBuffer, i14, i11, j11, c5811t1);
            if (objM13277y == enumC9174a) {
                return enumC9174a;
            }
            obj = objM13277y;
            c7308b = c7308b2;
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c7308b = c5811t1.f26283e;
            AbstractC11267qe.m20542b(obj);
        }
        c7308b.m15020a((int) ((Number) obj).longValue());
        return c7308b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final Object m20653c(C5764i c5764i, int i11, AbstractC9529c abstractC9529c) {
        C5813u0 c5813u0;
        if (abstractC9529c instanceof C5813u0) {
            c5813u0 = (C5813u0) abstractC9529c;
            int i12 = c5813u0.f26293s;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c5813u0.f26293s = i12 - Integer.MIN_VALUE;
            } else {
                c5813u0 = new C5813u0(abstractC9529c);
            }
        } else {
            c5813u0 = new C5813u0(abstractC9529c);
        }
        Object obj = c5813u0.f26292f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i13 = c5813u0.f26293s;
        if (i13 == 0) {
            AbstractC11267qe.m20542b(obj);
            c5813u0.f26291e = c5764i;
            c5813u0.f26293s = 1;
            c5764i.getClass();
            c5764i.m13353a(C7308b.f30891l);
            if (c5764i.f26124a.mo13307c(i11, c5813u0) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5764i = c5813u0.f26291e;
            AbstractC11267qe.m20542b(obj);
        }
        return c5764i.m13354b(1);
    }
}
