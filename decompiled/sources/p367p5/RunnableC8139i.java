package p367p5;

import android.animation.ValueAnimator;
import android.util.Log;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.viewpager.widget.ViewPager;
import bz.C1227a;
import com.google.protobuf.EnumC1814f0;
import io.grpc.Metadata;
import java.io.IOException;
import java.net.Socket;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Level;
import kotlin.jvm.internal.AbstractC6405j;
import p005a4.RunnableC0104p;
import p227iz.C5902c;
import p227iz.C5906g;
import p306m8.C7238b;
import p359ow.C8056e;
import p403qr.C8668t1;
import p403qr.C8676w0;
import p430rr.C9007f;
import p430rr.C9038j2;
import p430rr.C9050l0;
import p430rr.C9059m2;
import p430rr.C9092r0;
import p430rr.C9115u2;
import p430rr.C9122v2;
import p430rr.C9124v4;
import p430rr.C9127w1;
import p430rr.C9148z4;
import p430rr.EnumC9131x;
import p430rr.InterfaceC8997d3;
import p430rr.InterfaceC9137y;
import p430rr.RunnableC9043k0;
import p430rr.RunnableC9047k4;
import p430rr.RunnableC9093r1;
import p474u9.C10205n6;
import p521w8.C10945g;
import p544x8.InterfaceC11652c;
import p578y9.AbstractC12579pe;
import p578y9.AbstractC12580pf;
import p598yy.AbstractC12899a;
import p598yy.C12900b;
import p598yy.C12901c;
import q00.C8473c;
import sr.C9485c;
import sr.C9498p;

