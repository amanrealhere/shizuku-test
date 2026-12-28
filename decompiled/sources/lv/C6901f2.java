package lv;

import kotlin.jvm.functions.Function0;
import p358ov.AbstractC8047q;
import p566xx.AbstractC12172v;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: lv.f2 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6901f2 implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29912a;

    /* JADX INFO: renamed from: b */
    public final String f29913b;

    public /* synthetic */ C6901f2(String str, int i11) {
        this.f29912a = i11;
        this.f29913b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f29912a) {
            case 0:
                String strM17550k = AbstractC8471a.m17550k(new StringBuilder(), AbstractC8047q.f34101n.f41884a.f41887a, '.');
                if (!AbstractC12172v.m21694o(this.f29913b, strM17550k, false)) {
                    strM17550k = null;
                }
                return strM17550k == null ? "" : strM17550k;
            default:
                String strM17550k2 = AbstractC8471a.m17550k(new StringBuilder(), AbstractC8047q.f34099l.f41884a.f41887a, '.');
                if (!AbstractC12172v.m21694o(this.f29913b, strM17550k2, false)) {
                    strM17550k2 = null;
                }
                return strM17550k2 == null ? "" : strM17550k2;
        }
    }
}
