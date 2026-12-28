package p005a4;

import ac.AbstractC0220f;
import ac.C0216b;
import ac.C0218d;
import android.os.Handler;
import android.view.View;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.C0550m0;
import androidx.room.C0666o0;
import androidx.room.ExecutorC0625a1;
import androidx.room.RoomDatabase;
import com.google.android.material.appbar.AppBarLayout;
import com.google.common.util.concurrent.ListenableFuture;
import cz.C3590c0;
import gt.C5165g;
import io.grpc.Metadata;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
import java.util.logging.Logger;
import je.C6146a;
import kotlin.coroutines.Continuation;
import p016an.C0275a;
import p021ay.AbstractC0878d0;
import p021ay.C0904m;
import p305m7.BinderC7221j;
import p306m8.C7238b;
import p339o8.C7834b;
import p367p5.RunnableC8139i;
import p389q8.C8540a;
import p389q8.C8541b;
import p403qr.AbstractC8618d;
import p403qr.C8648n;
import p403qr.C8668t1;
import p403qr.C8672v;
import p403qr.EnumC8614c;
import p403qr.EnumC8645m;
import p403qr.EnumC8659q1;
import p403qr.ExecutorC8686z1;
import p403qr.RunnableC8683y1;
import p405qu.C8699c;
import p418r8.InterfaceC8923h;
import p430rr.AbstractC9027h5;
import p430rr.C9035j;
import p430rr.C9038j2;
import p430rr.C9050l0;
import p430rr.C9076o5;
import p430rr.C9087q2;
import p430rr.C9107t1;
import p430rr.C9127w1;
import p430rr.InterfaceC9099s0;
import p430rr.RunnableC9086q1;
import p473u8.C10052a;
import p521w8.C10945g;
import p578y9.AbstractC12580pf;
import p594yr.C12861l;
import p594yr.C12862m;
import p594yr.C12863n;
import p594yr.C12865p;
import p594yr.C12866q;
import p594yr.C12871v;
import p606z6.AbstractC13065x;
import p609zb.C13083j;
import q00.C8473c;
import t00.C9699a;

