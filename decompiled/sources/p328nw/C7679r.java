package p328nw;

import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: nw.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C7679r {

    /* JADX INFO: renamed from: a */
    public final String f32141a;

    public C7679r(String str) {
        this.f32141a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7679r) && AbstractC6405j.m14274b(this.f32141a, ((C7679r) obj).f32141a);
    }

    public final int hashCode() {
        return this.f32141a.hashCode();
    }

    public final String toString() {
        return AbstractC8471a.m17550k(new StringBuilder("MemberSignature(signature="), this.f32141a, ')');
    }
}
