package p271kx;

import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: kx.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C6447g {

    /* JADX INFO: renamed from: a */
    public final Object f28228a;

    /* JADX INFO: renamed from: b */
    public final Function0 f28229b;

    public C6447g(Object obj, Function0 function0) {
        this.f28228a = obj;
        this.f28229b = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C6447g.class == obj.getClass() && this.f28228a.equals(((C6447g) obj).f28228a);
    }

    public final int hashCode() {
        return this.f28228a.hashCode();
    }
}
