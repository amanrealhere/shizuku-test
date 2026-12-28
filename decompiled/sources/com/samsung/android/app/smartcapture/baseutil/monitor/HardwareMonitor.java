package com.samsung.android.app.smartcapture.baseutil.monitor;

import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import lu.C6866o;
import my.C7414b;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0915p1;
import p021ay.C0921r1;
import p203hy.C5518c;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11960z6;
import ru.EnumC9174a;
import su.AbstractC9529c;
import tj.C9808m;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/monitor/HardwareMonitor;", "", "<init>", "()V", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class HardwareMonitor {

    /* JADX INFO: renamed from: a */
    public static final HardwareMonitor f13242a = new HardwareMonitor();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f13243b;

    /* JADX INFO: renamed from: c */
    public static C0915p1 f13244c;

    /* JADX INFO: renamed from: d */
    public static C0915p1 f13245d;

    /* JADX INFO: renamed from: e */
    public static final C5518c f13246e;

    /* JADX INFO: renamed from: f */
    public static final C7414b f13247f;

    /* JADX INFO: renamed from: g */
    public static int f13248g;

    /* JADX INFO: renamed from: h */
    public static final LinkedHashMap f13249h;

    /* JADX INFO: renamed from: i */
    public static final C6866o f13250i;

    static {
        Logger.f13199a.getClass();
        f13243b = Logger.Companion.m6513b("HardwareMonitor");
        C6237f c6237f = AbstractC0899k0.f3948a;
        ExecutorC6236e executorC6236e = ExecutorC6236e.f27668c;
        C0921r1 c0921r1M2363e = AbstractC0878d0.m2363e();
        executorC6236e.getClass();
        f13246e = AbstractC0878d0.m2361c(AbstractC11960z6.m21366c(c0921r1M2363e, executorC6236e));
        f13247f = new C7414b();
        f13249h = new LinkedHashMap();
        f13250i = AbstractC11248pe.m20529b(new C9808m(15));
    }

    private HardwareMonitor() {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX INFO: renamed from: a */
    public static final Object m6537a(HardwareMonitor hardwareMonitor, AbstractC9529c abstractC9529c) {
        HardwareMonitor$checkTimeouts$1 hardwareMonitor$checkTimeouts$1;
        C7414b c7414b;
        long j11;
        hardwareMonitor.getClass();
        LinkedHashMap linkedHashMap = f13249h;
        if (abstractC9529c instanceof HardwareMonitor$checkTimeouts$1) {
            hardwareMonitor$checkTimeouts$1 = (HardwareMonitor$checkTimeouts$1) abstractC9529c;
            int i11 = hardwareMonitor$checkTimeouts$1.f13252L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                hardwareMonitor$checkTimeouts$1.f13252L = i11 - Integer.MIN_VALUE;
            } else {
                hardwareMonitor$checkTimeouts$1 = new HardwareMonitor$checkTimeouts$1(hardwareMonitor, abstractC9529c);
            }
        } else {
            hardwareMonitor$checkTimeouts$1 = new HardwareMonitor$checkTimeouts$1(hardwareMonitor, abstractC9529c);
        }
        Object obj = hardwareMonitor$checkTimeouts$1.f13255s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = hardwareMonitor$checkTimeouts$1.f13252L;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            C7414b c7414b2 = f13247f;
            hardwareMonitor$checkTimeouts$1.f13254f = c7414b2;
            hardwareMonitor$checkTimeouts$1.f13253e = jCurrentTimeMillis;
            hardwareMonitor$checkTimeouts$1.f13252L = 1;
            if (c7414b2.mo14314a(hardwareMonitor$checkTimeouts$1) == enumC9174a) {
                return enumC9174a;
            }
            c7414b = c7414b2;
            j11 = jCurrentTimeMillis;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j11 = hardwareMonitor$checkTimeouts$1.f13253e;
            c7414b = hardwareMonitor$checkTimeouts$1.f13254f;
            AbstractC11267qe.m20542b(obj);
        }
        try {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (j11 - ((Number) entry.getValue()).longValue() > 60000) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            Iterator it = linkedHashMap2.keySet().iterator();
            while (it.hasNext()) {
                linkedHashMap.remove(new Integer(((Number) it.next()).intValue()));
                f13248g--;
            }
            if (f13248g <= 0) {
                f13242a.getClass();
                m6538b();
            }
            return Unit.f28134a;
        } finally {
            c7414b.mo14315d(null);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m6538b() {
        C0915p1 c0915p1 = f13244c;
        if (c0915p1 != null) {
            c0915p1.mo2419e(null);
        }
        C0915p1 c0915p2 = f13245d;
        if (c0915p2 != null) {
            c0915p2.mo2419e(null);
        }
        f13244c = null;
        f13245d = null;
        f13248g = 0;
        f13249h.clear();
        f13243b.mo6509a("Monitoring stopped due to all owners timed out or stopped.", new Object[0]);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m6539c(int i11, AbstractC9529c abstractC9529c) {
        HardwareMonitor$start$1 hardwareMonitor$start$1;
        long jCurrentTimeMillis;
        C7414b c7414b;
        if (abstractC9529c instanceof HardwareMonitor$start$1) {
            hardwareMonitor$start$1 = (HardwareMonitor$start$1) abstractC9529c;
            int i12 = hardwareMonitor$start$1.f13258M;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                hardwareMonitor$start$1.f13258M = i12 - Integer.MIN_VALUE;
            } else {
                hardwareMonitor$start$1 = new HardwareMonitor$start$1(this, abstractC9529c);
            }
        } else {
            hardwareMonitor$start$1 = new HardwareMonitor$start$1(this, abstractC9529c);
        }
        Object obj = hardwareMonitor$start$1.f13256H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i13 = hardwareMonitor$start$1.f13258M;
        Unit unit = Unit.f28134a;
        if (i13 == 0) {
            AbstractC11267qe.m20542b(obj);
            if (!((Boolean) f13250i.getValue()).booleanValue()) {
                return unit;
            }
            jCurrentTimeMillis = System.currentTimeMillis();
            C7414b c7414b2 = f13247f;
            hardwareMonitor$start$1.f13261s = c7414b2;
            hardwareMonitor$start$1.f13259e = i11;
            hardwareMonitor$start$1.f13260f = jCurrentTimeMillis;
            hardwareMonitor$start$1.f13258M = 1;
            if (c7414b2.mo14314a(hardwareMonitor$start$1) == enumC9174a) {
                return enumC9174a;
            }
            c7414b = c7414b2;
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j11 = hardwareMonitor$start$1.f13260f;
            int i14 = hardwareMonitor$start$1.f13259e;
            c7414b = hardwareMonitor$start$1.f13261s;
            AbstractC11267qe.m20542b(obj);
            jCurrentTimeMillis = j11;
            i11 = i14;
        }
        try {
            LinkedHashMap linkedHashMap = f13249h;
            boolean zContainsKey = linkedHashMap.containsKey(new Integer(i11));
            linkedHashMap.put(new Integer(i11), new Long(jCurrentTimeMillis));
            if (!zContainsKey) {
                f13248g++;
            }
            if (f13244c == null) {
                C5518c c5518c = f13246e;
                f13244c = AbstractC0878d0.m2345C(c5518c, null, null, new HardwareMonitor$start$2$1(i11, null), 3);
                f13245d = AbstractC0878d0.m2345C(c5518c, null, null, new HardwareMonitor$start$2$2(2, null), 3);
            }
            return unit;
        } finally {
            c7414b.mo14315d(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m6540d(int i11, AbstractC9529c abstractC9529c) {
        HardwareMonitor$stop$1 hardwareMonitor$stop$1;
        C7414b c7414b;
        if (abstractC9529c instanceof HardwareMonitor$stop$1) {
            hardwareMonitor$stop$1 = (HardwareMonitor$stop$1) abstractC9529c;
            int i12 = hardwareMonitor$stop$1.f13268L;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                hardwareMonitor$stop$1.f13268L = i12 - Integer.MIN_VALUE;
            } else {
                hardwareMonitor$stop$1 = new HardwareMonitor$stop$1(this, abstractC9529c);
            }
        } else {
            hardwareMonitor$stop$1 = new HardwareMonitor$stop$1(this, abstractC9529c);
        }
        Object obj = hardwareMonitor$stop$1.f13271s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i13 = hardwareMonitor$stop$1.f13268L;
        Unit unit = Unit.f28134a;
        if (i13 == 0) {
            AbstractC11267qe.m20542b(obj);
            if (!((Boolean) f13250i.getValue()).booleanValue()) {
                return unit;
            }
            C7414b c7414b2 = f13247f;
            hardwareMonitor$stop$1.f13270f = c7414b2;
            hardwareMonitor$stop$1.f13269e = i11;
            hardwareMonitor$stop$1.f13268L = 1;
            if (c7414b2.mo14314a(hardwareMonitor$stop$1) == enumC9174a) {
                return enumC9174a;
            }
            c7414b = c7414b2;
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i11 = hardwareMonitor$stop$1.f13269e;
            c7414b = hardwareMonitor$stop$1.f13270f;
            AbstractC11267qe.m20542b(obj);
        }
        try {
            if (f13249h.remove(new Integer(i11)) != null) {
                f13248g--;
            }
            if (f13248g <= 0) {
                f13242a.getClass();
                m6538b();
            }
            return unit;
        } finally {
            c7414b.mo14315d(null);
        }
    }
}
