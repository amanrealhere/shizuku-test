package p570y0;

import java.util.Iterator;
import java.util.Map;
import mu.AbstractC7326i;

/* JADX INFO: renamed from: y0.h */
/* JADX INFO: loaded from: classes.dex */
public final class C12195h extends AbstractC7326i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f46174a;

    /* JADX INFO: renamed from: b */
    public final C12190c f46175b;

    public /* synthetic */ C12195h(C12190c c12190c, int i11) {
        this.f46174a = i11;
        this.f46175b = c12190c;
    }

    @Override // mu.AbstractC7310a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        switch (this.f46174a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                C12190c c12190c = this.f46175b;
                Object obj2 = c12190c.get(key);
                if (obj2 != null) {
                    return obj2.equals(entry.getValue());
                }
                return entry.getValue() == null && c12190c.containsKey(entry.getKey());
            default:
                return this.f46175b.containsKey(obj);
        }
    }

    @Override // mu.AbstractC7310a
    /* JADX INFO: renamed from: e */
    public final int mo13558e() {
        switch (this.f46174a) {
            case 0:
                C12190c c12190c = this.f46175b;
                c12190c.getClass();
                return c12190c.f46164b;
            default:
                C12190c c12190c2 = this.f46175b;
                c12190c2.getClass();
                return c12190c2.f46164b;
        }
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f46174a) {
            case 0:
                C12198k c12198k = this.f46175b.f46163a;
                AbstractC12199l[] abstractC12199lArr = new AbstractC12199l[8];
                for (int i11 = 0; i11 < 8; i11++) {
                    abstractC12199lArr[i11] = new C12200m(0);
                }
                return new C12196i(c12198k, abstractC12199lArr);
            default:
                C12198k c12198k2 = this.f46175b.f46163a;
                AbstractC12199l[] abstractC12199lArr2 = new AbstractC12199l[8];
                for (int i12 = 0; i12 < 8; i12++) {
                    abstractC12199lArr2[i12] = new C12200m(1);
                }
                return new C12196i(c12198k2, abstractC12199lArr2);
        }
    }
}
