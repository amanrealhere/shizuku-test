package p522w9;

import android.os.IBinder;
import android.os.IInterface;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.Serializable;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import p021ay.AbstractC0878d0;
import p203hy.C5518c;
import p292lp.C6803g0;
import p305m7.BinderC7227p;
import p305m7.C7223l;
import p305m7.C7226o;
import p305m7.C7228q;
import p305m7.InterfaceC7225n;
import p405qu.C8704h;
import p545x9.AbstractC11698d8;
import p545x9.AbstractC11960z6;
import p602z2.C12978n;
import p602z2.C12979o;
import p606z6.C13066y;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: w9.lf */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11173lf {
    /* JADX WARN: Code duplicated, block: B:33:0x008b A[Catch: all -> 0x0097, TryCatch #1 {all -> 0x0097, blocks: (B:31:0x0087, B:33:0x008b, B:36:0x0099), top: B:46:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v9, types: [byte[], java.io.Serializable] */
    /* JADX INFO: renamed from: a */
    public static final Serializable m20473a(IInterface iInterface, InterfaceC7225n interfaceC7225n, AbstractC9529c abstractC9529c) {
        C7226o c7226o;
        C6415t c6415t;
        Throwable th2;
        IBinder iBinder;
        if (abstractC9529c instanceof C7226o) {
            c7226o = (C7226o) abstractC9529c;
            int i11 = c7226o.f30668L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7226o.f30668L = i11 - Integer.MIN_VALUE;
            } else {
                c7226o = new C7226o(abstractC9529c);
            }
        } else {
            c7226o = new C7226o(abstractC9529c);
        }
        Object obj = c7226o.f30667H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7226o.f30668L;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            C6415t c6415t2 = new C6415t();
            IBinder iBinderAsBinder = iInterface.asBinder();
            try {
                c7226o.f30669e = iInterface;
                c7226o.f30670f = c6415t2;
                c7226o.f30671s = iBinderAsBinder;
                c7226o.f30668L = 1;
                C8704h c8704h = new C8704h(AbstractC11698d8.m20977b(c7226o));
                C7228q c7228q = new C7228q(c8704h);
                c6415t2.f28155a = c7228q;
                iBinderAsBinder.linkToDeath(c7228q, 0);
                interfaceC7225n.mo43m(iInterface, new BinderC7227p(c8704h));
                Object objM17859b = c8704h.m17859b();
                if (objM17859b == enumC9174a) {
                    return enumC9174a;
                }
                c6415t = c6415t2;
                obj = objM17859b;
                iBinder = iBinderAsBinder;
            } catch (Throwable th3) {
                c6415t = c6415t2;
                th2 = th3;
                iBinder = iBinderAsBinder;
                if (!(th2 instanceof CancellationException)) {
                    C13066y.m22547e().m22552d(C7223l.f30657e, "Unable to execute", th2);
                }
                throw th2;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            iBinder = c7226o.f30671s;
            c6415t = c7226o.f30670f;
            try {
                AbstractC11267qe.m20542b(obj);
            } catch (Throwable th4) {
                th2 = th4;
                try {
                    if (!(th2 instanceof CancellationException)) {
                        C13066y.m22547e().m22552d(C7223l.f30657e, "Unable to execute", th2);
                    }
                    throw th2;
                } catch (Throwable th5) {
                    IBinder.DeathRecipient deathRecipient = (IBinder.DeathRecipient) c6415t.f28155a;
                    if (deathRecipient != null) {
                        AbstractC6405j.m14275c(iBinder);
                        try {
                            iBinder.unlinkToDeath(deathRecipient, 0);
                        } catch (NoSuchElementException unused) {
                        }
                    }
                    throw th5;
                }
            }
        }
        ?? r11 = (byte[]) obj;
        IBinder.DeathRecipient deathRecipient2 = (IBinder.DeathRecipient) c6415t.f28155a;
        if (deathRecipient2 != null) {
            AbstractC6405j.m14275c(iBinder);
            try {
                iBinder.unlinkToDeath(deathRecipient2, 0);
            } catch (NoSuchElementException unused2) {
            }
        }
        return r11;
    }

    /* JADX INFO: renamed from: b */
    public static final C12978n m20474b(Executor executor, ListenableFuture iInterface, InterfaceC7225n interfaceC7225n) {
        AbstractC6405j.m14278f(executor, "executor");
        AbstractC6405j.m14278f(iInterface, "iInterface");
        C5518c c5518c = C12979o.f47982a;
        return C12979o.m22517a(AbstractC11960z6.m21366c(AbstractC0878d0.m2362d(), AbstractC0878d0.m2376r(executor)), false, new C6803g0(iInterface, interfaceC7225n, null, 1));
    }
}
