package p471u6;

import androidx.fragment.app.AbstractActivityC0464l0;
import java.math.BigInteger;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import lu.C6866o;
import p455t6.C9758k;
import p497v6.InterfaceC10686a;
import p522w9.AbstractC11248pe;
import p542x6.AbstractC11624h;
import p542x6.C11625i;
import p542x6.C11627k;

/* JADX INFO: renamed from: u6.g */
/* JADX INFO: loaded from: classes.dex */
public final class C10042g {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C10042g f41080a = new C10042g();

    /* JADX INFO: renamed from: b */
    public static final C6866o f41081b;

    /* JADX INFO: renamed from: c */
    public static final C10036a f41082c;

    static {
        AbstractC6416u.f28156a.mo14287b(InterfaceC10043h.class).mo14268k();
        f41081b = AbstractC11248pe.m20529b(C10041f.f41079b);
        f41082c = C10036a.f41062a;
    }

    /* JADX INFO: renamed from: a */
    public static C10037b m19309a(AbstractActivityC0464l0 abstractActivityC0464l0) {
        InterfaceC10686a interfaceC10686a = (InterfaceC10686a) f41081b.getValue();
        if (interfaceC10686a == null) {
            C11627k c11627k = C11627k.f45010c;
            if (C11627k.f45010c == null) {
                ReentrantLock reentrantLock = C11627k.f45011d;
                reentrantLock.lock();
                try {
                    if (C11627k.f45010c == null) {
                        C11625i c11625i = null;
                        try {
                            C9758k c9758kM20926b = AbstractC11624h.m20926b();
                            if (c9758kM20926b != null) {
                                C9758k other = C9758k.f40125f;
                                AbstractC6405j.m14278f(other, "other");
                                Object value = c9758kM20926b.f40130e.getValue();
                                AbstractC6405j.m14277e(value, "<get-bigInteger>(...)");
                                Object value2 = other.f40130e.getValue();
                                AbstractC6405j.m14277e(value2, "<get-bigInteger>(...)");
                                if (((BigInteger) value).compareTo((BigInteger) value2) >= 0) {
                                    C11625i c11625i2 = new C11625i(abstractActivityC0464l0);
                                    if (c11625i2.m20931e()) {
                                        c11625i = c11625i2;
                                    }
                                }
                            }
                        } catch (Throwable unused) {
                        }
                        C11627k.f45010c = new C11627k(c11625i);
                    }
                    reentrantLock.unlock();
                } catch (Throwable th2) {
                    reentrantLock.unlock();
                    throw th2;
                }
            }
            interfaceC10686a = C11627k.f45010c;
            AbstractC6405j.m14275c(interfaceC10686a);
        }
        int i11 = C10046k.f41087a;
        C10037b c10037b = new C10037b(interfaceC10686a);
        f41082c.getClass();
        return c10037b;
    }
}
