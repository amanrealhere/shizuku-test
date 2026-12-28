package zw;

import kotlin.jvm.internal.AbstractC6405j;
import p489uw.C10469b;

/* JADX INFO: renamed from: zw.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C13194f {

    /* JADX INFO: renamed from: a */
    public final C10469b f48428a;

    /* JADX INFO: renamed from: b */
    public final int f48429b;

    public C13194f(C10469b c10469b, int i11) {
        this.f48428a = c10469b;
        this.f48429b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13194f)) {
            return false;
        }
        C13194f c13194f = (C13194f) obj;
        return AbstractC6405j.m14274b(this.f48428a, c13194f.f48428a) && this.f48429b == c13194f.f48429b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f48429b) + (this.f48428a.hashCode() * 31);
    }

    public final String toString() {
        int i11;
        StringBuilder sb2 = new StringBuilder();
        int i12 = 0;
        while (true) {
            i11 = this.f48429b;
            if (i12 >= i11) {
                break;
            }
            sb2.append("kotlin/Array<");
            i12++;
        }
        sb2.append(this.f48428a);
        for (int i13 = 0; i13 < i11; i13++) {
            sb2.append(">");
        }
        return sb2.toString();
    }
}
