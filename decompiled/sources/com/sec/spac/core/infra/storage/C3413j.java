package com.sec.spac.core.infra.storage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p004a3.AbstractC0073a;
import p099dq.AbstractC4012c;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: com.sec.spac.core.infra.storage.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C3413j extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f19098e;

    /* JADX INFO: renamed from: f */
    public int f19099f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C3417n f19100s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3413j(C3417n c3417n, Continuation continuation, int i11) {
        super(2, continuation);
        this.f19098e = i11;
        this.f19100s = c3417n;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f19098e) {
            case 0:
                return new C3413j(this.f19100s, continuation, 0);
            default:
                return new C3413j(this.f19100s, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f19098e) {
            case 0:
                break;
        }
        return ((C3413j) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        switch (this.f19098e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f19099f;
                if (i11 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    this.f19099f = 1;
                    if (this.f19100s.m10395d(this) == enumC9174a) {
                        return enumC9174a;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
            default:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f19099f;
                C3417n c3417n = this.f19100s;
                try {
                    if (i12 == 0) {
                        AbstractC11267qe.m20542b(obj);
                        this.f19099f = 1;
                        if (c3417n.m10395d(this) == enumC9174a2) {
                            return enumC9174a2;
                        }
                    } else {
                        if (i12 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC11267qe.m20542b(obj);
                    }
                    break;
                } catch (Exception e2) {
                    AbstractC4012c.m11454f("SecurePreferencesStore", AbstractC0073a.m162n("Async warm-up failed for ", c3417n.f19125b, ": ", e2.getMessage()), null);
                }
                return Unit.f28134a;
        }
    }
}
