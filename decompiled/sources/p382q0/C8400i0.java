package p382q0;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import p450t0.C9663o;

/* JADX INFO: renamed from: q0.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class C8400i0 extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: c */
    public static final C8400i0 f35617c;

    /* JADX INFO: renamed from: d */
    public static final C8400i0 f35618d;

    /* JADX INFO: renamed from: e */
    public static final C8400i0 f35619e;

    /* JADX INFO: renamed from: f */
    public static final C8400i0 f35620f;

    /* JADX INFO: renamed from: s */
    public static final C8400i0 f35621s;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f35622b;

    static {
        int i11 = 2;
        f35617c = new C8400i0(i11, 0);
        f35618d = new C8400i0(i11, 1);
        f35619e = new C8400i0(i11, 2);
        f35620f = new C8400i0(i11, 3);
        f35621s = new C8400i0(i11, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8400i0(int i11, int i12) {
        super(i11);
        this.f35622b = i12;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f35622b) {
            case 0:
                C9663o c9663o = (C9663o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c9663o.m18879x()) {
                    c9663o.m18838L();
                }
                break;
            case 1:
                C9663o c9663o2 = (C9663o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c9663o2.m18879x()) {
                    c9663o2.m18838L();
                }
                break;
            case 2:
                C9663o c9663o3 = (C9663o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c9663o3.m18879x()) {
                    c9663o3.m18838L();
                }
                break;
            case 3:
                C9663o c9663o4 = (C9663o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c9663o4.m18879x()) {
                    c9663o4.m18838L();
                }
                break;
            default:
                C9663o c9663o5 = (C9663o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c9663o5.m18879x()) {
                    c9663o5.m18838L();
                }
                break;
        }
        return Unit.f28134a;
    }
}
