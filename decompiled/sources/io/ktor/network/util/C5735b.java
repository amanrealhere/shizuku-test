package io.ktor.network.util;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: io.ktor.network.util.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5735b extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f26010e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C5736c f26011f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5735b(C5736c c5736c, Continuation continuation) {
        super(2, continuation);
        this.f26011f = c5736c;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C5735b(this.f26011f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C5735b) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0073 A[EDGE_INSN: B:27:0x0073->B:30:0x007c BREAK  A[LOOP:0: B:15:0x0026->B:38:?]] */
    /* JADX WARN: Type inference failed for: r10v15, types: [kotlin.jvm.functions.Function1, su.h] */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        long jLongValue;
        ?? r11;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f26010e;
        try {
            if (i11 == 0 || i11 == 1) {
                AbstractC11267qe.m20542b(obj);
                do {
                    if (this.f26011f.isStarted == 0) {
                        C5736c c5736c = this.f26011f;
                        c5736c.lastActivityTime = ((Number) c5736c.f26013b.invoke()).longValue();
                    }
                    long j11 = this.f26011f.lastActivityTime;
                    C5736c c5736c2 = this.f26011f;
                    jLongValue = (j11 + c5736c2.f26012a) - ((Number) c5736c2.f26013b.invoke()).longValue();
                    if (jLongValue <= 0 && this.f26011f.isStarted != 0) {
                        this.f26010e = 2;
                        if (AbstractC0878d0.m2358P(this) != enumC9174a) {
                            r11 = this.f26011f.f26015d;
                            this.f26010e = 3;
                            if (r11.invoke(this) == enumC9174a) {
                                break;
                            }
                        } else {
                            break;
                        }
                    } else {
                        this.f26010e = 1;
                    }
                } while (AbstractC0878d0.m2373o(jLongValue, this) != enumC9174a);
                return enumC9174a;
            }
            if (i11 == 2) {
                AbstractC11267qe.m20542b(obj);
                r11 = this.f26011f.f26015d;
                this.f26010e = 3;
                if (r11.invoke(this) == enumC9174a) {
                    break;
                    return enumC9174a;
                }
            } else {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
            }
        } catch (Throwable unused) {
        }
        return Unit.f28134a;
    }
}
