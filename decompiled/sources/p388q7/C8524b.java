package p388q7;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: q7.b */
/* JADX INFO: loaded from: classes.dex */
public class C8524b extends AbstractC8526d {

    /* JADX INFO: renamed from: d */
    public final ArrayList f36102d;

    public C8524b() {
        super(EnumC8531i.ARRAY);
        this.f36102d = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final void m17631a(AbstractC8527e abstractC8527e) {
        this.f36102d.add(abstractC8527e);
    }

    @Override // p388q7.AbstractC8526d, p388q7.AbstractC8527e
    public final boolean equals(Object obj) {
        if (obj instanceof C8524b) {
            C8524b c8524b = (C8524b) obj;
            if (super.equals(obj) && this.f36102d.equals(c8524b.f36102d)) {
                return true;
            }
        }
        return false;
    }

    @Override // p388q7.AbstractC8526d, p388q7.AbstractC8527e
    public final int hashCode() {
        return this.f36102d.hashCode() ^ super.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        if (this.f36104c) {
            sb2.append("_ ");
        }
        sb2.append(Arrays.toString(this.f36102d.toArray()).substring(1));
        return sb2.toString();
    }

    public C8524b(int i11) {
        super(EnumC8531i.ARRAY);
        this.f36102d = new ArrayList(i11);
    }
}
