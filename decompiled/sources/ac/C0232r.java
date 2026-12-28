package ac;

import java.util.AbstractMap;
import java.util.Objects;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: ac.r */
/* JADX INFO: loaded from: classes.dex */
public final class C0232r extends AbstractC0220f {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0233s f704c;

    public C0232r(C0233s c0233s) {
        this.f704c = c0233s;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        C0233s c0233s = this.f704c;
        AbstractC12580pf.m22111h(i11, c0233s.f707f);
        Object[] objArr = c0233s.f706e;
        int i12 = i11 * 2;
        Object obj = objArr[i12];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i12 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // ac.AbstractC0217c
    /* JADX INFO: renamed from: l */
    public final boolean mo511l() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f704c.f707f;
    }
}
