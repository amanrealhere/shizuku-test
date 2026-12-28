package p500v9;

import android.content.Context;
import java.util.HashMap;
import md.AbstractC7248c;
import md.C7252g;
import md.C7256k;
import p390q9.C8553d;
import p457t9.CallableC9775p;
import p457t9.CallableC9776q;
import p474u9.C10077c;

/* JADX INFO: renamed from: v9.f */
/* JADX INFO: loaded from: classes.dex */
public final class C10734f {

    /* JADX INFO: renamed from: b */
    public static final C10077c f42860b;

    /* JADX INFO: renamed from: a */
    public final String f42861a;

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        f42860b = new C10077c(1, objArr);
    }

    public C10734f(Context context, C7256k c7256k) {
        new HashMap();
        new HashMap();
        context.getPackageName();
        AbstractC7248c.m15597a(context);
        synchronized (C10736h.class) {
            if (C10736h.f42863b == null) {
                C10736h.f42863b = new C10736h(0);
            }
        }
        this.f42861a = "play-services-mlkit-language-id";
        C7252g c7252gM15602a = C7252g.m15602a();
        CallableC9775p callableC9775p = new CallableC9775p(2, this);
        c7252gM15602a.getClass();
        C7252g.m15603b(callableC9775p);
        C7252g c7252gM15602a2 = C7252g.m15602a();
        c7256k.getClass();
        CallableC9776q callableC9776q = new CallableC9776q(c7256k, 2);
        c7252gM15602a2.getClass();
        C7252g.m15603b(callableC9776q);
        C10077c c10077c = f42860b;
        if (c10077c.containsKey("play-services-mlkit-language-id")) {
            C8553d.m17643d(context, (String) c10077c.get("play-services-mlkit-language-id"), false);
        }
    }
}
