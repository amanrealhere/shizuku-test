package com.samsung.android.app.smartcapture.solution.solutionadapter;

import android.os.Looper;
import com.samsung.android.sdk.scs.base.utils.Log;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7315c0;
import mu.AbstractC7333p;
import p004a3.AbstractC0073a;
import p474u9.AbstractC10177l0;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/DeepskyEngineLock;", "", "<init>", "()V", "Engine", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class DeepskyEngineLock {

    /* JADX INFO: renamed from: a */
    public static final DeepskyEngineLock f16967a = new DeepskyEngineLock();

    /* JADX INFO: renamed from: b */
    public static final LinkedHashMap f16968b;

    /* JADX INFO: renamed from: c */
    public static final ConcurrentHashMap f16969c;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/DeepskyEngineLock$Engine;", "", "BARCODE", "OCR", "ENTITY_EXTRACTION", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Engine {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Engine[] $VALUES;
        public static final Engine BARCODE;
        public static final Engine ENTITY_EXTRACTION;
        public static final Engine OCR;

        static {
            Engine engine = new Engine("BARCODE", 0);
            BARCODE = engine;
            Engine engine2 = new Engine("OCR", 1);
            OCR = engine2;
            Engine engine3 = new Engine("ENTITY_EXTRACTION", 2);
            ENTITY_EXTRACTION = engine3;
            Engine[] engineArr = {engine, engine2, engine3};
            $VALUES = engineArr;
            $ENTRIES = AbstractC11664aa.m20951a(engineArr);
        }

        /* JADX INFO: renamed from: a */
        public static EnumEntries m8045a() {
            return $ENTRIES;
        }

        public static Engine valueOf(String str) {
            return (Engine) Enum.valueOf(Engine.class, str);
        }

        public static Engine[] values() {
            return (Engine[]) $VALUES.clone();
        }
    }

    static {
        EnumEntries enumEntriesM8045a = Engine.m8045a();
        int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(enumEntriesM8045a, 10));
        if (iM15647a < 16) {
            iM15647a = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a);
        for (Object obj : enumEntriesM8045a) {
            linkedHashMap.put(obj, new ReentrantLock());
        }
        f16968b = linkedHashMap;
        f16969c = new ConcurrentHashMap();
    }

    private DeepskyEngineLock() {
    }

    /* JADX INFO: renamed from: a */
    public static Object m8044a(Engine engine, String str, Function0 function0) {
        AbstractC6405j.m14278f(engine, "engine");
        Object obj = f16968b.get(engine);
        if (obj == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        ReentrantLock reentrantLock = (ReentrantLock) obj;
        if (reentrantLock.isHeldByCurrentThread()) {
            reentrantLock.lock();
            try {
                return function0.invoke();
            } finally {
                reentrantLock.unlock();
            }
        }
        String strM19442h = AbstractC10177l0.m19442h(str, Log.TAG_SEPARATOR, Thread.currentThread().getName());
        long jNanoTime = System.nanoTime();
        boolean zTryLock = reentrantLock.tryLock();
        ConcurrentHashMap concurrentHashMap = f16969c;
        if (!zTryLock) {
            String str2 = "[" + engine + "] " + strM19442h + " waiting, held by " + concurrentHashMap.get(engine);
            Looper mainLooper = Looper.getMainLooper();
            if (AbstractC6405j.m14274b(mainLooper != null ? mainLooper.getThread() : null, Thread.currentThread())) {
                com.samsung.android.app.smartcapture.baseutil.log.Log.m6507g("DeepskyEngineLock", str2);
            } else {
                com.samsung.android.app.smartcapture.baseutil.log.Log.m6504d("DeepskyEngineLock", str2);
            }
            reentrantLock.lock();
        }
        long jNanoTime2 = System.nanoTime();
        concurrentHashMap.put(engine, strM19442h);
        long j11 = 1000000;
        StringBuilder sb2 = new StringBuilder("[");
        sb2.append(engine);
        sb2.append("] ");
        sb2.append(strM19442h);
        sb2.append(" acquired, waited ");
        sb2.append((jNanoTime2 - jNanoTime) / j11);
        sb2.append(" ms");
        com.samsung.android.app.smartcapture.baseutil.log.Log.m6501a("DeepskyEngineLock", sb2.toString());
        try {
            Object objInvoke = function0.invoke();
        } finally {
            long jNanoTime3 = (System.nanoTime() - jNanoTime2) / j11;
            reentrantLock.unlock();
            StringBuilder sb3 = new StringBuilder("[");
            sb3.append(engine);
            sb3.append("] ");
            sb3.append(strM19442h);
            sb3.append(" released, held ");
            String strM157i = AbstractC0073a.m157i(jNanoTime3, " ms", sb3);
            if (jNanoTime3 >= 500) {
                com.samsung.android.app.smartcapture.baseutil.log.Log.m6507g("DeepskyEngineLock", strM157i);
            } else {
                com.samsung.android.app.smartcapture.baseutil.log.Log.m6501a("DeepskyEngineLock", strM157i);
            }
        }
    }
}
