package p081d2;

import java.util.Comparator;
import kotlin.Pair;
import p208i2.C5616m;
import p274l1.C6519d;

/* JADX INFO: renamed from: d2.y */
/* JADX INFO: loaded from: classes.dex */
public final class C3815y implements Comparator {

    /* JADX INFO: renamed from: b */
    public static final C3815y f20297b = new C3815y(0);

    /* JADX INFO: renamed from: c */
    public static final C3815y f20298c = new C3815y(1);

    /* JADX INFO: renamed from: d */
    public static final C3815y f20299d = new C3815y(2);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20300a;

    public /* synthetic */ C3815y(int i11) {
        this.f20300a = i11;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f20300a) {
            case 0:
                C6519d c6519dM13130f = ((C5616m) obj).m13130f();
                C6519d c6519dM13130f2 = ((C5616m) obj2).m13130f();
                int iCompare = Float.compare(c6519dM13130f.f28598a, c6519dM13130f2.f28598a);
                if (iCompare != 0) {
                    return iCompare;
                }
                int iCompare2 = Float.compare(c6519dM13130f.f28599b, c6519dM13130f2.f28599b);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                int iCompare3 = Float.compare(c6519dM13130f.f28601d, c6519dM13130f2.f28601d);
                return iCompare3 != 0 ? iCompare3 : Float.compare(c6519dM13130f.f28600c, c6519dM13130f2.f28600c);
            case 1:
                C6519d c6519dM13130f3 = ((C5616m) obj).m13130f();
                C6519d c6519dM13130f4 = ((C5616m) obj2).m13130f();
                int iCompare4 = Float.compare(c6519dM13130f4.f28600c, c6519dM13130f3.f28600c);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                int iCompare5 = Float.compare(c6519dM13130f3.f28599b, c6519dM13130f4.f28599b);
                if (iCompare5 != 0) {
                    return iCompare5;
                }
                int iCompare6 = Float.compare(c6519dM13130f3.f28601d, c6519dM13130f4.f28601d);
                return iCompare6 != 0 ? iCompare6 : Float.compare(c6519dM13130f4.f28598a, c6519dM13130f3.f28598a);
            default:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                int iCompare7 = Float.compare(((C6519d) pair.f28131a).f28599b, ((C6519d) pair2.f28131a).f28599b);
                return iCompare7 != 0 ? iCompare7 : Float.compare(((C6519d) pair.f28131a).f28601d, ((C6519d) pair2.f28131a).f28601d);
        }
    }
}
