package com.samsung.android.app.smartcapture.aiassist.setting;

import af.DialogInterfaceOnClickListenerC0246d;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.provider.Settings;
import androidx.fragment.app.C0421a1;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.setting.AiSelectSALoginActivity;
import com.samsung.android.app.smartcapture.aiassist.setting.AiSelectSATokenManager;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.p064ia.support.IaConstants;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p005a4.C0099k;
import p133f.C4444a;
import p133f.C4451h;
import p133f.InterfaceC4445b;
import p228j.AbstractActivityC5956p;
import p228j.C5936f;
import p449t.C9606d;
import p474u9.AbstractC10177l0;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/setting/AiSelectSALoginActivity;", "Lj/p;", "<init>", "()V", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AiSelectSALoginActivity extends AbstractActivityC5956p {

    /* JADX INFO: renamed from: w2 */
    public static final /* synthetic */ int f12211w2 = 0;

    /* JADX INFO: renamed from: s2 */
    public final LoggerBase f12212s2;

    /* JADX INFO: renamed from: t2 */
    public boolean f12213t2;

    /* JADX INFO: renamed from: u2 */
    public final C4451h f12214u2;

    /* JADX INFO: renamed from: v2 */
    public final C4451h f12215v2;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/setting/AiSelectSALoginActivity$Companion;", "", "<init>", "()V", "SAMSUNG_ACCOUNT_SIGN_IN_ACTION", "", "INSTRUCTION_PAGE_ACTION", "KEY_CALLING_PACKAGE", "PACKAGE_NAME_SETTINGS", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public AiSelectSALoginActivity() {
        Logger.f13199a.getClass();
        this.f12212s2 = Logger.Companion.m6513b("AiSelectSALoginActivity");
        final int i11 = 0;
        this.f12214u2 = (C4451h) m2984v(new C0421a1(2), new InterfaceC4445b(this) { // from class: bi.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ AiSelectSALoginActivity f5003b;

            {
                this.f5003b = this;
            }

            /* JADX WARN: Code duplicated, block: B:22:0x005b  */
            @Override // p133f.InterfaceC4445b
            /* JADX INFO: renamed from: c */
            public final void mo572c(Object obj) throws Exception {
                boolean z9;
                Context applicationContext;
                SharedPreferences sharedPreferences;
                SharedPreferences sharedPreferences2;
                int i12 = i11;
                AiSelectSALoginActivity aiSelectSALoginActivity = this.f5003b;
                C4444a c4444a = (C4444a) obj;
                switch (i12) {
                    case 0:
                        int i13 = AiSelectSALoginActivity.f12211w2;
                        if (c4444a.f21964a != -1) {
                            aiSelectSALoginActivity.f12212s2.mo6510b("Instruction Page returns fail", new Object[0]);
                            aiSelectSALoginActivity.finish();
                        } else {
                            AiSelectSATokenManager.f12216a.getClass();
                            if (!AiSelectSATokenManager.m6037h(aiSelectSALoginActivity)) {
                                Intent intent = new Intent("com.msc.action.samsungaccount.SIGNIN_POPUP");
                                intent.putExtra("client_id", "rztysiq7d3");
                                aiSelectSALoginActivity.f12215v2.mo1469a(intent);
                            } else {
                                aiSelectSALoginActivity.m6029D();
                            }
                        }
                        break;
                    default:
                        int i14 = AiSelectSALoginActivity.f12211w2;
                        if (c4444a.f21964a != -1) {
                            aiSelectSALoginActivity.finish();
                        } else {
                            AiSelectSATokenManager aiSelectSATokenManager = AiSelectSATokenManager.f12216a;
                            aiSelectSATokenManager.getClass();
                            LoggerBase loggerBase = AiSelectSATokenManager.f12217b;
                            if (AiSelectSATokenManager.m6037h(aiSelectSALoginActivity)) {
                                Context context = AiSelectSATokenManager.f12224i;
                                if (context == null || (sharedPreferences2 = context.getSharedPreferences("ai_select", 0)) == null) {
                                    z9 = true;
                                } else {
                                    String string = sharedPreferences2.getString("pref_sa_access_token_refresh_time", "");
                                    long j11 = (string == null || string.length() == 0) ? 0L : Long.parseLong(string);
                                    loggerBase.mo6511c(AbstractC8471a.m17547h(j11, "Last key sync time :"), new Object[0]);
                                    if (System.currentTimeMillis() - j11 > 21600000) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                }
                                if (AiSelectSATokenManager.m6034e() || AiSelectSATokenManager.f12222g || z9) {
                                    Context context2 = AiSelectSATokenManager.f12224i;
                                    if (context2 != null && (sharedPreferences = context2.getSharedPreferences("ai_select", 0)) != null) {
                                        if (AiSelectSATokenManager.m6035f()) {
                                            sharedPreferences.edit().putBoolean("pref_sa_is_child_account", true).apply();
                                        } else if (sharedPreferences.getBoolean("pref_sa_is_child_account", false)) {
                                            sharedPreferences.edit().putBoolean("pref_sa_is_child_account", false).apply();
                                        }
                                    }
                                    if (!AiSelectSATokenManager.m6036g()) {
                                        loggerBase.mo6511c("Token update condition match token:" + AiSelectSATokenManager.f12218c.length() + " needConsent:" + AiSelectSATokenManager.f12222g + " needSyncTime:" + z9, new Object[0]);
                                        aiSelectSATokenManager.getClass();
                                        LoggerBase loggerBase2 = AiSelectSATokenManager.f12217b;
                                        loggerBase2.mo6511c("Token update", new Object[0]);
                                        AiSelectSATokenManager.m6041m();
                                        AiSelectSATokenManager.f12221f = 0;
                                        if (AiSelectSATokenManager.f12226k == null) {
                                            loggerBase2.mo6511c("startSAService.", new Object[0]);
                                            Intent intent2 = new Intent("com.msc.action.samsungaccount.REQUEST_SERVICE");
                                            intent2.setComponent(new ComponentName("com.osp.app.signin", "com.msc.sa.service.RequestService"));
                                            Context context3 = AiSelectSATokenManager.f12224i;
                                            if (context3 != null && (applicationContext = context3.getApplicationContext()) != null) {
                                                applicationContext.bindService(intent2, AiSelectSATokenManager.f12228m, 1);
                                            }
                                        }
                                    }
                                }
                            } else {
                                loggerBase.mo6511c("Samsung account not login", new Object[0]);
                            }
                            aiSelectSALoginActivity.m6029D();
                        }
                        break;
                }
            }
        });
        final int i12 = 1;
        this.f12215v2 = (C4451h) m2984v(new C0421a1(2), new InterfaceC4445b(this) { // from class: bi.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ AiSelectSALoginActivity f5003b;

            {
                this.f5003b = this;
            }

            /* JADX WARN: Code duplicated, block: B:22:0x005b  */
            @Override // p133f.InterfaceC4445b
            /* JADX INFO: renamed from: c */
            public final void mo572c(Object obj) throws Exception {
                boolean z9;
                Context applicationContext;
                SharedPreferences sharedPreferences;
                SharedPreferences sharedPreferences2;
                int i13 = i12;
                AiSelectSALoginActivity aiSelectSALoginActivity = this.f5003b;
                C4444a c4444a = (C4444a) obj;
                switch (i13) {
                    case 0:
                        int i14 = AiSelectSALoginActivity.f12211w2;
                        if (c4444a.f21964a != -1) {
                            aiSelectSALoginActivity.f12212s2.mo6510b("Instruction Page returns fail", new Object[0]);
                            aiSelectSALoginActivity.finish();
                        } else {
                            AiSelectSATokenManager.f12216a.getClass();
                            if (!AiSelectSATokenManager.m6037h(aiSelectSALoginActivity)) {
                                Intent intent = new Intent("com.msc.action.samsungaccount.SIGNIN_POPUP");
                                intent.putExtra("client_id", "rztysiq7d3");
                                aiSelectSALoginActivity.f12215v2.mo1469a(intent);
                            } else {
                                aiSelectSALoginActivity.m6029D();
                            }
                        }
                        break;
                    default:
                        int i15 = AiSelectSALoginActivity.f12211w2;
                        if (c4444a.f21964a != -1) {
                            aiSelectSALoginActivity.finish();
                        } else {
                            AiSelectSATokenManager aiSelectSATokenManager = AiSelectSATokenManager.f12216a;
                            aiSelectSATokenManager.getClass();
                            LoggerBase loggerBase = AiSelectSATokenManager.f12217b;
                            if (AiSelectSATokenManager.m6037h(aiSelectSALoginActivity)) {
                                Context context = AiSelectSATokenManager.f12224i;
                                if (context == null || (sharedPreferences2 = context.getSharedPreferences("ai_select", 0)) == null) {
                                    z9 = true;
                                } else {
                                    String string = sharedPreferences2.getString("pref_sa_access_token_refresh_time", "");
                                    long j11 = (string == null || string.length() == 0) ? 0L : Long.parseLong(string);
                                    loggerBase.mo6511c(AbstractC8471a.m17547h(j11, "Last key sync time :"), new Object[0]);
                                    if (System.currentTimeMillis() - j11 > 21600000) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                }
                                if (AiSelectSATokenManager.m6034e() || AiSelectSATokenManager.f12222g || z9) {
                                    Context context2 = AiSelectSATokenManager.f12224i;
                                    if (context2 != null && (sharedPreferences = context2.getSharedPreferences("ai_select", 0)) != null) {
                                        if (AiSelectSATokenManager.m6035f()) {
                                            sharedPreferences.edit().putBoolean("pref_sa_is_child_account", true).apply();
                                        } else if (sharedPreferences.getBoolean("pref_sa_is_child_account", false)) {
                                            sharedPreferences.edit().putBoolean("pref_sa_is_child_account", false).apply();
                                        }
                                    }
                                    if (!AiSelectSATokenManager.m6036g()) {
                                        loggerBase.mo6511c("Token update condition match token:" + AiSelectSATokenManager.f12218c.length() + " needConsent:" + AiSelectSATokenManager.f12222g + " needSyncTime:" + z9, new Object[0]);
                                        aiSelectSATokenManager.getClass();
                                        LoggerBase loggerBase2 = AiSelectSATokenManager.f12217b;
                                        loggerBase2.mo6511c("Token update", new Object[0]);
                                        AiSelectSATokenManager.m6041m();
                                        AiSelectSATokenManager.f12221f = 0;
                                        if (AiSelectSATokenManager.f12226k == null) {
                                            loggerBase2.mo6511c("startSAService.", new Object[0]);
                                            Intent intent2 = new Intent("com.msc.action.samsungaccount.REQUEST_SERVICE");
                                            intent2.setComponent(new ComponentName("com.osp.app.signin", "com.msc.sa.service.RequestService"));
                                            Context context3 = AiSelectSATokenManager.f12224i;
                                            if (context3 != null && (applicationContext = context3.getApplicationContext()) != null) {
                                                applicationContext.bindService(intent2, AiSelectSATokenManager.f12228m, 1);
                                            }
                                        }
                                    }
                                }
                            } else {
                                loggerBase.mo6511c("Samsung account not login", new Object[0]);
                            }
                            aiSelectSALoginActivity.m6029D();
                        }
                        break;
                }
            }
        });
    }

    /* JADX INFO: renamed from: D */
    public final void m6029D() {
        SharedPreferences sharedPreferences;
        AiSelectSATokenManager.f12216a.getClass();
        if (!AiSelectSATokenManager.m6036g()) {
            this.f12213t2 = true;
            this.f12212s2.m6514d("To start Ai Select, terminate Instruction page", new Object[0]);
            finish();
            return;
        }
        Context context = AiSelectSATokenManager.f12224i;
        int i11 = (context == null || (sharedPreferences = context.getSharedPreferences("ai_select", 0)) == null) ? -1 : sharedPreferences.getInt("pref_sa_child_cc_legal_age", 14);
        Locale locale = Locale.getDefault();
        String quantityString = getResources().getQuantityString(R.plurals.ai_select_settings_intelligence_feature_child_account_minimum_age_dialog_text, i11);
        AbstractC6405j.m14277e(quantityString, "getQuantityString(...)");
        String str = String.format(locale, quantityString, Arrays.copyOf(new Object[]{Integer.valueOf(i11)}, 1));
        C0099k c0099k = new C0099k(new C9606d(this, R.style.SeslDialogTheme));
        C5936f c5936f = (C5936f) c0099k.f268c;
        c5936f.f26597d = null;
        c5936f.f26599f = str;
        c0099k.m329z(R.string.ok, new DialogInterfaceOnClickListenerC0246d(2, this));
        c0099k.m322s().show();
    }

    @Override // androidx.fragment.app.AbstractActivityC0464l0, p039c.AbstractActivityC1250l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            AiSelectSATokenManager.f12216a.getClass();
            if (AiSelectSATokenManager.m6037h(this)) {
                AiSelectSettingUtils.f12230a.getClass();
                boolean z9 = true;
                if (Settings.System.getInt(getContentResolver(), "intelligent_features_info_confirmed", 0) != 1) {
                    z9 = false;
                }
                if (z9) {
                    m6029D();
                    return;
                }
            }
            Intent intent = new Intent("com.samsung.android.settings.action.INTELLIGENT_FEATURES_SETTINGS");
            Context applicationContext = getApplicationContext();
            intent.putExtra(IaConstants.KEY_CALLING_PACKAGE, applicationContext != null ? applicationContext.getPackageName() : null);
            intent.setPackage("com.android.settings");
            this.f12214u2.mo1469a(intent);
        } catch (Exception e2) {
            this.f12212s2.mo6510b(AbstractC10177l0.m19440f(e2, "exception on launching ftu: "), new Object[0]);
            finish();
        }
    }

    @Override // p228j.AbstractActivityC5956p, androidx.fragment.app.AbstractActivityC0464l0, android.app.Activity
    public final void onDestroy() {
        if (this.f12213t2) {
            Intent intent = new Intent(this, (Class<?>) AiAssistSmartSelectActivity.class);
            intent.addFlags(SpenSettingSelectionInfo.FIND_TYPE_LINK);
            startActivity(intent);
        }
        finish();
        super.onDestroy();
    }
}
