package p522w9;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import p578y9.AbstractC12576pb;

/* JADX INFO: renamed from: w9.k */
/* JADX INFO: loaded from: classes.dex */
public final class C11138k implements Iterator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f43966a;

    /* JADX INFO: renamed from: b */
    public Map.Entry f43967b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Iterator f43968c;

    public /* synthetic */ C11138k(AbstractSet abstractSet, Iterator it, int i11) {
        this.f43966a = i11;
        this.f43968c = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f43966a) {
            case 0:
                break;
        }
        return this.f43968c.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f43966a) {
            case 0:
                Map.Entry entry = (Map.Entry) this.f43968c.next();
                this.f43967b = entry;
                return entry.getKey();
            default:
                Map.Entry entry2 = (Map.Entry) this.f43968c.next();
                this.f43967b = entry2;
                return entry2.getKey();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f43966a) {
            case 0:
                AbstractC12576pb.m22091c("no calls to next() since the last call to remove()", this.f43967b != null);
                Collection collection = (Collection) this.f43967b.getValue();
                this.f43968c.remove();
                collection.size();
                collection.clear();
                this.f43967b = null;
                return;
            default:
                Map.Entry entry = this.f43967b;
                if (!(entry != null)) {
                    throw new IllegalStateException("no calls to next() since the last call to remove()");
                }
                Collection collection2 = (Collection) entry.getValue();
                this.f43968c.remove();
                collection2.size();
                collection2.clear();
                this.f43967b = null;
                return;
        }
    }
}
