package p077ct;

import java.util.Locale;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: ct.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C3547h {

    /* JADX INFO: renamed from: a */
    public final String f19360a;

    /* JADX INFO: renamed from: b */
    public final int f19361b;

    public C3547h(String content) {
        AbstractC6405j.m14278f(content, "content");
        this.f19360a = content;
        String lowerCase = content.toLowerCase(Locale.ROOT);
        AbstractC6405j.m14277e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        this.f19361b = lowerCase.hashCode();
    }

    public final boolean equals(Object obj) {
        String str;
        C3547h c3547h = obj instanceof C3547h ? (C3547h) obj : null;
        return (c3547h == null || (str = c3547h.f19360a) == null || !str.equalsIgnoreCase(this.f19360a)) ? false : true;
    }

    public final int hashCode() {
        return this.f19361b;
    }

    public final String toString() {
        return this.f19360a;
    }
}
