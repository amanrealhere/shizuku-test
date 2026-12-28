package p356ot;

import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: ot.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C8006c {

    /* JADX INFO: renamed from: a */
    public final short f33934a;

    /* JADX INFO: renamed from: b */
    public final String f33935b;

    public C8006c(EnumC8005b code, String message) {
        AbstractC6405j.m14278f(code, "code");
        AbstractC6405j.m14278f(message, "message");
        short sM17057b = code.m17057b();
        AbstractC6405j.m14278f(message, "message");
        this.f33934a = sM17057b;
        this.f33935b = message;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8006c)) {
            return false;
        }
        C8006c c8006c = (C8006c) obj;
        return this.f33934a == c8006c.f33934a && AbstractC6405j.m14274b(this.f33935b, c8006c.f33935b);
    }

    public final int hashCode() {
        return this.f33935b.hashCode() + (Short.hashCode(this.f33934a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CloseReason(reason=");
        EnumC8005b.Companion.getClass();
        Map map = EnumC8005b.byCodeMap;
        short s5 = this.f33934a;
        Object objValueOf = (EnumC8005b) map.get(Short.valueOf(s5));
        if (objValueOf == null) {
            objValueOf = Short.valueOf(s5);
        }
        sb2.append(objValueOf);
        sb2.append(", message=");
        return AbstractC8471a.m17550k(sb2, this.f33935b, ')');
    }
}
