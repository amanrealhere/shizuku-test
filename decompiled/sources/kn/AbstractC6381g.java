package kn;

import ag.C0255a;
import androidx.room.InterfaceC0688z;
import kotlin.Unit;
import p316n5.C7480a;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: kn.g */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6381g {

    /* JADX INFO: renamed from: a */
    public static volatile C7480a f28122a;

    /* JADX INFO: renamed from: a */
    public static final Object m14241a(InterfaceC0688z interfaceC0688z, String str, AbstractC9529c abstractC9529c) {
        Object objMo2098a = interfaceC0688z.mo2098a(str, new C0255a(6), abstractC9529c);
        return objMo2098a == EnumC9174a.COROUTINE_SUSPENDED ? objMo2098a : Unit.f28134a;
    }
}
