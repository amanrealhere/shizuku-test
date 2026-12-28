package p525wd;

import android.graphics.Rect;
import com.samsung.context.sdk.samsunganalytics.internal.sender.AbstractC3292a;
import java.util.ArrayList;
import java.util.List;
import p191hb.C5374f;
import p578y9.AbstractC12310ae;
import p578y9.C12653tg;
import p578y9.C12672v;

/* JADX INFO: renamed from: wd.a */
/* JADX INFO: loaded from: classes.dex */
public final class C11441a extends AbstractC3292a {

    /* JADX INFO: renamed from: e */
    public final List f44357e;

    public C11441a(C12653tg c12653tg) {
        super(c12653tg.f47066a, c12653tg.f47067b, c12653tg.f47068c, c12653tg.f47069d);
        List list = c12653tg.f47072s;
        this.f44357e = AbstractC12310ae.m21842a(list == null ? new ArrayList() : list, new C5374f(20));
    }

    public C11441a(String str, Rect rect, List list, String str2, C12672v c12672v) {
        super(str, rect, list, str2);
        this.f44357e = c12672v;
    }
}
