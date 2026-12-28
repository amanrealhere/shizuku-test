package r50;

import kotlin.coroutines.Continuation;
import p021ay.C0904m;
import p359ow.C8055d;
import p513vy.InterfaceC10859e;
import p545x9.AbstractC11698d8;
import ru.EnumC9174a;

/* JADX INFO: renamed from: r50.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C8876n extends AbstractC8880p {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f37006d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC8860f f37007e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8876n(C8877n0 c8877n0, InterfaceC10859e interfaceC10859e, InterfaceC8870k interfaceC8870k, InterfaceC8860f interfaceC8860f, int i11) {
        super(c8877n0, interfaceC10859e, interfaceC8870k);
        this.f37006d = i11;
        this.f37007e = interfaceC8860f;
    }

    @Override // r50.AbstractC8880p
    /* JADX INFO: renamed from: a */
    public final Object mo18148a(C8892x c8892x, Object[] objArr) {
        int i11 = this.f37006d;
        InterfaceC8860f interfaceC8860f = this.f37007e;
        switch (i11) {
            case 0:
                return interfaceC8860f.mo16472e(c8892x);
            default:
                InterfaceC8856d interfaceC8856d = (InterfaceC8856d) interfaceC8860f.mo16472e(c8892x);
                Continuation continuation = (Continuation) objArr[objArr.length - 1];
                try {
                    C0904m c0904m = new C0904m(1, AbstractC11698d8.m20977b(continuation));
                    c0904m.m2459p();
                    c0904m.m2461s(new C8884r(interfaceC8856d, 2));
                    interfaceC8856d.mo18138l(new C8055d(c0904m));
                    Object objM2458o = c0904m.m2458o();
                    EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                    return objM2458o;
                } catch (Exception e2) {
                    return AbstractC8887s0.m18170q(e2, continuation);
                }
        }
    }
}
