package io.ktor.utils.p222io;

import io.ktor.utils.p222io.internal.C5758c;
import java.nio.ByteBuffer;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import kotlin.jvm.internal.Ref$BooleanRef;
import p522w9.AbstractC11244pa;
import p545x9.AbstractC11698d8;
import ru.EnumC9174a;

/* JADX INFO: renamed from: io.ktor.utils.io.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5741b0 extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f26032b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f26033c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5741b0(int i11, Object obj) {
        super(1);
        this.f26032b = i11;
        this.f26033c = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f26032b) {
            case 0:
                Continuation ucont = (Continuation) obj;
                AbstractC6405j.m14278f(ucont, "ucont");
                int i11 = ((C5743c0) this.f26033c).writeSuspensionSize;
                while (true) {
                    C5758c c5758cM13270e = C5743c0.m13270e((C5743c0) this.f26033c);
                    if (c5758cM13270e != null) {
                        AbstractC11244pa.m20523a(c5758cM13270e.m13348a());
                        throw null;
                    }
                    if (((C5743c0) this.f26033c).m13342w0(i11)) {
                        C5743c0 c5743c0 = (C5743c0) this.f26033c;
                        Continuation continuationM20977b = AbstractC11698d8.m20977b(ucont);
                        C5743c0 c5743c1 = (C5743c0) this.f26033c;
                        while (true) {
                            if (((Continuation) c5743c0._writeOp) != null) {
                                throw new IllegalStateException("Operation is already in progress");
                            }
                            if (!c5743c1.m13342w0(i11)) {
                            }
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C5743c0.f26052n;
                            if (atomicReferenceFieldUpdater.compareAndSet(c5743c0, null, continuationM20977b)) {
                                if (!c5743c1.m13342w0(i11) && atomicReferenceFieldUpdater.compareAndSet(c5743c0, continuationM20977b, null)) {
                                }
                                break;
                            }
                            break;
                        }
                    } else {
                        ucont.resumeWith(Unit.f28134a);
                    }
                    ((C5743c0) this.f26033c).m13334s(i11);
                    return EnumC9174a.COROUTINE_SUSPENDED;
                }
            case 1:
                Throwable th2 = (Throwable) obj;
                C5743c0 c5743c2 = (C5743c0) this.f26033c;
                c5743c2.attachedJob = null;
                if (th2 != null) {
                    Throwable th3 = th2;
                    while (true) {
                        if (th3 instanceof CancellationException) {
                            if (!th3.equals(th3.getCause())) {
                                Throwable cause = th3.getCause();
                                if (cause != null) {
                                    th3 = cause;
                                }
                            }
                        }
                        th2 = th3;
                    }
                    c5743c2.mo13305b(th2);
                }
                return Unit.f28134a;
            case 2:
                ((C5743c0) this.f26033c).mo13305b((Throwable) obj);
                return Unit.f28134a;
            default:
                ByteBuffer it = (ByteBuffer) obj;
                AbstractC6405j.m14278f(it, "it");
                if (it.get(it.position()) == 10) {
                    it.position(it.position() + 1);
                    ((Ref$BooleanRef) this.f26033c).f28135a = true;
                }
                return Unit.f28134a;
        }
    }
}
