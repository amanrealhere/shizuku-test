package p522w9;

import java.util.Set;
import p578y9.AbstractC12720xb;

/* JADX INFO: renamed from: w9.d0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11007d0 extends AbstractC11398y implements Set {

    /* JADX INFO: renamed from: b */
    public transient AbstractC10988c0 f43778b;

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj != this && this != obj) {
            if (obj instanceof Set) {
                Set set = (Set) obj;
                try {
                    if (size() != set.size() || !containsAll(set)) {
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return AbstractC12720xb.m22235a(this);
    }
}
