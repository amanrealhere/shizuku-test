package p610zc;

import com.google.gson.JsonElement;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: zc.m */
/* JADX INFO: loaded from: classes.dex */
public final class C13109m extends JsonElement implements Iterable {

    /* JADX INFO: renamed from: a */
    public final ArrayList f48316a;

    public C13109m() {
        this.f48316a = new ArrayList();
    }

    @Override // com.google.gson.JsonElement
    /* JADX INFO: renamed from: e */
    public final JsonElement mo3818e() {
        ArrayList arrayList = this.f48316a;
        if (arrayList.isEmpty()) {
            return new C13109m();
        }
        C13109m c13109m = new C13109m(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            c13109m.m22584v(((JsonElement) it.next()).mo3818e());
        }
        return c13109m;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof C13109m) && ((C13109m) obj).f48316a.equals(this.f48316a);
        }
        return true;
    }

    @Override // com.google.gson.JsonElement
    /* JADX INFO: renamed from: f */
    public final BigDecimal mo3819f() {
        return m22586x().mo3819f();
    }

    @Override // com.google.gson.JsonElement
    /* JADX INFO: renamed from: h */
    public final boolean mo3820h() {
        return m22586x().mo3820h();
    }

    public final int hashCode() {
        return this.f48316a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f48316a.iterator();
    }

    @Override // com.google.gson.JsonElement
    /* JADX INFO: renamed from: j */
    public final double mo3821j() {
        return m22586x().mo3821j();
    }

    @Override // com.google.gson.JsonElement
    /* JADX INFO: renamed from: k */
    public final float mo3822k() {
        return m22586x().mo3822k();
    }

    @Override // com.google.gson.JsonElement
    /* JADX INFO: renamed from: l */
    public final int mo3823l() {
        return m22586x().mo3823l();
    }

    @Override // com.google.gson.JsonElement
    /* JADX INFO: renamed from: s */
    public final long mo3827s() {
        return m22586x().mo3827s();
    }

    @Override // com.google.gson.JsonElement
    /* JADX INFO: renamed from: t */
    public final String mo3828t() {
        return m22586x().mo3828t();
    }

    /* JADX INFO: renamed from: v */
    public final void m22584v(JsonElement jsonElement) {
        if (jsonElement == null) {
            jsonElement = C13112p.f48317a;
        }
        this.f48316a.add(jsonElement);
    }

    /* JADX INFO: renamed from: w */
    public final JsonElement m22585w(int i11) {
        return (JsonElement) this.f48316a.get(i11);
    }

    /* JADX INFO: renamed from: x */
    public final JsonElement m22586x() {
        ArrayList arrayList = this.f48316a;
        int size = arrayList.size();
        if (size == 1) {
            return (JsonElement) arrayList.get(0);
        }
        throw new IllegalStateException(AbstractC8471a.m17545f(size, "Array must have size 1, but has size "));
    }

    public C13109m(int i11) {
        this.f48316a = new ArrayList(i11);
    }
}
