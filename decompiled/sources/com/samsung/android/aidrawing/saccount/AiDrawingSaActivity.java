package com.samsung.android.aidrawing.saccount;

import android.content.Context;
import android.content.Intent;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import androidx.fragment.app.C0421a1;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.saccount.AiDrawingSaActivity;
import com.samsung.android.aidrawing.saccount.AiFeatureController;
import com.samsung.android.aidrawing.saccount.SAccountTokenManager;
import com.samsung.android.p064ia.support.IaConstants;
import kotlin.Metadata;
import p133f.C4444a;
import p133f.C4451h;
import p133f.InterfaceC4445b;
import p228j.AbstractActivityC5956p;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/saccount/AiDrawingSaActivity;", "Lj/p;", "<init>", "()V", "Companion", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AiDrawingSaActivity extends AbstractActivityC5956p {

    /* JADX INFO: renamed from: x2 */
    public static final /* synthetic */ int f9384x2 = 0;

    /* JADX INFO: renamed from: s2 */
    public boolean f9385s2;

    /* JADX INFO: renamed from: t2 */
    public RectF f9386t2;

    /* JADX INFO: renamed from: u2 */
    public final LoggerBase f9387u2;

    /* JADX INFO: renamed from: v2 */
    public final C4451h f9388v2;

    /* JADX INFO: renamed from: w2 */
    public final C4451h f9389w2;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/aidrawing/saccount/AiDrawingSaActivity$Companion;", "", "<init>", "()V", "NEED_CONFIRM_AI_INFO_ONLY", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public AiDrawingSaActivity() {
        Logger.f8663a.getClass();
        this.f9387u2 = Logger.Companion.m4849a("AiDrawingSaActivity");
        final int i11 = 0;
        this.f9388v2 = (C4451h) m2984v(new C0421a1(2), new InterfaceC4445b(this) { // from class: ye.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ AiDrawingSaActivity f47369b;

            {
                this.f47369b = this;
            }

            @Override // p133f.InterfaceC4445b
            /* JADX INFO: renamed from: c */
            public final void mo572c(Object obj) throws Exception {
                int i12 = i11;
                AiDrawingSaActivity aiDrawingSaActivity = this.f47369b;
                C4444a c4444a = (C4444a) obj;
                switch (i12) {
                    case 0:
                        int i13 = AiDrawingSaActivity.f9384x2;
                        if (c4444a.f21964a == -1) {
                            SAccountTokenManager.f9392a.m5017q(aiDrawingSaActivity);
                            AiFeatureController.f9390a.getClass();
                            if (!AiFeatureController.m4995c(aiDrawingSaActivity)) {
                                Settings.System.putInt(aiDrawingSaActivity.getContentResolver(), "ai_info_confirmed", 1);
                            }
                        }
                        aiDrawingSaActivity.finish();
                        break;
                    default:
                        int i14 = AiDrawingSaActivity.f9384x2;
                        if (c4444a.f21964a != -1) {
                            aiDrawingSaActivity.finish();
                        } else {
                            AiFeatureController.f9390a.getClass();
                            Settings.System.putInt(aiDrawingSaActivity.getContentResolver(), "ai_info_confirmed", 1);
                            if (!aiDrawingSaActivity.f9385s2) {
                                Intent intent = new Intent("com.msc.action.samsungaccount.SIGNIN_POPUP");
                                intent.putExtra("client_id", "voeocpsgfr");
                                aiDrawingSaActivity.f9388v2.mo1469a(intent);
                            } else {
                                aiDrawingSaActivity.finish();
                            }
                        }
                        break;
                }
            }
        });
        final int i12 = 1;
        this.f9389w2 = (C4451h) m2984v(new C0421a1(2), new InterfaceC4445b(this) { // from class: ye.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ AiDrawingSaActivity f47369b;

            {
                this.f47369b = this;
            }

            @Override // p133f.InterfaceC4445b
            /* JADX INFO: renamed from: c */
            public final void mo572c(Object obj) throws Exception {
                int i13 = i12;
                AiDrawingSaActivity aiDrawingSaActivity = this.f47369b;
                C4444a c4444a = (C4444a) obj;
                switch (i13) {
                    case 0:
                        int i14 = AiDrawingSaActivity.f9384x2;
                        if (c4444a.f21964a == -1) {
                            SAccountTokenManager.f9392a.m5017q(aiDrawingSaActivity);
                            AiFeatureController.f9390a.getClass();
                            if (!AiFeatureController.m4995c(aiDrawingSaActivity)) {
                                Settings.System.putInt(aiDrawingSaActivity.getContentResolver(), "ai_info_confirmed", 1);
                            }
                        }
                        aiDrawingSaActivity.finish();
                        break;
                    default:
                        int i15 = AiDrawingSaActivity.f9384x2;
                        if (c4444a.f21964a != -1) {
                            aiDrawingSaActivity.finish();
                        } else {
                            AiFeatureController.f9390a.getClass();
                            Settings.System.putInt(aiDrawingSaActivity.getContentResolver(), "ai_info_confirmed", 1);
                            if (!aiDrawingSaActivity.f9385s2) {
                                Intent intent = new Intent("com.msc.action.samsungaccount.SIGNIN_POPUP");
                                intent.putExtra("client_id", "voeocpsgfr");
                                aiDrawingSaActivity.f9388v2.mo1469a(intent);
                            } else {
                                aiDrawingSaActivity.finish();
                            }
                        }
                        break;
                }
            }
        });
    }

    @Override // androidx.fragment.app.AbstractActivityC0464l0, p039c.AbstractActivityC1250l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f9385s2 = getIntent().getBooleanExtra("need_confirm_ai_info_only", false);
        this.f9386t2 = (RectF) getIntent().getParcelableExtra("imageRect", RectF.class);
        getWindow().setStatusBarColor(0);
        getWindow().setNavigationBarColor(0);
        getWindow().setFlags(512, 512);
        getWindow().setDecorFitsSystemWindows(false);
        SAccountTokenManager.f9392a.getClass();
        boolean zM5006j = SAccountTokenManager.m5006j(this);
        LoggerBase loggerBase = this.f9387u2;
        if (zM5006j) {
            AiFeatureController.f9390a.getClass();
            if (AiFeatureController.m4995c(this)) {
                loggerBase.m4853d("Log in", new Object[0]);
                return;
            }
        }
        try {
            Intent intent = new Intent("com.samsung.android.settings.action.INTELLIGENCE_SERVICE_SETTINGS");
            Context applicationContext = getApplicationContext();
            intent.putExtra("com.samsung.android.app.smartcapture", applicationContext != null ? applicationContext.getPackageName() : null);
            Context applicationContext2 = getApplicationContext();
            intent.putExtra(IaConstants.KEY_CALLING_PACKAGE, applicationContext2 != null ? applicationContext2.getPackageName() : null);
            intent.setPackage("com.android.settings");
            this.f9389w2.mo1469a(intent);
        } catch (Exception e2) {
            loggerBase.m4851b(e2, AbstractC10177l0.m19440f(e2, "exception on checkAndLaunch:"), new Object[0]);
        }
    }

    @Override // p228j.AbstractActivityC5956p, androidx.fragment.app.AbstractActivityC0464l0, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        SAccountTokenManager.f9392a.getClass();
        boolean zM5006j = SAccountTokenManager.m5006j(this);
        LoggerBase loggerBase = this.f9387u2;
        if (zM5006j) {
            AiFeatureController.f9390a.getClass();
            if (AiFeatureController.m4995c(this)) {
                loggerBase.m4853d("login success. start AiDrawing.", new Object[0]);
                Intent intent = new Intent(this, (Class<?>) DrawingActivity.class);
                intent.setFlags(268468224);
                FlowFactory.f8474a.getClass();
                String str = (String) FlowFactory.f8475b.f8632Q.f8585F.f21943a.getValue();
                intent.putExtra("initialImage", (Uri) getIntent().getParcelableExtra("initialImage", Uri.class));
                intent.putExtra("imageRect", this.f9386t2);
                intent.putExtra("drawingMode", str);
                startActivity(intent);
                return;
            }
        }
        loggerBase.m4853d("login failed. finish()", new Object[0]);
    }
}
