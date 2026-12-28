package p474u9;

import android.content.Context;
import ca.C1615m;
import java.util.HashMap;
import md.AbstractC7248c;
import md.C7252g;
import md.C7256k;
import p390q9.C8553d;
import p457t9.CallableC9775p;
import p457t9.CallableC9776q;

/* JADX INFO: renamed from: u9.b9 */
/* JADX INFO: loaded from: classes.dex */
public final class C10076b9 {

    /* JADX INFO: renamed from: i */
    public static C10186l9 f41120i;

    /* JADX INFO: renamed from: j */
    public static final C10077c f41121j;

    /* JADX INFO: renamed from: a */
    public final String f41122a;

    /* JADX INFO: renamed from: b */
    public final String f41123b;

    /* JADX INFO: renamed from: c */
    public final C10328z8 f41124c;

    /* JADX INFO: renamed from: d */
    public final C7256k f41125d;

    /* JADX INFO: renamed from: e */
    public final C1615m f41126e;

    /* JADX INFO: renamed from: f */
    public final C1615m f41127f;

    /* JADX INFO: renamed from: g */
    public final String f41128g;

    /* JADX INFO: renamed from: h */
    public final int f41129h;

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        f41121j = new C10077c(0, objArr);
    }

    public C10076b9(Context context, C7256k c7256k, C10328z8 c10328z8) {
        new HashMap();
        new HashMap();
        this.f41122a = context.getPackageName();
        this.f41123b = AbstractC7248c.m15597a(context);
        this.f41125d = c7256k;
        this.f41124c = c10328z8;
        C10120f9.m19363b();
        this.f41128g = "play-services-mlkit-language-id";
        C7252g c7252gM15602a = C7252g.m15602a();
        CallableC9775p callableC9775p = new CallableC9775p(1, this);
        c7252gM15602a.getClass();
        this.f41126e = C7252g.m15603b(callableC9775p);
        C7252g c7252gM15602a2 = C7252g.m15602a();
        c7256k.getClass();
        CallableC9776q callableC9776q = new CallableC9776q(c7256k, 1);
        c7252gM15602a2.getClass();
        this.f41127f = C7252g.m15603b(callableC9776q);
        C10077c c10077c = f41121j;
        this.f41129h = c10077c.containsKey("play-services-mlkit-language-id") ? C8553d.m17643d(context, (String) c10077c.get("play-services-mlkit-language-id"), false) : -1;
    }
}
