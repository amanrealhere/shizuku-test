package p570y0;

import bv.InterfaceC1205a;
import com.sec.spac.core.domain.model.EncryptionHeader;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: y0.a */
/* JADX INFO: loaded from: classes.dex */
public class C12188a implements Map.Entry, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f46157a;

    /* JADX INFO: renamed from: b */
    public final Object f46158b;

    /* JADX INFO: renamed from: c */
    public final Object f46159c;

    public /* synthetic */ C12188a(int i11, Object obj, Object obj2) {
        this.f46157a = i11;
        this.f46158b = obj;
        this.f46159c = obj2;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        switch (this.f46157a) {
            case 0:
                Map.Entry entry = obj instanceof Map.Entry ? (Map.Entry) obj : null;
                return entry != null && AbstractC6405j.m14274b(entry.getKey(), this.f46158b) && AbstractC6405j.m14274b(entry.getValue(), getValue());
            default:
                return super.equals(obj);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        switch (this.f46157a) {
            case 0:
                return this.f46158b;
            default:
                return (String) this.f46158b;
        }
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        switch (this.f46157a) {
            case 0:
                return this.f46159c;
            default:
                return (EncryptionHeader) this.f46159c;
        }
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        switch (this.f46157a) {
            case 0:
                Object obj = this.f46158b;
                int iHashCode = obj != null ? obj.hashCode() : 0;
                Object value = getValue();
                return iHashCode ^ (value != null ? value.hashCode() : 0);
            default:
                return super.hashCode();
        }
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        switch (this.f46157a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public String toString() {
        switch (this.f46157a) {
            case 0:
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f46158b);
                sb2.append('=');
                sb2.append(getValue());
                return sb2.toString();
            default:
                return super.toString();
        }
    }
}
