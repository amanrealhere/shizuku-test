package p455t6;

import com.samsung.android.ocr.AbstractC2834b;
import java.math.BigInteger;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import p003a2.C0069z0;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11248pe;
import p566xx.AbstractC12165o;

/* JADX INFO: renamed from: t6.k */
/* JADX INFO: loaded from: classes.dex */
public final class C9758k implements Comparable {

    /* JADX INFO: renamed from: f */
    public static final C9758k f40125f;

    /* JADX INFO: renamed from: a */
    public final int f40126a;

    /* JADX INFO: renamed from: b */
    public final int f40127b;

    /* JADX INFO: renamed from: c */
    public final int f40128c;

    /* JADX INFO: renamed from: d */
    public final String f40129d;

    /* JADX INFO: renamed from: e */
    public final C6866o f40130e = AbstractC11248pe.m20529b(new C0069z0(27, this));

    static {
        new C9758k("", 0, 0, 0);
        f40125f = new C9758k("", 0, 1, 0);
        new C9758k("", 1, 0, 0);
    }

    public C9758k(String str, int i11, int i12, int i13) {
        this.f40126a = i11;
        this.f40127b = i12;
        this.f40128c = i13;
        this.f40129d = str;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C9758k other = (C9758k) obj;
        AbstractC6405j.m14278f(other, "other");
        Object value = this.f40130e.getValue();
        AbstractC6405j.m14277e(value, "<get-bigInteger>(...)");
        Object value2 = other.f40130e.getValue();
        AbstractC6405j.m14277e(value2, "<get-bigInteger>(...)");
        return ((BigInteger) value).compareTo((BigInteger) value2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C9758k)) {
            return false;
        }
        C9758k c9758k = (C9758k) obj;
        return this.f40126a == c9758k.f40126a && this.f40127b == c9758k.f40127b && this.f40128c == c9758k.f40128c;
    }

    public final int hashCode() {
        return ((((527 + this.f40126a) * 31) + this.f40127b) * 31) + this.f40128c;
    }

    public final String toString() {
        String str = this.f40129d;
        String strM8492i = !AbstractC12165o.m21648C(str) ? AbstractC2834b.m8492i("-", str) : "";
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f40126a);
        sb2.append('.');
        sb2.append(this.f40127b);
        sb2.append('.');
        return AbstractC6317a.m14169m(sb2, this.f40128c, strM8492i);
    }
}
