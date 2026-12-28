package p263kd;

import ag.C0255a;
import android.graphics.Rect;
import aq.C0731e;
import ar.C0768l;
import bo.C1148c;
import gu.C5181k;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.AbstractC6405j;
import p099dq.AbstractC4012c;
import p227iz.C5904e;
import p271kx.C6452l;
import p302m4.C7154f;
import p316n5.InterfaceC7484e;
import p321nd.C7539a;
import p334o2.InterfaceC7785p;
import p376pp.C8245d;
import p464u.InterfaceC9958v;
import p464u.MenuC9947k;
import p504vm.C10762a;
import p511vw.InterfaceC10841r;
import p525wd.C11441a;
import p577y8.InterfaceC12294a;
import p578y9.AbstractC12400fe;
import p578y9.AbstractC12546o;
import p578y9.C12298a2;
import p578y9.C12510m;
import p578y9.C12653tg;
import p578y9.C12672v;
import p578y9.C12722xd;
import p578y9.InterfaceC12455ig;
import p611zd.AbstractC13124b;
import p617zp.InterfaceC13169a;
import sc.C9450q;
import sc.InterfaceC9435b;

/* JADX INFO: renamed from: kd.a */
/* JADX INFO: loaded from: classes.dex */
public final class C6359a implements InterfaceC9435b, InterfaceC7484e, InterfaceC7785p, InterfaceC10841r, InterfaceC9958v, InterfaceC12455ig, InterfaceC12294a, InterfaceC13169a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28062a;

    public /* synthetic */ C6359a(int i11) {
        this.f28062a = i11;
    }

    /* JADX INFO: renamed from: b */
    public static final long m14221b(String str) {
        C7154f c7154f = C0768l.f3723e;
        int iHashCode = str.hashCode();
        if (iHashCode != -1947036252) {
            if (iHashCode != 78159) {
                if (iHashCode == 2009545295 && str.equals("DAYS_7")) {
                    return C0768l.f3726h;
                }
            } else if (str.equals("OFF")) {
                return 0L;
            }
        } else if (str.equals("MINUTES_15")) {
            return C0768l.f3725g;
        }
        AbstractC4012c.m11454f("TransparencyReportPrefs", "Unknown legacy retention period stored: " + str + ", treating as disabled", null);
        return 0L;
    }

    /* JADX INFO: renamed from: c */
    public static final void m14222c(C5904e c5904e, long j11, boolean z9) {
        C5904e c5904e2;
        ReentrantLock reentrantLock = C5904e.f26501h;
        if (C5904e.f26505l == null) {
            C5904e.f26505l = new C5904e();
            C5181k c5181k = new C5181k("Okio Watchdog");
            c5181k.setDaemon(true);
            c5181k.start();
        }
        long jNanoTime = System.nanoTime();
        if (j11 != 0 && z9) {
            c5904e.f26508g = Math.min(j11, c5904e.mo13486c() - jNanoTime) + jNanoTime;
        } else if (j11 != 0) {
            c5904e.f26508g = j11 + jNanoTime;
        } else {
            if (!z9) {
                throw new AssertionError();
            }
            c5904e.f26508g = c5904e.mo13486c();
        }
        long j12 = c5904e.f26508g - jNanoTime;
        C5904e c5904e3 = C5904e.f26505l;
        AbstractC6405j.m14275c(c5904e3);
        while (true) {
            c5904e2 = c5904e3.f26507f;
            if (c5904e2 == null || j12 < c5904e2.f26508g - jNanoTime) {
                break;
            }
            AbstractC6405j.m14275c(c5904e2);
            c5904e3 = c5904e2;
        }
        c5904e.f26507f = c5904e2;
        c5904e3.f26507f = c5904e;
        if (c5904e3 == C5904e.f26505l) {
            C5904e.f26502i.signal();
        }
    }

    /* JADX INFO: renamed from: e */
    public static C5904e m14223e() throws InterruptedException {
        C5904e c5904e = C5904e.f26505l;
        AbstractC6405j.m14275c(c5904e);
        C5904e c5904e2 = c5904e.f26507f;
        if (c5904e2 == null) {
            long jNanoTime = System.nanoTime();
            C5904e.f26502i.await(C5904e.f26503j, TimeUnit.MILLISECONDS);
            C5904e c5904e3 = C5904e.f26505l;
            AbstractC6405j.m14275c(c5904e3);
            if (c5904e3.f26507f != null || System.nanoTime() - jNanoTime < C5904e.f26504k) {
                return null;
            }
            return C5904e.f26505l;
        }
        long jNanoTime2 = c5904e2.f26508g - System.nanoTime();
        if (jNanoTime2 > 0) {
            C5904e.f26502i.await(jNanoTime2, TimeUnit.NANOSECONDS);
            return null;
        }
        C5904e c5904e4 = C5904e.f26505l;
        AbstractC6405j.m14275c(c5904e4);
        c5904e4.f26507f = c5904e2.f26507f;
        c5904e2.f26507f = null;
        c5904e2.f26506e = 2;
        return c5904e2;
    }

    @Override // p464u.InterfaceC9958v
    /* JADX INFO: renamed from: A */
    public boolean mo16A(MenuC9947k menuC9947k) {
        return false;
    }

    @Override // p617zp.InterfaceC13169a
    /* JADX INFO: renamed from: B */
    public void mo14224B(C1148c c1148c, C10762a c10762a, C0731e c0731e) {
        AbstractC4012c.m11452d("ReceivedFinal", "Received Chunk on state: ReceivedFinal", null);
        throw new C8245d("Received Chunk on state: ReceivedFinal", 800300, 0);
    }

    @Override // p577y8.InterfaceC12294a
    /* JADX INFO: renamed from: a */
    public long mo12872a() {
        return System.currentTimeMillis();
    }

    @Override // p464u.InterfaceC9958v
    /* JADX INFO: renamed from: d */
    public void mo35d(MenuC9947k menuC9947k, boolean z9) {
    }

    @Override // p316n5.InterfaceC7484e
    /* JADX INFO: renamed from: h */
    public void mo14225h() {
    }

    @Override // p617zp.InterfaceC13169a
    /* JADX INFO: renamed from: i */
    public void mo14226i(byte[] bArr, C10762a c10762a, C0255a c0255a) {
        AbstractC4012c.m11452d("ReceivedFinal", "Received Setup on state: ReceivedFinal", null);
        throw new C8245d("Received Setup on state: ReceivedFinal", 800300, 0);
    }

    @Override // p316n5.InterfaceC7484e
    /* JADX INFO: renamed from: k */
    public void mo14227k(int i11, Object obj) {
    }

    @Override // p578y9.InterfaceC12455ig
    /* JADX INFO: renamed from: m */
    public Object mo11426m(Object obj) {
        switch (this.f28062a) {
            case 20:
                return new C11441a((C12653tg) obj);
            default:
                C12722xd c12722xd = (C12722xd) obj;
                C12298a2 c12298a2 = c12722xd.f47150b;
                String str = c12722xd.f47154f;
                List listM22604e = AbstractC13124b.m22604e(c12298a2);
                String str2 = c12722xd.f47152d;
                if (AbstractC12400fe.m21917b(str2)) {
                    str2 = "";
                }
                String str3 = str2;
                Rect rectM22601b = AbstractC13124b.m22601b(listM22604e);
                if (AbstractC12400fe.m21917b(str)) {
                    str = "und";
                }
                float f11 = c12722xd.f47150b.f46604e;
                C12510m c12510m = AbstractC12546o.f46867b;
                return new C11441a(str3, rectM22601b, listM22604e, str, C12672v.f47095e);
        }
    }

    @Override // sc.InterfaceC9435b
    /* JADX INFO: renamed from: w */
    public Object mo11427w(C9450q c9450q) {
        return new C7539a(0);
    }

    public C6359a(C6452l c6452l) {
        this.f28062a = 4;
        String str = C6452l.f28236d;
        new ConcurrentHashMap(3, 1.0f, 2);
    }
}
