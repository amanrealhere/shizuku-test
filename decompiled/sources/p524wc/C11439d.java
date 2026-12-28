package p524wc;

import java.util.Date;
import java.util.HashMap;
import p476uc.InterfaceC10369d;
import vc.InterfaceC10749a;

/* JADX INFO: renamed from: wc.d */
/* JADX INFO: loaded from: classes.dex */
public final class C11439d implements InterfaceC10749a {

    /* JADX INFO: renamed from: e */
    public static final C11438c f44346e = new C11438c();

    /* JADX INFO: renamed from: a */
    public final HashMap f44347a;

    /* JADX INFO: renamed from: b */
    public final HashMap f44348b;

    /* JADX INFO: renamed from: c */
    public final C11436a f44349c;

    /* JADX INFO: renamed from: d */
    public boolean f44350d;

    public C11439d() {
        HashMap map = new HashMap();
        this.f44347a = map;
        HashMap map2 = new HashMap();
        this.f44348b = map2;
        this.f44349c = C11436a.f44341a;
        this.f44350d = false;
        map2.put(String.class, C11437b.f44342b);
        map.remove(String.class);
        map2.put(Boolean.class, C11437b.f44343c);
        map.remove(Boolean.class);
        map2.put(Date.class, f44346e);
        map.remove(Date.class);
    }

    @Override // vc.InterfaceC10749a
    /* JADX INFO: renamed from: e */
    public final InterfaceC10749a mo15555e(Class cls, InterfaceC10369d interfaceC10369d) {
        this.f44347a.put(cls, interfaceC10369d);
        this.f44348b.remove(cls);
        return this;
    }
}
