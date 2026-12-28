package p180h0;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: h0.o */
/* JADX INFO: loaded from: classes.dex */
public final class C5215o extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: c */
    public static final C5215o f24341c;

    /* JADX INFO: renamed from: d */
    public static final C5215o f24342d;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f24343b;

    static {
        int i11 = 1;
        f24341c = new C5215o(i11, 0);
        f24342d = new C5215o(i11, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5215o(int i11, int i12) {
        super(i11);
        this.f24343b = i12;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f24343b) {
            case 0:
                return Unit.f28134a;
            default:
                List list = (List) obj;
                return new C5222v(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
        }
    }
}
