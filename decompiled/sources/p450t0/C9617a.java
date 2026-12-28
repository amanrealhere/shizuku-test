package p450t0;

import android.os.Looper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: t0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C9617a extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: c */
    public static final C9617a f39739c;

    /* JADX INFO: renamed from: d */
    public static final C9617a f39740d;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f39741b;

    static {
        int i11 = 0;
        f39739c = new C9617a(i11, 0);
        f39740d = new C9617a(i11, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9617a(int i11, int i12) {
        super(i11);
        this.f39741b = i12;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f39741b) {
            case 0:
                return Looper.getMainLooper() != null ? C9693y.f40013a : C9662n1.f39877a;
            default:
                C9629d.m18779t("Unexpected call to default provider");
                throw null;
        }
    }
}
