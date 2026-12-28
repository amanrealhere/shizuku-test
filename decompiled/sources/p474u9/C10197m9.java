package p474u9;

import java.util.AbstractMap;
import p578y9.AbstractC12709x0;

/* JADX INFO: renamed from: u9.m9 */
/* JADX INFO: loaded from: classes.dex */
public final class C10197m9 extends AbstractC10164j9 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C10208n9 f41250c;

    public C10197m9(C10208n9 c10208n9) {
        this.f41250c = c10208n9;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i11) {
        C10208n9 c10208n9 = this.f41250c;
        AbstractC12709x0.m22220a(i11, c10208n9.f41262e);
        int i12 = i11 + i11;
        Object[] objArr = c10208n9.f41261d;
        Object obj = objArr[i12];
        obj.getClass();
        Object obj2 = objArr[i12 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f41250c.f41262e;
    }
}
