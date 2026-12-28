package p578y9;

import java.util.Map;
import java.util.Set;
import p522w9.C11119j;

/* JADX INFO: renamed from: y9.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12367e {

    /* JADX INFO: renamed from: a */
    public transient C12295a f46658a;

    /* JADX INFO: renamed from: b */
    public transient C11119j f46659b;

    /* JADX INFO: renamed from: a */
    public final Map m21894a() {
        C11119j c11119j = this.f46659b;
        if (c11119j != null) {
            return c11119j;
        }
        C12385f c12385f = (C12385f) this;
        C11119j c11119j2 = new C11119j(c12385f, c12385f.f46669c, 1);
        this.f46659b = c11119j2;
        return c11119j2;
    }

    /* JADX INFO: renamed from: b */
    public final Set m21895b() {
        C12295a c12295a = this.f46658a;
        if (c12295a != null) {
            return c12295a;
        }
        C12385f c12385f = (C12385f) this;
        C12295a c12295a2 = new C12295a(c12385f, c12385f.f46669c);
        this.f46658a = c12295a2;
        return c12295a2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC12367e) {
            return m21894a().equals(((AbstractC12367e) obj).m21894a());
        }
        return false;
    }

    public final int hashCode() {
        return ((C11119j) m21894a()).f43941b.hashCode();
    }

    public final String toString() {
        return ((C11119j) m21894a()).f43941b.toString();
    }
}
