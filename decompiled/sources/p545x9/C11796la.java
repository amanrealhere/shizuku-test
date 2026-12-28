package p545x9;

import android.content.Context;
import ca.C1615m;
import java.util.HashMap;
import md.AbstractC7248c;
import md.C7252g;
import md.C7256k;
import p390q9.C8553d;
import p457t9.CallableC9775p;
import p457t9.CallableC9776q;
import p474u9.C10077c;

/* JADX INFO: renamed from: x9.la */
/* JADX INFO: loaded from: classes.dex */
public final class C11796la {

    /* JADX INFO: renamed from: j */
    public static C11904ua f45370j;

    /* JADX INFO: renamed from: k */
    public static final C10077c f45371k;

    /* JADX INFO: renamed from: a */
    public final String f45372a;

    /* JADX INFO: renamed from: b */
    public final String f45373b;

    /* JADX INFO: renamed from: c */
    public final C11784ka f45374c;

    /* JADX INFO: renamed from: d */
    public final C7256k f45375d;

    /* JADX INFO: renamed from: e */
    public final C1615m f45376e;

    /* JADX INFO: renamed from: f */
    public final C1615m f45377f;

    /* JADX INFO: renamed from: g */
    public final String f45378g;

    /* JADX INFO: renamed from: h */
    public final int f45379h;

    /* JADX INFO: renamed from: i */
    public final HashMap f45380i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        f45371k = new C10077c(3, objArr);
    }

    public C11796la(Context context, C7256k c7256k, C11784ka c11784ka) {
        new HashMap();
        this.f45372a = context.getPackageName();
        this.f45373b = AbstractC7248c.m15597a(context);
        this.f45375d = c7256k;
        this.f45374c = c11784ka;
        C11844pa.m21164b();
        this.f45378g = "vision-common";
        C7252g c7252gM15602a = C7252g.m15602a();
        CallableC9775p callableC9775p = new CallableC9775p(4, this);
        c7252gM15602a.getClass();
        this.f45376e = C7252g.m15603b(callableC9775p);
        C7252g c7252gM15602a2 = C7252g.m15602a();
        c7256k.getClass();
        CallableC9776q callableC9776q = new CallableC9776q(c7256k, 4);
        c7252gM15602a2.getClass();
        this.f45377f = C7252g.m15603b(callableC9776q);
        C10077c c10077c = f45371k;
        this.f45379h = c10077c.containsKey("vision-common") ? C8553d.m17643d(context, (String) c10077c.get("vision-common"), false) : -1;
    }
}
