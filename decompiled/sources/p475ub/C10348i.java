package p475ub;

import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: ub.i */
/* JADX INFO: loaded from: classes.dex */
public final class C10348i implements Map.Entry {

    /* JADX INFO: renamed from: a */
    public Object f41496a;

    /* JADX INFO: renamed from: b */
    public final C10354o f41497b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C10350k f41498c;

    public C10348i(C10350k c10350k, C10354o c10354o, Object obj) {
        this.f41498c = c10350k;
        this.f41497b = c10354o;
        obj.getClass();
        this.f41496a = obj;
    }

    @Override // java.util.Map.Entry
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String getKey() {
        String str = this.f41497b.f41524d;
        return this.f41498c.f41507b.f41489a ? str.toLowerCase(Locale.US) : str;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return getKey().equals(entry.getKey()) && this.f41496a.equals(entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f41496a;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f41496a.hashCode() ^ getKey().hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.f41496a;
        obj.getClass();
        this.f41496a = obj;
        this.f41497b.m19623e(this.f41498c.f41506a, obj);
        return obj2;
    }
}
