package com.samsung.android.app.smartcapture.baseutil.cloud.scpm.provider;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import com.samsung.android.app.smartcapture.baseutil.cloud.scpm.control.SCPMPolicyHandler;
import com.samsung.android.app.smartcapture.baseutil.cloud.scpm.policy.PolicyInfo;
import com.samsung.android.app.smartcapture.baseutil.cloud.scpm.utils.PolicyPreferences;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import java.io.File;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.C7341x;
import p346oi.RunnableC7881a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/cloud/scpm/provider/SCPMPolicyContentProvider;", "Lcom/samsung/android/app/smartcapture/baseutil/cloud/scpm/provider/BaseContentProvider;", "<init>", "()V", "Companion", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SCPMPolicyContentProvider extends BaseContentProvider {

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/cloud/scpm/provider/SCPMPolicyContentProvider$Companion;", "", "<init>", "()V", "TAG", "", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    /* JADX INFO: renamed from: a */
    public static PolicyInfo m6246a(Bundle bundle) {
        Object obj = null;
        String string = bundle.getString("policy_name", null);
        PolicyInfo.Companion companion = PolicyInfo.INSTANCE;
        AbstractC6405j.m14275c(string);
        companion.getClass();
        for (Object obj2 : PolicyInfo.m6241a()) {
            if (AbstractC6405j.m14274b(((PolicyInfo) obj2).name(), string)) {
                obj = obj2;
                break;
            }
        }
        PolicyInfo policyInfo = (PolicyInfo) obj;
        if (policyInfo != null) {
            return policyInfo;
        }
        String strConcat = "Invalid policy name ".concat(string);
        Log.m6502b("[SCPM_V2] SCPMPolicyContentProvider", strConcat);
        throw new IllegalArgumentException(strConcat);
    }

    /* JADX WARN: Code duplicated, block: B:94:0x0287  */
    @Override // android.content.ContentProvider
    public final Bundle call(String method, String str, Bundle bundle) {
        Context applicationContext;
        AbstractC6405j.m14278f(method, "method");
        Log.m6504d("[SCPM_V2] SCPMPolicyContentProvider", "call(): START, method: " + method + ", packageName: " + getCallingPackage());
        Bundle bundle2 = null;
        strM6247a = null;
        strM6247a = null;
        String strM6247a = null;
        if (bundle == null) {
            return null;
        }
        Thread threadCurrentThread = Thread.currentThread();
        Context context = getContext();
        if (context == null || (applicationContext = context.getApplicationContext()) == null) {
            throw new IllegalStateException("Cannot find context from the provider.");
        }
        threadCurrentThread.setContextClassLoader(applicationContext.getClassLoader());
        int iHashCode = method.hashCode();
        boolean zM6237f = false;
        if (iHashCode != -1959654968) {
            if (iHashCode != -1289612032) {
                if (iHashCode == 1879691745 && method.equals("unregister_scpm_policy")) {
                    PolicyInfo policyInfoM6246a = m6246a(bundle);
                    Log.m6504d("[SCPM_V2] SCPMPolicyContentProvider", "unRegisterPolicy(): called for policy=" + policyInfoM6246a);
                    Context context2 = getContext();
                    if (context2 != null) {
                        SCPMPolicyHandler sCPMPolicyHandlerM6240a = SCPMPolicyHandler.f12899g.m6240a(context2);
                        synchronized (sCPMPolicyHandlerM6240a) {
                            if (sCPMPolicyHandlerM6240a.m6232a()) {
                                sCPMPolicyHandlerM6240a.f12903c.remove(policyInfoM6246a.getPolicyname());
                                PolicyPreferences policyPreferences = PolicyPreferences.f12909a;
                                Context context3 = sCPMPolicyHandlerM6240a.f12901a;
                                Set set = sCPMPolicyHandlerM6240a.f12903c;
                                policyPreferences.getClass();
                                PolicyPreferences.m6254d(context3, set);
                                Log.m6504d("[SCPM_V2] SCPMPolicyHandler", "unRegisterPolicy(): called for policy=" + policyInfoM6246a);
                                zM6237f = sCPMPolicyHandlerM6240a.f12903c.isEmpty() ? sCPMPolicyHandlerM6240a.m6239h() : true;
                            }
                        }
                        Log.m6501a("[SCPM_V2] SCPMPolicyContentProvider", "unRegisterPolicy(): policy=" + policyInfoM6246a.name() + " unregistered with status=" + zM6237f);
                    }
                    bundle2 = new Bundle();
                    bundle2.putInt("version", 1);
                    bundle2.putBoolean("scpm_response", zM6237f);
                } else {
                    Log.m6502b("[SCPM_V2] SCPMPolicyContentProvider", "call(): Method not supported: ".concat(method));
                }
            } else if (method.equals("get_policy_file")) {
                PolicyInfo policyInfoM6246a2 = m6246a(bundle);
                Log.m6504d("[SCPM_V2] SCPMPolicyContentProvider", "getPolicyData(): called for policy=" + policyInfoM6246a2);
                Context context4 = getContext();
                if (context4 != null) {
                    SCPMPolicyHandler sCPMPolicyHandlerM6240a2 = SCPMPolicyHandler.f12899g.m6240a(context4);
                    synchronized (sCPMPolicyHandlerM6240a2) {
                        if (sCPMPolicyHandlerM6240a2.m6232a()) {
                            PolicyPreferences policyPreferences2 = PolicyPreferences.f12909a;
                            Context context5 = sCPMPolicyHandlerM6240a2.f12901a;
                            policyPreferences2.getClass();
                            String strM6253c = PolicyPreferences.m6253c(policyInfoM6246a2, context5);
                            Log.m6504d("[SCPM_V2] SCPMPolicyHandler", "readPolicyFileFromCache(): policy=" + policyInfoM6246a2 + " . Reading policy from path=" + strM6253c);
                            File file = new File(strM6253c);
                            if (file.exists() && file.length() > 0) {
                                Log.m6501a("[SCPM_V2] SCPMPolicyHandler", "readPolicyFileFromCache(): scpm policy found for policy=" + policyInfoM6246a2);
                                strM6247a = sCPMPolicyHandlerM6240a2.f12902b.m6247a(strM6253c);
                            }
                        }
                    }
                    String strName = policyInfoM6246a2.name();
                    Log.m6501a("[SCPM_V2] SCPMPolicyContentProvider", "getPolicyData(): policy=" + strName + " policy present=" + (!(strM6247a == null || strM6247a.length() == 0)));
                }
                Bundle bundle3 = new Bundle();
                bundle3.putInt("version", 1);
                bundle3.putString("scpm_response", strM6247a);
                bundle2 = bundle3;
            } else {
                Log.m6502b("[SCPM_V2] SCPMPolicyContentProvider", "call(): Method not supported: ".concat(method));
            }
        } else if (method.equals("register_scpm_policy")) {
            PolicyInfo policyInfoM6246a3 = m6246a(bundle);
            Log.m6504d("[SCPM_V2] SCPMPolicyContentProvider", "registerPolicy(): called  for policy=" + policyInfoM6246a3);
            Context context6 = getContext();
            if (context6 != null) {
                SCPMPolicyHandler sCPMPolicyHandlerM6240a3 = SCPMPolicyHandler.f12899g.m6240a(context6);
                synchronized (sCPMPolicyHandlerM6240a3) {
                    try {
                        if (sCPMPolicyHandlerM6240a3.m6232a()) {
                            if (sCPMPolicyHandlerM6240a3.m6233b()) {
                                Log.m6504d("[SCPM_V2] SCPMPolicyHandler", "registerPolicy(): called for policy=" + policyInfoM6246a3 + ". SCPM already registered hence returning.");
                                zM6237f = true;
                            } else {
                                zM6237f = sCPMPolicyHandlerM6240a3.m6237f();
                            }
                            Log.m6504d("[SCPM_V2] SCPMPolicyHandler", "registerPolicy(): called for policy=" + policyInfoM6246a3 + " registration status=" + zM6237f);
                            if (zM6237f) {
                                sCPMPolicyHandlerM6240a3.f12903c.add(policyInfoM6246a3.getPolicyname());
                                PolicyPreferences policyPreferences3 = PolicyPreferences.f12909a;
                                Context context7 = sCPMPolicyHandlerM6240a3.f12901a;
                                Set set2 = sCPMPolicyHandlerM6240a3.f12903c;
                                policyPreferences3.getClass();
                                PolicyPreferences.m6254d(context7, set2);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                Log.m6501a("[SCPM_V2] SCPMPolicyContentProvider", "registerPolicy(): policy=" + policyInfoM6246a3.name() + " registered with status=" + zM6237f);
            }
            bundle2 = new Bundle();
            bundle2.putInt("version", 1);
            bundle2.putBoolean("scpm_response", zM6237f);
        } else {
            Log.m6502b("[SCPM_V2] SCPMPolicyContentProvider", "call(): Method not supported: ".concat(method));
        }
        Log.m6504d("[SCPM_V2] SCPMPolicyContentProvider", "call(): END, method: " + method + ", packageName: " + getCallingPackage());
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public final void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        Context context = getContext();
        if (context != null) {
            try {
                Logger.Companion.m6512a(Logger.f13199a, context, "[SCPM_V2] SCPMPolicyContentProvider").m6497g();
            } catch (Exception e2) {
                Log.m6503c("[SCPM_V2] SCPMPolicyContentProvider", "dump(): Failed to dump file logs", e2);
            }
        }
        super.dump(fileDescriptor, printWriter, strArr);
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        Context applicationContext;
        Set<String> stringSet;
        Log.m6504d("[SCPM_V2] SCPMPolicyContentProvider", "onCreate()");
        SCPMPolicyHandler.Companion companion = SCPMPolicyHandler.f12899g;
        Context context = getContext();
        if (context == null || (applicationContext = context.getApplicationContext()) == null) {
            throw new IllegalStateException("Cannot find context from the provider.");
        }
        SCPMPolicyHandler sCPMPolicyHandlerM6240a = companion.m6240a(applicationContext);
        Log.m6504d("[SCPM_V2] SCPMPolicyHandler", "init(): called");
        PolicyPreferences policyPreferences = PolicyPreferences.f12909a;
        Context context2 = sCPMPolicyHandlerM6240a.f12901a;
        policyPreferences.getClass();
        SharedPreferences sharedPreferences = context2.getSharedPreferences("scpm_policy_pref", 0);
        Set<String> set = C7341x.f30923a;
        if (sharedPreferences != null && (stringSet = sharedPreferences.getStringSet("scpm_registered_policies", set)) != null) {
            set = stringSet;
        }
        Set setM15770z0 = AbstractC7332o.m15770z0(set);
        if (!setM15770z0.isEmpty()) {
            sCPMPolicyHandlerM6240a.f12903c = setM15770z0;
            Log.m6504d("[SCPM_V2] SCPMPolicyHandler", "restoreRegisteredPolicies(): policies registered=" + setM15770z0);
        }
        CompletableFuture.runAsync(new RunnableC7881a(sCPMPolicyHandlerM6240a, 0));
        return true;
    }
}
