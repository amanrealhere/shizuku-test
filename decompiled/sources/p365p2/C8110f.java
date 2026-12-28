package p365p2;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: p2.f */
/* JADX INFO: loaded from: classes.dex */
public final class C8110f extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: c */
    public static final C8110f f34296c;

    /* JADX INFO: renamed from: d */
    public static final C8110f f34297d;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f34298b;

    static {
        int i11 = 1;
        f34296c = new C8110f(i11, 0);
        f34297d = new C8110f(i11, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8110f(int i11, int i12) {
        super(i11);
        this.f34298b = i12;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        switch (this.f34298b) {
            case 0:
                return Unit.f28134a;
            default:
                throw null;
        }
    }
}
