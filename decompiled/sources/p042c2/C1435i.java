package p042c2;

import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: c2.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1435i extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: c */
    public static final C1435i f5782c;

    /* JADX INFO: renamed from: d */
    public static final C1435i f5783d;

    /* JADX INFO: renamed from: e */
    public static final C1435i f5784e;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f5785b;

    static {
        int i11 = 0;
        f5782c = new C1435i(i11, 0);
        f5783d = new C1435i(i11, 1);
        f5784e = new C1435i(i11, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1435i(int i11, int i12) {
        super(i11);
        this.f5785b = i12;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f5785b) {
            case 0:
                return new C1433h0(2);
            case 1:
                return new LinkedHashMap();
            default:
                return new C1433h0(3);
        }
    }
}
