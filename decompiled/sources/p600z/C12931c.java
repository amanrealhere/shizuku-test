package p600z;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: z.c */
/* JADX INFO: loaded from: classes.dex */
public final class C12931c implements Iterator, Map.Entry {

    /* JADX INFO: renamed from: a */
    public int f47842a;

    /* JADX INFO: renamed from: b */
    public int f47843b = -1;

    /* JADX INFO: renamed from: c */
    public boolean f47844c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C12935e f47845d;

    public C12931c(C12935e c12935e) {
        this.f47845d = c12935e;
        this.f47842a = c12935e.f47858c - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.f47844c) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        int i11 = this.f47843b;
        C12935e c12935e = this.f47845d;
        return AbstractC6405j.m14274b(key, c12935e.m22432f(i11)) && AbstractC6405j.m14274b(entry.getValue(), c12935e.m22435i(this.f47843b));
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.f47844c) {
            return this.f47845d.m22432f(this.f47843b);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f47844c) {
            return this.f47845d.m22435i(this.f47843b);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f47843b < this.f47842a;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.f47844c) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        int i11 = this.f47843b;
        C12935e c12935e = this.f47845d;
        Object objM22432f = c12935e.m22432f(i11);
        Object objM22435i = c12935e.m22435i(this.f47843b);
        return (objM22432f == null ? 0 : objM22432f.hashCode()) ^ (objM22435i != null ? objM22435i.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f47843b++;
        this.f47844c = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f47844c) {
            throw new IllegalStateException();
        }
        this.f47845d.m22433g(this.f47843b);
        this.f47843b--;
        this.f47842a--;
        this.f47844c = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.f47844c) {
            return this.f47845d.m22434h(this.f47843b, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
