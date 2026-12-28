package p332o0;

import com.samsung.android.ocr.AbstractC2834b;
import p299m1.C7064p;

/* JADX INFO: renamed from: o0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C7714c {

    /* JADX INFO: renamed from: a */
    public final long f32217a;

    /* JADX INFO: renamed from: b */
    public final long f32218b;

    public C7714c(long j11, long j12) {
        this.f32217a = j11;
        this.f32218b = j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7714c)) {
            return false;
        }
        C7714c c7714c = (C7714c) obj;
        return C7064p.m15307c(this.f32217a, c7714c.f32217a) && C7064p.m15307c(this.f32218b, c7714c.f32218b);
    }

    public final int hashCode() {
        int i11 = C7064p.f30211h;
        return Long.hashCode(this.f32218b) + (Long.hashCode(this.f32217a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SelectionColors(selectionHandleColor=");
        AbstractC2834b.m8507x(this.f32217a, ", selectionBackgroundColor=", sb2);
        sb2.append((Object) C7064p.m15313i(this.f32218b));
        sb2.append(')');
        return sb2.toString();
    }
}
