package p403qr;

import ac.AbstractC0220f;
import java.util.ArrayList;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: qr.s0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8664s0 {

    /* JADX INFO: renamed from: a */
    public final String f36440a;

    /* JADX INFO: renamed from: b */
    public final AbstractC0220f f36441b;

    /* JADX INFO: renamed from: c */
    public final AbstractC0220f f36442c;

    public C8664s0(int i11, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.f36440a = str;
        this.f36441b = AbstractC0220f.m522s(arrayList);
        this.f36442c = AbstractC0220f.m522s(arrayList2);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getName());
        sb2.append("(");
        return AbstractC0073a.m167s(sb2, this.f36440a, ")");
    }
}
