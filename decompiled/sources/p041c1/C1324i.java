package p041c1;

import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: c1.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1324i extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: c */
    public static final C1324i f5456c;

    /* JADX INFO: renamed from: d */
    public static final C1324i f5457d;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f5458b;

    static {
        int i11 = 0;
        f5456c = new C1324i(i11, 0);
        f5457d = new C1324i(i11, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1324i(int i11, int i12) {
        super(i11);
        this.f5458b = i12;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f5458b) {
            case 0:
                return new C1323h(new LinkedHashMap());
            default:
                return null;
        }
    }
}
