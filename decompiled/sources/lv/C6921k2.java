package lv;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: lv.k2 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6921k2 {

    /* JADX INFO: renamed from: a */
    public final WeakReference f29941a;

    /* JADX INFO: renamed from: b */
    public final int f29942b;

    public C6921k2(ClassLoader classLoader) {
        this.f29941a = new WeakReference(classLoader);
        this.f29942b = System.identityHashCode(classLoader);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C6921k2) && this.f29941a.get() == ((C6921k2) obj).f29941a.get();
    }

    public final int hashCode() {
        return this.f29942b;
    }

    public final String toString() {
        String string;
        ClassLoader classLoader = (ClassLoader) this.f29941a.get();
        return (classLoader == null || (string = classLoader.toString()) == null) ? "<null>" : string;
    }
}
