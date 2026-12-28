package p498v7;

import java.util.Arrays;

/* JADX INFO: renamed from: v7.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C10688a0 {

    /* JADX INFO: renamed from: a */
    public final C10703i f42672a;

    /* JADX INFO: renamed from: b */
    public final Throwable f42673b;

    public C10688a0(C10703i c10703i) {
        this.f42672a = c10703i;
        this.f42673b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10688a0)) {
            return false;
        }
        C10688a0 c10688a0 = (C10688a0) obj;
        C10703i c10703i = this.f42672a;
        if (c10703i != null && c10703i.equals(c10688a0.f42672a)) {
            return true;
        }
        Throwable th2 = this.f42673b;
        if (th2 == null || c10688a0.f42673b == null) {
            return false;
        }
        return th2.toString().equals(th2.toString());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f42672a, this.f42673b});
    }

    public C10688a0(Throwable th2) {
        this.f42673b = th2;
        this.f42672a = null;
    }
}
