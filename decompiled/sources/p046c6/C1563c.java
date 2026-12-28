package p046c6;

import androidx.room.RoomDatabase;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: c6.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1563c extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ boolean f6383H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ boolean f6384L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ Function1 f6385M;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f6386e = 0;

    /* JADX INFO: renamed from: f */
    public int f6387f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ RoomDatabase f6388s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1563c(RoomDatabase roomDatabase, boolean z9, boolean z11, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f6388s = roomDatabase;
        this.f6383H = z9;
        this.f6384L = z11;
        this.f6385M = function1;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f6386e) {
            case 0:
                return new C1563c(this.f6388s, this.f6383H, this.f6384L, this.f6385M, continuation);
            default:
                return new C1563c(continuation, this.f6388s, this.f6383H, this.f6384L, this.f6385M);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f6386e) {
            case 0:
                break;
        }
        return ((C1563c) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        switch (this.f6386e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f6387f;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return obj;
                }
                AbstractC11267qe.m20542b(obj);
                RoomDatabase roomDatabase = this.f6388s;
                boolean z9 = !(roomDatabase.inCompatibilityMode() && roomDatabase.inTransaction()) && this.f6383H;
                boolean z11 = this.f6384L;
                RoomDatabase roomDatabase2 = this.f6388s;
                C1562b c1562b = new C1562b(z9, z11, roomDatabase2, null, this.f6385M, 0);
                this.f6387f = 1;
                Object objUseConnection = roomDatabase2.useConnection(z11, c1562b, this);
                return objUseConnection == enumC9174a ? enumC9174a : objUseConnection;
            default:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f6387f;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return obj;
                }
                AbstractC11267qe.m20542b(obj);
                Function1 function1 = this.f6385M;
                boolean z12 = this.f6384L;
                boolean z13 = this.f6383H;
                RoomDatabase roomDatabase3 = this.f6388s;
                C1562b c1562b2 = new C1562b(z12, z13, roomDatabase3, null, function1, 1);
                this.f6387f = 1;
                Object objUseConnection2 = roomDatabase3.useConnection(z13, c1562b2, this);
                return objUseConnection2 == enumC9174a2 ? enumC9174a2 : objUseConnection2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1563c(Continuation continuation, RoomDatabase roomDatabase, boolean z9, boolean z11, Function1 function1) {
        super(2, continuation);
        this.f6388s = roomDatabase;
        this.f6383H = z9;
        this.f6384L = z11;
        this.f6385M = function1;
    }
}
