package kotlin.jvm.internal;

import java.util.Collections;
import java.util.List;
import kotlin.reflect.KClass;
import lv.C6897e2;
import p224iv.InterfaceC5857u;

/* JADX INFO: renamed from: kotlin.jvm.internal.u */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6416u {

    /* JADX INFO: renamed from: a */
    public static final C6417v f28156a;

    /* JADX INFO: renamed from: b */
    public static final KClass[] f28157b;

    static {
        C6417v c6417v = null;
        try {
            c6417v = (C6417v) C6897e2.class.newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (c6417v == null) {
            c6417v = new C6417v();
        }
        f28156a = c6417v;
        f28157b = new KClass[0];
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC5857u m14285a(Class cls) {
        C6417v c6417v = f28156a;
        KClass kClassMo14287b = c6417v.mo14287b(cls);
        List list = Collections.EMPTY_LIST;
        return c6417v.mo14295j(kClassMo14287b);
    }
}
