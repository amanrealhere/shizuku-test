package com.samsung.android.app.smartcapture.solution.provisioning.configuration;

import android.content.Context;
import com.samsung.android.app.smartcapture.baseutil.cloud.common.ResourceVersion;
import com.samsung.android.app.smartcapture.baseutil.cloud.scpm.SCPMPolicyRepositoryImpl;
import com.samsung.android.app.smartcapture.baseutil.cloud.scpm.policy.PolicyInfo;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.AppClassificationAllowList;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.ClassificationRule;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.ClassificationRules;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.LanguagePolicy;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.ScreenClassificationConfig;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.SolutionConfig;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import gd.C5130a;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12151a;
import p578y9.AbstractC12417gd;
import p578y9.AbstractC12453id;
import p610zc.C13107k;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/SolutionConfigRepositoryImpl;", "", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SolutionConfigRepositoryImpl {

    /* JADX INFO: renamed from: a */
    public final Context f16764a;

    /* JADX INFO: renamed from: b */
    public final SCPMPolicyRepositoryImpl f16765b;

    /* JADX INFO: renamed from: c */
    public final LoggerBase f16766c;

    /* JADX INFO: renamed from: d */
    public SolutionConfig f16767d;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/SolutionConfigRepositoryImpl$Companion;", "", "<init>", "()V", "TAG", "", "LOCAL_SOLUTION_CONFIG_FILENAME", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public SolutionConfigRepositoryImpl(Context context, SCPMPolicyRepositoryImpl sCPMPolicyRepositoryImpl) {
        AbstractC6405j.m14278f(context, "context");
        this.f16764a = context;
        this.f16765b = sCPMPolicyRepositoryImpl;
        Logger.f13199a.getClass();
        this.f16766c = Logger.Companion.m6513b("SolutionConfigRepository");
    }

    /* JADX INFO: renamed from: a */
    public static String m7913a(Context context, String str) throws IOException {
        InputStream inputStreamOpen = context.getAssets().open(str);
        AbstractC6405j.m14277e(inputStreamOpen, "open(...)");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, AbstractC12151a.f46090a), SpenSettingSelectionInfo.FIND_TYPE_PAINTING);
        try {
            String strM21966a = AbstractC12453id.m21966a(bufferedReader);
            bufferedReader.close();
            return strM21966a;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12417gd.m21935a(bufferedReader, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final ClassificationRule m7914b(String str) {
        LoggerBase loggerBase = this.f16766c;
        try {
            String strM7913a = m7913a(this.f16764a, str);
            loggerBase.m6514d("getLocalPolicyResource(): Reading policy as plain text", new Object[0]);
            return (ClassificationRule) new C13107k().m22572e(strM7913a, new C5130a<ClassificationRule>() { // from class: com.samsung.android.app.smartcapture.solution.provisioning.configuration.SolutionConfigRepositoryImpl$getLocalPolicyResource$1$1
            }.getType());
        } catch (Throwable th2) {
            Throwable thM14262a = Result.m14262a(AbstractC11267qe.m20541a(th2));
            if (thM14262a == null) {
                return null;
            }
            loggerBase.mo6510b(AbstractC2834b.m8492i("getLocalPolicyResource(): Error in reading local policy ", thM14262a.getMessage()), new Object[0]);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final AppClassificationAllowList m7915c() {
        LoggerBase loggerBase = this.f16766c;
        try {
            String strM7913a = m7913a(this.f16764a, PolicyInfo.SMART_CAPTURE_APP_ALLOW_LIST.getFileName());
            loggerBase.m6514d("getLocalPolicyResource() for allow list: Reading policy as plain text", new Object[0]);
            return (AppClassificationAllowList) new C13107k().m22572e(strM7913a, new C5130a<AppClassificationAllowList>() { // from class: com.samsung.android.app.smartcapture.solution.provisioning.configuration.SolutionConfigRepositoryImpl$getLocalPolicyResourceForAllowList$1$1
            }.getType());
        } catch (Throwable th2) {
            Throwable thM14262a = Result.m14262a(AbstractC11267qe.m20541a(th2));
            if (thM14262a == null) {
                return null;
            }
            loggerBase.mo6510b(AbstractC2834b.m8492i("getLocalPolicyResource() for allow list: Error in reading local policy ", thM14262a.getMessage()), new Object[0]);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final ClassificationRule m7916d(PolicyInfo policyInfo) {
        Object objM20541a;
        LoggerBase loggerBase = this.f16766c;
        try {
            String strM6227a = this.f16765b.m6227a(policyInfo);
            loggerBase.mo6511c("getSCPMPolicyResource(): Policy present=" + (true ^ (strM6227a == null || strM6227a.length() == 0)), new Object[0]);
            if (strM6227a != null && strM6227a.length() != 0) {
                return (ClassificationRule) new C13107k().m22572e(strM6227a, new C5130a<ClassificationRule>() { // from class: com.samsung.android.app.smartcapture.solution.provisioning.configuration.SolutionConfigRepositoryImpl$getSCPMPolicyResource$1$1
                }.getType());
            }
            objM20541a = Unit.f28134a;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a == null) {
            return null;
        }
        loggerBase.mo6510b(AbstractC2834b.m8492i("getSCPMPolicyResource(): Error in reading scpm policy from cache e=", thM14262a.getMessage()), new Object[0]);
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final AppClassificationAllowList m7917e() {
        Object objM20541a;
        LoggerBase loggerBase = this.f16766c;
        try {
            String strM6227a = this.f16765b.m6227a(PolicyInfo.SMART_CAPTURE_APP_ALLOW_LIST);
            loggerBase.mo6511c("getSCPMPolicyResource() for allowList: Policy present=" + (true ^ (strM6227a == null || strM6227a.length() == 0)), new Object[0]);
            if (strM6227a != null && strM6227a.length() != 0) {
                return (AppClassificationAllowList) new C13107k().m22572e(strM6227a, new C5130a<AppClassificationAllowList>() { // from class: com.samsung.android.app.smartcapture.solution.provisioning.configuration.SolutionConfigRepositoryImpl$getSCPMPolicyResourceForAllowList$1$1
                }.getType());
            }
            objM20541a = Unit.f28134a;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a == null) {
            return null;
        }
        loggerBase.mo6510b(AbstractC2834b.m8492i("getSCPMPolicyResource() for allowList: Error in reading scpm policy from cache e=", thM14262a.getMessage()), new Object[0]);
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final SolutionConfig m7918f() {
        Object objM20541a;
        LoggerBase loggerBase = this.f16766c;
        loggerBase.m6514d("getSCPMSolutionConfig(): called", new Object[0]);
        try {
            String strM6227a = this.f16765b.m6227a(PolicyInfo.SOLUTION_CONFIG);
            loggerBase.m6514d("getSCPMSolutionConfig(): present=" + (true ^ (strM6227a == null || strM6227a.length() == 0)), new Object[0]);
            if (strM6227a != null && strM6227a.length() != 0) {
                return (SolutionConfig) new C13107k().m22572e(strM6227a, new C5130a<SolutionConfig>() { // from class: com.samsung.android.app.smartcapture.solution.provisioning.configuration.SolutionConfigRepositoryImpl$getSCPMSolutionConfig$1$1
                }.getType());
            }
            objM20541a = Unit.f28134a;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a == null) {
            return null;
        }
        loggerBase.mo6510b(AbstractC2834b.m8492i("Error in reading scpm policy from cache e=", thM14262a.getMessage()), new Object[0]);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:130:0x0228 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x0168 A[SYNTHETIC] */
    /* JADX INFO: renamed from: g */
    public final SolutionConfig m7919g() {
        SolutionConfig solutionConfig;
        ScreenClassificationConfig screenClassificationConfig;
        AppClassificationAllowList appClassificationAllowList;
        ClassificationRules classificationRules;
        ScreenClassificationConfig screenClassificationConfig2;
        LanguagePolicy languagePolicy;
        List supportedLanguages;
        ClassificationRule classificationRuleM7916d;
        PolicyInfo policyInfoValueOf;
        ScreenClassificationConfig screenClassificationConfig3;
        LoggerBase loggerBase = this.f16766c;
        loggerBase.m6514d("getSolutionConfig(): called", new Object[0]);
        SolutionConfig solutionConfig2 = this.f16767d;
        if (solutionConfig2 != null) {
            return solutionConfig2;
        }
        loggerBase.m6514d("getLocalSolutionConfig(): called", new Object[0]);
        try {
            loggerBase.m6514d("getLocalSolutionConfig(): Reading policy as plain text", new Object[0]);
            solutionConfig = (SolutionConfig) new C13107k().m22572e(m7913a(this.f16764a, "solution_config.json"), new C5130a<SolutionConfig>() { // from class: com.samsung.android.app.smartcapture.solution.provisioning.configuration.SolutionConfigRepositoryImpl$getLocalSolutionConfig$1$1
            }.getType());
        } catch (Throwable th2) {
            Throwable thM14262a = Result.m14262a(AbstractC11267qe.m20541a(th2));
            if (thM14262a != null) {
                loggerBase.mo6510b(AbstractC2834b.m8492i("Error loading local policy file e=", thM14262a.getMessage()), new Object[0]);
            }
            solutionConfig = null;
        }
        try {
            SolutionConfig solutionConfigM7918f = m7918f();
            if (solutionConfigM7918f == null) {
                loggerBase.mo6511c("getSolutionConfig(): No SCPM policy found hence switch to local copy with version=" + (solutionConfig != null ? solutionConfig.getVersion() : null), new Object[0]);
            } else {
                loggerBase.mo6511c("getSolutionConfig(): SCPM Policy found with policy version=" + solutionConfigM7918f.getVersion(), new Object[0]);
                if (solutionConfig == null || new ResourceVersion(solutionConfigM7918f.getVersion()).compareTo(new ResourceVersion(solutionConfig.getVersion())) > 0) {
                    solutionConfig = solutionConfigM7918f;
                } else {
                    loggerBase.mo6511c("getSolutionConfig(): localpolicy version=" + solutionConfig.getVersion() + " is higher than scpmpoilcy version=" + solutionConfigM7918f.getVersion(), new Object[0]);
                }
            }
        } catch (Throwable th3) {
            Throwable thM14262a2 = Result.m14262a(AbstractC11267qe.m20541a(th3));
            if (thM14262a2 != null) {
                loggerBase.mo6510b(AbstractC0073a.m163o("getSolutionConfig(): Error in loading file. ", thM14262a2), new Object[0]);
            }
        }
        this.f16767d = solutionConfig;
        if (solutionConfig != null && (screenClassificationConfig = solutionConfig.getScreenClassificationConfig()) != null) {
            SolutionConfig solutionConfig3 = this.f16767d;
            if (solutionConfig3 == null || (screenClassificationConfig3 = solutionConfig3.getScreenClassificationConfig()) == null || (classificationRules = screenClassificationConfig3.getClassificationRules()) == null) {
                loggerBase.mo6511c("readSmartCaptureResource() ", new Object[0]);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                SolutionConfig solutionConfigM7919g = m7919g();
                if (solutionConfigM7919g != null && (screenClassificationConfig2 = solutionConfigM7919g.getScreenClassificationConfig()) != null && (languagePolicy = screenClassificationConfig2.getLanguagePolicy()) != null && (supportedLanguages = languagePolicy.getSupportedLanguages()) != null) {
                    ArrayList<PolicyInfo> arrayList = new ArrayList();
                    try {
                        Iterator it = supportedLanguages.iterator();
                        while (it.hasNext()) {
                            try {
                                String upperCase = ((String) it.next()).toUpperCase(Locale.ROOT);
                                AbstractC6405j.m14277e(upperCase, "toUpperCase(...)");
                                policyInfoValueOf = PolicyInfo.valueOf("SMART_CAPTURE_".concat(upperCase));
                                AbstractC6405j.m14276d(policyInfoValueOf, "null cannot be cast to non-null type com.samsung.android.app.smartcapture.baseutil.cloud.scpm.policy.PolicyInfo");
                            } catch (Throwable th4) {
                                AbstractC11267qe.m20541a(th4);
                                policyInfoValueOf = null;
                            }
                            if (policyInfoValueOf != null) {
                                arrayList.add(policyInfoValueOf);
                            }
                        }
                    } catch (Throwable th5) {
                        AbstractC11267qe.m20541a(th5);
                    }
                    for (PolicyInfo policyInfo : arrayList) {
                        try {
                            loggerBase.mo6511c("readSmartCapturePolicy(): called", new Object[0]);
                            classificationRuleM7916d = m7916d(policyInfo);
                            ClassificationRule classificationRuleM7914b = m7914b(policyInfo.getFileName());
                            if (classificationRuleM7916d == null) {
                                loggerBase.mo6511c("readSmartCapturePolicy(): No SCPM policy found hence switch to local copy with version=" + (classificationRuleM7914b != null ? classificationRuleM7914b.getVersion() : null) + " and language " + (classificationRuleM7914b != null ? classificationRuleM7914b.getLanguage() : null), new Object[0]);
                            } else {
                                loggerBase.mo6511c("readSmartCapturePolicy(): SCPM Policy found with policy version= " + classificationRuleM7916d.getVersion() + " and language " + (classificationRuleM7914b != null ? classificationRuleM7914b.getLanguage() : null), new Object[0]);
                                if (classificationRuleM7914b != null && new ResourceVersion(classificationRuleM7916d.getVersion()).compareTo(new ResourceVersion(classificationRuleM7914b.getVersion())) <= 0) {
                                    loggerBase.mo6511c("readSmartCapturePolicy(): localpolicy version=" + classificationRuleM7914b.getVersion() + " is higher than scpmpoilcy version=" + classificationRuleM7916d.getVersion(), new Object[0]);
                                }
                                if (classificationRuleM7916d != null) {
                                    linkedHashMap.put(classificationRuleM7916d.getLanguage(), classificationRuleM7916d);
                                }
                            }
                            classificationRuleM7916d = classificationRuleM7914b;
                        } catch (Exception e2) {
                            loggerBase.mo6510b(AbstractC10177l0.m19440f(e2, "readSmartCapturePolicy(): Error in either loading or decrypting Policy file. "), new Object[0]);
                            classificationRuleM7916d = null;
                        }
                        if (classificationRuleM7916d != null) {
                            linkedHashMap.put(classificationRuleM7916d.getLanguage(), classificationRuleM7916d);
                        }
                    }
                }
                try {
                    loggerBase.mo6511c("readAllowListPolicy(): called", new Object[0]);
                    AppClassificationAllowList appClassificationAllowListM7917e = m7917e();
                    AppClassificationAllowList appClassificationAllowListM7915c = m7915c();
                    if (appClassificationAllowListM7917e == null) {
                        loggerBase.mo6511c("readAllowListPolicy(): No SCPM policy found hence switch to local copy with version=" + (appClassificationAllowListM7915c != null ? appClassificationAllowListM7915c.getVersion() : null), new Object[0]);
                    } else {
                        loggerBase.mo6511c("readAllowListPolicy(): SCPM Policy found with policy version=" + appClassificationAllowListM7917e.getVersion(), new Object[0]);
                        if (appClassificationAllowListM7915c == null || new ResourceVersion(appClassificationAllowListM7917e.getVersion()).compareTo(new ResourceVersion(appClassificationAllowListM7915c.getVersion())) > 0) {
                            appClassificationAllowList = appClassificationAllowListM7917e;
                        } else {
                            loggerBase.mo6511c("readAllowListPolicy(): localpolicy version=" + appClassificationAllowListM7915c.getVersion() + " is higher than scpmpoilcy version=" + appClassificationAllowListM7917e.getVersion(), new Object[0]);
                        }
                        classificationRules = new ClassificationRules(appClassificationAllowList, linkedHashMap);
                    }
                    appClassificationAllowList = appClassificationAllowListM7915c;
                } catch (Exception e11) {
                    loggerBase.mo6510b(AbstractC10177l0.m19440f(e11, "readAllowListPolicy(): Error in either loading or decrypting Policy file. "), new Object[0]);
                    appClassificationAllowList = null;
                }
                classificationRules = new ClassificationRules(appClassificationAllowList, linkedHashMap);
            }
            screenClassificationConfig.m8004d(classificationRules);
        }
        return solutionConfig;
    }
}
