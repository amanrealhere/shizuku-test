package p077ct;

import bv.InterfaceC1208d;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: ct.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C3554o implements Map.Entry, InterfaceC1208d {

    /* JADX INFO: renamed from: a */
    public final Object f19373a;

    /* JADX INFO: renamed from: b */
    public Object f19374b;

    public C3554o(Object obj, Object obj2) {
        this.f19373a = obj;
        this.f19374b = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof Map.Entry)) {
            Map.Entry entry = (Map.Entry) obj;
            if (AbstractC6405j.m14274b(entry.getKey(), this.f19373a) && AbstractC6405j.m14274b(entry.getValue(), this.f19374b)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f19373a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f19374b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f19373a;
        AbstractC6405j.m14275c(obj);
        int iHashCode = obj.hashCode() + 527;
        Object obj2 = this.f19374b;
        AbstractC6405j.m14275c(obj2);
        return obj2.hashCode() + iHashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f19374b = obj;
        return obj;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f19373a);
        sb2.append('=');
        sb2.append(this.f19374b);
        return sb2.toString();
    }
}
