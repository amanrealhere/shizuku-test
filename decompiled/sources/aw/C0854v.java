package aw;

import java.util.ArrayList;

/* JADX INFO: renamed from: aw.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C0854v extends AbstractC0837m0 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f3854a;

    public C0854v(ArrayList arrayList) {
        this.f3854a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0854v) && this.f3854a.equals(((C0854v) obj).f3854a);
    }

    public final int hashCode() {
        return this.f3854a.hashCode();
    }

    public final String toString() {
        return "ArrayValue(" + this.f3854a + ')';
    }
}
