package p108e0;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import kotlin.jvm.internal.C6412q;
import p003a2.C0024e1;
import p004a3.C0076d;
import p040c0.C1287l;
import p078d.C3619b;
import p206i0.C5547b0;
import p206i0.C5577r;
import p206i0.InterfaceC5571n0;

/* JADX INFO: renamed from: e0.k */
/* JADX INFO: loaded from: classes.dex */
public final class C4123k extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f21101b = 1;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f21102c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f21103d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f21104e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f21105f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4123k(C5547b0 c5547b0, C5577r c5577r, C0024e1 c0024e1, InterfaceC5571n0 interfaceC5571n0) {
        super(1);
        this.f21102c = c5547b0;
        this.f21103d = c5577r;
        this.f21104e = c0024e1;
        this.f21105f = interfaceC5571n0;
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f21101b) {
            case 0:
                C1287l c1287l = (C1287l) obj;
                float fFloatValue = ((Number) c1287l.f5319e.getValue()).floatValue();
                C6412q c6412q = (C6412q) this.f21102c;
                float f11 = fFloatValue - c6412q.f28152a;
                float fMo11559a = ((C4161z0) this.f21104e).mo11559a(f11);
                c6412q.f28152a = ((Number) c1287l.f5319e.getValue()).floatValue();
                ((C6412q) this.f21103d).f28152a = ((Number) c1287l.f5315a.f5394b.invoke(c1287l.f5320f)).floatValue();
                if (Math.abs(f11 - fMo11559a) > 0.5f) {
                    c1287l.f5323i.setValue(Boolean.FALSE);
                    c1287l.f5318d.invoke();
                }
                ((C4129m) this.f21105f).getClass();
                return Unit.f28134a;
            default:
                C5547b0 c5547b0 = (C5547b0) this.f21102c;
                c5547b0.f25433c = new C0076d((C5577r) this.f21103d, (C0024e1) this.f21104e, (InterfaceC5571n0) this.f21105f, 20);
                return new C3619b(3, c5547b0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4123k(C6412q c6412q, C4161z0 c4161z0, C6412q c6412q2, C4129m c4129m) {
        super(1);
        this.f21102c = c6412q;
        this.f21104e = c4161z0;
        this.f21103d = c6412q2;
        this.f21105f = c4129m;
    }
}
