package p465u0;

import androidx.datastore.preferences.protobuf.C0371k;
import com.samsung.android.sdk.scs.p071ai.core.SteNameEntity;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import p004a3.C0076d;
import p008a7.C0138j0;
import p042c2.C1433h0;
import p450t0.C9625c;
import p450t0.C9641g1;
import p450t0.C9659m1;
import p450t0.C9674r1;

/* JADX INFO: renamed from: u0.m */
/* JADX INFO: loaded from: classes.dex */
public final class C9979m extends AbstractC9968c0 {

    /* JADX INFO: renamed from: d */
    public static final C9979m f40854d;

    /* JADX INFO: renamed from: e */
    public static final C9979m f40855e;

    /* JADX INFO: renamed from: f */
    public static final C9979m f40856f;

    /* JADX INFO: renamed from: g */
    public static final C9979m f40857g;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f40858c;

    static {
        int i11 = 1;
        f40854d = new C9979m(i11, 2, 0);
        int i12 = 1;
        f40855e = new C9979m(i12, i12, 1);
        f40856f = new C9979m(i11, 2, 2);
        int i13 = 1;
        f40857g = new C9979m(i13, i13, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9979m(int i11, int i12, int i13) {
        super(i11, i12);
        this.f40858c = i13;
    }

    @Override // p465u0.AbstractC9968c0
    /* JADX INFO: renamed from: a */
    public final void mo19249a(C0371k c0371k, C0076d c0076d, C9674r1 c9674r1, C0138j0 c0138j0) throws NoSuchMethodException, ClassNotFoundException {
        int iM18917c;
        int iM18928o;
        switch (this.f40858c) {
            case 0:
                Object objInvoke = ((Function0) c0371k.m1062e(0)).invoke();
                C9625c c9625c = (C9625c) c0371k.m1062e(1);
                c0371k.m1060d(0);
                c9625c.getClass();
                c9674r1.m18914L(c9674r1.m18917c(c9625c), objInvoke);
                c0076d.getClass();
                c0076d.m220n(objInvoke);
                break;
            case 1:
                C9625c c9625c2 = (C9625c) c0371k.m1062e(0);
                int iM1060d = c0371k.m1060d(0);
                c0076d.m206M();
                c9625c2.getClass();
                Object objM18936w = c9674r1.m18936w(c9674r1.m18917c(c9625c2));
                c0076d.getClass();
                ((C1433h0) c0076d.f180d).m3189y(iM1060d, (C1433h0) objM18936w);
                break;
            case 2:
                Object objM1062e = c0371k.m1062e(0);
                C9625c c9625c3 = (C9625c) c0371k.m1062e(1);
                int iM1060d2 = c0371k.m1060d(0);
                if (objM1062e instanceof C9659m1) {
                    ((ArrayList) c0138j0.f390g).add(((C9659m1) objM1062e).f39867a);
                }
                int iM18917c2 = c9674r1.m18917c(c9625c3);
                int iM18921g = c9674r1.m18921g(c9674r1.m18908F(iM18917c2, iM1060d2));
                Object[] objArr = c9674r1.f39956c;
                Object obj = objArr[iM18921g];
                objArr[iM18921g] = objM1062e;
                if (obj instanceof C9659m1) {
                    int iM18928o2 = c9674r1.m18928o() - c9674r1.m18908F(iM18917c2, iM1060d2);
                    C9659m1 c9659m1 = (C9659m1) obj;
                    C9625c c9625c4 = c9659m1.f39868b;
                    if (c9625c4 == null || !c9625c4.m18741a()) {
                        iM18917c = -1;
                        iM18928o = -1;
                    } else {
                        iM18917c = c9674r1.m18917c(c9625c4);
                        iM18928o = c9674r1.m18928o() - c9674r1.m18920f(c9674r1.m18929p(c9674r1.m18930q(iM18917c) + iM18917c), c9674r1.f39955b);
                    }
                    c0138j0.m367i(c9659m1.f39867a, iM18928o2, iM18917c, iM18928o);
                } else if (obj instanceof C9641g1) {
                    ((C9641g1) obj).m18792d();
                }
                break;
            default:
                Object objM1062e2 = c0371k.m1062e(0);
                int iM1060d3 = c0371k.m1060d(0);
                if (objM1062e2 instanceof C9659m1) {
                    ((ArrayList) c0138j0.f390g).add(((C9659m1) objM1062e2).f39867a);
                }
                int iM18921g2 = c9674r1.m18921g(c9674r1.m18908F(c9674r1.f39973t, iM1060d3));
                Object[] objArr2 = c9674r1.f39956c;
                Object obj2 = objArr2[iM18921g2];
                objArr2[iM18921g2] = objM1062e2;
                if (obj2 instanceof C9659m1) {
                    c0138j0.m367i(((C9659m1) obj2).f39867a, c9674r1.m18928o() - c9674r1.m18908F(c9674r1.f39973t, iM1060d3), -1, -1);
                } else if (obj2 instanceof C9641g1) {
                    ((C9641g1) obj2).m18792d();
                }
                break;
        }
    }

    @Override // p465u0.AbstractC9968c0
    /* JADX INFO: renamed from: b */
    public final String mo19250b(int i11) {
        switch (this.f40858c) {
            case 0:
                return i11 == 0 ? "insertIndex" : super.mo19250b(i11);
            case 1:
                return i11 == 0 ? "insertIndex" : super.mo19250b(i11);
            case 2:
                return i11 == 0 ? "groupSlotIndex" : super.mo19250b(i11);
            default:
                return i11 == 0 ? "groupSlotIndex" : super.mo19250b(i11);
        }
    }

    @Override // p465u0.AbstractC9968c0
    /* JADX INFO: renamed from: c */
    public final String mo19256c(int i11) {
        switch (this.f40858c) {
            case 0:
                if (i11 == 0) {
                    return "factory";
                }
                return i11 == 1 ? "groupAnchor" : super.mo19256c(i11);
            case 1:
                return i11 == 0 ? "groupAnchor" : super.mo19256c(i11);
            case 2:
                if (i11 == 0) {
                    return "value";
                }
                return i11 == 1 ? SteNameEntity.KEY_ANCHOR : super.mo19256c(i11);
            default:
                return i11 == 0 ? "value" : super.mo19256c(i11);
        }
    }
}
