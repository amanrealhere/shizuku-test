package p116e9;

import android.content.Context;
import android.os.Looper;
import ca.C1610h;
import ca.C1615m;
import java.util.Collections;
import java.util.Set;
import p004a3.C0076d;
import p004a3.C0080h;
import p143f9.C4667a;
import p143f9.C4668a0;
import p143f9.C4669b;
import p143f9.C4671d;
import p143f9.C4674g;
import p143f9.C4678k;
import p143f9.C4689v;
import p143f9.C4693z;
import p172g9.AbstractC5116s;
import p419r9.HandlerC8928e;
import p600z.C12937f;

/* JADX INFO: renamed from: e9.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4214f {

    /* JADX INFO: renamed from: a */
    public final Context f21330a;

    /* JADX INFO: renamed from: b */
    public final String f21331b;

    /* JADX INFO: renamed from: c */
    public final C0080h f21332c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC4210b f21333d;

    /* JADX INFO: renamed from: e */
    public final C4669b f21334e;

    /* JADX INFO: renamed from: f */
    public final Looper f21335f;

    /* JADX INFO: renamed from: g */
    public final int f21336g;

    /* JADX INFO: renamed from: h */
    public final C4667a f21337h;

    /* JADX INFO: renamed from: i */
    public final C4671d f21338i;

    public AbstractC4214f(Context context, C0080h c0080h, InterfaceC4210b interfaceC4210b, C4213e c4213e) {
        AbstractC5116s.m12596f(context, "Null context is not permitted.");
        AbstractC5116s.m12596f(c0080h, "Api must not be null.");
        AbstractC5116s.m12596f(c4213e, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        AbstractC5116s.m12596f(applicationContext, "The provided context did not have an application context.");
        this.f21330a = applicationContext;
        String attributionTag = context.getAttributionTag();
        this.f21331b = attributionTag;
        this.f21332c = c0080h;
        this.f21333d = interfaceC4210b;
        this.f21335f = c4213e.f21329b;
        this.f21334e = new C4669b(c0080h, interfaceC4210b, attributionTag);
        C4671d c4671dM12118f = C4671d.m12118f(applicationContext);
        this.f21338i = c4671dM12118f;
        this.f21336g = c4671dM12118f.f22879h.getAndIncrement();
        this.f21337h = c4213e.f21328a;
        HandlerC8928e handlerC8928e = c4671dM12118f.f22884m;
        handlerC8928e.sendMessage(handlerC8928e.obtainMessage(7, this));
    }

    /* JADX INFO: renamed from: a */
    public final C0076d m11680a() {
        C0076d c0076d = new C0076d(18, false);
        Set set = Collections.EMPTY_SET;
        if (((C12937f) c0076d.f178b) == null) {
            c0076d.f178b = new C12937f(null);
        }
        ((C12937f) c0076d.f178b).addAll(set);
        Context context = this.f21330a;
        c0076d.f180d = context.getClass().getName();
        c0076d.f179c = context.getPackageName();
        return c0076d;
    }

    /* JADX INFO: renamed from: b */
    public final C1615m m11681b(C4674g c4674g) {
        C4671d c4671d = this.f21338i;
        c4671d.getClass();
        C1610h c1610h = new C1610h();
        c4671d.m12122e(c1610h, 27306, this);
        C4689v c4689v = new C4689v(new C4693z(c4674g, c1610h), c4671d.f22880i.get(), this);
        HandlerC8928e handlerC8928e = c4671d.f22884m;
        handlerC8928e.sendMessage(handlerC8928e.obtainMessage(13, c4689v));
        return c1610h.f6535a;
    }

    /* JADX INFO: renamed from: c */
    public final C1615m m11682c(int i11, C4678k c4678k) {
        C1610h c1610h = new C1610h();
        C4671d c4671d = this.f21338i;
        c4671d.getClass();
        c4671d.m12122e(c1610h, c4678k.f22894d, this);
        C4689v c4689v = new C4689v(new C4668a0(i11, c4678k, c1610h, this.f21337h), c4671d.f22880i.get(), this);
        HandlerC8928e handlerC8928e = c4671d.f22884m;
        handlerC8928e.sendMessage(handlerC8928e.obtainMessage(4, c4689v));
        return c1610h.f6535a;
    }
}
