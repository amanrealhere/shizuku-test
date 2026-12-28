package p522w9;

import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.InterfaceC5793k0;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: w9.va */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11355va {
    /* JADX INFO: renamed from: a */
    public static final boolean m20601a(InterfaceC5793k0 interfaceC5793k0) {
        AbstractC6405j.m14278f(interfaceC5793k0, "<this>");
        return interfaceC5793k0.mo13305b(null);
    }

    /* JADX INFO: renamed from: b */
    public static final Object m20602b(InterfaceC5793k0 interfaceC5793k0, byte[] bArr, AbstractC9529c abstractC9529c) {
        Object objM13325n0 = ((C5743c0) interfaceC5793k0).m13325n0(bArr, 0, bArr.length, abstractC9529c);
        return objM13325n0 == EnumC9174a.COROUTINE_SUSPENDED ? objM13325n0 : Unit.f28134a;
    }
}
