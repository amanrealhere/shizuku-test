package p378pv;

import kotlin.jvm.internal.AbstractC6405j;
import p489uw.C10470c;
import p489uw.C10473f;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: pv.l */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8284l {

    /* JADX INFO: renamed from: a */
    public final C10470c f34861a;

    /* JADX INFO: renamed from: b */
    public final String f34862b;

    public AbstractC8284l(String str, C10470c packageFqName) {
        AbstractC6405j.m14278f(packageFqName, "packageFqName");
        this.f34861a = packageFqName;
        this.f34862b = str;
    }

    /* JADX INFO: renamed from: a */
    public final C10473f m17374a(int i11) {
        return C10473f.m19773e(this.f34862b + i11);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f34861a);
        sb2.append('.');
        return AbstractC8471a.m17550k(sb2, this.f34862b, 'N');
    }
}
