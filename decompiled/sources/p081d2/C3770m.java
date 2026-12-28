package p081d2;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import p255k1.AbstractC6258e;
import p255k1.C6255b;
import p255k1.C6274u;

/* JADX INFO: renamed from: d2.m */
/* JADX INFO: loaded from: classes.dex */
public final class C3770m extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: c */
    public static final C3770m f20108c;

    /* JADX INFO: renamed from: d */
    public static final C3770m f20109d;

    /* JADX INFO: renamed from: e */
    public static final C3770m f20110e;

    /* JADX INFO: renamed from: f */
    public static final C3770m f20111f;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f20112b;

    static {
        int i11 = 1;
        f20108c = new C3770m(i11, 0);
        f20109d = new C3770m(i11, 1);
        f20110e = new C3770m(i11, 2);
        f20111f = new C3770m(i11, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3770m(int i11) {
        super(1);
        this.f20112b = 6;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f20112b) {
            case 0:
                return Unit.f28134a;
            case 1:
                return Boolean.TRUE;
            case 2:
                return Boolean.FALSE;
            case 3:
                return Boolean.valueOf(AbstractC3763k0.m11090h(obj));
            case 4:
                Boolean boolM14080B = AbstractC6258e.m14080B((C6274u) obj);
                return Boolean.valueOf(boolM14080B != null ? boolM14080B.booleanValue() : true);
            case 5:
                Boolean boolM14080B2 = AbstractC6258e.m14080B((C6274u) obj);
                return Boolean.valueOf(boolM14080B2 != null ? boolM14080B2.booleanValue() : true);
            default:
                Boolean boolM14080B3 = AbstractC6258e.m14080B((C6274u) obj);
                return Boolean.valueOf(boolM14080B3 != null ? boolM14080B3.booleanValue() : false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3770m(int i11, int i12) {
        super(i11);
        this.f20112b = i12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3770m(C6255b c6255b, int i11) {
        super(1);
        this.f20112b = i11;
    }
}
