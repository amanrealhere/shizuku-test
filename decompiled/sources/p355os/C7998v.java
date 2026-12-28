package p355os;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: os.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C7998v {

    /* JADX INFO: renamed from: d */
    public static final C7998v f33907d = new C7998v("HTTP", 2, 0);

    /* JADX INFO: renamed from: e */
    public static final C7998v f33908e = new C7998v("HTTP", 1, 1);

    /* JADX INFO: renamed from: f */
    public static final C7998v f33909f = new C7998v("HTTP", 1, 0);

    /* JADX INFO: renamed from: a */
    public final String f33910a;

    /* JADX INFO: renamed from: b */
    public final int f33911b;

    /* JADX INFO: renamed from: c */
    public final int f33912c;

    public C7998v(String str, int i11, int i12) {
        this.f33910a = str;
        this.f33911b = i11;
        this.f33912c = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7998v)) {
            return false;
        }
        C7998v c7998v = (C7998v) obj;
        return AbstractC6405j.m14274b(this.f33910a, c7998v.f33910a) && this.f33911b == c7998v.f33911b && this.f33912c == c7998v.f33912c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f33912c) + AbstractC2834b.m8485b(this.f33911b, this.f33910a.hashCode() * 31, 31);
    }

    public final String toString() {
        return this.f33910a + '/' + this.f33911b + '.' + this.f33912c;
    }
}
