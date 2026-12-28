package p003a2;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: a2.t0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0057t0 extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: c */
    public static final C0057t0 f111c;

    /* JADX INFO: renamed from: d */
    public static final C0057t0 f112d;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f113b;

    static {
        int i11 = 1;
        f111c = new C0057t0(i11, 0);
        f112d = new C0057t0(i11, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0057t0(int i11, int i12) {
        super(i11);
        this.f113b = i12;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.f113b) {
            case 0:
                break;
            default:
                break;
        }
        return Unit.f28134a;
    }
}
