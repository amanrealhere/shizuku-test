package p180h0;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import p004a3.C0076d;
import p080d1.AbstractC3702h;
import p080d1.AbstractC3715u;
import p206i0.AbstractC5549c0;
import p206i0.C5547b0;
import p206i0.C5567l0;
import p206i0.C5585z;

/* JADX INFO: renamed from: h0.r */
/* JADX INFO: loaded from: classes.dex */
public final class C5218r extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f24376b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5218r(C5222v c5222v, int i11) {
        super(1);
        this.f24376b = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C5585z c5585z = (C5585z) obj;
        AbstractC3702h abstractC3702hM10991c = AbstractC3715u.m10991c();
        AbstractC3715u.m10994f(abstractC3702hM10991c, AbstractC3715u.m10992d(abstractC3702hM10991c), abstractC3702hM10991c != null ? abstractC3702hM10991c.mo10929f() : null);
        for (int i11 = 0; i11 < 2; i11++) {
            int i12 = this.f24376b + i11;
            c5585z.getClass();
            long j11 = AbstractC5549c0.f25438a;
            C5547b0 c5547b0 = c5585z.f25535b;
            C0076d c0076d = c5547b0.f25433c;
            if (c0076d != null) {
                c5585z.f25534a.add(new C5567l0(c0076d, i12, j11, c5547b0.f25432b));
            }
        }
        return Unit.f28134a;
    }
}
