package p475ub;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: ub.a */
/* JADX INFO: loaded from: classes.dex */
public final class C10338a implements Map.Entry {

    /* JADX INFO: renamed from: a */
    public final int f41476a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C10342c f41477b;

    public C10338a(C10342c c10342c, int i11) {
        this.f41477b = c10342c;
        this.f41476a = i11;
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
        return Objects.equals(getKey(), entry.getKey()) && Objects.equals(getValue(), entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        C10342c c10342c = this.f41477b;
        int i11 = this.f41476a;
        if (i11 < 0) {
            c10342c.getClass();
            return null;
        }
        if (i11 >= c10342c.f41483a) {
            return null;
        }
        return c10342c.f41484b[i11 << 1];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        int i11;
        C10342c c10342c = this.f41477b;
        int i12 = this.f41476a;
        if (i12 < 0) {
            c10342c.getClass();
            return null;
        }
        if (i12 < c10342c.f41483a && (i11 = (i12 << 1) + 1) >= 0) {
            return c10342c.f41484b[i11];
        }
        return null;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        Object value = getValue();
        return (key != null ? key.hashCode() : 0) ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        C10342c c10342c = this.f41477b;
        int i11 = c10342c.f41483a;
        int i12 = this.f41476a;
        if (i12 < 0 || i12 >= i11) {
            throw new IndexOutOfBoundsException();
        }
        int i13 = (i12 << 1) + 1;
        Object obj2 = i13 < 0 ? null : c10342c.f41484b[i13];
        c10342c.f41484b[i13] = obj;
        return obj2;
    }
}
