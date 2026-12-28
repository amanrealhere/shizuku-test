package p005a4;

import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: a4.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0092d {

    /* JADX INFO: renamed from: a */
    public String f241a;

    /* JADX INFO: renamed from: b */
    public String f242b;

    /* JADX INFO: renamed from: c */
    public List f243c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0092d)) {
            return false;
        }
        C0092d c0092d = (C0092d) obj;
        return Objects.equals(this.f241a, c0092d.f241a) && Objects.equals(this.f242b, c0092d.f242b) && Objects.equals(this.f243c, c0092d.f243c);
    }

    public final int hashCode() {
        return Objects.hash(this.f241a, this.f242b, this.f243c);
    }
}
