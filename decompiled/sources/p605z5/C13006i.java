package p605z5;

import androidx.room.RoomDatabase;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import p131ey.C4361a0;
import p131ey.InterfaceC4387j;
import p131ey.InterfaceC4390k;
import ru.EnumC9174a;

/* JADX INFO: renamed from: z5.i */
/* JADX INFO: loaded from: classes.dex */
public final class C13006i implements InterfaceC4387j {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4387j f48091a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RoomDatabase f48092b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Function1 f48093c;

    public C13006i(InterfaceC4387j interfaceC4387j, RoomDatabase roomDatabase, Function1 function1) {
        this.f48091a = interfaceC4387j;
        this.f48092b = roomDatabase;
        this.f48093c = function1;
    }

    @Override // p131ey.InterfaceC4387j
    /* JADX INFO: renamed from: c */
    public final Object mo2086c(InterfaceC4390k interfaceC4390k, Continuation continuation) {
        Object objMo2086c = this.f48091a.mo2086c(new C4361a0(interfaceC4390k, this.f48092b, this.f48093c), continuation);
        return objMo2086c == EnumC9174a.COROUTINE_SUSPENDED ? objMo2086c : Unit.f28134a;
    }
}
