package androidx.room;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: androidx.room.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0660m0 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ String[] f3232H;

    /* JADX INFO: renamed from: e */
    public int f3233e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ RoomDatabase f3234f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ boolean f3235s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0660m0(RoomDatabase roomDatabase, boolean z9, String[] strArr, Continuation continuation) {
        super(2, continuation);
        this.f3234f = roomDatabase;
        this.f3235s = z9;
        this.f3232H = strArr;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C0660m0(this.f3234f, this.f3235s, this.f3232H, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0660m0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f3233e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            RoomDatabase roomDatabase = this.f3234f;
            RoomConnectionManager roomConnectionManager = roomDatabase.connectionManager;
            if (roomConnectionManager == null) {
                AbstractC6405j.m14283k("connectionManager");
                throw null;
            }
            C0657l0 c0657l0 = new C0657l0(roomDatabase, this.f3235s, this.f3232H, null);
            this.f3233e = 1;
            if (roomConnectionManager.f3118f.mo22518q(false, c0657l0, this) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        return Unit.f28134a;
    }
}
