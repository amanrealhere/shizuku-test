package com.samsung.android.app.smartcapture.baseutil.developermenu;

import cg.C1701c;
import com.samsung.android.app.SmartCaptureApplication;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.p071ai.downloader.ModelDownloader;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0919r;
import p131ey.AbstractC4374e1;
import p131ey.InterfaceC4387j;
import p233j4.InterfaceC6057g;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/developermenu/ConfigurationRepository;", "", "<init>", "()V", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ConfigurationRepository {

    /* JADX INFO: renamed from: a */
    public static final ConfigurationRepository f12930a = new ConfigurationRepository();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f12931b;

    /* JADX INFO: renamed from: c */
    public static InterfaceC6057g f12932c;

    /* JADX INFO: renamed from: d */
    public static volatile Configuration f12933d;

    /* JADX INFO: renamed from: e */
    public static final C0919r f12934e;

    static {
        Logger.f13199a.getClass();
        f12931b = Logger.Companion.m6513b("ConfigurationRepository");
        f12934e = AbstractC0878d0.m2360b();
    }

    private ConfigurationRepository() {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m6264a(ConfigurationRepository configurationRepository, AbstractC9529c abstractC9529c) {
        ConfigurationRepository$loadCache$1 configurationRepository$loadCache$1;
        Object objM20541a;
        InterfaceC4387j data;
        if (abstractC9529c instanceof ConfigurationRepository$loadCache$1) {
            configurationRepository$loadCache$1 = (ConfigurationRepository$loadCache$1) abstractC9529c;
            int i11 = configurationRepository$loadCache$1.f12942s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                configurationRepository$loadCache$1.f12942s = i11 - Integer.MIN_VALUE;
            } else {
                configurationRepository$loadCache$1 = new ConfigurationRepository$loadCache$1(configurationRepository, abstractC9529c);
            }
        } else {
            configurationRepository$loadCache$1 = new ConfigurationRepository$loadCache$1(configurationRepository, abstractC9529c);
        }
        Object objM11849p = configurationRepository$loadCache$1.f12940e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = configurationRepository$loadCache$1.f12942s;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(objM11849p);
                f12931b.mo6511c("[loadCache] reading from DataStore", new Object[0]);
                InterfaceC6057g interfaceC6057g = f12932c;
                if (interfaceC6057g != null && (data = interfaceC6057g.getData()) != null) {
                    configurationRepository$loadCache$1.f12942s = 1;
                    objM11849p = AbstractC4374e1.m11849p(data, configurationRepository$loadCache$1);
                    if (objM11849p == enumC9174a) {
                        return enumC9174a;
                    }
                }
                throw new Exception("DataStore data is null");
            }
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM11849p);
            objM20541a = (Configuration) objM11849p;
            if (objM20541a != null) {
                Throwable thM14262a = Result.m14262a(objM20541a);
                if (thM14262a != null) {
                    f12931b.mo6510b(AbstractC2834b.m8493j("[loadCache] FAILED: ", thM14262a.getMessage(), ", using default"), new Object[0]);
                    ConfigurationSerializer.f12961a.getClass();
                    objM20541a = ConfigurationSerializer.m6272d();
                }
                f12933d = (Configuration) objM20541a;
                f12931b.mo6511c("[loadCache] DONE", new Object[0]);
                return Unit.f28134a;
            }
            throw new Exception("DataStore data is null");
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m6265c() {
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008a  */
    /* JADX INFO: renamed from: d */
    public static Configuration m6266d() {
        Object next;
        String str;
        Configuration configuration = f12933d;
        if (configuration != null) {
            return configuration;
        }
        LoggerBase loggerBase = f12931b;
        String name = ConfigurationRepository.class.getName();
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        AbstractC6405j.m14277e(stackTrace, "getStackTrace(...)");
        ArrayList arrayList = new ArrayList();
        boolean z9 = false;
        for (StackTraceElement stackTraceElement : stackTrace) {
            if (z9) {
                arrayList.add(stackTraceElement);
            } else if (AbstractC6405j.m14274b(stackTraceElement.getClassName(), name)) {
                arrayList.add(stackTraceElement);
                z9 = true;
            }
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (AbstractC6405j.m14274b(((StackTraceElement) next).getClassName(), name));
        StackTraceElement stackTraceElement2 = (StackTraceElement) next;
        if (stackTraceElement2 != null) {
            str = stackTraceElement2.getClassName() + "." + stackTraceElement2.getMethodName() + ":" + stackTraceElement2.getLineNumber();
            if (str == null) {
                str = ModelDownloader.MODEL_FEATURE_UNKNOWN;
            }
        } else {
            str = ModelDownloader.MODEL_FEATURE_UNKNOWN;
        }
        loggerBase.mo6509a("[getConfiguration] cache miss — returning default, caller=".concat(str), new Object[0]);
        ConfigurationSerializer.f12961a.getClass();
        return ConfigurationSerializer.m6272d();
    }

    /* JADX INFO: renamed from: f */
    public static void m6267f(Function1 function1) {
        Configuration.Builder builder = (Configuration.Builder) m6266d().mo3883d();
        builder.m6846C((Configuration.AiSelectConfiguration) ((Configuration.AiSelectConfiguration.Builder) function1.invoke(m6266d().m6774O().mo3883d())).build());
        f12933d = (Configuration) builder.build();
        f12931b.mo6511c("[updateAiSelectConfiguration] optimistic cache updated", new Object[0]);
        C6237f c6237f = AbstractC0899k0.f3948a;
        AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new ConfigurationRepository$updateAiSelectConfiguration$1(function1, null), 3);
    }

    /* JADX INFO: renamed from: g */
    public static void m6268g(Function1 function1) {
        Configuration.Builder builder = (Configuration.Builder) m6266d().mo3883d();
        builder.m6847E((Configuration.AiSelectVIConfiguration) ((Configuration.AiSelectVIConfiguration.Builder) function1.invoke(m6266d().m6775P().mo3883d())).build());
        f12933d = (Configuration) builder.build();
        f12931b.mo6511c("[updateAiSelectVIConfiguration] optimistic cache updated", new Object[0]);
        C6237f c6237f = AbstractC0899k0.f3948a;
        AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new ConfigurationRepository$updateAiSelectVIConfiguration$1(function1, null), 3);
    }

    /* JADX INFO: renamed from: h */
    public static void m6269h(Function1 function1) {
        Configuration.Builder builder = (Configuration.Builder) m6266d().mo3883d();
        builder.m6849G((Configuration.ScreenAiEngineConfiguration) ((Configuration.ScreenAiEngineConfiguration.Builder) function1.invoke(m6266d().m6776Q().mo3883d())).build());
        f12933d = (Configuration) builder.build();
        f12931b.mo6511c("[updateScreenAiEngineConfiguration] optimistic cache updated", new Object[0]);
        C6237f c6237f = AbstractC0899k0.f3948a;
        AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new ConfigurationRepository$updateScreenAiEngineConfiguration$1(function1, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m6270b(AbstractC9529c abstractC9529c) throws Throwable {
        ConfigurationRepository$awaitConfiguration$1 configurationRepository$awaitConfiguration$1;
        if (abstractC9529c instanceof ConfigurationRepository$awaitConfiguration$1) {
            configurationRepository$awaitConfiguration$1 = (ConfigurationRepository$awaitConfiguration$1) abstractC9529c;
            int i11 = configurationRepository$awaitConfiguration$1.f12937s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                configurationRepository$awaitConfiguration$1.f12937s = i11 - Integer.MIN_VALUE;
            } else {
                configurationRepository$awaitConfiguration$1 = new ConfigurationRepository$awaitConfiguration$1(this, abstractC9529c);
            }
        } else {
            configurationRepository$awaitConfiguration$1 = new ConfigurationRepository$awaitConfiguration$1(this, abstractC9529c);
        }
        Object objM2357O = configurationRepository$awaitConfiguration$1.f12935e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = configurationRepository$awaitConfiguration$1.f12937s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM2357O);
            if (f12932c != null && !f12934e.mo2411T()) {
                ConfigurationRepository$awaitConfiguration$completed$1 configurationRepository$awaitConfiguration$completed$1 = new ConfigurationRepository$awaitConfiguration$completed$1(2, null);
                configurationRepository$awaitConfiguration$1.f12937s = 1;
                objM2357O = AbstractC0878d0.m2357O(5000L, configurationRepository$awaitConfiguration$completed$1, configurationRepository$awaitConfiguration$1);
                if (objM2357O == enumC9174a) {
                    return enumC9174a;
                }
            }
            return m6266d();
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC11267qe.m20542b(objM2357O);
        if (((Unit) objM2357O) == null) {
            f12931b.mo6510b("[awaitConfiguration] prepare not finished within 5000ms — using current value", new Object[0]);
        }
        return m6266d();
    }

    /* JADX INFO: renamed from: e */
    public final void m6271e(SmartCaptureApplication smartCaptureApplication, C1701c c1701c) {
        Object objM20541a;
        LoggerBase loggerBase = f12931b;
        loggerBase.mo6511c("[prepare] START", new Object[0]);
        try {
            ConfigurationDataStore.f12928a.getClass();
            f12932c = ConfigurationDataStore.m6263a(smartCaptureApplication);
            loggerBase.mo6511c("[prepare] DataStore initialized", new Object[0]);
            C6237f c6237f = AbstractC0899k0.f3948a;
            objM20541a = AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new ConfigurationRepository$prepare$2$1(this, c1701c, null), 3);
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            loggerBase.mo6510b(AbstractC2834b.m8492i("[prepare] FAILED: ", thM14262a.getMessage()), new Object[0]);
            f12934e.m2418d0(Unit.f28134a);
        }
    }
}
