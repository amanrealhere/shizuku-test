package rs;

import androidx.lifecycle.C0550m0;
import androidx.room.C0637e1;
import io.ktor.utils.p222io.InterfaceC5793k0;
import java.lang.reflect.Method;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p292lp.C6831y;
import p355os.C7978e;
import p355os.C7999w;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: rs.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C9155g extends AbstractC9154f {

    /* JADX INFO: renamed from: a */
    public final C0550m0 f38011a;

    /* JADX INFO: renamed from: b */
    public final C7978e f38012b;

    public C9155g(C0550m0 c0550m0, C7978e c7978e) {
        this.f38011a = c0550m0;
        this.f38012b = c7978e;
    }

    @Override // rs.AbstractC9154f
    /* JADX INFO: renamed from: a */
    public final Long mo2899a() {
        return null;
    }

    @Override // rs.AbstractC9154f
    /* JADX INFO: renamed from: b */
    public final C7978e mo2900b() {
        return this.f38012b;
    }

    @Override // rs.AbstractC9154f
    /* JADX INFO: renamed from: d */
    public final C7999w mo2902d() {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    /* JADX INFO: renamed from: e */
    public final Object m18450e(InterfaceC5793k0 interfaceC5793k0, AbstractC9534h abstractC9534h) throws Throwable {
        boolean zM14274b;
        Object objM2355M;
        Continuation continuation = null;
        C6831y c6831y = new C6831y(interfaceC5793k0, this, null);
        Method method = (Method) AbstractC9150b.f38009a.getValue();
        boolean z9 = false;
        if (method != null) {
            try {
                zM14274b = AbstractC6405j.m14274b(method.invoke(null, null), Boolean.TRUE);
            } catch (Throwable unused) {
                zM14274b = false;
            }
            if (zM14274b) {
                z9 = true;
            }
        }
        Unit unit = Unit.f28134a;
        if (z9) {
            objM2355M = c6831y.invoke(abstractC9534h);
            if (objM2355M != EnumC9174a.COROUTINE_SUSPENDED) {
                objM2355M = unit;
            }
        } else {
            C6237f c6237f = AbstractC0899k0.f3948a;
            objM2355M = AbstractC0878d0.m2355M(ExecutorC6236e.f27668c, new C0637e1(c6831y, continuation, 6), abstractC9534h);
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (objM2355M != enumC9174a) {
                objM2355M = unit;
            }
            if (objM2355M != enumC9174a) {
                objM2355M = unit;
            }
        }
        return objM2355M == EnumC9174a.COROUTINE_SUSPENDED ? objM2355M : unit;
    }
}
