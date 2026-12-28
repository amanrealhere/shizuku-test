package p042c2;

import java.util.Comparator;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: c2.p1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1458p1 implements Comparator {

    /* JADX INFO: renamed from: b */
    public static final C1458p1 f5866b = new C1458p1(0);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5867a;

    public /* synthetic */ C1458p1(int i11) {
        this.f5867a = i11;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f5867a) {
            case 0:
                C1433h0 c1433h0 = (C1433h0) obj;
                C1433h0 c1433h1 = (C1433h0) obj2;
                int iM14279g = AbstractC6405j.m14279g(c1433h1.f5743M, c1433h0.f5743M);
                return iM14279g != 0 ? iM14279g : AbstractC6405j.m14279g(c1433h0.hashCode(), c1433h1.hashCode());
            default:
                C1433h0 c1433h2 = (C1433h0) obj;
                C1433h0 c1433h3 = (C1433h0) obj2;
                int iM14279g2 = AbstractC6405j.m14279g(c1433h2.f5743M, c1433h3.f5743M);
                return iM14279g2 != 0 ? iM14279g2 : AbstractC6405j.m14279g(c1433h2.hashCode(), c1433h3.hashCode());
        }
    }
}
