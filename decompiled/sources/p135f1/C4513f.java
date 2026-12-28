package p135f1;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: f1.f */
/* JADX INFO: loaded from: classes.dex */
public final class C4513f implements InterfaceC4519l {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4519l f22163a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4519l f22164b;

    public C4513f(InterfaceC4519l interfaceC4519l, InterfaceC4519l interfaceC4519l2) {
        this.f22163a = interfaceC4519l;
        this.f22164b = interfaceC4519l2;
    }

    @Override // p135f1.InterfaceC4519l
    /* JADX INFO: renamed from: b */
    public final Object mo11930b(Object obj, Function2 function2) {
        return this.f22164b.mo11930b(this.f22163a.mo11930b(obj, function2), function2);
    }

    @Override // p135f1.InterfaceC4519l
    /* JADX INFO: renamed from: c */
    public final boolean mo11931c(Function1 function1) {
        return this.f22163a.mo11931c(function1) && this.f22164b.mo11931c(function1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4513f)) {
            return false;
        }
        C4513f c4513f = (C4513f) obj;
        return AbstractC6405j.m14274b(this.f22163a, c4513f.f22163a) && AbstractC6405j.m14274b(this.f22164b, c4513f.f22164b);
    }

    public final int hashCode() {
        return (this.f22164b.hashCode() * 31) + this.f22163a.hashCode();
    }

    public final String toString() {
        return AbstractC8471a.m17550k(new StringBuilder("["), (String) mo11930b("", C4512e.f22162b), ']');
    }
}
