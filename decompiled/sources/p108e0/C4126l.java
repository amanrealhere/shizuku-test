package p108e0;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C6412q;
import kotlinx.coroutines.CoroutineScope;
import p040c0.AbstractC1273e;
import p040c0.AbstractC1306u0;
import p040c0.C1291n;
import p040c0.C1293o;
import p040c0.C1304t0;
import p040c0.C1309w;
import p040c0.C1311x;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: e0.l */
/* JADX INFO: loaded from: classes.dex */
public final class C4126l extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ float f21112H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C4129m f21113L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C4161z0 f21114M;

    /* JADX INFO: renamed from: e */
    public C6412q f21115e;

    /* JADX INFO: renamed from: f */
    public C1291n f21116f;

    /* JADX INFO: renamed from: s */
    public int f21117s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4126l(float f11, C4129m c4129m, C4161z0 c4161z0, Continuation continuation) {
        super(2, continuation);
        this.f21112H = f11;
        this.f21113L = c4129m;
        this.f21114M = c4161z0;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4126l(this.f21112H, this.f21113L, this.f21114M, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C4126l) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        float f11;
        C6412q c6412q;
        C1291n c1291n;
        Object obj2 = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f21117s;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            f11 = this.f21112H;
            if (Math.abs(f11) > 1.0f) {
                C6412q c6412q2 = new C6412q();
                c6412q2.f28152a = f11;
                C6412q c6412q3 = new C6412q();
                C1304t0 c1304t0 = AbstractC1306u0.f5397a;
                C1291n c1291n2 = new C1291n(c1304t0, Float.valueOf(0.0f), new C1293o(f11), Long.MIN_VALUE, Long.MIN_VALUE, false);
                try {
                    C4129m c4129m = this.f21113L;
                    C1311x c1311x = c4129m.f21132a;
                    C4123k c4123k = new C4123k(c6412q3, this.f21114M, c6412q2, c4129m);
                    this.f21115e = c6412q2;
                    this.f21116f = c1291n2;
                    this.f21117s = 1;
                    Object objM3004b = AbstractC1273e.m3004b(c1291n2, new C1309w(c1311x, c1304t0, c1291n2.f5333b.getValue(), c1291n2.f5334c), Long.MIN_VALUE, c4123k, this);
                    if (objM3004b != obj2) {
                        objM3004b = Unit.f28134a;
                    }
                    if (objM3004b == obj2) {
                        return obj2;
                    }
                    c6412q = c6412q2;
                    f11 = c6412q.f28152a;
                } catch (CancellationException unused) {
                    c6412q = c6412q2;
                    c1291n = c1291n2;
                    c6412q.f28152a = ((Number) c1291n.f5332a.f5394b.invoke(c1291n.f5334c)).floatValue();
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c1291n = this.f21116f;
            c6412q = this.f21115e;
            try {
                AbstractC11267qe.m20542b(obj);
            } catch (CancellationException unused2) {
                c6412q.f28152a = ((Number) c1291n.f5332a.f5394b.invoke(c1291n.f5334c)).floatValue();
            }
            f11 = c6412q.f28152a;
        }
        return new Float(f11);
    }
}
