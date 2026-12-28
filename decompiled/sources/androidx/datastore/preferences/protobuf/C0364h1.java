package androidx.datastore.preferences.protobuf;

import com.google.protobuf.C1871j9;
import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;
import p511vw.C10812a0;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.h1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0364h1 implements Iterator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1661a;

    /* JADX INFO: renamed from: b */
    public int f1662b = -1;

    /* JADX INFO: renamed from: c */
    public boolean f1663c;

    /* JADX INFO: renamed from: d */
    public Iterator f1664d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractMap f1665e;

    public /* synthetic */ C0364h1(AbstractMap abstractMap, int i11) {
        this.f1661a = i11;
        this.f1665e = abstractMap;
    }

    /* JADX INFO: renamed from: a */
    public final Iterator m1009a() {
        switch (this.f1661a) {
            case 0:
                if (this.f1664d == null) {
                    this.f1664d = ((C0358f1) this.f1665e).f1639b.entrySet().iterator();
                }
                break;
            case 1:
                if (this.f1664d == null) {
                    this.f1664d = ((C1871j9) this.f1665e).f7680b.entrySet().iterator();
                }
                break;
            default:
                if (this.f1664d == null) {
                    this.f1664d = ((C10812a0) this.f1665e).f43119c.entrySet().iterator();
                }
                break;
        }
        return this.f1664d;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f1661a) {
            case 0:
                int i11 = this.f1662b + 1;
                C0358f1 c0358f1 = (C0358f1) this.f1665e;
                if (i11 >= c0358f1.f1638a.size()) {
                    return !c0358f1.f1639b.isEmpty() && m1009a().hasNext();
                }
                return true;
            case 1:
                int i12 = this.f1662b + 1;
                C1871j9 c1871j9 = (C1871j9) this.f1665e;
                if (i12 >= c1871j9.f7679a.size()) {
                    return !c1871j9.f7680b.isEmpty() && m1009a().hasNext();
                }
                return true;
            default:
                return this.f1662b + 1 < ((C10812a0) this.f1665e).f43118b.size() || m1009a().hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f1661a) {
            case 0:
                this.f1663c = true;
                int i11 = this.f1662b + 1;
                this.f1662b = i11;
                C0358f1 c0358f1 = (C0358f1) this.f1665e;
                return i11 < c0358f1.f1638a.size() ? (Map.Entry) c0358f1.f1638a.get(this.f1662b) : (Map.Entry) m1009a().next();
            case 1:
                this.f1663c = true;
                int i12 = this.f1662b + 1;
                this.f1662b = i12;
                C1871j9 c1871j9 = (C1871j9) this.f1665e;
                return i12 < c1871j9.f7679a.size() ? (Map.Entry) c1871j9.f7679a.get(this.f1662b) : (Map.Entry) m1009a().next();
            default:
                this.f1663c = true;
                int i13 = this.f1662b + 1;
                this.f1662b = i13;
                C10812a0 c10812a0 = (C10812a0) this.f1665e;
                return i13 < c10812a0.f43118b.size() ? (Map.Entry) c10812a0.f43118b.get(this.f1662b) : (Map.Entry) m1009a().next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i11 = this.f1661a;
        AbstractMap abstractMap = this.f1665e;
        switch (i11) {
            case 0:
                C0358f1 c0358f1 = (C0358f1) abstractMap;
                if (!this.f1663c) {
                    throw new IllegalStateException("remove() was called before next()");
                }
                this.f1663c = false;
                int i12 = C0358f1.f1637f;
                c0358f1.m958b();
                if (this.f1662b >= c0358f1.f1638a.size()) {
                    m1009a().remove();
                    return;
                }
                int i13 = this.f1662b;
                this.f1662b = i13 - 1;
                c0358f1.m963h(i13);
                return;
            case 1:
                C1871j9 c1871j9 = (C1871j9) abstractMap;
                if (!this.f1663c) {
                    throw new IllegalStateException("remove() was called before next()");
                }
                this.f1663c = false;
                int i14 = C1871j9.f7678s;
                c1871j9.m4168b();
                if (this.f1662b >= c1871j9.f7679a.size()) {
                    m1009a().remove();
                    return;
                }
                int i15 = this.f1662b;
                this.f1662b = i15 - 1;
                c1871j9.m4174i(i15);
                return;
            default:
                C10812a0 c10812a0 = (C10812a0) abstractMap;
                if (!this.f1663c) {
                    throw new IllegalStateException("remove() was called before next()");
                }
                this.f1663c = false;
                int i16 = C10812a0.f43116f;
                c10812a0.m20146b();
                if (this.f1662b >= c10812a0.f43118b.size()) {
                    m1009a().remove();
                    return;
                }
                int i17 = this.f1662b;
                this.f1662b = i17 - 1;
                c10812a0.m20150f(i17);
                return;
        }
    }
}
