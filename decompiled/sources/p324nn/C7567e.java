package p324nn;

import java.util.HashSet;
import java.util.function.Supplier;
import mn.AbstractC7286a;
import p014aj.C0265c;
import p334o2.C7783n;
import p482un.C10388e;

/* JADX INFO: renamed from: nn.e */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C7567e implements Supplier {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f31665a;

    public /* synthetic */ C7567e(int i11) {
        this.f31665a = i11;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        C7568f c7568f;
        switch (this.f31665a) {
            case 0:
                return "[SCSPSDK]";
            case 1:
                try {
                    c7568f = new C7568f(AbstractC7286a.m15613a().getPackageManager().getPackageInfo(AbstractC7286a.m15613a().getPackageName(), 0).versionName);
                    break;
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    c7568f = new C7568f("NONE", AbstractC7563a.m16099a(th2));
                }
                return (String) c7568f.f31666d;
            case 2:
                return new HashSet();
            case 3:
                return new C0265c(10);
            case 4:
                C7783n c7783n = C10388e.f41609f;
                return "contentEncoding GZIP";
            case 5:
                C7783n c7783n2 = C10388e.f41609f;
                return "contentEncoding BR";
            case 6:
                C7783n c7783n3 = C10388e.f41609f;
                return "contentEncoding else";
            case 7:
                return "contentEncoding GZIP";
            default:
                return "contentEncoding BR";
        }
    }
}
