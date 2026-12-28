package sn;

import com.samsung.android.scs.p069ai.sdkcommon.feature.FeatureConfig;
import mn.C7288c;
import p031b8.AbstractC1084g;

/* JADX INFO: renamed from: sn.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C9470k extends AbstractC1084g {

    /* JADX INFO: renamed from: H */
    public final C7288c f38909H;

    /* JADX INFO: renamed from: L */
    public final C7288c f38910L;

    /* JADX INFO: renamed from: M */
    public final C7288c f38911M;

    /* JADX INFO: renamed from: Q */
    public final C7288c f38912Q;

    /* JADX INFO: renamed from: V1 */
    public final C7288c f38913V1;

    /* JADX INFO: renamed from: X */
    public final C7288c f38914X;

    /* JADX INFO: renamed from: Y */
    public final C7288c f38915Y;

    /* JADX INFO: renamed from: Z */
    public final C7288c f38916Z;

    /* JADX INFO: renamed from: c */
    public final C7288c f38917c;

    /* JADX INFO: renamed from: d */
    public final C7288c f38918d;

    /* JADX INFO: renamed from: e */
    public final C7288c f38919e;

    /* JADX INFO: renamed from: f */
    public final C7288c f38920f;

    /* JADX INFO: renamed from: h2 */
    public final C7288c f38921h2;

    /* JADX INFO: renamed from: i2 */
    public final C7288c f38922i2;

    /* JADX INFO: renamed from: j2 */
    public final C7288c f38923j2;

    /* JADX INFO: renamed from: k2 */
    public final C7288c f38924k2;

    /* JADX INFO: renamed from: s */
    public final C7288c f38925s;

    public C9470k() {
        super("samsungcloudsdk.preferences");
        this.f38917c = new C7288c(this, "user_token", "");
        this.f38918d = new C7288c(this, "user_token_expire_time", -1L);
        this.f38919e = new C7288c(this, "device_token", "");
        this.f38920f = new C7288c(this, "device_token_expire_time", -1L);
        this.f38925s = new C7288c(this, "hashed_uid", "");
        this.f38909H = new C7288c(this, "physical_device_id", "");
        this.f38910L = new C7288c(this, "client_device_id", "");
        this.f38911M = new C7288c(this, "push_infos", "");
        this.f38912Q = new C7288c(this, "e2eeType", "");
        this.f38914X = new C7288c(this, FeatureConfig.JSON_KEY_APP_VERSION, "");
        this.f38915Y = new C7288c(this, "sim_mcc", "");
        this.f38916Z = new C7288c(this, "sim_mnc", "");
        this.f38913V1 = new C7288c(this, "os_version", "");
        this.f38921h2 = new C7288c(this, "device_name", "");
        this.f38922i2 = new C7288c(this, "platform_version", "");
        this.f38923j2 = new C7288c(this, "county_code", "");
        this.f38924k2 = new C7288c(this, "dvcId", "");
    }

    /* JADX INFO: renamed from: X0 */
    public final void m18618X0() {
        this.f38917c.m15614a();
        this.f38918d.m15614a();
        this.f38925s.m15614a();
        this.f38911M.m15614a();
        this.f38912Q.m15614a();
    }
}
