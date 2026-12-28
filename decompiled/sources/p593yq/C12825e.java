package p593yq;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p035bp.C1187d;
import p403qr.C8642l;
import p522w9.AbstractC11267qe;
import p559xq.C12077q;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: yq.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C12825e extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f47426e;

    /* JADX INFO: renamed from: f */
    public int f47427f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C1187d f47428s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C12825e(C1187d c1187d, Continuation continuation, int i11) {
        super(2, continuation);
        this.f47426e = i11;
        this.f47428s = c1187d;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f47426e) {
            case 0:
                return new C12825e(this.f47428s, continuation, 0);
            case 1:
                return new C12825e(this.f47428s, continuation, 1);
            case 2:
                return new C12825e(this.f47428s, continuation, 2);
            default:
                return new C12825e(this.f47428s, continuation, 3);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f47426e) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((C12825e) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        int i11 = this.f47426e;
        C12822b c12822b = C12822b.f47419a;
        Unit unit = Unit.f28134a;
        C1187d c1187d = this.f47428s;
        switch (i11) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f47427f;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return unit;
                }
                AbstractC11267qe.m20542b(obj);
                C12832l c12832l = C12832l.f47463a;
                this.f47427f = 1;
                return C12832l.m22320m(c1187d, this) == enumC9174a ? enumC9174a : unit;
            case 1:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i13 = this.f47427f;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return unit;
                }
                AbstractC11267qe.m20542b(obj);
                C12077q c12077q = C12832l.f47468f;
                if (c12077q == null) {
                    AbstractC6405j.m14283k("userManager");
                    throw null;
                }
                C8642l c8642l = C12832l.f47487y;
                if (c8642l != null) {
                    this.f47427f = 1;
                    return c12822b.m22307a(c12077q, c8642l, c1187d, this) == enumC9174a2 ? enumC9174a2 : unit;
                }
                AbstractC6405j.m14283k("attestationLocalDataSource");
                throw null;
            case 2:
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                int i14 = this.f47427f;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return unit;
                }
                AbstractC11267qe.m20542b(obj);
                C12077q c12077q2 = C12832l.f47468f;
                if (c12077q2 == null) {
                    AbstractC6405j.m14283k("userManager");
                    throw null;
                }
                String str = c1187d.f5050b;
                this.f47427f = 1;
                return c12077q2.m21510b(str, this) == enumC9174a3 ? enumC9174a3 : unit;
            default:
                EnumC9174a enumC9174a4 = EnumC9174a.COROUTINE_SUSPENDED;
                int i15 = this.f47427f;
                if (i15 != 0) {
                    if (i15 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return unit;
                }
                AbstractC11267qe.m20542b(obj);
                C12077q c12077q3 = C12832l.f47468f;
                if (c12077q3 == null) {
                    AbstractC6405j.m14283k("userManager");
                    throw null;
                }
                C8642l c8642l2 = C12832l.f47487y;
                if (c8642l2 != null) {
                    this.f47427f = 1;
                    return c12822b.m22307a(c12077q3, c8642l2, c1187d, this) == enumC9174a4 ? enumC9174a4 : unit;
                }
                AbstractC6405j.m14283k("attestationLocalDataSource");
                throw null;
        }
    }
}
