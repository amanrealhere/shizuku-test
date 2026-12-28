package com.samsung.android.app.smartcapture.baseutil.cloud.scpm.control;

import android.content.Context;
import android.content.SharedPreferences;
import com.samsung.android.app.sdk.deepsky.objectcapture.impl.ThreadFactoryC2141a;
import com.samsung.android.app.smartcapture.baseutil.cloud.scpm.policy.PolicyInfo;
import com.samsung.android.app.smartcapture.baseutil.cloud.scpm.utils.PolicyFileCipher;
import com.samsung.android.app.smartcapture.baseutil.cloud.scpm.utils.PolicyPreferences;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.scloud.lib.platform.data.ConfigurationDataSet;
import com.samsung.android.scs.p069ai.sdkcommon.feature.FeatureConfig;
import java.io.FileDescriptor;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p261kb.RunnableC6343c;
import p346oi.RunnableC7881a;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/cloud/scpm/control/SCPMPolicyHandler;", "", "Companion", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SCPMPolicyHandler {

    /* JADX INFO: renamed from: g */
    public static final Companion f12899g = new Companion(0);

    /* JADX INFO: renamed from: h */
    public static volatile SCPMPolicyHandler f12900h;

    /* JADX INFO: renamed from: a */
    public final Context f12901a;

    /* JADX INFO: renamed from: b */
    public final PolicyFileCipher f12902b;

    /* JADX INFO: renamed from: c */
    public Set f12903c = new LinkedHashSet();

    /* JADX INFO: renamed from: d */
    public ScheduledExecutorService f12904d;

    /* JADX INFO: renamed from: e */
    public volatile ScheduledFuture f12905e;

    /* JADX INFO: renamed from: f */
    public final SCPMApiV2Impl f12906f;

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/cloud/scpm/control/SCPMPolicyHandler$Companion;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "", "DELAY_60_SECONDS", "J", "Lcom/samsung/android/app/smartcapture/baseutil/cloud/scpm/control/SCPMPolicyHandler;", "sInstance", "Lcom/samsung/android/app/smartcapture/baseutil/cloud/scpm/control/SCPMPolicyHandler;", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final SCPMPolicyHandler m6240a(Context context) {
            SCPMPolicyHandler sCPMPolicyHandler;
            SCPMPolicyHandler sCPMPolicyHandler2 = SCPMPolicyHandler.f12900h;
            if (sCPMPolicyHandler2 != null) {
                return sCPMPolicyHandler2;
            }
            synchronized (this) {
                Context applicationContext = context.getApplicationContext();
                sCPMPolicyHandler = SCPMPolicyHandler.f12900h;
                if (sCPMPolicyHandler == null) {
                    AbstractC6405j.m14275c(applicationContext);
                    sCPMPolicyHandler = new SCPMPolicyHandler(applicationContext, new PolicyFileCipher(applicationContext));
                    SCPMPolicyHandler.f12900h = sCPMPolicyHandler;
                }
            }
            return sCPMPolicyHandler;
        }

        private Companion() {
        }
    }

    public SCPMPolicyHandler(Context context, PolicyFileCipher policyFileCipher) {
        this.f12901a = context;
        this.f12902b = policyFileCipher;
        this.f12906f = new SCPMApiV2Impl(context, policyFileCipher);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m6232a() {
        if (this.f12906f.f12897c.configuration.isAvailable()) {
            return true;
        }
        Log.m6504d("[SCPM_V2] SCPMPolicyHandler", "checkSCPMV2Availability(): Returning as SCPM [V2] version api support not present in device.");
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m6233b() {
        PolicyPreferences.f12909a.getClass();
        Context context = this.f12901a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("scpm_policy_pref", 0);
        String string = sharedPreferences != null ? sharedPreferences.getString("app_token", null) : null;
        if (string == null || string.length() == 0) {
            return false;
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("scpm_policy_pref", 0);
        String string2 = sharedPreferences2 != null ? sharedPreferences2.getString(FeatureConfig.JSON_KEY_APP_VERSION, null) : null;
        String strM6252b = PolicyPreferences.m6252b(context);
        if (string2 == null || string2.length() == 0 || strM6252b.equals(string2)) {
            return true;
        }
        Log.m6501a("[SCPM_V2] SCPMPolicyHandler", "unRegisterIfNeeded(): appversion changed hence calling unRegister() . oldver=" + string2 + " , newVer=" + strM6252b);
        PolicyPreferences.m6251a(context);
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m6234c() {
        try {
            Log.m6504d("[SCPM_V2] SCPMPolicyHandler", "onDataCleared(): scpm client data cleared hence clearing pref");
            PolicyPreferences policyPreferences = PolicyPreferences.f12909a;
            Context context = this.f12901a;
            policyPreferences.getClass();
            SharedPreferences sharedPreferences = context.getSharedPreferences("scpm_policy_pref", 0);
            AbstractC6405j.m14275c(sharedPreferences);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.remove("app_token");
            editorEdit.apply();
            if (this.f12904d == null) {
                this.f12904d = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC2141a(1));
            }
            ScheduledExecutorService scheduledExecutorService = this.f12904d;
            this.f12905e = scheduledExecutorService != null ? scheduledExecutorService.schedule(new RunnableC7881a(this, 1), 60L, TimeUnit.SECONDS) : null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m6235d(PolicyInfo policyInfo) {
        Log.m6504d("[SCPM_V2] SCPMPolicyHandler", "onPolicyUpdated(): latest policy downloaded in ScpmClient policy=" + policyInfo.name());
        if (this.f12904d == null) {
            this.f12904d = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC2141a(1));
        }
        ScheduledExecutorService scheduledExecutorService = this.f12904d;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.execute(new RunnableC6343c(9, this, policyInfo));
        }
    }

    /* JADX INFO: renamed from: e */
    public final synchronized boolean m6236e(String str) {
        Log.m6504d("[SCPM_V2] SCPMPolicyHandler", "registerAndInitialize() called with appVersion=".concat(str));
        if (!this.f12906f.m6230b(str) || !this.f12906f.m6229a(str)) {
            return false;
        }
        Log.m6504d("[SCPM_V2] SCPMPolicyHandler", "registerAndInitialize() : registration and initialization done successfully");
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m6237f() {
        try {
            ScheduledFuture scheduledFuture = this.f12905e;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            PolicyPreferences policyPreferences = PolicyPreferences.f12909a;
            Context context = this.f12901a;
            policyPreferences.getClass();
            String strM6252b = PolicyPreferences.m6252b(context);
            Log.m6501a("[SCPM_V2] SCPMPolicyHandler", "registerWithSCPM() called with appVersion=".concat(strM6252b));
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean zM6236e = m6236e(strM6252b);
            if (!zM6236e) {
                PolicyPreferences.m6251a(this.f12901a);
                this.f12906f.m6231c();
            }
            Log.m6501a("[SCPM_V2] SCPMPolicyHandler", "registerWithSCPM():  registration & initialization finished with status=" + zM6236e + ". time took=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
            return zM6236e;
        } catch (Throwable th2) {
            Throwable thM14262a = Result.m14262a(AbstractC11267qe.m20541a(th2));
            if (thM14262a == null) {
                return false;
            }
            Log.m6502b("[SCPM_V2] SCPMPolicyHandler", "registerWithSCPM(): Error in registering & initializing  with Scpmn e=" + thM14262a.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m6238g(PolicyInfo policyInfo) {
        PolicyPreferences.f12909a.getClass();
        Context context = this.f12901a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("scpm_policy_pref", 0);
        String string = sharedPreferences != null ? sharedPreferences.getString("app_token", null) : null;
        if (string == null || string.length() == 0) {
            Log.m6507g("[SCPM_V2] SCPMPolicyHandler", "syncPolicyFile(): App token is either null or empty. Register again");
            m6237f();
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("scpm_policy_pref", 0);
            string = sharedPreferences2 != null ? sharedPreferences2.getString("app_token", null) : null;
        }
        if (string != null && string.length() != 0) {
            AbstractC0073a.m148D("syncPolicyFile(): Trying to sync policy file for policy=", policyInfo.name(), "[SCPM_V2] SCPMPolicyHandler");
            SCPMApiV2Impl sCPMApiV2Impl = this.f12906f;
            sCPMApiV2Impl.getClass();
            Log.m6501a("[SCPM_V2] SCPMApiV2Impl", "syncPolicyFromSCPMClient() called with token=".concat(string));
            try {
                ConfigurationDataSet data = sCPMApiV2Impl.f12897c.configuration.getData(string, policyInfo.getPolicyname());
                AbstractC6405j.m14277e(data, "getData(...)");
                Log.m6501a("[SCPM_V2] SCPMApiV2Impl", "syncPolicyFromSCPMClient() token=" + data.token + ", rcode=" + data.rcode + " result=" + data.result + " ,rmsg=" + data.rmsg + " ,filterid=" + data.filterId);
                if (data.result == 1) {
                    if (data.parcelFileDescriptor == null) {
                        Log.m6504d("[SCPM_V2] SCPMApiV2Impl", "syncPolicyFromSCPMClient() FileDescriptor is null for policy " + policyInfo.name() + ".");
                        return false;
                    }
                    String strM6253c = PolicyPreferences.m6253c(policyInfo, sCPMApiV2Impl.f12895a);
                    PolicyFileCipher policyFileCipher = sCPMApiV2Impl.f12896b;
                    FileDescriptor fileDescriptor = data.parcelFileDescriptor.getFileDescriptor();
                    AbstractC6405j.m14277e(fileDescriptor, "getFileDescriptor(...)");
                    if (policyFileCipher.m6249c(fileDescriptor, strM6253c)) {
                        Log.m6504d("[SCPM_V2] SCPMApiV2Impl", "syncPolicyFromSCPMClient() " + policyInfo.name() + " file written successfully.");
                        return true;
                    }
                }
            } catch (Exception e2) {
                Log.m6502b("[SCPM_V2] SCPMApiV2Impl", "syncPolicyFromSCPMClient() Error occurred while reading data from SCPM client, e=" + e2.getMessage());
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final synchronized boolean m6239h() {
        try {
            Log.m6504d("[SCPM_V2] SCPMPolicyHandler", "unRegisterWithSCPM() called");
            ScheduledFuture scheduledFuture = this.f12905e;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = this.f12904d;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
            this.f12904d = null;
            PolicyPreferences policyPreferences = PolicyPreferences.f12909a;
            Context context = this.f12901a;
            policyPreferences.getClass();
            PolicyPreferences.m6251a(context);
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f12906f.m6231c();
    }
}
