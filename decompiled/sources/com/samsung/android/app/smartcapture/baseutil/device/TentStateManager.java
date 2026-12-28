package com.samsung.android.app.smartcapture.baseutil.device;

import android.content.Context;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.reflections.ReflectionUtils;
import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
public class TentStateManager {

    /* JADX INFO: renamed from: i */
    public static final LoggerBase f12980i;

    /* JADX INFO: renamed from: j */
    public static volatile TentStateManager f12981j;

    /* JADX INFO: renamed from: b */
    public final Class f12983b;

    /* JADX INFO: renamed from: c */
    public final Class f12984c;

    /* JADX INFO: renamed from: d */
    public final Object f12985d;

    /* JADX INFO: renamed from: e */
    public final Object f12986e;

    /* JADX INFO: renamed from: a */
    public final ThreadPoolExecutor f12982a = new ThreadPoolExecutor(1, 1, 10, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* JADX INFO: renamed from: f */
    public int f12987f = 0;

    /* JADX INFO: renamed from: g */
    public volatile boolean f12988g = false;

    /* JADX INFO: renamed from: h */
    public volatile int f12989h = -1;

    public class TentHandler implements InvocationHandler {
        public TentHandler() {
        }

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) {
            if ("onDeviceStateChanged".equals(method.getName())) {
                TentStateManager.f12980i.m6514d("onStateChanged :" + objArr[0], new Object[0]);
                TentStateManager.this.f12989h = ((Integer) ReflectionUtils.m6593b(objArr[0], null, "getIdentifier", new Object[0])).intValue();
                TentStateManager tentStateManager = TentStateManager.this;
                tentStateManager.f12988g = tentStateManager.f12989h == 1;
                return null;
            }
            if (String.class == method.getReturnType()) {
                return toString();
            }
            if (Integer.class == method.getReturnType() || Integer.TYPE == method.getReturnType()) {
                return 0;
            }
            if (Boolean.class == method.getReturnType() || Boolean.TYPE == method.getReturnType()) {
                return Boolean.FALSE;
            }
            return null;
        }
    }

    static {
        Logger.f13199a.getClass();
        f12980i = Logger.Companion.m6513b("TentStateManager");
    }

    public TentStateManager(Context context) {
        if (context != null && context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        LoggerBase loggerBase = f12980i;
        loggerBase.mo6511c(ScpmApiContract.Method.INITIALIZE, new Object[0]);
        if (context == null) {
            loggerBase.mo6510b("initialize : context is null", new Object[0]);
            return;
        }
        try {
            this.f12984c = Class.forName("android.hardware.devicestate.DeviceStateManager");
            this.f12983b = Class.forName("android.hardware.devicestate.DeviceStateManager$DeviceStateCallback");
            Object systemService = context.getSystemService((Class<Object>) this.f12984c);
            this.f12985d = systemService;
            if (systemService == null) {
                loggerBase.mo6510b("initialize : DeviceStateManager service is null", new Object[0]);
            } else {
                this.f12986e = Proxy.newProxyInstance(this.f12983b.getClassLoader(), new Class[]{this.f12983b}, new TentHandler());
                loggerBase.mo6511c("success to init tent mode listener", new Object[0]);
            }
        } catch (Exception e2) {
            loggerBase.mo6510b(AbstractC10177l0.m19440f(e2, "initialize : "), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: a */
    public static TentStateManager m6373a(Context context) {
        if (f12981j == null) {
            synchronized (TentStateManager.class) {
                try {
                    if (f12981j == null) {
                        f12980i.mo6511c("TentStateManager new instance", new Object[0]);
                        f12981j = new TentStateManager(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f12981j;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m6374b() {
        return (this.f12984c == null || this.f12983b == null || this.f12985d == null || this.f12986e == null) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m6375c() {
        try {
            LoggerBase loggerBase = f12980i;
            loggerBase.m6514d("verbose : registerTentModeListener initialized: " + m6374b() + " registeredCount: " + this.f12987f, new Object[0]);
            if (!m6374b()) {
                loggerBase.mo6510b("registerTentModeListener : DeviceStateManager is not initialized", new Object[0]);
                return;
            }
            int i11 = this.f12987f;
            if (i11 > 0) {
                this.f12987f = i11 + 1;
                return;
            }
            try {
                this.f12984c.getMethod("registerCallback", Executor.class, this.f12983b).invoke(this.f12985d, this.f12982a, this.f12986e);
                this.f12987f = 1;
                loggerBase.mo6511c("registerTentModeListener : registered", new Object[0]);
            } catch (Exception e2) {
                f12980i.mo6510b("registerTentModeListener : " + e2, new Object[0]);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m6376d() {
        try {
            LoggerBase loggerBase = f12980i;
            loggerBase.m6514d("verbose : unregisterTentModeListener initialized: " + m6374b() + " registeredCount: " + this.f12987f, new Object[0]);
            int i11 = this.f12987f;
            if (i11 <= 0) {
                loggerBase.m6514d("unregisterTentModeListener : skip, listener is not registered", new Object[0]);
                return;
            }
            int i12 = i11 - 1;
            this.f12987f = i12;
            if (i12 > 0) {
                return;
            }
            if (!m6374b()) {
                loggerBase.mo6510b("unregisterTentModeListener : DeviceStateManager is not initialized", new Object[0]);
                return;
            }
            try {
                this.f12984c.getMethod("unregisterCallback", this.f12983b).invoke(this.f12985d, this.f12986e);
                loggerBase.mo6511c("unregisterTentModeListener : unregistered", new Object[0]);
            } catch (Exception e2) {
                f12980i.mo6510b("unregisterTentModeListener : " + e2, new Object[0]);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
