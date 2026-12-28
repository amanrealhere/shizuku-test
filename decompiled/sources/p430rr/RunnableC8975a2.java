package p430rr;

import com.google.common.util.concurrent.EnumC1736k;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import p359ow.C8056e;
import p403qr.C8668t1;
import p578y9.AbstractC12580pf;
import p609zb.C13083j;
import sr.C9498p;

/* JADX INFO: renamed from: rr.a2 */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC8975a2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37305a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C8996d2 f37306b;

    public /* synthetic */ RunnableC8975a2(C8996d2 c8996d2, int i11) {
        this.f37305a = i11;
        this.f37306b = c8996d2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C8996d2 c8996d2;
        boolean z9;
        long jNextLong;
        boolean z11 = false;
        boolean z12 = true;
        switch (this.f37305a) {
            case 0:
                synchronized (this.f37306b) {
                    try {
                        c8996d2 = this.f37306b;
                        EnumC8989c2 enumC8989c2 = c8996d2.f37371d;
                        EnumC8989c2 enumC8989c3 = EnumC8989c2.DISCONNECTED;
                        if (enumC8989c2 != enumC8989c3) {
                            c8996d2.f37371d = enumC8989c3;
                            z11 = true;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                if (z11) {
                    ((C9498p) c8996d2.f37370c.f34116b).m18655r(C8668t1.f36457m.m17841h("Keepalive failed. The connection is likely gone"));
                    return;
                }
                return;
            default:
                synchronized (this.f37306b) {
                    try {
                        C8996d2 c8996d3 = this.f37306b;
                        c8996d3.f37373f = null;
                        EnumC8989c2 enumC8989c4 = c8996d3.f37371d;
                        EnumC8989c2 enumC8989c5 = EnumC8989c2.PING_SCHEDULED;
                        if (enumC8989c4 == enumC8989c5) {
                            c8996d3.f37371d = EnumC8989c2.PING_SENT;
                            c8996d3.f37372e = c8996d3.f37368a.schedule(c8996d3.f37374g, c8996d3.f37377j, TimeUnit.NANOSECONDS);
                            z9 = true;
                        } else {
                            if (enumC8989c4 == EnumC8989c2.PING_DELAYED) {
                                c8996d3.f37373f = c8996d3.f37368a.schedule(c8996d3.f37375h, c8996d3.f37376i - c8996d3.f37369b.m22559a(), TimeUnit.NANOSECONDS);
                                this.f37306b.f37371d = enumC8989c5;
                            }
                            z9 = false;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                    break;
                }
                if (z9) {
                    C8056e c8056e = this.f37306b.f37370c;
                    C9498p c9498p = (C9498p) c8056e.f34116b;
                    C8982b2 c8982b2 = new C8982b2(c8056e);
                    EnumC1736k enumC1736k = EnumC1736k.INSTANCE;
                    synchronized (c9498p.f39064m) {
                        try {
                            AbstractC12580pf.m22118o(c9498p.f39062k != null);
                            if (c9498p.f39032A) {
                                C8668t1 c8668t1M18650l = c9498p.m18650l();
                                Logger logger = C9065n1.f37617g;
                                try {
                                    enumC1736k.execute(new RunnableC9058m1(c8982b2, c8668t1M18650l));
                                    break;
                                } catch (Throwable th4) {
                                    C9065n1.f37617g.log(Level.SEVERE, "Failed to execute PingCallback", th4);
                                }
                                return;
                            }
                            C9065n1 c9065n1 = c9498p.f39077z;
                            if (c9065n1 != null) {
                                jNextLong = 0;
                                z12 = false;
                            } else {
                                jNextLong = c9498p.f39057f.nextLong();
                                C13083j c13083j = (C13083j) c9498p.f39058g.get();
                                c13083j.m22560b();
                                C9065n1 c9065n2 = new C9065n1(jNextLong, c13083j);
                                c9498p.f39077z = c9065n2;
                                c9498p.f39047P.getClass();
                                c9065n1 = c9065n2;
                            }
                            if (z12) {
                                c9498p.f39062k.m18633h((int) (jNextLong >>> 32), (int) jNextLong, false);
                            }
                            synchronized (c9065n1) {
                                try {
                                    if (!c9065n1.f37621d) {
                                        c9065n1.f37620c.put(c8982b2, enumC1736k);
                                        return;
                                    }
                                    C8668t1 c8668t1 = c9065n1.f37622e;
                                    RunnableC9058m1 runnableC9058m1 = c8668t1 != null ? new RunnableC9058m1(c8982b2, c8668t1) : new RunnableC9058m1(c8982b2, c9065n1.f37623f);
                                    try {
                                        enumC1736k.execute(runnableC9058m1);
                                        return;
                                    } catch (Throwable th5) {
                                        C9065n1.f37617g.log(Level.SEVERE, "Failed to execute PingCallback", th5);
                                        return;
                                    }
                                } catch (Throwable th6) {
                                    throw th6;
                                }
                            }
                        } catch (Throwable th7) {
                            throw th7;
                        }
                    }
                }
                return;
        }
    }
}
