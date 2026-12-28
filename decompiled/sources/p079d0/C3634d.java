package p079d0;

import androidx.lifecycle.C0548l0;
import com.sec.spac.core.infra.storage.C3425v;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p134f0.C4459f;
import p134f0.C4460g;
import p134f0.C4462i;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: d0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C3634d extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f19603e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f19604f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3634d(Object obj, Continuation continuation, int i11) {
        super(2, continuation);
        this.f19603e = i11;
        this.f19604f = obj;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f19603e) {
            case 0:
                return new C3634d((C3669s) this.f19604f, continuation, 0);
            case 1:
                return new C3634d((C3669s) this.f19604f, continuation, 1);
            default:
                return new C3634d((HashMap) this.f19604f, continuation, 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f19603e) {
            case 0:
                C3634d c3634d = (C3634d) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.f28134a;
                c3634d.invokeSuspend(unit);
                return unit;
            case 1:
                C3634d c3634d2 = (C3634d) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit2 = Unit.f28134a;
                c3634d2.invokeSuspend(unit2);
                return unit2;
            default:
                return ((C3634d) create((C3425v) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        int i11 = this.f19603e;
        Unit unit = Unit.f28134a;
        Continuation continuation = null;
        Object obj2 = this.f19604f;
        switch (i11) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                C3669s c3669s = (C3669s) obj2;
                if (c3669s.f19730r2 == null) {
                    C4459f c4459f = new C4459f();
                    C4462i c4462i = c3669s.f19720h2;
                    if (c4462i != null) {
                        AbstractC0878d0.m2345C(c3669s.m11933j0(), null, null, new C0548l0(c4462i, c4459f, continuation, 6), 3);
                    }
                    c3669s.f19730r2 = c4459f;
                }
                return unit;
            case 1:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                C3669s c3669s2 = (C3669s) obj2;
                C4459f c4459f2 = c3669s2.f19730r2;
                if (c4459f2 != null) {
                    C4460g c4460g = new C4460g(c4459f2);
                    C4462i c4462i2 = c3669s2.f19720h2;
                    if (c4462i2 != null) {
                        AbstractC0878d0.m2345C(c3669s2.m11933j0(), null, null, new C0548l0(c4462i2, c4460g, continuation, 7), 3);
                    }
                    c3669s2.f19730r2 = null;
                }
                return unit;
            default:
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                return new C3425v((HashMap) obj2);
        }
    }
}
