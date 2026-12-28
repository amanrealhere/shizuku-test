package p382q0;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import p200hv.C5475d;
import p274l1.C6518c;
import p450t0.C9688w0;
import p494v2.C10648i;
import p522w9.AbstractC11346v1;

/* JADX INFO: renamed from: q0.e2 */
/* JADX INFO: loaded from: classes.dex */
public final class C8386e2 extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f35552b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C8418m2 f35553c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8386e2(C8418m2 c8418m2, int i11) {
        super(1);
        this.f35552b = i11;
        this.f35553c = c8418m2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws NoSuchMethodException, ClassNotFoundException {
        boolean z9;
        switch (this.f35552b) {
            case 0:
                this.f35553c.f35704h.m18964g((int) (((C10648i) obj).f42528a >> 32));
                return Unit.f28134a;
            case 1:
                float fFloatValue = ((Number) obj).floatValue();
                C8418m2 c8418m2 = this.f35553c;
                C5475d c5475d = c8418m2.f35697a;
                float fM20595b = AbstractC11346v1.m20595b(fFloatValue, c5475d.f25220a, c5475d.f25221b);
                C9688w0 c9688w0 = c8418m2.f35698b;
                if (fM20595b == c9688w0.m18963d()) {
                    z9 = false;
                } else {
                    if (fM20595b != c9688w0.m18963d()) {
                        Function1 function1 = c8418m2.f35699c;
                        if (function1 != null) {
                            function1.invoke(Float.valueOf(fM20595b));
                        } else {
                            c8418m2.m17513c(fM20595b);
                        }
                    }
                    z9 = true;
                }
                return Boolean.valueOf(z9);
            default:
                long j11 = ((C6518c) obj).f28596a;
                C8418m2 c8418m3 = this.f35553c;
                c8418m3.m17511a(0.0f);
                c8418m3.f35706j.invoke();
                return Unit.f28134a;
        }
    }
}
