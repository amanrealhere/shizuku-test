package p332o0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: o0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C7712a extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: c */
    public static final C7712a f32213c;

    /* JADX INFO: renamed from: d */
    public static final C7712a f32214d;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f32215b;

    static {
        int i11 = 0;
        f32213c = new C7712a(i11, 0);
        f32214d = new C7712a(i11, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7712a(int i11, int i12) {
        super(i11);
        this.f32215b = i12;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f32215b) {
            case 0:
                return null;
            default:
                return AbstractC7715d.f32220b;
        }
    }
}
