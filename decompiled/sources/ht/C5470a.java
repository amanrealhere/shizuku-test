package ht;

import java.lang.reflect.Type;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KClass;
import p224iv.InterfaceC5857u;

/* JADX INFO: renamed from: ht.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5470a {

    /* JADX INFO: renamed from: a */
    public final KClass f25209a;

    /* JADX INFO: renamed from: b */
    public final Type f25210b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC5857u f25211c;

    public C5470a(InterfaceC5857u interfaceC5857u, Type type, KClass type2) {
        AbstractC6405j.m14278f(type2, "type");
        this.f25209a = type2;
        this.f25210b = type;
        this.f25211c = interfaceC5857u;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5470a)) {
            return false;
        }
        C5470a c5470a = (C5470a) obj;
        return AbstractC6405j.m14274b(this.f25209a, c5470a.f25209a) && AbstractC6405j.m14274b(this.f25210b, c5470a.f25210b) && AbstractC6405j.m14274b(this.f25211c, c5470a.f25211c);
    }

    public final int hashCode() {
        int iHashCode = (this.f25210b.hashCode() + (this.f25209a.hashCode() * 31)) * 31;
        InterfaceC5857u interfaceC5857u = this.f25211c;
        return iHashCode + (interfaceC5857u == null ? 0 : interfaceC5857u.hashCode());
    }

    public final String toString() {
        return "TypeInfo(type=" + this.f25209a + ", reifiedType=" + this.f25210b + ", kotlinType=" + this.f25211c + ')';
    }
}
