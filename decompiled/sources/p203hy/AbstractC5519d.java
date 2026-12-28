package p203hy;

import cy.C3581b;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;
import kotlin.jvm.internal.AbstractC6405j;
import p083d4.C3903p0;
import p534wx.AbstractC11564l;
import p534wx.C11553a;

/* JADX INFO: renamed from: hy.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5519d {

    /* JADX INFO: renamed from: a */
    public static final List f25366a;

    static {
        try {
            Iterator it = Arrays.asList(new C3581b()).iterator();
            AbstractC6405j.m14278f(it, "<this>");
            f25366a = AbstractC11564l.m20819l(new C11553a(new C3903p0(4, it)));
        } catch (Throwable th2) {
            throw new ServiceConfigurationError(th2.getMessage(), th2);
        }
    }
}
