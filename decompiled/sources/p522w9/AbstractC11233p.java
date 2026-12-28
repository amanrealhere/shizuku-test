package p522w9;

import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: w9.p */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11233p {

    /* JADX INFO: renamed from: a */
    public transient C11082h f44086a;

    /* JADX INFO: renamed from: b */
    public transient C11119j f44087b;

    /* JADX INFO: renamed from: a */
    public final Map m20520a() {
        C11119j c11119j = this.f44087b;
        if (c11119j != null) {
            return c11119j;
        }
        C11252q c11252q = (C11252q) this;
        C11119j c11119j2 = new C11119j(c11252q, c11252q.f44102c, 0);
        this.f44087b = c11119j2;
        return c11119j2;
    }

    /* JADX INFO: renamed from: b */
    public final Set m20521b() {
        C11082h c11082h = this.f44086a;
        if (c11082h != null) {
            return c11082h;
        }
        C11252q c11252q = (C11252q) this;
        C11082h c11082h2 = new C11082h(c11252q, c11252q.f44102c);
        this.f44086a = c11082h2;
        return c11082h2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC11233p) {
            return m20520a().equals(((AbstractC11233p) obj).m20520a());
        }
        return false;
    }

    public final int hashCode() {
        return ((C11119j) m20520a()).f43941b.hashCode();
    }

    public final String toString() {
        return ((C11119j) m20520a()).f43941b.toString();
    }
}
