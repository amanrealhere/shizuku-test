package p206i0;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import p021ay.AbstractC0878d0;
import p180h0.C5209i;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: i0.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5553e0 extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f25444b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5557g0 f25445c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5553e0(C5557g0 c5557g0, int i11) {
        super(1);
        this.f25444b = i11;
        this.f25445c = c5557g0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f25444b) {
            case 0:
                C5209i c5209i = (C5209i) this.f25445c.f25454Z.invoke();
                int iM12674c = c5209i.m12674c();
                int i11 = 0;
                while (i11 < iM12674c) {
                    if (c5209i.m12675d(i11).equals(obj)) {
                        return Integer.valueOf(i11);
                    }
                    i11++;
                }
                i11 = -1;
                return Integer.valueOf(i11);
            default:
                int iIntValue = ((Number) obj).intValue();
                C5557g0 c5557g0 = this.f25445c;
                C5209i c5209i2 = (C5209i) c5557g0.f25454Z.invoke();
                if (iIntValue >= 0 && iIntValue < c5209i2.m12674c()) {
                    AbstractC0878d0.m2345C(c5557g0.m11933j0(), null, null, new C5555f0(c5557g0, iIntValue, null, 0), 3);
                    return Boolean.TRUE;
                }
                StringBuilder sbM19444j = AbstractC10177l0.m19444j(iIntValue, "Can't scroll to index ", ", it is out of bounds [0, ");
                sbM19444j.append(c5209i2.m12674c());
                sbM19444j.append(')');
                throw new IllegalArgumentException(sbM19444j.toString().toString());
        }
    }
}
