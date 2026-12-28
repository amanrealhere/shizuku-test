package p578y9;

import java.io.Serializable;
import p522w9.AbstractC11214o;
import p522w9.C11195n;

/* JADX INFO: renamed from: y9.l */
/* JADX INFO: loaded from: classes.dex */
public final class C12492l extends AbstractC11214o implements Serializable {

    /* JADX INFO: renamed from: b */
    public final Object f46806b;

    /* JADX INFO: renamed from: c */
    public final C11195n f46807c;

    public C12492l(Object obj, C11195n c11195n) {
        super(1, false);
        this.f46806b = obj;
        this.f46807c = c11195n;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f46806b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f46807c;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
