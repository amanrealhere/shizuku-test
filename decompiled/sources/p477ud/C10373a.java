package p477ud;

import android.graphics.Bitmap;
import android.os.SystemClock;
import bw.C1219i;
import ca.C1615m;
import com.google.protobuf.EnumC1814f0;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import md.EnumC7258m;
import p172g9.C5103f;
import p430rr.RunnableC8972a;
import p457t9.C9778s;
import p499v8.C10725d;
import p545x9.AbstractC11820na;
import p545x9.C11709e7;
import p545x9.C11760ia;
import p545x9.C11796la;
import p545x9.EnumC11697d7;
import p545x9.EnumC11769j7;
import p545x9.EnumC11948y6;
import t00.C9699a;

/* JADX INFO: renamed from: ud.a */
/* JADX INFO: loaded from: classes.dex */
public final class C10373a {

    /* JADX INFO: renamed from: a */
    public volatile Bitmap f41544a;

    /* JADX INFO: renamed from: b */
    public final int f41545b;

    /* JADX INFO: renamed from: c */
    public final int f41546c;

    /* JADX INFO: renamed from: d */
    public final int f41547d = -1;

    public C10373a(Bitmap bitmap) {
        this.f41544a = bitmap;
        this.f41545b = bitmap.getWidth();
        this.f41546c = bitmap.getHeight();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005a  */
    /* JADX WARN: Code duplicated, block: B:19:0x005e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0079 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:26:0x00e0  */
    /* JADX INFO: renamed from: a */
    public static C10373a m19629a(Bitmap bitmap) throws Throwable {
        C11796la c11796la;
        EnumC11769j7 enumC11769j7;
        C1615m c1615m;
        long jElapsedRealtime;
        HashMap map;
        C10373a c10373a;
        String strM12579a;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        C10373a c10373a2 = new C10373a(bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (AbstractC11820na.class) {
            byte b9 = (byte) (((byte) 1) | 2);
            if (b9 != 3) {
                StringBuilder sb2 = new StringBuilder();
                if ((b9 & 1) == 0) {
                    sb2.append(" enableFirelog");
                }
                if ((b9 & 2) == 0) {
                    sb2.append(" firelogEventType");
                }
                throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
            }
            C11760ia c11760ia = new C11760ia();
            synchronized (AbstractC11820na.class) {
                try {
                    if (AbstractC11820na.f45410a == null) {
                        AbstractC11820na.f45410a = new C9778s(4);
                    }
                    c11796la = (C11796la) AbstractC11820na.f45410a.m15600c(c11760ia);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
            enumC11769j7 = EnumC11769j7.INPUT_IMAGE_CONSTRUCTION;
            c1615m = c11796la.f45376e;
            jElapsedRealtime = SystemClock.elapsedRealtime();
            map = c11796la.f45380i;
            if (map.get(enumC11769j7) == null) {
                c10373a = c10373a2;
            } else {
                c10373a = c10373a2;
                if (jElapsedRealtime - ((Long) map.get(enumC11769j7)).longValue() <= TimeUnit.SECONDS.toMillis(30L)) {
                    return c10373a;
                }
            }
            map.put(enumC11769j7, Long.valueOf(jElapsedRealtime));
            C1219i c1219i = new C1219i(9, false);
            c1219i.f5121d = EnumC11948y6.BITMAP;
            c1219i.f5120c = EnumC11697d7.BITMAP;
            c1219i.f5122e = Integer.valueOf(allocationByteCount & EnumC1814f0.EDITION_MAX_VALUE);
            c1219i.f5124s = Integer.valueOf(height & EnumC1814f0.EDITION_MAX_VALUE);
            c1219i.f5123f = Integer.valueOf(Integer.MAX_VALUE & width);
            c1219i.f5119b = Long.valueOf(Long.MAX_VALUE & jElapsedRealtime3);
            c1219i.f5117H = 0;
            C11709e7 c11709e7 = new C11709e7(c1219i);
            C10725d c10725d = new C10725d(11, false);
            c10725d.f42841d = c11709e7;
            C9699a c9699a = new C9699a(c10725d);
            if (c1615m.m3461f()) {
                strM12579a = (String) c1615m.m3459d();
            } else {
                strM12579a = C5103f.f23991c.m12579a(c11796la.f45378g);
            }
            EnumC7258m.zza.execute(new RunnableC8972a((Object) c11796la, (Object) c9699a, (Enum) enumC11769j7, strM12579a, 6));
            return c10373a;
        }
        long jElapsedRealtime4 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
        enumC11769j7 = EnumC11769j7.INPUT_IMAGE_CONSTRUCTION;
        c1615m = c11796la.f45376e;
        jElapsedRealtime = SystemClock.elapsedRealtime();
        map = c11796la.f45380i;
        if (map.get(enumC11769j7) == null) {
            c10373a = c10373a2;
        } else {
            c10373a = c10373a2;
            if (jElapsedRealtime - ((Long) map.get(enumC11769j7)).longValue() <= TimeUnit.SECONDS.toMillis(30L)) {
                return c10373a;
            }
        }
        map.put(enumC11769j7, Long.valueOf(jElapsedRealtime));
        C1219i c1219i2 = new C1219i(9, false);
        c1219i2.f5121d = EnumC11948y6.BITMAP;
        c1219i2.f5120c = EnumC11697d7.BITMAP;
        c1219i2.f5122e = Integer.valueOf(allocationByteCount & EnumC1814f0.EDITION_MAX_VALUE);
        c1219i2.f5124s = Integer.valueOf(height & EnumC1814f0.EDITION_MAX_VALUE);
        c1219i2.f5123f = Integer.valueOf(Integer.MAX_VALUE & width);
        c1219i2.f5119b = Long.valueOf(Long.MAX_VALUE & jElapsedRealtime4);
        c1219i2.f5117H = 0;
        C11709e7 c11709e8 = new C11709e7(c1219i2);
        C10725d c10725d2 = new C10725d(11, false);
        c10725d2.f42841d = c11709e8;
        C9699a c9699a2 = new C9699a(c10725d2);
        if (c1615m.m3461f()) {
            strM12579a = (String) c1615m.m3459d();
        } else {
            strM12579a = C5103f.f23991c.m12579a(c11796la.f45378g);
        }
        EnumC7258m.zza.execute(new RunnableC8972a((Object) c11796la, (Object) c9699a2, (Enum) enumC11769j7, strM12579a, 6));
        return c10373a;
    }
}