/* JADX INFO: renamed from: p5.i */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC8139i implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f34410a;

    /* JADX INFO: renamed from: b */
    public final Object f34411b;

    public /* synthetic */ RunnableC8139i(int i11, Object obj) {
        this.f34410a = i11;
        this.f34411b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC12899a abstractC12899aM22391c;
        long jNanoTime;
        int i11 = 0;
        switch (this.f34410a) {
            case 0:
                C8145l c8145l = (C8145l) this.f34411b;
                ValueAnimator valueAnimator = c8145l.f34452z;
                int i12 = c8145l.f34425A;
                if (i12 == 1) {
                    valueAnimator.cancel();
                } else if (i12 != 2) {
                    return;
                }
                c8145l.f34425A = 3;
                valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
                valueAnimator.setDuration(500);
                valueAnimator.start();
                return;
            case 1:
                ((StaggeredGridLayoutManager) this.f34411b).m1882M0();
                return;
            case 2:
                ViewPager viewPager = (ViewPager) this.f34411b;
                viewPager.setScrollState(0);
                viewPager.m2116q();
                return;
            case 3:
                try {
                    ((Runnable) this.f34411b).run();
                    return;
                } catch (Exception e2) {
                    Log.e("TransportRuntime.".concat("Executor"), "Background execution failure.", e2);
                    return;
                }
            case 4:
                C9050l0 c9050l0 = (C9050l0) this.f34411b;
                if (c9050l0.f37575m != null) {
                    return;
                }
                try {
                    c9050l0.f37573k.mo12319B();
                    return;
                } catch (Throwable th2) {
                    c9050l0.f37575m = C8668t1.f36450f.m17840g(th2).m17841h("Failed to call onReady.");
                    c9050l0.f37572j.mo12614h("Failed to call onReady.", th2);
                    return;
                }
            case 5:
                ((C9092r0) this.f34411b).f37699a.mo15554d();
                return;
            case 6:
                C9127w1 c9127w1 = (C9127w1) ((RunnableC9043k0) this.f34411b).f37548c;
                InterfaceC8997d3 interfaceC8997d3 = c9127w1.f37914t;
                c9127w1.f37913s = null;
                c9127w1.f37914t = null;
                interfaceC8997d3.mo18266a(C8668t1.f36457m.m17841h("InternalSubchannel closed transport due to address change"));
                return;
            case 7:
                C9122v2 c9122v2 = ((C9059m2) this.f34411b).f37592k;
                c9122v2.f37865x.m17848d();
                if (c9122v2.f37818H) {
                    c9122v2.f37817G.mo17699D();
                    return;
                }
                return;
            case 8:
                C9127w1 c9127w2 = ((C9115u2) this.f34411b).f37754o;
                c9127w2.f37907m.execute(new RunnableC9093r1(c9127w2, C9122v2.f37806r0, i11));
                return;
            case 9:
                C9038j2 c9038j2 = ((RunnableC9047k4) this.f34411b).f37566s;
                c9038j2.f37528z = true;
                InterfaceC9137y interfaceC9137y = c9038j2.f37523u;
                C7238b c7238b = c9038j2.f37521s;
                interfaceC9137y.mo15556g((C8668t1) c7238b.f30697b, (EnumC9131x) c7238b.f30698c, (Metadata) c7238b.f30699d);
                return;
            case 10:
                C9038j2 c9038j3 = (C9038j2) this.f34411b;
                if (c9038j3.f37528z) {
                    return;
                }
                c9038j3.f37523u.mo15554d();
                return;
            case 11:
                RunnableC0104p runnableC0104p = (RunnableC0104p) this.f34411b;
                C9038j2 c9038j4 = (C9038j2) ((C8473c) runnableC0104p.f282d).f35951b;
                C9124v4 c9124v4 = (C9124v4) runnableC0104p.f281c;
                C8676w0 c8676w0 = C9038j2.f37494E;
                c9038j4.m18364r(c9124v4);
                return;
            case 12:
                ((C9148z4) this.f34411b).mo17699D();
                return;
            case 13:
                C9485c c9485c = (C9485c) this.f34411b;
                C9498p c9498p = c9485c.f38952d;
                try {
                    C5902c c5902c = c9485c.f38944L;
                    if (c5902c != null) {
                        C5906g c5906g = c9485c.f38950b;
                        long j11 = c5906g.f26512b;
                        if (j11 > 0) {
                            c5902c.mo2966g(c5906g, j11);
                        }
                    }
                } catch (IOException e11) {
                    c9498p.m18653o(e11);
                }
                try {
                    C5902c c5902c2 = c9485c.f38944L;
                    if (c5902c2 != null) {
                        c5902c2.close();
                    }
                } catch (IOException e12) {
                    c9498p.m18653o(e12);
                }
                try {
                    Socket socket = c9485c.f38945M;
                    if (socket != null) {
                        socket.close();
                        return;
                    }
                    return;
                } catch (IOException e13) {
                    c9498p.m18653o(e13);
                    return;
                }
            case 14:
                C1227a c1227a = (C1227a) this.f34411b;
                long j12 = c1227a.f5143b;
                long jMax = Math.max(2 * j12, j12);
                C9007f c9007f = (C9007f) c1227a.f5144c;
                if (c9007f.f37395b.compareAndSet(j12, jMax)) {
                    C9007f.f37393c.log(Level.WARNING, "Increased {0} to {1}", new Object[]{c9007f.f37394a, Long.valueOf(jMax)});
                    return;
                }
                return;
            case 15:
                synchronized (((C9498p) this.f34411b).f39064m) {
                    C9498p c9498p2 = (C9498p) this.f34411b;
                    c9498p2.f39038G = EnumC1814f0.EDITION_MAX_VALUE;
                    AbstractC12580pf.m22117n("Pending streams detected during transport start. RPCs should not be started before transport is ready.", c9498p2.f39039H.isEmpty());
                    break;
                }
                C9498p c9498p3 = (C9498p) this.f34411b;
                c9498p3.f39068q.execute(c9498p3.f39073v);
                return;
            case 16:
                C10205n6 c10205n6 = (C10205n6) this.f34411b;
                ((C10945g) ((InterfaceC11652c) c10205n6.f41259d)).m20322h(new C8056e(20, c10205n6));
                return;
        }
        while (true) {
            C12901c c12901c = (C12901c) this.f34411b;
            synchronized (c12901c) {
                abstractC12899aM22391c = c12901c.m22391c();
            }
            if (abstractC12899aM22391c == null) {
                return;
            }
            C12900b c12900b = abstractC12899aM22391c.f47667c;
            AbstractC6405j.m14275c(c12900b);
            C12901c c12901c2 = (C12901c) this.f34411b;
            boolean zIsLoggable = C12901c.f47676i.isLoggable(Level.FINE);
            if (zIsLoggable) {
                jNanoTime = System.nanoTime();
                AbstractC12579pe.m22102a(abstractC12899aM22391c, c12900b, "starting");
            } else {
                jNanoTime = -1;
            }
            try {
                C12901c.m22389a(c12901c2, abstractC12899aM22391c);
                if (zIsLoggable) {
                    AbstractC12579pe.m22102a(abstractC12899aM22391c, c12900b, "finished run in ".concat(AbstractC12579pe.m22103b(System.nanoTime() - jNanoTime)));
                }
            } catch (Throwable th3) {
                try {
                    ((ThreadPoolExecutor) c12901c2.f47677a.f37036a).execute(this);
                    throw th3;
                } catch (Throwable th4) {
                    if (zIsLoggable) {
                        AbstractC12579pe.m22102a(abstractC12899aM22391c, c12900b, "failed a run in ".concat(AbstractC12579pe.m22103b(System.nanoTime() - jNanoTime)));
                    }
                    throw th4;
                }
            }
        }
    }
}
