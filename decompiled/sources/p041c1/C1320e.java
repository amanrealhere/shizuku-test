package p041c1;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: c1.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1320e extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: c */
    public static final C1320e f5443c;

    /* JADX INFO: renamed from: d */
    public static final C1320e f5444d;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f5445b;

    static {
        int i11 = 1;
        f5443c = new C1320e(i11, 0);
        f5444d = new C1320e(i11, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1320e(int i11, int i12) {
        super(i11);
        this.f5445b = i12;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f5445b) {
            case 0:
                return new C1323h((Map) obj);
            default:
                return obj;
        }
    }
}
