package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.j7 */
/* JADX INFO: loaded from: classes.dex */
public final class C1869j7 implements Iterator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7676a = 1;

    /* JADX INFO: renamed from: b */
    public Iterator f7677b;

    public /* synthetic */ C1869j7() {
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f7676a) {
            case 0:
                break;
        }
        return this.f7677b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f7676a) {
            case 0:
                Map.Entry entry = (Map.Entry) this.f7677b.next();
                if (!(entry.getValue() instanceof C1881k7)) {
                    return entry;
                }
                C1857i7 c1857i7 = new C1857i7();
                c1857i7.f7659a = entry;
                return c1857i7;
            default:
                return (String) this.f7677b.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f7676a) {
            case 0:
                this.f7677b.remove();
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public C1869j7(Iterator it) {
        this.f7677b = it;
    }
}
