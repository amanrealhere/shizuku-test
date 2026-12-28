package p227iz;

import java.util.RandomAccess;
import mu.AbstractC7318e;

/* JADX INFO: renamed from: iz.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C5915p extends AbstractC7318e implements RandomAccess {

    /* JADX INFO: renamed from: a */
    public final C5909j[] f26529a;

    /* JADX INFO: renamed from: b */
    public final int[] f26530b;

    public C5915p(C5909j[] c5909jArr, int[] iArr) {
        this.f26529a = c5909jArr;
        this.f26530b = iArr;
    }

    @Override // mu.AbstractC7310a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C5909j) {
            return super.contains((C5909j) obj);
        }
        return false;
    }

    @Override // mu.AbstractC7310a
    /* JADX INFO: renamed from: e */
    public final int mo13558e() {
        return this.f26529a.length;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        return this.f26529a[i11];
    }

    @Override // mu.AbstractC7318e, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof C5909j) {
            return super.indexOf((C5909j) obj);
        }
        return -1;
    }

    @Override // mu.AbstractC7318e, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof C5909j) {
            return super.lastIndexOf((C5909j) obj);
        }
        return -1;
    }
}
