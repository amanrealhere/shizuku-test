package p457t9;

import java.util.Objects;
import p545x9.AbstractC11903u9;

/* JADX INFO: renamed from: t9.g */
/* JADX INFO: loaded from: classes.dex */
public final class C9766g extends AbstractC9763d {

    /* JADX INFO: renamed from: e */
    public static final C9766g f40147e = new C9766g(0, new Object[0]);

    /* JADX INFO: renamed from: c */
    public final transient Object[] f40148c;

    /* JADX INFO: renamed from: d */
    public final transient int f40149d;

    public C9766g(int i11, Object[] objArr) {
        this.f40148c = objArr;
        this.f40149d = i11;
    }

    @Override // p457t9.AbstractC9763d, p457t9.AbstractC9760a
    /* JADX INFO: renamed from: e */
    public final int mo19005e(Object[] objArr) {
        Object[] objArr2 = this.f40148c;
        int i11 = this.f40149d;
        System.arraycopy(objArr2, 0, objArr, 0, i11);
        return i11;
    }

    @Override // p457t9.AbstractC9760a
    /* JADX INFO: renamed from: f */
    public final int mo19006f() {
        return this.f40149d;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        AbstractC11903u9.m21298a(i11, this.f40149d);
        Object obj = this.f40148c[i11];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // p457t9.AbstractC9760a
    /* JADX INFO: renamed from: h */
    public final int mo19007h() {
        return 0;
    }

    @Override // p457t9.AbstractC9760a
    /* JADX INFO: renamed from: j */
    public final Object[] mo19008j() {
        return this.f40148c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f40149d;
    }
}
