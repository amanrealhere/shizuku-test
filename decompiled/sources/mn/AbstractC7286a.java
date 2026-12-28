package mn;

import android.content.Context;
import com.samsung.android.scs.p069ai.sdkcommon.tts.C2848a;
import java.util.function.Supplier;
import p271kx.C6455o;

/* JADX INFO: renamed from: mn.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7286a {

    /* JADX INFO: renamed from: a */
    public static final C6455o f30820a;

    static {
        C6455o c6455o = new C6455o(8, false);
        c6455o.f28242b = new C2848a(29);
        c6455o.f28243c = new C2848a(29);
        f30820a = c6455o;
    }

    /* JADX INFO: renamed from: a */
    public static Context m15613a() {
        return (Context) ((Supplier) f30820a.f28243c).get();
    }
}
