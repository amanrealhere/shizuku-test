package p255k1;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: k1.g */
/* JADX INFO: loaded from: classes.dex */
public final class C6260g extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: c */
    public static final C6260g f27711c;

    /* JADX INFO: renamed from: d */
    public static final C6260g f27712d;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f27713b;

    static {
        int i11 = 0;
        f27711c = new C6260g(i11, 0);
        f27712d = new C6260g(i11, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6260g(int i11, int i12) {
        super(i11);
        this.f27713b = i12;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        switch (this.f27713b) {
            case 0:
                return Boolean.FALSE;
            default:
                return Unit.f28134a;
        }
    }
}
