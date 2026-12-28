package p575y5;

import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;
import p509vt.C10806c;
import t00.C9699a;

/* JADX INFO: renamed from: y5.a */
/* JADX INFO: loaded from: classes.dex */
public final class C12275a {

    /* JADX INFO: renamed from: c */
    public static final C10806c f46531c = new C10806c((byte) 0, 20);

    /* JADX INFO: renamed from: d */
    public static final LinkedHashMap f46532d = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public final ReentrantLock f46533a;

    /* JADX INFO: renamed from: b */
    public final C9699a f46534b;

    public C12275a(String str, boolean z9) {
        ReentrantLock reentrantLock;
        synchronized (f46531c) {
            try {
                LinkedHashMap linkedHashMap = f46532d;
                Object reentrantLock2 = linkedHashMap.get(str);
                if (reentrantLock2 == null) {
                    reentrantLock2 = new ReentrantLock();
                    linkedHashMap.put(str, reentrantLock2);
                }
                reentrantLock = (ReentrantLock) reentrantLock2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f46533a = reentrantLock;
        this.f46534b = z9 ? new C9699a(str, 20) : null;
    }
}
