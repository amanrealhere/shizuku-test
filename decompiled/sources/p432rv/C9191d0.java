package p432rv;

import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p489uw.C10469b;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: rv.d0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9191d0 {

    /* JADX INFO: renamed from: a */
    public final C10469b f38060a;

    /* JADX INFO: renamed from: b */
    public final List f38061b;

    public C9191d0(C10469b classId, List list) {
        AbstractC6405j.m14278f(classId, "classId");
        this.f38060a = classId;
        this.f38061b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9191d0)) {
            return false;
        }
        C9191d0 c9191d0 = (C9191d0) obj;
        return AbstractC6405j.m14274b(this.f38060a, c9191d0.f38060a) && AbstractC6405j.m14274b(this.f38061b, c9191d0.f38061b);
    }

    public final int hashCode() {
        return this.f38061b.hashCode() + (this.f38060a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ClassRequest(classId=");
        sb2.append(this.f38060a);
        sb2.append(", typeParametersCount=");
        return AbstractC8471a.m17551l(sb2, this.f38061b, ')');
    }
}
