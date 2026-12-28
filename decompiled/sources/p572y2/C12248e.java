package p572y2;

import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: y2.e */
/* JADX INFO: loaded from: classes.dex */
public final class C12248e extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: c */
    public static final C12248e f46454c;

    /* JADX INFO: renamed from: d */
    public static final C12248e f46455d;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f46456b;

    static {
        int i11 = 0;
        f46454c = new C12248e(i11, 0);
        f46455d = new C12248e(i11, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C12248e(int i11, int i12) {
        super(i11);
        this.f46456b = i12;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f46456b) {
            case 0:
                return UUID.randomUUID();
            default:
                return "DEFAULT_TEST_TAG";
        }
    }
}
