package md;

import android.content.Context;
import g10.C5031p;
import java.util.UUID;
import p509vt.C10806c;
import sc.C9434a;
import sc.C9441h;

/* JADX INFO: renamed from: md.k */
/* JADX INFO: loaded from: classes.dex */
public final class C7256k {

    /* JADX INFO: renamed from: b */
    public static final C9434a f30731b;

    /* JADX INFO: renamed from: a */
    public final Context f30732a;

    static {
        C5031p c5031pM18594a = C9434a.m18594a(C7256k.class);
        c5031pM18594a.m12497g(new C9441h(1, 0, C7253h.class));
        c5031pM18594a.m12497g(new C9441h(1, 0, Context.class));
        c5031pM18594a.f23749e = new C10806c((byte) 0, 11);
        f30731b = c5031pM18594a.m12499j();
    }

    public C7256k(Context context) {
        this.f30732a = context;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized String m15612a() {
        String string = this.f30732a.getSharedPreferences("com.google.mlkit.internal", 0).getString("ml_sdk_instance_id", null);
        if (string != null) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        this.f30732a.getSharedPreferences("com.google.mlkit.internal", 0).edit().putString("ml_sdk_instance_id", string2).apply();
        return string2;
    }
}
