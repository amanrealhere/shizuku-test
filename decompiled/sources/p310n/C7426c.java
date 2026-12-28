package p310n;

import android.content.Context;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: n.c */
/* JADX INFO: loaded from: classes.dex */
public final class C7426c extends AbstractC7428e {

    /* JADX INFO: renamed from: c */
    public final int f31063c;

    /* JADX INFO: renamed from: d */
    public final int f31064d;

    public C7426c(int i11, int i12) {
        super(Integer.valueOf(i11), Integer.valueOf(i12));
        this.f31063c = i11;
        this.f31064d = i12;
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
        if (!(obj instanceof C7426c)) {
            return false;
        }
        C7426c c7426c = (C7426c) obj;
        return this.f31063c == c7426c.f31063c && this.f31064d == c7426c.f31064d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f31064d) + (Integer.hashCode(this.f31063c) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ThemeResourceColorRes(resourceLight=");
        sb2.append(this.f31063c);
        sb2.append(", resourceDark=");
        return AbstractC0073a.m166r(sb2, this.f31064d, ')');
    }
}
