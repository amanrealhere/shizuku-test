package p224iv;

import androidx.fragment.app.C0436e0;
import kotlin.jvm.internal.AbstractC6405j;
import lv.C6960x1;

/* JADX INFO: renamed from: iv.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C5860x {

    /* JADX INFO: renamed from: c */
    public static final C5860x f26362c = new C5860x(null, null);

    /* JADX INFO: renamed from: a */
    public final EnumC5861y f26363a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC5857u f26364b;

    public C5860x(EnumC5861y enumC5861y, C6960x1 c6960x1) {
        String str;
        this.f26363a = enumC5861y;
        this.f26364b = c6960x1;
        if ((enumC5861y == null) == (c6960x1 == null)) {
            return;
        }
        if (enumC5861y == null) {
            str = "Star projection must have no type specified.";
        } else {
            str = "The projection variance " + enumC5861y + " requires type to be specified.";
        }
        throw new IllegalArgumentException(str.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5860x)) {
            return false;
        }
        C5860x c5860x = (C5860x) obj;
        return this.f26363a == c5860x.f26363a && AbstractC6405j.m14274b(this.f26364b, c5860x.f26364b);
    }

    public final int hashCode() {
        EnumC5861y enumC5861y = this.f26363a;
        int iHashCode = (enumC5861y == null ? 0 : enumC5861y.hashCode()) * 31;
        InterfaceC5857u interfaceC5857u = this.f26364b;
        return iHashCode + (interfaceC5857u != null ? interfaceC5857u.hashCode() : 0);
    }

    public final String toString() {
        EnumC5861y enumC5861y = this.f26363a;
        int i11 = enumC5861y == null ? -1 : AbstractC5859w.f26361a[enumC5861y.ordinal()];
        if (i11 == -1) {
            return "*";
        }
        InterfaceC5857u interfaceC5857u = this.f26364b;
        if (i11 == 1) {
            return String.valueOf(interfaceC5857u);
        }
        if (i11 == 2) {
            return "in " + interfaceC5857u;
        }
        if (i11 != 3) {
            throw new C0436e0(7);
        }
        return "out " + interfaceC5857u;
    }
}
