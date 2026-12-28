package p156fu;

import au.EnumC0781a;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.util.concurrent.atomic.AtomicReference;
import p522w9.AbstractC10980bb;
import p530wt.InterfaceC11521g;
import p562xt.InterfaceC12092a;

/* JADX INFO: renamed from: fu.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4887a extends AtomicReference implements InterfaceC12092a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC11521g f23317a;

    public C4887a(InterfaceC11521g interfaceC11521g) {
        this.f23317a = interfaceC11521g;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12343a() {
        return ((InterfaceC12092a) get()) == EnumC0781a.DISPOSED;
    }

    /* JADX INFO: renamed from: b */
    public final void m12344b(Throwable th2) {
        InterfaceC12092a interfaceC12092a;
        Object obj = get();
        EnumC0781a enumC0781a = EnumC0781a.DISPOSED;
        if (obj == enumC0781a || (interfaceC12092a = (InterfaceC12092a) getAndSet(enumC0781a)) == enumC0781a) {
            AbstractC10980bb.m20340b(th2);
            return;
        }
        try {
            this.f23317a.onError(th2);
        } finally {
            if (interfaceC12092a != null) {
                interfaceC12092a.dispose();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m12345c(Object obj) {
        InterfaceC12092a interfaceC12092a;
        InterfaceC11521g interfaceC11521g = this.f23317a;
        Object obj2 = get();
        EnumC0781a enumC0781a = EnumC0781a.DISPOSED;
        if (obj2 == enumC0781a || (interfaceC12092a = (InterfaceC12092a) getAndSet(enumC0781a)) == enumC0781a) {
            return;
        }
        try {
            interfaceC11521g.onSuccess(obj);
        } finally {
            if (interfaceC12092a != null) {
                interfaceC12092a.dispose();
            }
        }
    }

    @Override // p562xt.InterfaceC12092a
    public final void dispose() {
        EnumC0781a.m2309a(this);
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        return C4887a.class.getSimpleName() + "{" + super.toString() + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT;
    }
}
