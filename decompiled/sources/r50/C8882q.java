package r50;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p461tq.InterfaceC9846l;

/* JADX INFO: renamed from: r50.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C8882q {

    /* JADX INFO: renamed from: a */
    public final Object f37030a;

    /* JADX INFO: renamed from: b */
    public final Method f37031b;

    /* JADX INFO: renamed from: c */
    public final List f37032c;

    public C8882q(Object obj, Method method, ArrayList arrayList) {
        this.f37030a = obj;
        this.f37031b = method;
        this.f37032c = Collections.unmodifiableList(arrayList);
    }

    public final String toString() {
        return String.format("%s.%s() %s", InterfaceC9846l.class.getName(), this.f37031b.getName(), this.f37032c);
    }
}
