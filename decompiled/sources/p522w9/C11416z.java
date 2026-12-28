package p522w9;

import java.io.Serializable;

/* JADX INFO: renamed from: w9.z */
/* JADX INFO: loaded from: classes.dex */
public final class C11416z extends AbstractC11214o implements Serializable {

    /* JADX INFO: renamed from: b */
    public final Object f44311b;

    /* JADX INFO: renamed from: c */
    public final Object f44312c;

    public C11416z(Object obj, Object obj2) {
        super(0, false);
        this.f44311b = obj;
        this.f44312c = obj2;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f44311b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f44312c;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
