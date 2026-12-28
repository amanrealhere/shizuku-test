package p021ay;

import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: ay.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C0925t {

    /* JADX INFO: renamed from: a */
    public final Object f3974a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0895j f3975b;

    /* JADX INFO: renamed from: c */
    public final Function3 f3976c;

    /* JADX INFO: renamed from: d */
    public final Object f3977d;

    /* JADX INFO: renamed from: e */
    public final Throwable f3978e;

    public C0925t(Object obj, InterfaceC0895j interfaceC0895j, Function3 function3, Object obj2, Throwable th2) {
        this.f3974a = obj;
        this.f3975b = interfaceC0895j;
        this.f3976c = function3;
        this.f3977d = obj2;
        this.f3978e = th2;
    }

    /* JADX INFO: renamed from: a */
    public static C0925t m2469a(C0925t c0925t, InterfaceC0895j interfaceC0895j, Throwable th2, int i11) {
        Object obj = c0925t.f3974a;
        if ((i11 & 2) != 0) {
            interfaceC0895j = c0925t.f3975b;
        }
        InterfaceC0895j interfaceC0895j2 = interfaceC0895j;
        Function3 function3 = c0925t.f3976c;
        Object obj2 = c0925t.f3977d;
        if ((i11 & 16) != 0) {
            th2 = c0925t.f3978e;
        }
        return new C0925t(obj, interfaceC0895j2, function3, obj2, th2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0925t)) {
            return false;
        }
        C0925t c0925t = (C0925t) obj;
        return AbstractC6405j.m14274b(this.f3974a, c0925t.f3974a) && AbstractC6405j.m14274b(this.f3975b, c0925t.f3975b) && AbstractC6405j.m14274b(this.f3976c, c0925t.f3976c) && AbstractC6405j.m14274b(this.f3977d, c0925t.f3977d) && AbstractC6405j.m14274b(this.f3978e, c0925t.f3978e);
    }

    public final int hashCode() {
        Object obj = this.f3974a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        InterfaceC0895j interfaceC0895j = this.f3975b;
        int iHashCode2 = (iHashCode + (interfaceC0895j == null ? 0 : interfaceC0895j.hashCode())) * 31;
        Function3 function3 = this.f3976c;
        int iHashCode3 = (iHashCode2 + (function3 == null ? 0 : function3.hashCode())) * 31;
        Object obj2 = this.f3977d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th2 = this.f3978e;
        return iHashCode4 + (th2 != null ? th2.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f3974a + ", cancelHandler=" + this.f3975b + ", onCancellation=" + this.f3976c + ", idempotentResume=" + this.f3977d + ", cancelCause=" + this.f3978e + ')';
    }

    public /* synthetic */ C0925t(Object obj, InterfaceC0895j interfaceC0895j, Function3 function3, Throwable th2, int i11) {
        this(obj, (i11 & 2) != 0 ? null : interfaceC0895j, (i11 & 4) != 0 ? null : function3, (Object) null, (i11 & 16) != 0 ? null : th2);
    }
}
