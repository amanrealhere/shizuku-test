package p203hy;

import android.os.Looper;
import cy.AbstractC3584e;
import cy.C3580a;
import cy.C3583d;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import kotlin.jvm.internal.AbstractC6405j;
import p083d4.C3903p0;
import p534wx.AbstractC11564l;
import p534wx.C11553a;

/* JADX INFO: renamed from: hy.m */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5528m {

    /* JADX INFO: renamed from: a */
    public static final C3583d f25392a;

    static {
        String property;
        int i11 = AbstractC5534s.f25398a;
        Object next = null;
        try {
            property = System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null) {
            Boolean.parseBoolean(property);
        }
        try {
            Iterator it = Arrays.asList(new C3580a()).iterator();
            AbstractC6405j.m14278f(it, "<this>");
            Iterator it2 = AbstractC11564l.m20819l(new C11553a(new C3903p0(4, it))).iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    ((C3580a) next).getClass();
                    do {
                        ((C3580a) it2.next()).getClass();
                    } while (it2.hasNext());
                }
            }
            if (((C3580a) next) == null) {
                throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
            }
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper == null) {
                throw new IllegalStateException("The main looper is not available");
            }
            f25392a = new C3583d(AbstractC3584e.m10802a(mainLooper));
        } catch (Throwable th2) {
            throw new ServiceConfigurationError(th2.getMessage(), th2);
        }
    }
}
