package p410qz;

import java.util.Enumeration;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: qz.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C8798v implements Enumeration {

    /* JADX INFO: renamed from: a */
    public int f36733a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC8801w f36734b;

    public C8798v(AbstractC8801w abstractC8801w) {
        this.f36734b = abstractC8801w;
    }

    @Override // java.util.Enumeration
    public final boolean hasMoreElements() {
        return this.f36733a < this.f36734b.f36740a.length;
    }

    @Override // java.util.Enumeration
    public final Object nextElement() {
        int i11 = this.f36733a;
        InterfaceC8753g[] interfaceC8753gArr = this.f36734b.f36740a;
        if (i11 >= interfaceC8753gArr.length) {
            throw new NoSuchElementException();
        }
        this.f36733a = i11 + 1;
        return interfaceC8753gArr[i11];
    }
}