/* JADX INFO: renamed from: a4.p */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0104p implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f279a;

    /* JADX INFO: renamed from: b */
    public Object f280b;

    /* JADX INFO: renamed from: c */
    public Object f281c;

    /* JADX INFO: renamed from: d */
    public Object f282d;

    public /* synthetic */ RunnableC0104p() {
        this.f279a = 0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OverScroller overScroller;
        C0216b c0216b;
        long j11;
        double d11;
        Iterator it;
        Object objCall = null;
        char c11 = 1;
        switch (this.f279a) {
            case 0:
                try {
                    objCall = ((CallableC0095g) this.f280b).call();
                    break;
                } catch (Exception unused) {
                }
                ((Handler) this.f282d).post(new RunnableC0089a(c11 == true ? 1 : 0, (C0096h) this.f281c, objCall));
                return;
            case 1:
                C0904m c0904m = (C0904m) this.f280b;
                try {
                    AbstractC0878d0.m2349G(c0904m.f3958e.mo2088F(C8699c.f36529a), new C0550m0((RoomDatabase) this.f281c, c0904m, (C0666o0) this.f282d, (Continuation) null, 2));
                    return;
                } catch (Throwable th2) {
                    c0904m.mo2443w(th2);
                    return;
                }
            case 2:
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f280b;
                AppBarLayout.BaseBehavior baseBehavior = (AppBarLayout.BaseBehavior) this.f282d;
                View view = (View) this.f281c;
                if (view == null || (overScroller = baseBehavior.f23016d) == null) {
                    return;
                }
                if (overScroller.computeScrollOffset()) {
                    baseBehavior.m12184y(coordinatorLayout, view, baseBehavior.f23016d.getCurrY());
                    view.postOnAnimation(this);
                    return;
                }
                OverScroller overScroller2 = baseBehavior.f23016d;
                if (overScroller2 != null) {
                    overScroller2.forceFinished(true);
                    return;
                }
                return;
            case 3:
                ListenableFuture listenableFutureMo2132a = ((AbstractC13065x) this.f280b).mo2132a();
                listenableFutureMo2132a.addListener(new RunnableC0089a(19, this, listenableFutureMo2132a, false), (ExecutorC0625a1) ((BinderC7221j) this.f282d).f30651j.f3519b);
                return;
            case 4:
                ((ExecutorC8686z1) this.f282d).execute((RunnableC8683y1) this.f280b);
                return;
            case 5:
                C8668t1 c8668t1 = (C8668t1) this.f280b;
                Metadata metadata = (Metadata) this.f281c;
                if (((C9050l0) this.f282d).f37575m != null) {
                    c8668t1 = ((C9050l0) this.f282d).f37575m;
                    metadata = new Metadata();
                }
                try {
                    ((C9050l0) this.f282d).f37573k.mo12320y(c8668t1, metadata);
                    return;
                } catch (RuntimeException e2) {
                    C9087q2.f37672z.log(Level.WARNING, "Exception thrown by onClose() in ClientCall", (Throwable) e2);
                    return;
                }
            case 6:
                C5165g c5165g = C8672v.f36466e;
                if (((C9127w1) ((C0275a) this.f282d).f813d).f37919y.f36413a == EnumC8645m.SHUTDOWN) {
                    return;
                }
                C9107t1 c9107t1 = ((C9127w1) ((C0275a) this.f282d).f813d).f37918x;
                C0275a c0275a = (C0275a) this.f282d;
                C9107t1 c9107t2 = (C9107t1) c0275a.f812c;
                if (c9107t1 == c9107t2) {
                    ((C9127w1) c0275a.f813d).f37918x = null;
                    ((C9127w1) ((C0275a) this.f282d).f813d).f37908n.m10823b();
                    C9127w1.m18439f((C9127w1) ((C0275a) this.f282d).f813d, EnumC8645m.IDLE);
                    C0275a c0275a2 = (C0275a) this.f282d;
                    C9127w1 c9127w1 = (C9127w1) c0275a2.f813d;
                    C9076o5 c9076o5 = c9127w1.f37893A;
                    String str = c9127w1.f37894B;
                    String strM577c = C0275a.m577c(c0275a2, c9127w1.f37908n.m10822a());
                    String str2 = (String) ((C9127w1) ((C0275a) this.f282d).f813d).f37908n.m10822a().f36291a.get(c5165g);
                    String str3 = str2 != null ? str2 : "";
                    String strMo18306a = ((InterfaceC9099s0) this.f280b).mo18306a();
                    C0275a c0275a3 = (C0275a) this.f282d;
                    String strM578d = C0275a.m578d(c0275a3, (EnumC8659q1) ((C9127w1) c0275a3.f813d).f37908n.m10822a().f36291a.get(AbstractC9027h5.f37465a));
                    c9076o5.f37650a.mo17133b(C9076o5.f37646b, AbstractC0220f.m523v(str), AbstractC0220f.m521r(strM577c, str3, strMo18306a));
                    c9076o5.f37650a.mo17137i(C9076o5.f37649e, -1L, AbstractC0220f.m523v(str), AbstractC0220f.m521r(strM578d, strM577c, str3));
                    return;
                }
                C9127w1 c9127w2 = (C9127w1) c0275a.f813d;
                if (c9127w2.f37917w == c9107t2) {
                    C9076o5 c9076o6 = c9127w2.f37893A;
                    String str4 = c9127w2.f37894B;
                    String strM577c2 = C0275a.m577c(c0275a, c9127w2.f37908n.m10822a());
                    String str5 = (String) ((C9127w1) ((C0275a) this.f282d).f813d).f37908n.m10822a().f36291a.get(c5165g);
                    c9076o6.f37650a.mo17133b(C9076o5.f37648d, AbstractC0220f.m523v(str4), AbstractC0220f.m521r(strM577c2, str5 != null ? str5 : ""));
                    AbstractC12580pf.m22116m("Expected state is CONNECTING, actual state is %s", ((C9127w1) ((C0275a) this.f282d).f813d).f37919y.f36413a, ((C9127w1) ((C0275a) this.f282d).f813d).f37919y.f36413a == EnumC8645m.CONNECTING);
                    C3590c0 c3590c0 = ((C9127w1) ((C0275a) this.f282d).f813d).f37908n;
                    C8672v c8672v = (C8672v) ((List) c3590c0.f19439c).get(c3590c0.f19437a);
                    int i11 = c3590c0.f19438b + 1;
                    c3590c0.f19438b = i11;
                    if (i11 >= c8672v.f36469a.size()) {
                        c3590c0.f19437a++;
                        c3590c0.f19438b = 0;
                    }
                    C3590c0 c3590c1 = ((C9127w1) ((C0275a) this.f282d).f813d).f37908n;
                    if (c3590c1.f19437a < ((List) c3590c1.f19439c).size()) {
                        C9127w1.m18440g((C9127w1) ((C0275a) this.f282d).f813d);
                        return;
                    }
                    C9127w1 c9127w3 = (C9127w1) ((C0275a) this.f282d).f813d;
                    c9127w3.f37917w = null;
                    c9127w3.f37908n.m10823b();
                    C9127w1 c9127w4 = (C9127w1) ((C0275a) this.f282d).f813d;
                    C8668t1 c8668t2 = (C8668t1) this.f281c;
                    c9127w4.f37907m.m17848d();
                    AbstractC12580pf.m22108e(!c8668t2.m17839f(), "The error status must not be OK");
                    c9127w4.m18442h(new C8648n(EnumC8645m.TRANSIENT_FAILURE, c8668t2));
                    if (c9127w4.f37905k) {
                        return;
                    }
                    if (c9127w4.f37910p == null) {
                        c9127w4.f37897c.getClass();
                        c9127w4.f37910p = C9035j.m18357d();
                    }
                    long jM18438a = c9127w4.f37910p.m18438a();
                    C13083j c13083j = c9127w4.f37911q;
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    long jM22559a = jM18438a - c13083j.m22559a();
                    c9127w4.f37904j.mo17718v(EnumC8614c.INFO, "TRANSIENT_FAILURE ({0}). Will reconnect after {1} ns", C9127w1.m18441i(c8668t2), Long.valueOf(jM22559a));
                    AbstractC12580pf.m22117n("previous reconnectTask is not done", c9127w4.f37912r == null);
                    c9127w4.f37912r = c9127w4.f37907m.m17847c(new RunnableC9086q1(c9127w4, 0), jM22559a, timeUnit, c9127w4.f37900f);
                    return;
                }
                return;
            case 7:
                synchronized (((C6146a) this.f280b).f27439b) {
                    try {
                        C6146a c6146a = (C6146a) this.f280b;
                        if (c6146a.f27438a) {
                            return;
                        }
                        c6146a.f27438a = true;
                        ((C9038j2) ((C8473c) this.f282d).f35951b).f37504b.execute(new RunnableC8139i(11, this));
                        return;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            case 8:
                C10052a c10052a = (C10052a) this.f280b;
                C8541b c8541b = (C8541b) this.f281c;
                String str6 = c8541b.f36128a;
                C8540a c8540a = (C8540a) this.f282d;
                Logger logger = C10052a.f41094f;
                try {
                    InterfaceC8923h interfaceC8923hM18187a = c10052a.f41097c.m18187a(str6);
                    if (interfaceC8923hM18187a == null) {
                        String str7 = "Transport backend '" + str6 + "' is not registered";
                        logger.warning(str7);
                        new IllegalArgumentException(str7);
                    } else {
                        ((C10945g) c10052a.f41099e).m20322h(new C7238b(c10052a, c8541b, ((C7834b) interfaceC8923hM18187a).m16565a(c8540a), 23));
                    }
                    return;
                } catch (Exception e11) {
                    logger.warning("Error scheduling event " + e11.getMessage());
                    return;
                }
            default:
                C12871v c12871v = (C12871v) this.f282d;
                c12871v.f47634n.getClass();
                c12871v.f47637q = Long.valueOf(System.nanoTime());
                Iterator it2 = ((C12871v) this.f282d).f47630j.f47595c.values().iterator();
                while (true) {
                    long j12 = 0;
                    if (!it2.hasNext()) {
                        C12866q c12866q = (C12866q) this.f280b;
                        AbstractC8618d abstractC8618d = (AbstractC8618d) this.f281c;
                        C0216b c0216b2 = AbstractC0220f.f671b;
                        C0218d c0218d = new C0218d(0);
                        if (c12866q.f47614e != null) {
                            c0218d.m513a(new C12863n(c12866q, abstractC8618d, 1));
                        }
                        if (c12866q.f47615f != null) {
                            c0218d.m513a(new C12863n(c12866q, abstractC8618d, 0));
                        }
                        c0218d.f667c = true;
                        C0216b c0216bListIterator = AbstractC0220f.m520q(c0218d.f666b, c0218d.f665a).listIterator(0);
                        while (c0216bListIterator.hasNext()) {
                            C12863n c12863n = (C12863n) c0216bListIterator.next();
                            C12871v c12871v2 = (C12871v) this.f282d;
                            C12862m c12862m = c12871v2.f47630j;
                            long jLongValue = c12871v2.f47637q.longValue();
                            switch (c12863n.f47596a) {
                                case 0:
                                    c0216b = c0216bListIterator;
                                    j11 = j12;
                                    C12866q c12866q2 = c12863n.f47597b;
                                    ArrayList<C12861l> arrayListM22365P = C12871v.m22365P(c12862m, c12866q2.f47615f.f47609d);
                                    int size = arrayListM22365P.size();
                                    C12865p c12865p = c12866q2.f47615f;
                                    if (size >= c12865p.f47608c && arrayListM22365P.size() != 0) {
                                        for (C12861l c12861l : arrayListM22365P) {
                                            if (c12862m.m22362c() >= c12866q2.f47613d) {
                                            }
                                            if (c12861l.m22359c() >= c12865p.f47609d) {
                                                if (((AtomicLong) c12861l.f47591c.f40027c).get() / c12861l.m22359c() > ((double) c12865p.f47606a) / 100.0d) {
                                                    c12863n.f47598c.mo17718v(EnumC8614c.DEBUG, "FailurePercentage algorithm detected outlier: {0}, failureRate={1}", c12861l, Double.valueOf(((AtomicLong) c12861l.f47591c.f40027c).get() / c12861l.m22359c()));
                                                    if (new Random().nextInt(100) < c12865p.f47607b) {
                                                        c12861l.m22358b(jLongValue);
                                                    }
                                                }
                                            }
                                            break;
                                        }
                                    }
                                    break;
                                default:
                                    C12866q c12866q3 = c12863n.f47597b;
                                    ArrayList<C12861l> arrayListM22365P2 = C12871v.m22365P(c12862m, c12866q3.f47614e.f47609d);
                                    int size2 = arrayListM22365P2.size();
                                    C12865p c12865p2 = c12866q3.f47614e;
                                    if (size2 >= c12865p2.f47608c && arrayListM22365P2.size() != 0) {
                                        ArrayList arrayList = new ArrayList();
                                        for (C12861l c12861l2 : arrayListM22365P2) {
                                            arrayList.add(Double.valueOf(((AtomicLong) c12861l2.f47591c.f40026b).get() / c12861l2.m22359c()));
                                            j12 = j12;
                                            arrayListM22365P2 = arrayListM22365P2;
                                        }
                                        j11 = j12;
                                        ArrayList arrayList2 = arrayListM22365P2;
                                        Iterator it3 = arrayList.iterator();
                                        double d12 = 0.0d;
                                        double dDoubleValue = 0.0d;
                                        while (it3.hasNext()) {
                                            dDoubleValue = ((Double) it3.next()).doubleValue() + dDoubleValue;
                                        }
                                        double size3 = dDoubleValue / ((double) arrayList.size());
                                        Iterator it4 = arrayList.iterator();
                                        while (it4.hasNext()) {
                                            double dDoubleValue2 = ((Double) it4.next()).doubleValue() - size3;
                                            d12 = (dDoubleValue2 * dDoubleValue2) + d12;
                                        }
                                        double dSqrt = Math.sqrt(d12 / ((double) arrayList.size()));
                                        double d13 = size3 - (((double) (c12865p2.f47606a / 1000.0f)) * dSqrt);
                                        Iterator it5 = arrayList2.iterator();
                                        while (true) {
                                            if (!it5.hasNext()) {
                                                c0216b = c0216bListIterator;
                                            }
                                            C12861l c12861l3 = (C12861l) it5.next();
                                            c0216b = c0216bListIterator;
                                            C12866q c12866q4 = c12866q3;
                                            double d14 = dSqrt;
                                            if (c12862m.m22362c() >= c12866q3.f47613d) {
                                            }
                                            if (((AtomicLong) c12861l3.f47591c.f40026b).get() / c12861l3.m22359c() < d13) {
                                                d11 = d13;
                                                it = it5;
                                                c12863n.f47598c.mo17718v(EnumC8614c.DEBUG, "SuccessRate algorithm detected outlier: {0}. Parameters: successRate={1}, mean={2}, stdev={3}, requiredSuccessRate={4}", c12861l3, Double.valueOf(((AtomicLong) c12861l3.f47591c.f40026b).get() / c12861l3.m22359c()), Double.valueOf(size3), Double.valueOf(d14), Double.valueOf(d11));
                                                if (new Random().nextInt(100) < c12865p2.f47607b) {
                                                    c12861l3.m22358b(jLongValue);
                                                }
                                            } else {
                                                d11 = d13;
                                                it = it5;
                                            }
                                            c0216bListIterator = c0216b;
                                            d13 = d11;
                                            c12866q3 = c12866q4;
                                            dSqrt = d14;
                                            it5 = it;
                                            break;
                                        }
                                    } else {
                                        c0216b = c0216bListIterator;
                                        j11 = j12;
                                    }
                                    break;
                            }
                            j12 = j11;
                            c0216bListIterator = c0216b;
                        }
                        long j13 = j12;
                        C12871v c12871v3 = (C12871v) this.f282d;
                        C12862m c12862m2 = c12871v3.f47630j;
                        long jLongValue2 = c12871v3.f47637q.longValue();
                        for (C12861l c12861l4 : c12862m2.f47595c.values()) {
                            if (!c12861l4.m22360d()) {
                                int i12 = c12861l4.f47593e;
                                c12861l4.f47593e = i12 == 0 ? 0 : i12 - 1;
                            }
                            if (c12861l4.m22360d()) {
                                C12866q c12866q5 = c12861l4.f47589a;
                                if (jLongValue2 - (Math.min(c12861l4.f47589a.f47611b * ((long) c12861l4.f47593e), Math.max(c12866q5.f47611b, c12866q5.f47612c)) + c12861l4.f47592d.longValue()) > j13) {
                                    c12861l4.m22361e();
                                }
                            }
                        }
                        return;
                    }
                    C12861l c12861l5 = (C12861l) it2.next();
                    C9699a c9699a = c12861l5.f47591c;
                    ((AtomicLong) c9699a.f40026b).set(0L);
                    ((AtomicLong) c9699a.f40027c).set(0L);
                    C9699a c9699a2 = c12861l5.f47590b;
                    c12861l5.f47590b = c12861l5.f47591c;
                    c12861l5.f47591c = c9699a2;
                }
                break;
        }
    }

    public String toString() {
        switch (this.f279a) {
            case 4:
                return ((Runnable) this.f281c).toString() + "(scheduled in SynchronizationContext)";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ RunnableC0104p(Object obj, Object obj2, Object obj3, int i11) {
        this.f279a = i11;
        this.f280b = obj;
        this.f281c = obj2;
        this.f282d = obj3;
    }

    public /* synthetic */ RunnableC0104p(Object obj, Object obj2, Object obj3, int i11, boolean z9) {
        this.f279a = i11;
        this.f282d = obj;
        this.f280b = obj2;
        this.f281c = obj3;
    }
}
