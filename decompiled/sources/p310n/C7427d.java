package p310n;

import android.content.Context;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: n.d */
/* JADX INFO: loaded from: classes.dex */
public final class C7427d extends AbstractC7428e {

    /* JADX INFO: renamed from: c */
    public final int f31065c;

    /* JADX INFO: renamed from: d */
    public final int f31066d;

    public C7427d(int i11, int i12) {
        super(Integer.valueOf(i11), Integer.valueOf(i12));
        this.f31065c = i11;
        this.f31066d = i12;
    }

    @Override // p310n.AbstractC7428e
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Integer mo15950a(Context context) {
        AbstractC6405j.m14278f(context, "context");
        return (Integer) super.mo15950a(context);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7427d)) {
            return false;
        }
        C7427d c7427d = (C7427d) obj;
        return this.f31065c == c7427d.f31065c && this.f31066d == c7427d.f31066d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f31066d) + (Integer.hashCode(this.f31065c) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ThemeResourceDrawableRes(resourceLight=");
        sb2.append(this.f31065c);
        sb2.append(", resourceDark=");
        return AbstractC0073a.m166r(sb2, this.f31066d, ')');
    }
}
