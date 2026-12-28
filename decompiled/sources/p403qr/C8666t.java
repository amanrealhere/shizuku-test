package p403qr;

import ec.C4223b;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: qr.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C8666t {

    /* JADX INFO: renamed from: c */
    public static final C4223b f36444c = new C4223b(String.valueOf(','));

    /* JADX INFO: renamed from: d */
    public static final C8666t f36445d = new C8666t(C8633i.f36378b, false, new C8666t(new C8633i(2), true, new C8666t()));

    /* JADX INFO: renamed from: a */
    public final Map f36446a;

    /* JADX INFO: renamed from: b */
    public final byte[] f36447b;

    public C8666t(InterfaceC8636j interfaceC8636j, boolean z9, C8666t c8666t) {
        String strMo17771f = interfaceC8636j.mo17771f();
        AbstractC12580pf.m22108e(!strMo17771f.contains(","), "Comma is currently not allowed in message encoding");
        int size = c8666t.f36446a.size();
        LinkedHashMap linkedHashMap = new LinkedHashMap(c8666t.f36446a.containsKey(interfaceC8636j.mo17771f()) ? size : size + 1);
        for (C8663s c8663s : c8666t.f36446a.values()) {
            String strMo17771f2 = c8663s.f36438a.mo17771f();
            if (!strMo17771f2.equals(strMo17771f)) {
                linkedHashMap.put(strMo17771f2, new C8663s(c8663s.f36438a, c8663s.f36439b));
            }
        }
        linkedHashMap.put(strMo17771f, new C8663s(interfaceC8636j, z9));
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        this.f36446a = mapUnmodifiableMap;
        HashSet hashSet = new HashSet(mapUnmodifiableMap.size());
        for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
            if (((C8663s) entry.getValue()).f36439b) {
                hashSet.add((String) entry.getKey());
            }
        }
        this.f36447b = f36444c.m11691a(Collections.unmodifiableSet(hashSet)).getBytes(Charset.forName("US-ASCII"));
    }

    public C8666t() {
        this.f36446a = new LinkedHashMap(0);
        this.f36447b = new byte[0];
    }
}
