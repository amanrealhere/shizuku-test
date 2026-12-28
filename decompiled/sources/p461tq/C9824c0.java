package p461tq;

import com.sec.spac.core.infra.transparency.consistency.tlog.PendingCheckpointBinding;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p302m4.C7149a;
import p302m4.C7154f;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: tq.c0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9824c0 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ String f40297H;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f40298e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f40299f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C7154f f40300s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9824c0(C7154f c7154f, String str, Continuation continuation, int i11) {
        super(2, continuation);
        this.f40298e = i11;
        this.f40300s = c7154f;
        this.f40297H = str;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f40298e) {
            case 0:
                C9824c0 c9824c0 = new C9824c0(this.f40300s, this.f40297H, continuation, 0);
                c9824c0.f40299f = obj;
                return c9824c0;
            case 1:
                C9824c0 c9824c1 = new C9824c0(this.f40300s, this.f40297H, continuation, 1);
                c9824c1.f40299f = obj;
                return c9824c1;
            case 2:
                C9824c0 c9824c2 = new C9824c0(this.f40300s, this.f40297H, continuation, 2);
                c9824c2.f40299f = obj;
                return c9824c2;
            case 3:
                C9824c0 c9824c3 = new C9824c0(this.f40300s, this.f40297H, continuation, 3);
                c9824c3.f40299f = obj;
                return c9824c3;
            default:
                C9824c0 c9824c4 = new C9824c0(this.f40300s, this.f40297H, continuation, 4);
                c9824c4.f40299f = obj;
                return c9824c4;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C7149a c7149a = (C7149a) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f40298e) {
            case 0:
                C9824c0 c9824c0 = (C9824c0) create(c7149a, continuation);
                Unit unit = Unit.f28134a;
                c9824c0.invokeSuspend(unit);
                return unit;
            case 1:
                C9824c0 c9824c1 = (C9824c0) create(c7149a, continuation);
                Unit unit2 = Unit.f28134a;
                c9824c1.invokeSuspend(unit2);
                return unit2;
            case 2:
                C9824c0 c9824c2 = (C9824c0) create(c7149a, continuation);
                Unit unit3 = Unit.f28134a;
                c9824c2.invokeSuspend(unit3);
                return unit3;
            case 3:
                C9824c0 c9824c3 = (C9824c0) create(c7149a, continuation);
                Unit unit4 = Unit.f28134a;
                c9824c3.invokeSuspend(unit4);
                return unit4;
            default:
                C9824c0 c9824c4 = (C9824c0) create(c7149a, continuation);
                Unit unit5 = Unit.f28134a;
                c9824c4.invokeSuspend(unit5);
                return unit5;
        }
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        Iterable iterableM19051c;
        int i11 = this.f40298e;
        Unit unit = Unit.f28134a;
        String str = this.f40297H;
        C7154f c7154f = this.f40300s;
        switch (i11) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                C7149a c7149a = (C7149a) this.f40299f;
                String str2 = (String) c7149a.m15494c(c7154f);
                if (str2 != null) {
                    C9833f0 c9833f0 = C9833f0.f40334a;
                    iterableM19051c = C9833f0.m19051c(str2);
                } else {
                    iterableM19051c = C7339v.f30921a;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : iterableM19051c) {
                    if (!AbstractC6405j.m14274b(((PendingCheckpointBinding) obj2).getCheckpointDigest(), str)) {
                        arrayList.add(obj2);
                    }
                }
                if (arrayList.isEmpty()) {
                    c7149a.m15495d(c7154f);
                } else {
                    c7149a.m15497f(c7154f, C9833f0.f40335b.m22577j(arrayList));
                }
                break;
            case 1:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                ((C7149a) this.f40299f).m15496e(c7154f, str);
                break;
            case 2:
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                ((C7149a) this.f40299f).m15496e(c7154f, str);
                break;
            case 3:
                EnumC9174a enumC9174a4 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                ((C7149a) this.f40299f).m15496e(c7154f, str);
                break;
            default:
                EnumC9174a enumC9174a5 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                ((C7149a) this.f40299f).m15496e(c7154f, str);
                break;
        }
        return unit;
    }
}
