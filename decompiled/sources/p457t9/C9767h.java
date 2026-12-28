package p457t9;

import java.util.AbstractMap;
import java.util.Objects;
import p545x9.AbstractC11903u9;

/* JADX INFO: renamed from: t9.h */
/* JADX INFO: loaded from: classes.dex */
public final class C9767h extends AbstractC9763d {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9768i f40150c;

    public C9767h(C9768i c9768i) {
        this.f40150c = c9768i;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i11) {
        C9768i c9768i = this.f40150c;
        AbstractC11903u9.m21298a(i11, c9768i.f40153e);
        Object[] objArr = c9768i.f40152d;
        int i12 = i11 + i11;
        Object obj = objArr[i12];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i12 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f40150c.f40153e;
    }
}
