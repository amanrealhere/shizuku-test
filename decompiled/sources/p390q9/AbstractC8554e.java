package p390q9;

import android.os.Looper;
import android.util.Log;
import gu.C5181k;

/* JADX INFO: renamed from: q9.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8554e {

    /* JADX INFO: renamed from: a */
    public static ClassLoader f36166a;

    /* JADX INFO: renamed from: b */
    public static Thread f36167b;

    /* JADX WARN: Code duplicated, block: B:53:0x00ab A[Catch: all -> 0x00a7, PHI: r1
      0x00ab: PHI (r1v4 java.lang.Thread) = (r1v3 java.lang.Thread), (r1v15 java.lang.Thread) binds: [B:7:0x000a, B:47:0x00a4] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #4 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000c, B:46:0x00a2, B:61:0x00d1, B:12:0x001f, B:52:0x00aa, B:53:0x00ab, B:64:0x00d5, B:65:0x00d6, B:54:0x00ac, B:60:0x00d0, B:59:0x00b6, B:13:0x0020, B:15:0x002d, B:25:0x0047, B:26:0x004e, B:28:0x0059, B:34:0x006e, B:35:0x0075, B:43:0x0086, B:44:0x00a0, B:18:0x003c), top: B:77:0x0003, inners: #2, #6 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x00ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static synchronized ClassLoader m17649a() {
        SecurityException e2;
        Thread thread;
        ThreadGroup threadGroup;
        if (f36166a == null) {
            Thread thread2 = f36167b;
            ClassLoader contextClassLoader = null;
            if (thread2 != null) {
                synchronized (thread2) {
                    try {
                        contextClassLoader = f36167b.getContextClassLoader();
                    } catch (SecurityException e11) {
                        Log.w("DynamiteLoaderV2CL", "Failed to get thread context classloader " + e11.getMessage());
                    }
                }
                f36166a = contextClassLoader;
            } else {
                ThreadGroup threadGroup2 = Looper.getMainLooper().getThread().getThreadGroup();
                if (threadGroup2 == null) {
                    thread2 = null;
                } else {
                    synchronized (Void.class) {
                        try {
                            try {
                                int iActiveGroupCount = threadGroup2.activeGroupCount();
                                ThreadGroup[] threadGroupArr = new ThreadGroup[iActiveGroupCount];
                                threadGroup2.enumerate(threadGroupArr);
                                int i11 = 0;
                                int i12 = 0;
                                while (true) {
                                    if (i12 >= iActiveGroupCount) {
                                        threadGroup = null;
                                        break;
                                    }
                                    threadGroup = threadGroupArr[i12];
                                    if ("dynamiteLoader".equals(threadGroup.getName())) {
                                        break;
                                    }
                                    i12++;
                                }
                                if (threadGroup == null) {
                                    threadGroup = new ThreadGroup(threadGroup2, "dynamiteLoader");
                                }
                                int iActiveCount = threadGroup.activeCount();
                                Thread[] threadArr = new Thread[iActiveCount];
                                threadGroup.enumerate(threadArr);
                                while (true) {
                                    if (i11 >= iActiveCount) {
                                        thread = null;
                                        break;
                                    }
                                    thread = threadArr[i11];
                                    if ("GmsDynamite".equals(thread.getName())) {
                                        break;
                                    }
                                    i11++;
                                }
                                if (thread == null) {
                                    try {
                                        C5181k c5181k = new C5181k(threadGroup, "GmsDynamite");
                                        try {
                                            c5181k.setContextClassLoader(null);
                                            c5181k.start();
                                            thread = c5181k;
                                        } catch (SecurityException e12) {
                                            e2 = e12;
                                            thread = c5181k;
                                            Log.w("DynamiteLoaderV2CL", "Failed to enumerate thread/threadgroup " + e2.getMessage());
                                        }
                                    } catch (SecurityException e13) {
                                        e2 = e13;
                                    }
                                }
                            } catch (SecurityException e14) {
                                e2 = e14;
                                thread = null;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    thread2 = thread;
                }
                f36167b = thread2;
                if (thread2 != null) {
                    synchronized (thread2) {
                        contextClassLoader = f36167b.getContextClassLoader();
                    }
                }
                f36166a = contextClassLoader;
            }
        }
        return f36166a;
    }
}
