package au;

import ca.C1603a;
import java.util.concurrent.atomic.AtomicReference;
import p037bu.AbstractC1204b;
import p522w9.AbstractC10980bb;
import p562xt.InterfaceC12092a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: au.a */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC0781a implements InterfaceC12092a {
    private static final /* synthetic */ EnumC0781a[] $VALUES;
    public static final EnumC0781a DISPOSED;

    static {
        EnumC0781a enumC0781a = new EnumC0781a("DISPOSED", 0);
        DISPOSED = enumC0781a;
        $VALUES = new EnumC0781a[]{enumC0781a};
    }

    /* JADX INFO: renamed from: a */
    public static boolean m2309a(AtomicReference atomicReference) {
        InterfaceC12092a interfaceC12092a;
        InterfaceC12092a interfaceC12092a2 = (InterfaceC12092a) atomicReference.get();
        EnumC0781a enumC0781a = DISPOSED;
        if (interfaceC12092a2 == enumC0781a || (interfaceC12092a = (InterfaceC12092a) atomicReference.getAndSet(enumC0781a)) == enumC0781a) {
            return false;
        }
        if (interfaceC12092a == null) {
            return true;
        }
        interfaceC12092a.dispose();
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m2310b(AtomicReference atomicReference, InterfaceC12092a interfaceC12092a) {
        InterfaceC12092a interfaceC12092a2;
        do {
            interfaceC12092a2 = (InterfaceC12092a) atomicReference.get();
            if (interfaceC12092a2 == DISPOSED) {
                if (interfaceC12092a == null) {
                    return false;
                }
                interfaceC12092a.dispose();
                return false;
            }
        } while (!atomicReference.compareAndSet(interfaceC12092a2, interfaceC12092a));
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static void m2311c(AtomicReference atomicReference, InterfaceC12092a interfaceC12092a) {
        AbstractC1204b.m2909a(interfaceC12092a, "d is null");
        if (atomicReference.compareAndSet(null, interfaceC12092a)) {
            return;
        }
        interfaceC12092a.dispose();
        if (atomicReference.get() != DISPOSED) {
            AbstractC10980bb.m20340b(new C1603a("Disposable already set!", 8));
        }
    }

    public static EnumC0781a valueOf(String str) {
        return (EnumC0781a) Enum.valueOf(EnumC0781a.class, str);
    }

    public static EnumC0781a[] values() {
        return (EnumC0781a[]) $VALUES.clone();
    }

    @Override // p562xt.InterfaceC12092a
    public final void dispose() {
    }
}
