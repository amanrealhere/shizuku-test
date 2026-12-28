package p004a3;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: a3.f */
/* JADX INFO: loaded from: classes.dex */
public class C0078f {

    /* JADX INFO: renamed from: a */
    public final Object[] f198a;

    /* JADX INFO: renamed from: b */
    public int f199b;

    public C0078f(int i11) {
        if (i11 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f198a = new Object[i11];
    }

    /* JADX INFO: renamed from: a */
    public Object mo252a() {
        int i11 = this.f199b;
        if (i11 <= 0) {
            return null;
        }
        int i12 = i11 - 1;
        Object[] objArr = this.f198a;
        Object obj = objArr[i12];
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
        objArr[i12] = null;
        this.f199b--;
        return obj;
    }

    /* JADX INFO: renamed from: b */
    public void m253b(C0075c c0075c) {
        int i11 = this.f199b;
        Object[] objArr = this.f198a;
        if (i11 < objArr.length) {
            objArr[i11] = c0075c;
            this.f199b = i11 + 1;
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean mo254c(Object instance) {
        Object[] objArr;
        boolean z9;
        AbstractC6405j.m14278f(instance, "instance");
        int i11 = this.f199b;
        int i12 = 0;
        while (true) {
            objArr = this.f198a;
            if (i12 >= i11) {
                z9 = false;
                break;
            }
            if (objArr[i12] == instance) {
                z9 = true;
                break;
            }
            i12++;
        }
        if (z9) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i13 = this.f199b;
        if (i13 >= objArr.length) {
            return false;
        }
        objArr[i13] = instance;
        this.f199b = i13 + 1;
        return true;
    }

    public C0078f() {
        this.f198a = new Object[256];
    }
}
