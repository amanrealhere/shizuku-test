package p410qz;

import c50.C1558b;
import java.io.IOException;
import java.util.Enumeration;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: qz.t1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8794t1 implements Enumeration {

    /* JADX INFO: renamed from: a */
    public C8765k f36723a;

    /* JADX INFO: renamed from: b */
    public AbstractC8792t f36724b;

    /* JADX INFO: renamed from: a */
    public final AbstractC8792t m18034a() {
        try {
            return this.f36723a.m17990e();
        } catch (IOException e2) {
            throw new C1558b(2, e2, "malformed ASN.1: " + e2);
        }
    }

    @Override // java.util.Enumeration
    public final boolean hasMoreElements() {
        return this.f36724b != null;
    }

    @Override // java.util.Enumeration
    public final Object nextElement() {
        AbstractC8792t abstractC8792t = this.f36724b;
        if (abstractC8792t == null) {
            throw new NoSuchElementException();
        }
        this.f36724b = m18034a();
        return abstractC8792t;
    }
}
