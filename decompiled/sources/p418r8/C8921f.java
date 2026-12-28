package p418r8;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;
import p306m8.C7238b;
import p577y8.InterfaceC12294a;
import q00.C8473c;

/* JADX INFO: renamed from: r8.f */
/* JADX INFO: loaded from: classes.dex */
public final class C8921f {

    /* JADX INFO: renamed from: a */
    public final C8473c f37119a;

    /* JADX INFO: renamed from: b */
    public final C7238b f37120b;

    /* JADX INFO: renamed from: c */
    public final HashMap f37121c;

    public C8921f(Context context, C7238b c7238b) {
        C8473c c8473c = new C8473c(context);
        this.f37121c = new HashMap();
        this.f37119a = c8473c;
        this.f37120b = c7238b;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized InterfaceC8923h m18187a(String str) {
        if (this.f37121c.containsKey(str)) {
            return (InterfaceC8923h) this.f37121c.get(str);
        }
        CctBackendFactory cctBackendFactoryM17577l = this.f37119a.m17577l(str);
        if (cctBackendFactoryM17577l == null) {
            return null;
        }
        C7238b c7238b = this.f37120b;
        InterfaceC8923h interfaceC8923hCreate = cctBackendFactoryM17577l.create(new C8917b((Context) c7238b.f30697b, (InterfaceC12294a) c7238b.f30698c, (InterfaceC12294a) c7238b.f30699d, str));
        this.f37121c.put(str, interfaceC8923hCreate);
        return interfaceC8923hCreate;
    }
}
