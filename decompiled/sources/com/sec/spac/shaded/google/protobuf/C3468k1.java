package com.sec.spac.shaded.google.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import p115e8.C4208e;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.k1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3468k1 {

    /* JADX INFO: renamed from: c */
    public static final C3468k1 f19234c = new C3468k1();

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f19236b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final C4208e f19235a = new C4208e(6);

    /* JADX INFO: renamed from: a */
    public final InterfaceC3480n1 m10638a(Class cls) {
        InterfaceC3480n1 interfaceC3480n1M10469A;
        ConcurrentHashMap concurrentHashMap = this.f19236b;
        Object obj = concurrentHashMap.get(cls);
        if (obj != null) {
            return (InterfaceC3480n1) obj;
        }
        C4208e c4208e = this.f19235a;
        c4208e.getClass();
        Class cls2 = AbstractC3484o1.f19257a;
        if (!AbstractC3455h0.class.isAssignableFrom(cls)) {
            Class cls3 = AbstractC3434c.f19168a;
            Class cls4 = AbstractC3484o1.f19257a;
            if (cls4 != null && !cls4.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            }
        }
        Class cls5 = AbstractC3434c.f19168a;
        if (!AbstractC3455h0.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Full runtime messages are not supported by this schema factory: ".concat(cls.getName()));
        }
        ((C3439d0) c4208e.f21324b).getClass();
        if (!AbstractC3455h0.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            C3476m1 c3476m1 = (C3476m1) AbstractC3455h0.m10568h(cls.asSubclass(AbstractC3455h0.class)).mo2151g(EnumC3451g0.BUILD_MESSAGE_INFO);
            if ((c3476m1.f19250d & 2) == 2) {
                interfaceC3480n1M10469A = new C3448f1(AbstractC3484o1.f19258b, c3476m1.f19247a);
            } else {
                C3439d0 c3439d0 = AbstractC3484o1.f19258b;
                C3439d0 c3439d1 = AbstractC3522z0.f19290a[c3476m1.m10644a().ordinal()] != 1 ? C3453g2.f19206b : null;
                if (C3444e1.f19183l == null) {
                    throw new RuntimeException("Lite gencode is primarily intended for Android use and uses sun.misc.Unsafe which is not available in the current environment. To run in this environment, you may need to switch to standard gencode.");
                }
                if (!(c3476m1 instanceof C3476m1)) {
                    c3476m1.getClass();
                    throw new ClassCastException();
                }
                interfaceC3480n1M10469A = C3444e1.m10469A(c3476m1, c3439d0, c3439d1);
            }
            byte[] bArr = AbstractC3487p0.f19263a;
            InterfaceC3480n1 interfaceC3480n1 = (InterfaceC3480n1) concurrentHashMap.putIfAbsent(cls, interfaceC3480n1M10469A);
            return interfaceC3480n1 != null ? interfaceC3480n1 : interfaceC3480n1M10469A;
        } catch (Exception e2) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e2);
        }
    }
}
