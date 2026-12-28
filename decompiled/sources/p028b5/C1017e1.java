package p028b5;

import ac.AbstractC0220f;
import ac.C0216b;
import ac.C0231q;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: b5.e1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1017e1 {

    /* JADX INFO: renamed from: b */
    public static final C1017e1 f4372b;

    /* JADX INFO: renamed from: c */
    public static final String f4373c;

    /* JADX INFO: renamed from: a */
    public final AbstractC0220f f4374a;

    static {
        C0216b c0216b = AbstractC0220f.f671b;
        f4372b = new C1017e1(C0231q.f701e);
        int i11 = AbstractC3933g.f20530a;
        f4373c = Integer.toString(0, 36);
    }

    public C1017e1(C0231q c0231q) {
        this.f4374a = AbstractC0220f.m522s(c0231q);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1017e1.class != obj.getClass()) {
            return false;
        }
        return this.f4374a.equals(((C1017e1) obj).f4374a);
    }

    public final int hashCode() {
        return this.f4374a.hashCode();
    }
}
