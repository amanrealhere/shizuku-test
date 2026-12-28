package p389q8;

import android.content.Context;
import bw.C1219i;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import p004a3.AbstractC0073a;
import p306m8.C7238b;
import p319n8.C7514b;
import p339o8.C7833a;
import p359ow.C8056e;
import p367p5.RunnableC8139i;
import p473u8.InterfaceC10054c;
import p474u9.C10205n6;
import p577y8.InterfaceC12294a;

/* JADX INFO: renamed from: q8.i */
/* JADX INFO: loaded from: classes.dex */
public final class C8548i {

    /* JADX INFO: renamed from: e */
    public static volatile C8542c f36144e;

    /* JADX INFO: renamed from: a */
    public final InterfaceC12294a f36145a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12294a f36146b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC10054c f36147c;

    /* JADX INFO: renamed from: d */
    public final C1219i f36148d;

    public C8548i(InterfaceC12294a interfaceC12294a, InterfaceC12294a interfaceC12294a2, InterfaceC10054c interfaceC10054c, C1219i c1219i, C10205n6 c10205n6) {
        this.f36145a = interfaceC12294a;
        this.f36146b = interfaceC12294a2;
        this.f36147c = interfaceC10054c;
        this.f36148d = c1219i;
        ((Executor) c10205n6.f41256a).execute(new RunnableC8139i(16, c10205n6));
    }

    /* JADX INFO: renamed from: a */
    public static C8548i m17638a() {
        C8542c c8542c = f36144e;
        if (c8542c != null) {
            return (C8548i) c8542c.f36135e.get();
        }
        throw new IllegalStateException("Not initialized!");
    }

    /* JADX INFO: renamed from: b */
    public static void m17639b(Context context) {
        if (f36144e == null) {
            synchronized (C8548i.class) {
                try {
                    if (f36144e == null) {
                        C8056e c8056e = new C8056e((char) 0, 5);
                        context.getClass();
                        c8056e.f34116b = context;
                        f36144e = c8056e.m17150N();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final C7238b m17640c(InterfaceC8543d interfaceC8543d) {
        byte[] bytes;
        Set setUnmodifiableSet = interfaceC8543d != null ? Collections.unmodifiableSet(C7833a.f32643d) : Collections.singleton(new C7514b("proto"));
        C7238b c7238bM17636a = C8541b.m17636a();
        interfaceC8543d.getClass();
        c7238bM17636a.f30697b = "cct";
        C7833a c7833a = (C7833a) interfaceC8543d;
        String str = c7833a.f32645a;
        String str2 = c7833a.f32646b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = AbstractC0073a.m162n("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        c7238bM17636a.f30698c = bytes;
        return new C7238b(setUnmodifiableSet, c7238bM17636a.m15557i(), this, 10);
    }
}
