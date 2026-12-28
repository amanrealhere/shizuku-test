package ls;

import as.C0770b;
import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import np.C7575a1;
import np.C7586e0;
import np.C7608l1;
import p099dq.AbstractC4012c;
import p317n6.AbstractC7491a;
import p334o2.C7783n;
import p428rp.InterfaceC8968c;
import p522w9.AbstractC11267qe;
import p593yq.C12832l;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: ls.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C6840g extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f29786e;

    /* JADX INFO: renamed from: f */
    public int f29787f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f29788s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6840g(int i11, Continuation continuation, int i12) {
        super(i11, continuation);
        this.f29786e = i12;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f29786e) {
            case 0:
                C6840g c6840g = new C6840g(2, continuation, 0);
                c6840g.f29788s = obj;
                return c6840g;
            case 1:
                C6840g c6840g2 = new C6840g(2, continuation, 1);
                c6840g2.f29788s = obj;
                return c6840g2;
            default:
                C6840g c6840g3 = new C6840g(2, continuation, 2);
                c6840g3.f29788s = obj;
                return c6840g3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f29786e) {
            case 0:
                return ((C6840g) create((AbstractC6835b) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 1:
                return ((C6840g) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            default:
                return ((C6840g) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c6, code lost:
    
        if (r12.m16113e(r11) == r11) goto L50;
     */
    @Override // su.AbstractC9527a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objM20541a;
        int i11 = this.f29786e;
        Unit unit = Unit.f28134a;
        switch (i11) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f29787f;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C0770b c0770bMo2303b = ((AbstractC6835b) this.f29788s).mo2303b();
                    this.f29787f = 1;
                    obj = AbstractC7491a.m16034a(c0770bMo2303b, this);
                    if (obj == enumC9174a) {
                        return enumC9174a;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return ((C0770b) obj).m2298e();
            case 1:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i13 = this.f29787f;
                try {
                    if (i13 == 0) {
                        AbstractC11267qe.m20542b(obj);
                        CoroutineScope coroutineScope = (CoroutineScope) this.f29788s;
                        C7586e0 c7586e0 = C12832l.f47479q;
                        if (c7586e0 == null) {
                            AbstractC6405j.m14283k("policyServiceRepository");
                            throw null;
                        }
                        this.f29788s = coroutineScope;
                        this.f29787f = 1;
                        obj = c7586e0.m16115k(this);
                        if (obj != enumC9174a2) {
                        }
                        return enumC9174a2;
                    }
                    if (i13 == 1) {
                        AbstractC11267qe.m20542b(obj);
                    } else {
                        if (i13 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC11267qe.m20542b(obj);
                    }
                    AbstractC4012c.m11453e("SpacRuntime", "Fetched policy after failed local restore");
                    objM20541a = unit;
                    Throwable thM14262a = Result.m14262a(objM20541a);
                    if (thM14262a == null) {
                        return unit;
                    }
                    AbstractC2834b.m8480A("Policy refetch after cold init failed: ", thM14262a.getMessage(), "SpacRuntime", null);
                    return unit;
                    if (((Boolean) obj).booleanValue()) {
                        AbstractC4012c.m11453e("SpacRuntime", "Restored policy endpoints from local database");
                        return unit;
                    }
                    AbstractC4012c.m11454f("SpacRuntime", "No valid local policy to restore after self-initialization", null);
                    C12832l c12832l = C12832l.f47463a;
                    if (!C12832l.m22315h()) {
                        AbstractC4012c.m11454f("SpacRuntime", "Network unavailable; cannot refetch policy for workers", null);
                        return unit;
                    }
                    C7586e0 c7586e1 = C12832l.f47479q;
                    if (c7586e1 == null) {
                        AbstractC6405j.m14283k("policyServiceRepository");
                        throw null;
                    }
                    this.f29788s = null;
                    this.f29787f = 2;
                } catch (Throwable th2) {
                    objM20541a = AbstractC11267qe.m20541a(th2);
                }
                break;
            default:
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                int i14 = this.f29787f;
                try {
                    if (i14 == 0) {
                        AbstractC11267qe.m20542b(obj);
                        AbstractC4012c.m11453e("SpacSdkBootstrapper", "TUF metadata is stale or expired; attempting independent refresh.");
                        C12832l c12832l2 = C12832l.f47463a;
                        C7783n c7783n = C12832l.f47486x;
                        if (c7783n == null) {
                            AbstractC6405j.m14283k("tufUpdateApi");
                            throw null;
                        }
                        this.f29787f = 1;
                        C7608l1 c7608l1 = (C7608l1) ((InterfaceC8968c) c7783n.f32546a);
                        c7608l1.getClass();
                        obj = c7608l1.m16124h(new C7575a1(true, c7608l1, null), null, true, true, this);
                        if (obj == enumC9174a3) {
                            return enumC9174a3;
                        }
                    } else {
                        if (i14 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC11267qe.m20542b(obj);
                    }
                    return unit;
                } catch (Throwable th3) {
                    AbstractC11267qe.m20541a(th3);
                    return unit;
                }
        }
    }
}
