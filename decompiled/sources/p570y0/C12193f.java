package p570y0;

import java.util.Iterator;
import java.util.Map;
import mu.AbstractC7324h;
import p024b1.C0974d;
import p490ux.C10483f;

/* JADX INFO: renamed from: y0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C12193f extends AbstractC7324h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f46172a;

    /* JADX INFO: renamed from: b */
    public final C0974d f46173b;

    public /* synthetic */ C12193f(int i11, C0974d c0974d) {
        this.f46172a = i11;
        this.f46173b = c0974d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f46172a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f46172a) {
            case 0:
                this.f46173b.clear();
                break;
            default:
                this.f46173b.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f46172a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                C0974d c0974d = this.f46173b;
                Object obj2 = c0974d.get(key);
                if (obj2 != null) {
                    return obj2.equals(entry.getValue());
                }
                return entry.getValue() == null && c0974d.containsKey(entry.getKey());
            default:
                return this.f46173b.containsKey(obj);
        }
    }

    @Override // mu.AbstractC7324h
    /* JADX INFO: renamed from: e */
    public final int mo15652e() {
        switch (this.f46172a) {
            case 0:
                C0974d c0974d = this.f46173b;
                c0974d.getClass();
                return c0974d.f4106e;
            default:
                C0974d c0974d2 = this.f46173b;
                c0974d2.getClass();
                return c0974d2.f4106e;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f46172a) {
            case 0:
                return new C10483f(this.f46173b);
            default:
                AbstractC12199l[] abstractC12199lArr = new AbstractC12199l[8];
                for (int i11 = 0; i11 < 8; i11++) {
                    abstractC12199lArr[i11] = new C12200m(1);
                }
                return new C12194g(this.f46173b, abstractC12199lArr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f46172a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return this.f46173b.remove(entry.getKey(), entry.getValue());
            default:
                C0974d c0974d = this.f46173b;
                if (!c0974d.containsKey(obj)) {
                    return false;
                }
                c0974d.remove(obj);
                return true;
        }
    }
}
