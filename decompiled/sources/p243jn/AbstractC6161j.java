package p243jn;

import androidx.room.C0666o0;
import androidx.room.C0671q0;
import androidx.room.C0689z0;
import androidx.room.RoomDatabase;
import java.util.concurrent.RejectedExecutionException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import p005a4.RunnableC0104p;
import p021ay.AbstractC0878d0;
import p021ay.C0904m;
import p316n5.C7480a;
import p405qu.InterfaceC8700d;
import p545x9.AbstractC11698d8;
import ru.EnumC9174a;

/* JADX INFO: renamed from: jn.j */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6161j {

    /* JADX INFO: renamed from: a */
    public static volatile C7480a f27482a;

    /* JADX INFO: renamed from: a */
    public static final Object m13953a(RoomDatabase roomDatabase, Continuation continuation, Function1 function1) {
        if ((!roomDatabase.inCompatibilityMode() || !roomDatabase.isOpenInternal$room_runtime() || !roomDatabase.inTransaction()) && continuation.getContext().mo2090U(C0671q0.f3277a) != null) {
            return m13954b(roomDatabase, continuation, function1);
        }
        return function1.invoke(continuation);
    }

    /* JADX INFO: renamed from: b */
    public static final Object m13954b(RoomDatabase roomDatabase, Continuation continuation, Function1 function1) {
        C0666o0 c0666o0 = new C0666o0(function1, null);
        C0689z0 c0689z0 = (C0689z0) continuation.getContext().mo2090U(C0689z0.f3325b);
        InterfaceC8700d interfaceC8700d = c0689z0 != null ? c0689z0.f3326a : null;
        if (interfaceC8700d != null) {
            return AbstractC0878d0.m2355M(interfaceC8700d, c0666o0, continuation);
        }
        int i11 = 1;
        C0904m c0904m = new C0904m(1, AbstractC11698d8.m20977b(continuation));
        c0904m.m2459p();
        try {
            roomDatabase.getTransactionExecutor().execute(new RunnableC0104p(c0904m, roomDatabase, c0666o0, i11));
        } catch (RejectedExecutionException e2) {
            c0904m.mo2443w(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e2));
        }
        Object objM2458o = c0904m.m2458o();
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        return objM2458o;
    }
}
