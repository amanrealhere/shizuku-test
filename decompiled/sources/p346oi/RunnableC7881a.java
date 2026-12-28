package p346oi;

import android.content.Context;
import com.samsung.android.app.smartcapture.baseutil.cloud.scpm.control.SCPMPolicyHandler;
import com.samsung.android.app.smartcapture.baseutil.cloud.scpm.policy.PolicyInfo;
import com.samsung.android.app.smartcapture.baseutil.cloud.scpm.utils.PolicyPreferences;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.io.File;

/* JADX INFO: renamed from: oi.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC7881a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f32765a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SCPMPolicyHandler f32766b;

    public /* synthetic */ RunnableC7881a(SCPMPolicyHandler sCPMPolicyHandler, int i11) {
        this.f32765a = i11;
        this.f32766b = sCPMPolicyHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f32765a;
        SCPMPolicyHandler sCPMPolicyHandler = this.f32766b;
        switch (i11) {
            case 0:
                SCPMPolicyHandler.Companion companion = SCPMPolicyHandler.f12899g;
                Log.m6501a("[SCPM_V2] SCPMPolicyHandler", "restoreDeletedPolicyFiles");
                if (sCPMPolicyHandler.m6232a()) {
                    for (PolicyInfo policyInfo : PolicyInfo.values()) {
                        PolicyPreferences policyPreferences = PolicyPreferences.f12909a;
                        Context context = sCPMPolicyHandler.f12901a;
                        policyPreferences.getClass();
                        if (!new File(PolicyPreferences.m6253c(policyInfo, context)).exists()) {
                            Log.m6504d("[SCPM_V2] SCPMPolicyHandler", "restore " + policyInfo);
                            sCPMPolicyHandler.m6235d(policyInfo);
                        }
                    }
                    return;
                }
                return;
            default:
                SCPMPolicyHandler.Companion companion2 = SCPMPolicyHandler.f12899g;
                synchronized (sCPMPolicyHandler) {
                    try {
                        Log.m6501a("[SCPM_V2] SCPMPolicyHandler", "onDataCleared(): Starting SCPM registration");
                        PolicyPreferences policyPreferences2 = PolicyPreferences.f12909a;
                        Context context2 = sCPMPolicyHandler.f12901a;
                        policyPreferences2.getClass();
                        sCPMPolicyHandler.m6236e(PolicyPreferences.m6252b(context2));
                    } catch (Exception e2) {
                        Log.m6502b("[SCPM_V2] SCPMPolicyHandler", "onDataCleared(): Error in registering with scpm after scpm data cleared e=" + e2.getMessage());
                    }
                    break;
                }
                return;
        }
    }
}
