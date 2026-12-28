package com.samsung.android.app.smartcapture.baseutil.cloud.scpm.control;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.SigningInfo;
import com.samsung.android.app.smartcapture.baseutil.cloud.scpm.utils.PolicyFileCipher;
import com.samsung.android.app.smartcapture.baseutil.cloud.scpm.utils.PolicyPreferences;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.scloud.lib.platform.api.Registration;
import com.samsung.android.scloud.lib.platform.api.Scpm;
import com.samsung.android.scloud.lib.platform.data.ConfigurationDataSet;
import com.samsung.android.scloud.lib.platform.data.ScpmDataSet;
import com.samsung.android.scloud.lib.platform.p068vo.ConfigurationVo;
import com.samsung.android.scs.p069ai.sdkcommon.feature.FeatureConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/cloud/scpm/control/SCPMApiV2Impl;", "", "Companion", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SCPMApiV2Impl {

    /* JADX INFO: renamed from: a */
    public final Context f12895a;

    /* JADX INFO: renamed from: b */
    public final PolicyFileCipher f12896b;

    /* JADX INFO: renamed from: c */
    public final Scpm f12897c;

    /* JADX INFO: renamed from: d */
    public final String f12898d;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/cloud/scpm/control/SCPMApiV2Impl$Companion;", "", "<init>", "()V", "TAG", "", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public SCPMApiV2Impl(Context context, PolicyFileCipher policyFileCipher) {
        this.f12895a = context;
        this.f12896b = policyFileCipher;
        this.f12897c = new Scpm(context);
        this.f12898d = context.getPackageName();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m6229a(String str) {
        Context context = this.f12895a;
        try {
            PolicyPreferences.f12909a.getClass();
            SharedPreferences sharedPreferences = context.getSharedPreferences("scpm_policy_pref", 0);
            String string = sharedPreferences != null ? sharedPreferences.getString("app_token", null) : null;
            Log.m6501a("[SCPM_V2] SCPMApiV2Impl", "initialize() version=" + str + " token=" + string);
            ConfigurationDataSet configurationDataSetInitialize = this.f12897c.configuration.initialize(new ConfigurationVo("rztysiq7d3", str, string, context.getPackageName()));
            AbstractC6405j.m14277e(configurationDataSetInitialize, "initialize(...)");
            Log.m6501a("[SCPM_V2] SCPMApiV2Impl", "initialize() token=" + configurationDataSetInitialize.token + ", rcode=" + configurationDataSetInitialize.rcode + " result=" + configurationDataSetInitialize.result + " ,rmsg=" + configurationDataSetInitialize.rmsg);
            return configurationDataSetInitialize.result == 1;
        } catch (Exception e2) {
            Log.m6502b("[SCPM_V2] SCPMApiV2Impl", "initialize() Error in initialization with version=" + str + ", e=" + e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m6230b(String str) {
        Context context = this.f12895a;
        StringBuilder sb2 = new StringBuilder("register() called pkgName=");
        String str2 = this.f12898d;
        sb2.append(str2);
        Log.m6501a("[SCPM_V2] SCPMApiV2Impl", sb2.toString());
        try {
            Registration registration = this.f12897c.registration;
            SigningInfo signingInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 134217728).signingInfo;
            AbstractC6405j.m14275c(signingInfo);
            ScpmDataSet scpmDataSetRegister = registration.register(str2, "rztysiq7d3", signingInfo.getApkContentsSigners()[0].toCharsString());
            AbstractC6405j.m14277e(scpmDataSetRegister, "register(...)");
            Log.m6501a("[SCPM_V2] SCPMApiV2Impl", "register() token=" + scpmDataSetRegister.token + ", rcode=" + scpmDataSetRegister.rcode + " result=" + scpmDataSetRegister.result + " ,rmsg=" + scpmDataSetRegister.rmsg);
            if (scpmDataSetRegister.result != 1) {
                return false;
            }
            PolicyPreferences policyPreferences = PolicyPreferences.f12909a;
            String token = scpmDataSetRegister.token;
            AbstractC6405j.m14277e(token, "token");
            policyPreferences.getClass();
            SharedPreferences sharedPreferences = context.getSharedPreferences("scpm_policy_pref", 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString("app_token", token);
                editorEdit.apply();
            }
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("scpm_policy_pref", 0);
            if (sharedPreferences2 != null) {
                SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
                editorEdit2.putString(FeatureConfig.JSON_KEY_APP_VERSION, str);
                editorEdit2.apply();
            }
            return true;
        } catch (Exception e2) {
            Log.m6502b("[SCPM_V2] SCPMApiV2Impl", "register():  Error in registration with version=" + str + " e=" + e2.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m6231c() {
        try {
            ScpmDataSet scpmDataSetUnregister = this.f12897c.registration.unregister("rztysiq7d3");
            Log.m6501a("[SCPM_V2] SCPMApiV2Impl", "unRegister()  result=" + scpmDataSetUnregister.result + ", msg=" + scpmDataSetUnregister.rmsg + " ,rcode=" + scpmDataSetUnregister.rcode);
            return scpmDataSetUnregister.result == 1;
        } catch (Exception e2) {
            Log.m6502b("[SCPM_V2] SCPMApiV2Impl", "unRegister() Error occurred while unregistering, e=" + e2.getMessage());
            return false;
        }
    }
}
