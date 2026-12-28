package p276l3;

import android.content.res.Resources;
import java.util.Objects;

/* JADX INFO: renamed from: l3.j */
/* JADX INFO: loaded from: classes.dex */
public final class C6558j {

    /* JADX INFO: renamed from: a */
    public final Resources f28703a;

    /* JADX INFO: renamed from: b */
    public final Resources.Theme f28704b;

    public C6558j(Resources resources, Resources.Theme theme) {
        this.f28703a = resources;
        this.f28704b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C6558j.class == obj.getClass()) {
            C6558j c6558j = (C6558j) obj;
            if (this.f28703a.equals(c6558j.f28703a) && Objects.equals(this.f28704b, c6558j.f28704b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f28703a, this.f28704b);
    }
}
