package p046c6;

import androidx.room.RoomDatabase;
import io.ktor.utils.p222io.InterfaceC5793k0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p267ks.C6432e;
import p522w9.AbstractC11206na;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: c6.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1564d extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ boolean f6389H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ CoroutineContext f6390L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ Object f6391M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ Object f6392Q;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f6393e = 0;

    /* JADX INFO: renamed from: f */
    public int f6394f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ boolean f6395s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1564d(CoroutineContext coroutineContext, RoomDatabase roomDatabase, boolean z9, boolean z11, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f6390L = coroutineContext;
        this.f6391M = roomDatabase;
        this.f6395s = z9;
        this.f6389H = z11;
        this.f6392Q = function1;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f6393e) {
            case 0:
                return new C1564d(this.f6390L, (RoomDatabase) this.f6391M, this.f6395s, this.f6389H, (Function1) this.f6392Q, continuation);
            default:
                return new C1564d((C6432e) this.f6391M, (InterfaceC5793k0) this.f6392Q, this.f6395s, this.f6389H, this.f6390L, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f6393e) {
            case 0:
                break;
        }
        return ((C1564d) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        switch (this.f6393e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f6394f;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return obj;
                }
                AbstractC11267qe.m20542b(obj);
                C1563c c1563c = new C1563c((RoomDatabase) this.f6391M, this.f6395s, this.f6389H, (Function1) this.f6392Q, (Continuation) null);
                this.f6394f = 1;
                Object objM2355M = AbstractC0878d0.m2355M(this.f6390L, c1563c, this);
                return objM2355M == enumC9174a ? enumC9174a : objM2355M;
            default:
                InterfaceC5793k0 interfaceC5793k0 = (InterfaceC5793k0) this.f6392Q;
                C6432e c6432e = (C6432e) this.f6391M;
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f6394f;
                if (i12 != 0) {
                    if (i12 == 1) {
                        AbstractC11267qe.m20542b(obj);
                    } else {
                        if (i12 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC11267qe.m20542b(obj);
                    }
                    return Unit.f28134a;
                }
                AbstractC11267qe.m20542b(obj);
                this.f6394f = 1;
                if (AbstractC11206na.m20500d(c6432e, interfaceC5793k0, this.f6395s, this.f6389H, this) == enumC9174a2) {
                    return enumC9174a2;
                }
                this.f6394f = 2;
                if (AbstractC11206na.m20499c(c6432e, interfaceC5793k0, this.f6390L, true, this) == enumC9174a2) {
                    return enumC9174a2;
                }
                return Unit.f28134a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1564d(C6432e c6432e, InterfaceC5793k0 interfaceC5793k0, boolean z9, boolean z11, CoroutineContext coroutineContext, Continuation continuation) {
        super(2, continuation);
        this.f6391M = c6432e;
        this.f6392Q = interfaceC5793k0;
        this.f6395s = z9;
        this.f6389H = z11;
        this.f6390L = coroutineContext;
    }
}
