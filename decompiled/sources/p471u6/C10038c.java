package p471u6;

import kotlin.jvm.internal.AbstractC6405j;
import p455t6.C9749b;

/* JADX INFO: renamed from: u6.c */
/* JADX INFO: loaded from: classes.dex */
public final class C10038c {

    /* JADX INFO: renamed from: a */
    public final C9749b f41071a;

    /* JADX INFO: renamed from: b */
    public final C10037b f41072b;

    /* JADX INFO: renamed from: c */
    public final C10037b f41073c;

    public C10038c(C9749b c9749b, C10037b c10037b, C10037b c10037b2) {
        int i11 = c9749b.f40108b;
        this.f41071a = c9749b;
        this.f41072b = c10037b;
        this.f41073c = c10037b2;
        int i12 = c9749b.f40109c;
        int i13 = c9749b.f40107a;
        if (i12 - i13 == 0 && c9749b.f40110d - i11 == 0) {
            throw new IllegalArgumentException("Bounds must be non zero");
        }
        if (i13 != 0 && i11 != 0) {
            throw new IllegalArgumentException("Bounding rectangle must start at the top or left window edge for folding features");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C10038c.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature");
        C10038c c10038c = (C10038c) obj;
        return AbstractC6405j.m14274b(this.f41071a, c10038c.f41071a) && AbstractC6405j.m14274b(this.f41072b, c10038c.f41072b) && AbstractC6405j.m14274b(this.f41073c, c10038c.f41073c);
    }

    public final int hashCode() {
        return this.f41073c.hashCode() + ((this.f41072b.hashCode() + (this.f41071a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return C10038c.class.getSimpleName() + " { " + this.f41071a + ", type=" + this.f41072b + ", state=" + this.f41073c + " }";
    }
}
