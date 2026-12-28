package p079d0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: d0.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3660n0 extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: c */
    public static final C3660n0 f19698c;

    /* JADX INFO: renamed from: d */
    public static final C3660n0 f19699d;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f19700b;

    static {
        int i11 = 0;
        f19698c = new C3660n0(i11, 0);
        f19699d = new C3660n0(i11, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3660n0(int i11, int i12) {
        super(i11);
        this.f19700b = i12;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f19700b) {
            case 0:
                return C3677w.f19759a;
            case 1:
                return new C3680x0();
            default:
                return new C3642f1(0);
        }
    }
}
