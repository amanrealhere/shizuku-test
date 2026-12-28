package com.samsung.android.app.smartcapture.baseutil.log;

import android.os.Process;
import android.os.SemSystemProperties;
import android.os.Trace;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import java.util.EmptyStackException;
import java.util.HashMap;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/log/TraceUtils;", "", "<init>", "()V", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TraceUtils {

    /* JADX INFO: renamed from: a */
    public static final TraceUtils f13208a = new TraceUtils();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f13209b;

    /* JADX INFO: renamed from: c */
    public static boolean f13210c;

    /* JADX INFO: renamed from: d */
    public static boolean f13211d;

    /* JADX INFO: renamed from: e */
    public static final HashMap f13212e;

    /* JADX INFO: renamed from: f */
    public static final HashMap f13213f;

    static {
        Logger.f13199a.getClass();
        f13209b = Logger.Companion.m6513b("TraceUtils");
        f13212e = new HashMap();
        f13213f = new HashMap();
    }

    private TraceUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static final synchronized void m6516a(String mode) {
        try {
            AbstractC6405j.m14278f(mode, "mode");
            f13208a.getClass();
            if (m6518c()) {
                String str = mode + "(" + Process.myTid() + ")";
                HashMap map = f13212e;
                if (!map.containsKey(str)) {
                    map.put(str, new Stack());
                    f13213f.put(str, new Stack());
                }
                Stack stack = (Stack) map.get(str);
                if (stack == null) {
                    f13209b.mo6509a("beginSection - stackMap[" + str + "] is null", new Object[0]);
                } else if (stack.isEmpty()) {
                    LoggerBase loggerBase = f13209b;
                    loggerBase.m6514d("beginSection " + str, new Object[0]);
                    stack.push(Integer.valueOf(stack.size() + 1));
                    Stack stack2 = (Stack) f13213f.get(str);
                    if (stack2 != null) {
                    }
                    Trace.beginSection(str);
                } else {
                    f13209b.m6514d("beginSection - already stack has it, stackMap[" + str + "].peek() : " + stack.peek(), new Object[0]);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final synchronized void m6517b(String mode) {
        Watch watch;
        try {
            AbstractC6405j.m14278f(mode, "mode");
            f13208a.getClass();
            if (m6518c()) {
                String str = mode + "(" + Process.myTid() + ")";
                HashMap map = f13212e;
                if (!map.containsKey(str)) {
                    map.put(str, new Stack());
                }
                Stack stack = (Stack) map.get(str);
                if (stack != null) {
                    try {
                        if (stack.isEmpty()) {
                            f13209b.mo6509a("endSection - stack does not have it, stackMap[" + str + "].peek() : " + stack.peek(), new Object[0]);
                        } else {
                            f13209b.m6514d("endSection, stackMap[" + str + "].peek() : " + stack.peek(), new Object[0]);
                            stack.pop();
                            Stack stack2 = (Stack) f13213f.get(str);
                            if (stack2 != null && (watch = (Watch) stack2.pop()) != null) {
                                watch.m6519a("[PF_WA][" + str + "]");
                            }
                            Trace.endSection();
                        }
                    } catch (EmptyStackException unused) {
                        f13209b.mo6509a("endSection - stackMap[" + str + "] is empty", new Object[0]);
                    }
                } else {
                    f13209b.mo6509a("endSection - stackMap[" + str + "] is null", new Object[0]);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m6518c() {
        if (!f13210c) {
            f13210c = true;
            if (DeviceUtils.m6290O()) {
                f13211d = SemSystemProperties.getBoolean("systrace.support.automation", false);
            }
            f13209b.m6514d("#TraceUtils - isEnabled, ", Boolean.valueOf(f13211d));
        }
        return f13211d;
    }
}
