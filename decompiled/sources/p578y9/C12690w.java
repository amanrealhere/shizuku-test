package p578y9;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: renamed from: y9.w */
/* JADX INFO: loaded from: classes.dex */
public final class C12690w extends AbstractC12546o {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C12708x f47111c;

    public C12690w(C12708x c12708x) {
        this.f47111c = c12708x;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i11) {
        C12708x c12708x = this.f47111c;
        AbstractC12382ee.m21902a(i11, c12708x.f47141e);
        Object[] objArr = c12708x.f47140d;
        int i12 = i11 + i11;
        Object obj = objArr[i12];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i12 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f47111c.f47141e;
    }
}
