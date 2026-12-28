package p610zc;

import bd.C1116l;
import bd.C1118n;
import com.google.gson.JsonElement;
import java.util.Map;

/* JADX INFO: renamed from: zc.q */
/* JADX INFO: loaded from: classes.dex */
public final class C13113q extends JsonElement {

    /* JADX INFO: renamed from: a */
    public final C1118n f48318a = new C1118n(false);

    /* JADX INFO: renamed from: A */
    public final JsonElement m22587A(String str) {
        return (JsonElement) this.f48318a.get(str);
    }

    /* JADX INFO: renamed from: B */
    public final C13109m m22588B(String str) {
        return (C13109m) this.f48318a.get(str);
    }

    /* JADX INFO: renamed from: C */
    public final C13113q m22589C(String str) {
        return (C13113q) this.f48318a.get(str);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof C13113q) && ((C13113q) obj).f48318a.equals(this.f48318a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f48318a.hashCode();
    }

    /* JADX INFO: renamed from: v */
    public final void m22590v(String str, JsonElement jsonElement) {
        if (jsonElement == null) {
            jsonElement = C13112p.f48317a;
        }
        this.f48318a.put(str, jsonElement);
    }

    /* JADX INFO: renamed from: w */
    public final void m22591w(Number number, String str) {
        m22590v(str, number == null ? C13112p.f48317a : new C13115s(number));
    }

    /* JADX INFO: renamed from: x */
    public final void m22592x(String str, Boolean bool) {
        m22590v(str, bool == null ? C13112p.f48317a : new C13115s(bool));
    }

    /* JADX INFO: renamed from: y */
    public final void m22593y(String str, String str2) {
        m22590v(str, str2 == null ? C13112p.f48317a : new C13115s(str2));
    }

    @Override // com.google.gson.JsonElement
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public final C13113q mo3818e() {
        C13113q c13113q = new C13113q();
        for (Map.Entry entry : (C1116l) this.f48318a.entrySet()) {
            c13113q.m22590v((String) entry.getKey(), ((JsonElement) entry.getValue()).mo3818e());
        }
        return c13113q;
    }
}
