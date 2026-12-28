package p457t9;

import java.util.Objects;
import p545x9.AbstractC11903u9;

/* JADX INFO: renamed from: t9.k */
/* JADX INFO: loaded from: classes.dex */
public final class C9770k extends AbstractC9763d {

    /* JADX INFO: renamed from: c */
    public final transient Object[] f40156c;

    /* JADX INFO: renamed from: d */
    public final transient int f40157d;

    /* JADX INFO: renamed from: e */
    public final transient int f40158e;

    public C9770k(int i11, int i12, Object[] objArr) {
        this.f40156c = objArr;
        this.f40157d = i11;
        this.f40158e = i12;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        AbstractC11903u9.m21298a(i11, this.f40158e);
        Object obj = this.f40156c[i11 + i11 + this.f40157d];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f40158e;
    }
}
