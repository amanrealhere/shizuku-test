package p163g0;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: g0.k */
/* JADX INFO: loaded from: classes.dex */
public final class C4965k extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: c */
    public static final C4965k f23496c;

    /* JADX INFO: renamed from: d */
    public static final C4965k f23497d;

    /* JADX INFO: renamed from: e */
    public static final C4965k f23498e;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f23499b;

    static {
        int i11 = 1;
        f23496c = new C4965k(i11, 0);
        f23497d = new C4965k(i11, 1);
        f23498e = new C4965k(i11, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4965k(int i11, int i12) {
        super(i11);
        this.f23499b = i12;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f23499b) {
            case 0:
                return Unit.f28134a;
            case 1:
                return Unit.f28134a;
            case 2:
                return Unit.f28134a;
            case 3:
                throw AbstractC0073a.m154f(obj);
            case 4:
                throw AbstractC0073a.m154f(obj);
            case 5:
                throw AbstractC0073a.m154f(obj);
            default:
                throw AbstractC0073a.m154f(obj);
        }
    }
}
