package p482un;

import java.util.HashMap;
import java.util.function.Supplier;
import tn.C9811b;

/* JADX INFO: renamed from: un.c */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10386c implements Supplier {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41606a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ HashMap f41607b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9811b f41608c;

    public /* synthetic */ C10386c(HashMap map, C9811b c9811b, int i11) {
        this.f41606a = i11;
        this.f41607b = map;
        this.f41608c = c9811b;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f41606a) {
            case 0:
                StringBuilder sb2 = new StringBuilder();
                HashMap map = this.f41607b;
                for (String str : map.keySet()) {
                    sb2.append(str);
                    sb2.append(':');
                    sb2.append((String) map.get(str));
                    sb2.append(',');
                }
                int length = sb2.length();
                C9811b c9811b = this.f41608c;
                if (length <= 0) {
                    return "[" + c9811b.f40258d + "][" + c9811b.hashCode() + "][ header - NONE]";
                }
                return "[" + c9811b.f40258d + "][" + c9811b.hashCode() + "][ header - " + sb2.substring(0, sb2.length() - 1) + " ]";
            default:
                StringBuilder sb3 = new StringBuilder();
                HashMap map2 = this.f41607b;
                for (String str2 : map2.keySet()) {
                    sb3.append(str2);
                    sb3.append(':');
                    sb3.append((String) map2.get(str2));
                    sb3.append(',');
                }
                int length2 = sb3.length();
                C9811b c9811b2 = this.f41608c;
                if (length2 <= 0) {
                    return "[" + c9811b2.f40258d + "][" + c9811b2.hashCode() + "][ header - NONE]";
                }
                return "[" + c9811b2.f40258d + "][" + c9811b2.hashCode() + "][ header - " + sb3.substring(0, sb3.length() - 1) + " ]";
        }
    }
}
