package p457t9;

import android.content.Context;
import java.util.HashMap;
import java.util.Objects;
import md.AbstractC7248c;
import md.C7252g;
import md.C7256k;
import p390q9.C8553d;

/* JADX INFO: renamed from: t9.r */
/* JADX INFO: loaded from: classes.dex */
public final class C9777r {

    /* JADX INFO: renamed from: b */
    public static final C9771l f40171b = C9771l.m19013a(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);

    /* JADX INFO: renamed from: a */
    public final String f40172a;

    public C9777r(Context context, C7256k c7256k) {
        new HashMap();
        new HashMap();
        context.getPackageName();
        AbstractC7248c.m15597a(context);
        synchronized (C9781v.class) {
            if (C9781v.f40176a == null) {
                C9781v.f40176a = new C9781v();
            }
        }
        this.f40172a = "common";
        C7252g c7252gM15602a = C7252g.m15602a();
        CallableC9775p callableC9775p = new CallableC9775p(0, this);
        c7252gM15602a.getClass();
        C7252g.m15603b(callableC9775p);
        C7252g c7252gM15602a2 = C7252g.m15602a();
        Objects.requireNonNull(c7256k);
        CallableC9776q callableC9776q = new CallableC9776q(c7256k, 0);
        c7252gM15602a2.getClass();
        C7252g.m15603b(callableC9776q);
        C9771l c9771l = f40171b;
        if (c9771l.containsKey("common")) {
            C8553d.m17643d(context, (String) c9771l.get("common"), false);
        }
    }
}
