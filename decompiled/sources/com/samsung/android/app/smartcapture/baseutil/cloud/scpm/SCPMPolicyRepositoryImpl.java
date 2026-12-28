package com.samsung.android.app.smartcapture.baseutil.cloud.scpm;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import com.samsung.android.app.smartcapture.baseutil.cloud.scpm.policy.PolicyInfo;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p578y9.AbstractC12489ke;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/cloud/scpm/SCPMPolicyRepositoryImpl;", "", "Companion", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SCPMPolicyRepositoryImpl {

    /* JADX INFO: renamed from: b */
    public static final Companion f12893b = new Companion(0);

    /* JADX INFO: renamed from: a */
    public final Context f12894a;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/cloud/scpm/SCPMPolicyRepositoryImpl$Companion;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "URI", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    public SCPMPolicyRepositoryImpl(Context context) {
        this.f12894a = context;
    }

    /* JADX INFO: renamed from: a */
    public final String m6227a(PolicyInfo policy) {
        String string;
        AbstractC6405j.m14278f(policy, "policy");
        Bundle bundleM6228b = m6228b("get_policy_file", policy);
        if (bundleM6228b == null || (string = bundleM6228b.getString("scpm_response")) == null) {
            return null;
        }
        return string;
    }

    /* JADX INFO: renamed from: b */
    public final Bundle m6228b(String str, PolicyInfo policyInfo) {
        Log.m6501a("[SCPM_V2] SCPMPolicyRepositoryImpl", "sendCommand(): [" + policyInfo + "] calling method=" + str + " ");
        Bundle bundle = new Bundle();
        bundle.putString("policy_name", policyInfo.name());
        Uri uri = Uri.parse("content://com.samsung.android.app.smartcapture.scpmpolicy.provider");
        AbstractC6405j.m14277e(uri, "parse(...)");
        Context context = this.f12894a;
        try {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uri);
            if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
                return null;
            }
            try {
                Bundle bundleCall = contentProviderClientAcquireUnstableContentProviderClient.call(str, context.getPackageName(), bundle);
                AbstractC12489ke.m21999a(contentProviderClientAcquireUnstableContentProviderClient, null);
                return bundleCall;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC12489ke.m21999a(contentProviderClientAcquireUnstableContentProviderClient, th2);
                    throw th3;
                }
            }
        } catch (Exception e2) {
            Log.m6502b("[SCPM_V2] SCPMPolicyRepositoryImpl", "Error in calling SCPMPolicyContentProvider method=" + str + " . e=" + e2);
            return null;
        }
    }
}
