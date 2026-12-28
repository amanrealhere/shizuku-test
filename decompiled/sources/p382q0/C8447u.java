package p382q0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p040c0.C1271d;
import p040c0.C1302s0;
import p134f0.C4455b;
import p134f0.C4457d;
import p134f0.C4459f;
import p134f0.C4464k;
import p134f0.InterfaceC4461h;
import p412r0.AbstractC8815e;
import p494v2.C10644e;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: q0.u */
/* JADX INFO: loaded from: classes.dex */
public final class C8447u extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ boolean f35834H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C8451v f35835L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ InterfaceC4461h f35836M;

    /* JADX INFO: renamed from: e */
    public int f35837e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C1271d f35838f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ float f35839s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8447u(C1271d c1271d, float f11, boolean z9, C8451v c8451v, InterfaceC4461h interfaceC4461h, Continuation continuation) {
        super(2, continuation);
        this.f35838f = c1271d;
        this.f35839s = f11;
        this.f35834H = z9;
        this.f35835L = c8451v;
        this.f35836M = interfaceC4461h;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C8447u(this.f35838f, this.f35839s, this.f35834H, this.f35835L, this.f35836M, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C8447u) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d5 A[RETURN] */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        Object c4457d;
        Object objM3002e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f35837e;
        Unit unit = Unit.f28134a;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            C1271d c1271d = this.f35838f;
            float f11 = ((C10644e) c1271d.f5273e.getValue()).f42520a;
            float f12 = this.f35839s;
            if (!C10644e.m19969a(f11, f12)) {
                if (this.f35834H) {
                    float f13 = ((C10644e) c1271d.f5273e.getValue()).f42520a;
                    C8451v c8451v = this.f35835L;
                    C1302s0 c1302s0 = null;
                    if (C10644e.m19969a(f13, c8451v.f35854b)) {
                        c4457d = new C4464k(0L);
                    } else if (C10644e.m19969a(f13, c8451v.f35856d)) {
                        c4457d = new C4459f();
                    } else {
                        c4457d = C10644e.m19969a(f13, c8451v.f35855c) ? new C4457d() : null;
                    }
                    this.f35837e = 2;
                    C1302s0 c1302s1 = AbstractC8815e.f36761b;
                    C1302s0 c1302s2 = AbstractC8815e.f36760a;
                    InterfaceC4461h interfaceC4461h = this.f35836M;
                    if (interfaceC4461h != null) {
                        if ((interfaceC4461h instanceof C4464k) || (interfaceC4461h instanceof C4455b) || (interfaceC4461h instanceof C4459f) || (interfaceC4461h instanceof C4457d)) {
                            c1302s0 = c1302s2;
                        }
                    } else if (c4457d != null) {
                        if ((c4457d instanceof C4464k) || (c4457d instanceof C4455b)) {
                            c1302s0 = c1302s1;
                        } else if (c4457d instanceof C4459f) {
                            c1302s0 = AbstractC8815e.f36762c;
                        } else if (c4457d instanceof C4457d) {
                            c1302s0 = c1302s1;
                        }
                    }
                    if (c1302s0 == null ? (objM3002e = c1271d.m3002e(new C10644e(f12), this)) != enumC9174a : (objM3002e = C1271d.m3000c(c1271d, new C10644e(f12), c1302s0, this)) != enumC9174a) {
                        objM3002e = unit;
                    }
                    if (objM3002e == enumC9174a) {
                        return enumC9174a;
                    }
                } else {
                    C10644e c10644e = new C10644e(f12);
                    this.f35837e = 1;
                    if (c1271d.m3002e(c10644e, this) == enumC9174a) {
                        return enumC9174a;
                    }
                }
            }
        } else {
            if (i11 != 1 && i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        return unit;
    }
}
