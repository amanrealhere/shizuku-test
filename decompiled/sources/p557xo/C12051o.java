package p557xo;

import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p578y9.AbstractC12756zc;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: xo.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C12051o extends AbstractC12756zc {

    /* JADX INFO: renamed from: a */
    public final List f45896a;

    public C12051o(List list) {
        this.f45896a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C12051o) && AbstractC6405j.m14274b(this.f45896a, ((C12051o) obj).f45896a);
    }

    public final int hashCode() {
        return this.f45896a.hashCode();
    }

    public final String toString() {
        return AbstractC8471a.m17549j("Parts(parts=", ")", this.f45896a);
    }
}
