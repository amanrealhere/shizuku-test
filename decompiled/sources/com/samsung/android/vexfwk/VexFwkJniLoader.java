package com.samsung.android.vexfwk;

import android.util.Log;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/VexFwkJniLoader;", "", "<init>", "()V", "TAG", "", "loadedLibraries", "Ljava/util/concurrent/ConcurrentHashMap;", "", "loadLibrary", "libName", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkJniLoader {
    private static final String TAG = "VexFwkJniLoader";
    public static final VexFwkJniLoader INSTANCE = new VexFwkJniLoader();
    private static ConcurrentHashMap<String, Boolean> loadedLibraries = new ConcurrentHashMap<>();

    private VexFwkJniLoader() {
    }

    public static final synchronized boolean loadLibrary(String libName) {
        Boolean bool;
        Object objM20541a;
        try {
            AbstractC6405j.m14278f(libName, "libName");
            ConcurrentHashMap<String, Boolean> concurrentHashMap = loadedLibraries;
            bool = concurrentHashMap.get(libName);
            if (bool == null) {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    System.loadLibrary(libName);
                    objM20541a = Integer.valueOf(Log.d(TAG, "Load library " + libName + " in " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms"));
                } catch (Throwable th2) {
                    objM20541a = AbstractC11267qe.m20541a(th2);
                }
                Throwable thM14262a = Result.m14262a(objM20541a);
                if (thM14262a != null) {
                    Log.d(TAG, "Unable to load library ".concat(libName), thM14262a);
                }
                Boolean boolValueOf = Boolean.valueOf(!(objM20541a instanceof C6864m));
                Boolean boolPutIfAbsent = concurrentHashMap.putIfAbsent(libName, boolValueOf);
                bool = boolPutIfAbsent == null ? boolValueOf : boolPutIfAbsent;
            }
        } catch (Throwable th3) {
            throw th3;
        }
        return bool.booleanValue();
    }
}
