package p522w9;

import java.util.AbstractSet;
import java.util.Collection;
import p578y9.AbstractC12328be;
import p578y9.AbstractC12720xb;

/* JADX INFO: renamed from: w9.k0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11139k0 extends AbstractSet {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f43969a;

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        switch (this.f43969a) {
            case 0:
                return AbstractC12720xb.m22236b(this, collection);
            default:
                return AbstractC12328be.m21858a(this, collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        switch (this.f43969a) {
            case 0:
                collection.getClass();
                break;
            default:
                collection.getClass();
                break;
        }
        return super.retainAll(collection);
    }
}
