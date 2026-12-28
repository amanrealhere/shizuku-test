package p255k1;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: k1.j */
/* JADX INFO: loaded from: classes.dex */
public final class C6263j extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: c */
    public static final C6263j f27715c;

    /* JADX INFO: renamed from: d */
    public static final C6263j f27716d;

    /* JADX INFO: renamed from: e */
    public static final C6263j f27717e;

    /* JADX INFO: renamed from: f */
    public static final C6263j f27718f;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f27719b;

    static {
        int i11 = 1;
        f27715c = new C6263j(i11, 0);
        f27716d = new C6263j(i11, 1);
        f27717e = new C6263j(i11, 2);
        f27718f = new C6263j(i11, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6263j(int i11, int i12) {
        super(i11);
        this.f27719b = i12;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f27719b) {
            case 0:
                ((InterfaceC6264k) obj).mo3141b(false);
                return Unit.f28134a;
            case 1:
                int i11 = ((C6255b) obj).f27702a;
                return C6269p.f27732b;
            case 2:
                int i12 = ((C6255b) obj).f27702a;
                return C6269p.f27732b;
            default:
                Boolean boolM14080B = AbstractC6258e.m14080B((C6274u) obj);
                return Boolean.valueOf(boolM14080B != null ? boolM14080B.booleanValue() : false);
        }
    }
}
