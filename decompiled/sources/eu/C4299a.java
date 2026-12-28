package eu;

import au.EnumC0781a;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.util.concurrent.atomic.AtomicReference;
import p530wt.InterfaceC11516b;
import p562xt.InterfaceC12092a;

/* JADX INFO: renamed from: eu.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4299a extends AtomicReference implements InterfaceC12092a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC11516b f21562a;

    public C4299a(InterfaceC11516b interfaceC11516b) {
        this.f21562a = interfaceC11516b;
    }

    /* JADX INFO: renamed from: a */
    public final void m11762a() {
        InterfaceC12092a interfaceC12092a;
        Object obj = get();
        EnumC0781a enumC0781a = EnumC0781a.DISPOSED;
        if (obj == enumC0781a || (interfaceC12092a = (InterfaceC12092a) getAndSet(enumC0781a)) == enumC0781a) {
            return;
        }
        try {
            this.f21562a.onComplete();
        } finally {
            if (interfaceC12092a != null) {
                interfaceC12092a.dispose();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m11763b(Object obj) {
        InterfaceC12092a interfaceC12092a;
        InterfaceC11516b interfaceC11516b = this.f21562a;
        Object obj2 = get();
        EnumC0781a enumC0781a = EnumC0781a.DISPOSED;
        if (obj2 == enumC0781a || (interfaceC12092a = (InterfaceC12092a) getAndSet(enumC0781a)) == enumC0781a) {
            return;
        }
        try {
            interfaceC11516b.onSuccess(obj);
        } finally {
            if (interfaceC12092a != null) {
                interfaceC12092a.dispose();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m11764c(Throwable th2) {
        InterfaceC12092a interfaceC12092a;
        Object obj = get();
        EnumC0781a enumC0781a = EnumC0781a.DISPOSED;
        if (obj == enumC0781a || (interfaceC12092a = (InterfaceC12092a) getAndSet(enumC0781a)) == enumC0781a) {
            return false;
        }
        try {
            this.f21562a.onError(th2);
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
        return C4299a.class.getSimpleName() + "{" + super.toString() + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT;
    }
}
