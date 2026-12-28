package p580yb;

import ac.AbstractC0220f;
import ac.C0222h;
import ac.C0236v;
import java.io.Serializable;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: yb.x */
/* JADX INFO: loaded from: classes.dex */
public final class C12796x implements Serializable {

    /* JADX INFO: renamed from: a */
    public final C12761a f47356a;

    /* JADX INFO: renamed from: b */
    public final C0236v f47357b;

    public C12796x(C12761a c12761a, C0236v c0236v) {
        this.f47356a = c12761a;
        this.f47357b = c0236v;
    }

    /* JADX INFO: renamed from: a */
    public static C12796x m22293a(C12761a c12761a, Map map) {
        C0222h c0222h = new C0222h(4);
        c0222h.m544s("Authorization", AbstractC0220f.m523v("Bearer " + c12761a.f47197a));
        c0222h.m545t(map.entrySet());
        return new C12796x(c12761a, c0222h.m534e(true));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C12796x)) {
            return false;
        }
        C12796x c12796x = (C12796x) obj;
        return this.f47357b.equals(c12796x.f47357b) && Objects.equals(this.f47356a, c12796x.f47356a);
    }

    public final int hashCode() {
        return Objects.hash(this.f47356a, this.f47357b);
    }
}
