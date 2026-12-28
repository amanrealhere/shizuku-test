package p182h2;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import p494v2.C10647h;

/* JADX INFO: renamed from: h2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C5275b extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: c */
    public static final C5275b f24494c;

    /* JADX INFO: renamed from: d */
    public static final C5275b f24495d;

    /* JADX INFO: renamed from: e */
    public static final C5275b f24496e;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f24497b;

    static {
        int i11 = 1;
        f24494c = new C5275b(i11, 0);
        f24495d = new C5275b(i11, 1);
        f24496e = new C5275b(i11, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5275b(int i11, int i12) {
        super(i11);
        this.f24497b = i12;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f24497b) {
            case 0:
                ((Number) obj).longValue();
                return Unit.f28134a;
            case 1:
                return Integer.valueOf(((C5283j) obj).f24514b);
            default:
                C10647h c10647h = ((C5283j) obj).f24515c;
                return Integer.valueOf(c10647h.f42527d - c10647h.f42525b);
        }
    }
}
