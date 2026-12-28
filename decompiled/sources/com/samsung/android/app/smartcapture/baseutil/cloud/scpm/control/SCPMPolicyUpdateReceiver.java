package com.samsung.android.app.smartcapture.baseutil.cloud.scpm.control;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.samsung.android.app.smartcapture.baseutil.cloud.scpm.policy.PolicyInfo;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/cloud/scpm/control/SCPMPolicyUpdateReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Companion", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SCPMPolicyUpdateReceiver extends BroadcastReceiver {

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/cloud/scpm/control/SCPMPolicyUpdateReceiver$Companion;", "", "<init>", "()V", "TAG", "", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Object objM20541a;
        Object next;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(intent, "intent");
        String action = intent.getAction();
        if (action == null || action.length() == 0) {
            return;
        }
        Log.m6504d("[SCPM_V2] SCPMPolicyUpdateReceiver", "onReceive() called with action=".concat(action));
        try {
            boolean zEquals = action.equals("com.samsung.android.scpm.policy.CLEAR_DATA");
            objM20541a = Unit.f28134a;
            if (zEquals) {
                SCPMPolicyHandler.f12899g.m6240a(context).m6234c();
            } else {
                PolicyInfo.INSTANCE.getClass();
                Iterator<E> it = PolicyInfo.m6241a().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!AbstractC6405j.m14274b(((PolicyInfo) next).getScpmIntentAction(), action));
                PolicyInfo policyInfo = (PolicyInfo) next;
                if (policyInfo != null) {
                    SCPMPolicyHandler.f12899g.m6240a(context).m6235d(policyInfo);
                } else {
                    objM20541a = null;
                }
            }
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            Log.m6502b("[SCPM_V2] SCPMPolicyUpdateReceiver", "onReceive() : error occurred while calling either onDataCleared()/onPolicyUpdated() . e=" + thM14262a.getMessage());
        }
    }
}
