package p210i4;

import android.os.SystemClock;
import android.view.Choreographer;
import com.samsung.android.ocr.AbstractC2834b;
import g10.C5020e;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import p245jr.C6187b;
import p281l8.C6658a;
import p281l8.C6659b;
import p281l8.C6660c;
import p281l8.C6661d;

/* JADX INFO: renamed from: i4.i */
/* JADX INFO: loaded from: classes.dex */
public final class ChoreographerFrameCallbackC5635i implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25700a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f25701b;

    public /* synthetic */ ChoreographerFrameCallbackC5635i(int i11, Object obj) {
        this.f25700a = i11;
        this.f25701b = obj;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j11) {
        C5020e c5020e;
        boolean z9;
        switch (this.f25700a) {
            case 0:
                ((AbstractC5638l) this.f25701b).f25713b.run();
                return;
            default:
                C6658a c6658a = (C6658a) this.f25701b;
                if (!c6658a.f29041d || c6658a.f29038a == null) {
                    return;
                }
                long jUptimeMillis = SystemClock.uptimeMillis();
                C5020e c5020e2 = c6658a.f29038a;
                double d11 = jUptimeMillis - c6658a.f29042e;
                CopyOnWriteArraySet<C6660c> copyOnWriteArraySet = (CopyOnWriteArraySet) c5020e2.f23658b;
                CopyOnWriteArraySet copyOnWriteArraySet2 = (CopyOnWriteArraySet) c5020e2.f23662f;
                Iterator it = copyOnWriteArraySet2.iterator();
                if (it.hasNext()) {
                    throw AbstractC2834b.m8490g(it);
                }
                for (C6660c c6660c : copyOnWriteArraySet) {
                    if (c6660c.m14744a() && c6660c.f29052g) {
                        copyOnWriteArraySet.remove(c6660c);
                    } else {
                        double d12 = d11 / 1000.0d;
                        C6659b c6659b = c6660c.f29049d;
                        C6659b c6659b2 = c6660c.f29050e;
                        C6659b c6659b3 = c6660c.f29048c;
                        boolean zM14744a = c6660c.m14744a();
                        if (!zM14744a || !c6660c.f29052g) {
                            if (d12 > 0.064d) {
                                d12 = 0.064d;
                            }
                            c6660c.f29054i += d12;
                            C6661d c6661d = c6660c.f29046a;
                            double d13 = c6661d.f29058b;
                            double d14 = c6661d.f29057a;
                            double d15 = c6659b3.f29043a;
                            double d16 = c6659b3.f29044b;
                            double d17 = c6659b2.f29043a;
                            double d18 = d15;
                            double d19 = c6659b2.f29044b;
                            double d21 = d17;
                            double d22 = d16;
                            while (true) {
                                double d23 = c6660c.f29054i;
                                if (d23 >= 0.001d) {
                                    double d24 = d23 - 0.001d;
                                    c6660c.f29054i = d24;
                                    if (d24 < 0.001d) {
                                        c6659b.f29043a = d18;
                                        c6659b.f29044b = d22;
                                    }
                                    double d25 = c6660c.f29051f;
                                    double d26 = ((d25 - d21) * d13) - (d14 * d22);
                                    double d27 = (d26 * 0.001d * 0.5d) + d22;
                                    double d28 = ((d25 - (((d22 * 0.001d) * 0.5d) + d18)) * d13) - (d14 * d27);
                                    double d29 = (d28 * 0.001d * 0.5d) + d22;
                                    double d31 = ((d25 - (((d27 * 0.001d) * 0.5d) + d18)) * d13) - (d14 * d29);
                                    double d32 = (d29 * 0.001d) + d18;
                                    double d33 = (d31 * 0.001d) + d22;
                                    double d34 = (((d28 + d31) * 2.0d) + d26 + (((d25 - d32) * d13) - (d14 * d33))) * 0.16666666666666666d;
                                    d18 = ((((d27 + d29) * 2.0d) + d22 + d33) * 0.16666666666666666d * 0.001d) + d18;
                                    d22 += d34 * 0.001d;
                                    d21 = d32;
                                    d19 = d33;
                                } else {
                                    c6659b2.f29043a = d21;
                                    c6659b2.f29044b = d19;
                                    c6659b3.f29043a = d18;
                                    c6659b3.f29044b = d22;
                                    if (d23 > 0.0d) {
                                        double d35 = d23 / 0.001d;
                                        double d36 = 1.0d - d35;
                                        c6659b3.f29043a = (c6659b.f29043a * d36) + (d18 * d35);
                                        c6659b3.f29044b = (c6659b.f29044b * d36) + (d22 * d35);
                                    }
                                    if (c6660c.m14744a()) {
                                        if (d13 > 0.0d) {
                                            c6659b3.f29043a = c6660c.f29051f;
                                        } else {
                                            c6660c.f29051f = c6659b3.f29043a;
                                        }
                                        if (0.0d != c6659b3.f29044b) {
                                            c6659b3.f29044b = 0.0d;
                                            c6660c.f29055j.m12455l(c6660c.f29047b);
                                        }
                                        zM14744a = true;
                                    }
                                    if (c6660c.f29052g) {
                                        c6660c.f29052g = false;
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    if (zM14744a) {
                                        c6660c.f29052g = true;
                                    }
                                    for (C6187b c6187b : c6660c.f29053h) {
                                        if (z9) {
                                            c6187b.getClass();
                                        }
                                        c6187b.f27526a.invalidate();
                                        c6187b.f27527b.invoke();
                                    }
                                }
                            }
                        }
                        copyOnWriteArraySet = copyOnWriteArraySet;
                        copyOnWriteArraySet2 = copyOnWriteArraySet2;
                        d11 = d11;
                        c6658a = c6658a;
                        jUptimeMillis = jUptimeMillis;
                        c5020e2 = c5020e2;
                    }
                    copyOnWriteArraySet = copyOnWriteArraySet;
                    copyOnWriteArraySet2 = copyOnWriteArraySet2;
                    d11 = d11;
                    c6658a = c6658a;
                    jUptimeMillis = jUptimeMillis;
                    c5020e2 = c5020e2;
                }
                C6658a c6658a2 = c6658a;
                long j12 = jUptimeMillis;
                C5020e c5020e3 = c5020e2;
                CopyOnWriteArraySet copyOnWriteArraySet3 = copyOnWriteArraySet2;
                if (copyOnWriteArraySet.isEmpty()) {
                    c5020e = c5020e3;
                    c5020e.f23659c = true;
                } else {
                    c5020e = c5020e3;
                }
                Iterator it2 = copyOnWriteArraySet3.iterator();
                if (it2.hasNext()) {
                    throw AbstractC2834b.m8490g(it2);
                }
                if (c5020e.f23659c) {
                    C6658a c6658a3 = (C6658a) c5020e.f23661e;
                    c6658a3.f29041d = false;
                    c6658a3.f29039b.removeFrameCallback(c6658a3.f29040c);
                }
                c6658a2.f29042e = j12;
                c6658a2.f29039b.postFrameCallback(c6658a2.f29040c);
                return;
        }
    }
}
