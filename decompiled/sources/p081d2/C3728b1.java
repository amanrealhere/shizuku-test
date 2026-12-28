package p081d2;

import android.graphics.Matrix;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import p450t0.C9663o;

/* JADX INFO: renamed from: d2.b1 */
/* JADX INFO: loaded from: classes.dex */
public final class C3728b1 extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: c */
    public static final C3728b1 f19922c;

    /* JADX INFO: renamed from: d */
    public static final C3728b1 f19923d;

    /* JADX INFO: renamed from: e */
    public static final C3728b1 f19924e;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f19925b;

    static {
        int i11 = 2;
        f19922c = new C3728b1(i11, 0);
        f19923d = new C3728b1(i11, 1);
        f19924e = new C3728b1(i11, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3728b1(int i11, int i12) {
        super(i11);
        this.f19925b = i12;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f19925b) {
            case 0:
                C9663o c9663o = (C9663o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c9663o.m18879x()) {
                    c9663o.m18838L();
                }
                break;
            case 1:
                ((C3784p1) obj).f20147a.getMatrix((Matrix) obj2);
                break;
            default:
                ((Matrix) obj2).set(((View) obj).getMatrix());
                break;
        }
        return Unit.f28134a;
    }
}
