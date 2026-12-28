package com.samsung.android.aidrawing.common.utils;

import android.os.SemSystemProperties;
import android.os.Trace;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.common.sep.SemSystemPropertiesWrapper;
import java.io.IOException;
import java.util.EmptyStackException;
import java.util.HashMap;
import java.util.Stack;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/utils/TraceUtils;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TraceUtils {

    /* JADX INFO: renamed from: a */
    public static final TraceUtils f8740a = new TraceUtils();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f8741b;

    /* JADX INFO: renamed from: c */
    public static boolean f8742c;

    /* JADX INFO: renamed from: d */
    public static boolean f8743d;

    /* JADX INFO: renamed from: e */
    public static final HashMap f8744e;

    /* JADX INFO: renamed from: f */
    public static final HashMap f8745f;

    static {
        Logger.f8663a.getClass();
        f8741b = Logger.Companion.m4849a("TraceUtils");
        f8744e = new HashMap();
        f8745f = new HashMap();
    }

    private TraceUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static final synchronized void m4901a(String str) {
        try {
            f8740a.getClass();
            if (m4903c()) {
                HashMap map = f8744e;
                if (!map.containsKey(str)) {
                    map.put(str, new Stack());
                    f8745f.put(str, new Stack());
                }
                Stack stack = (Stack) map.get(str);
                if (stack == null) {
                    f8741b.m4854f("beginSection - stackMap[" + str + "] is null", new Object[0]);
                } else if (stack.isEmpty()) {
                    LoggerBase loggerBase = f8741b;
                    loggerBase.m4850a("beginSection ".concat(str), new Object[0]);
                    stack.push(Integer.valueOf(stack.size() + 1));
                    Stack stack2 = (Stack) f8745f.get(str);
                    if (stack2 != null) {
                    }
                    Trace.beginSection(str);
                } else {
                    f8741b.m4850a("beginSection - already stack has it, stackMap[" + str + "].peek() : " + stack.peek(), new Object[0]);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final synchronized void m4902b(String str) {
        Watch watch;
        try {
            f8740a.getClass();
            if (m4903c()) {
                HashMap map = f8744e;
                if (!map.containsKey(str)) {
                    map.put(str, new Stack());
                }
                Stack stack = (Stack) map.get(str);
                if (stack != null) {
                    try {
                        if (stack.isEmpty()) {
                            f8741b.m4854f("endSection - stack does not have it, stackMap[" + str + "].peek() : " + stack.peek(), new Object[0]);
                        } else {
                            f8741b.m4850a("endSection, stackMap[" + str + "].peek() : " + stack.peek(), new Object[0]);
                            stack.pop();
                            Stack stack2 = (Stack) f8745f.get(str);
                            if (stack2 != null && (watch = (Watch) stack2.pop()) != null) {
                                watch.m4904a("[PF_WA][" + str + "]");
                            }
                            Trace.endSection();
                        }
                    } catch (EmptyStackException unused) {
                        f8741b.m4854f("endSection - stackMap[" + str + "] is empty", new Object[0]);
                    }
                } else {
                    f8741b.m4854f("endSection - stackMap[" + str + "] is null", new Object[0]);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m4903c() throws IOException {
        if (!f8742c) {
            f8742c = true;
            DeviceUtils.f8709a.getClass();
            if ("eng".equals(SemSystemPropertiesWrapper.m4860a("ro.build.type")) || "userdebug".equals(SemSystemPropertiesWrapper.m4860a("ro.build.type"))) {
                f8743d = SemSystemProperties.getBoolean("systrace.support.automation", false);
            }
            f8741b.m4850a("#TraceUtils - isEnabled, ", Boolean.valueOf(f8743d));
        }
        return f8743d;
    }
}
