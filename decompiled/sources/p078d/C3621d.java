package p078d;

import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: d.d */
/* JADX INFO: loaded from: classes.dex */
public final class C3621d extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: c */
    public static final C3621d f19566c;

    /* JADX INFO: renamed from: d */
    public static final C3621d f19567d;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f19568b;

    static {
        int i11 = 0;
        f19566c = new C3621d(i11, 0);
        f19567d = new C3621d(i11, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3621d(int i11, int i12) {
        super(i11);
        this.f19568b = i12;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f19568b) {
            case 0:
                return UUID.randomUUID().toString();
            default:
                return null;
        }
    }
}
