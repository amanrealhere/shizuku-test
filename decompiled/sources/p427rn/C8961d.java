package p427rn;

import mn.C7288c;
import p031b8.AbstractC1084g;

/* JADX INFO: renamed from: rn.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C8961d extends AbstractC1084g {

    /* JADX INFO: renamed from: c */
    public final C7288c f37278c;

    /* JADX INFO: renamed from: d */
    public final C7288c f37279d;

    /* JADX INFO: renamed from: e */
    public final C7288c f37280e;

    /* JADX INFO: renamed from: f */
    public final C7288c f37281f;

    public C8961d() {
        super("scsp.ers.preferences");
        this.f37278c = new C7288c(this, "defaultUrl", "https://api.samsungcloud.com");
        this.f37279d = new C7288c(this, "playUrl", "https://play.samsungcloud.com");
        this.f37280e = new C7288c(this, "odmUrl", "https://play.samsungcloud.com");
        this.f37281f = new C7288c(this, "expiredTime", 7200000L);
    }
}
