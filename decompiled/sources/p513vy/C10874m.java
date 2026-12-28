package p513vy;

import b10.InterfaceC0978a;
import com.google.protobuf.EnumC1814f0;
import h00.InterfaceC5227a0;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AbstractC6405j;
import md.C7247b;
import p535wy.AbstractC11571b;
import p535wy.ThreadFactoryC11570a;
import p624zy.C13224i;
import p624zy.RunnableC13221f;
import y00.C12204c;

/* JADX INFO: renamed from: vy.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C10874m implements InterfaceC5227a0 {

    /* JADX INFO: renamed from: a */
    public int f43304a;

    /* JADX INFO: renamed from: b */
    public int f43305b;

    /* JADX INFO: renamed from: c */
    public Object f43306c;

    /* JADX INFO: renamed from: d */
    public final Object f43307d;

    /* JADX INFO: renamed from: e */
    public final Object f43308e;

    /* JADX INFO: renamed from: f */
    public final Object f43309f;

    public C10874m(InterfaceC5232d interfaceC5232d) {
        this(interfaceC5232d, (interfaceC5232d.mo11673p() * 8) / 2, null);
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: a */
    public void mo307a(InterfaceC5238g interfaceC5238g) {
        reset();
        ((C12204c) this.f43308e).mo11668a(true, interfaceC5238g);
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: b */
    public String mo308b() {
        return ((C12204c) this.f43308e).mo11669b();
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: c */
    public int mo309c(int i11, byte[] bArr) {
        int i12 = this.f43305b;
        byte[] bArr2 = (byte[]) this.f43306c;
        byte[] bArr3 = (byte[]) this.f43307d;
        C12204c c12204c = (C12204c) this.f43308e;
        int iMo11673p = c12204c.f46191e.mo11673p();
        InterfaceC0978a interfaceC0978a = (InterfaceC0978a) this.f43309f;
        if (interfaceC0978a == null) {
            while (true) {
                int i13 = this.f43304a;
                if (i13 >= iMo11673p) {
                    break;
                }
                bArr3[i13] = 0;
                this.f43304a = i13 + 1;
            }
        } else {
            if (this.f43304a == iMo11673p) {
                c12204c.mo11674q(bArr3, bArr2, 0, 0);
                this.f43304a = 0;
            }
            interfaceC0978a.mo2522l(this.f43304a, bArr3);
        }
        c12204c.mo11674q(bArr3, bArr2, 0, 0);
        System.arraycopy(bArr2, 0, bArr, 0, i12);
        reset();
        return i12;
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: d */
    public void mo310d(byte b9) {
        int i11 = this.f43304a;
        byte[] bArr = (byte[]) this.f43307d;
        if (i11 == bArr.length) {
            ((C12204c) this.f43308e).mo11674q(bArr, (byte[]) this.f43306c, 0, 0);
            this.f43304a = 0;
        }
        int i12 = this.f43304a;
        this.f43304a = i12 + 1;
        bArr[i12] = b9;
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: e */
    public void mo311e(int i11, int i12, byte[] bArr) {
        byte[] bArr2 = (byte[]) this.f43306c;
        byte[] bArr3 = (byte[]) this.f43307d;
        C12204c c12204c = (C12204c) this.f43308e;
        if (i12 < 0) {
            throw new IllegalArgumentException("Can't have a negative input length!");
        }
        int iMo11673p = c12204c.f46191e.mo11673p();
        int i13 = this.f43304a;
        int i14 = iMo11673p - i13;
        if (i12 > i14) {
            System.arraycopy(bArr, i11, bArr3, i13, i14);
            c12204c.mo11674q(bArr3, bArr2, 0, 0);
            this.f43304a = 0;
            i12 -= i14;
            i11 += i14;
            while (i12 > iMo11673p) {
                c12204c.mo11674q(bArr, bArr2, i11, 0);
                i12 -= iMo11673p;
                i11 += iMo11673p;
            }
        }
        System.arraycopy(bArr, i11, bArr3, this.f43304a, i12);
        this.f43304a += i12;
    }

    /* JADX INFO: renamed from: f */
    public void m20255f(ArrayDeque arrayDeque, Object obj) {
        synchronized (this) {
            if (!arrayDeque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        m20257h();
    }

    /* JADX INFO: renamed from: g */
    public void m20256g(RunnableC13221f runnableC13221f) {
        runnableC13221f.f48475b.decrementAndGet();
        m20255f((ArrayDeque) this.f43308e, runnableC13221f);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0066  */
    /* JADX WARN: Code duplicated, block: B:24:0x0074 A[Catch: all -> 0x00a6, TryCatch #1 {all -> 0x00a6, blocks: (B:22:0x006e, B:24:0x0074, B:27:0x00a8), top: B:50:0x006e }] */
    /* JADX WARN: Code duplicated, block: B:50:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x0074, please report this as an issue */
    /* JADX INFO: renamed from: h */
    public void m20257h() {
        int size;
        int i11;
        RunnableC13221f runnableC13221f;
        byte[] bArr = AbstractC11571b.f44690a;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it = ((ArrayDeque) this.f43307d).iterator();
                AbstractC6405j.m14277e(it, "readyAsyncCalls.iterator()");
                while (it.hasNext()) {
                    RunnableC13221f runnableC13221f2 = (RunnableC13221f) it.next();
                    if (((ArrayDeque) this.f43308e).size() >= this.f43304a) {
                        break;
                    }
                    if (runnableC13221f2.f48475b.get() < this.f43305b) {
                        it.remove();
                        runnableC13221f2.f48475b.incrementAndGet();
                        arrayList.add(runnableC13221f2);
                        ((ArrayDeque) this.f43308e).add(runnableC13221f2);
                    }
                }
                synchronized (this) {
                    ((ArrayDeque) this.f43308e).size();
                    ((ArrayDeque) this.f43309f).size();
                }
                size = arrayList.size();
                for (i11 = 0; i11 < size; i11++) {
                    runnableC13221f = (RunnableC13221f) arrayList.get(i11);
                    synchronized (this) {
                        try {
                            if (((ThreadPoolExecutor) this.f43306c) == null) {
                                TimeUnit timeUnit = TimeUnit.SECONDS;
                                SynchronousQueue synchronousQueue = new SynchronousQueue();
                                String name = AbstractC11571b.f44696g + " Dispatcher";
                                AbstractC6405j.m14278f(name, "name");
                                this.f43306c = new ThreadPoolExecutor(0, EnumC1814f0.EDITION_MAX_VALUE, 60L, timeUnit, synchronousQueue, new ThreadFactoryC11570a(name, false));
                            }
                            ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f43306c;
                            AbstractC6405j.m14275c(threadPoolExecutor);
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    runnableC13221f.getClass();
                    C13224i c13224i = runnableC13221f.f48476c;
                    byte[] bArr2 = AbstractC11571b.f44690a;
                    try {
                        try {
                            threadPoolExecutor.execute(runnableC13221f);
                        } catch (RejectedExecutionException e2) {
                            InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                            interruptedIOException.initCause(e2);
                            c13224i.m22690m(interruptedIOException);
                            runnableC13221f.f48474a.onFailure(c13224i, interruptedIOException);
                            c13224i.f48487a.f43201a.m20256g(runnableC13221f);
                        }
                    } catch (Throwable th3) {
                        c13224i.f48487a.f43201a.m20256g(runnableC13221f);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        size = arrayList.size();
        while (i11 < size) {
            runnableC13221f = (RunnableC13221f) arrayList.get(i11);
            synchronized (this) {
                if (((ThreadPoolExecutor) this.f43306c) == null) {
                    TimeUnit timeUnit2 = TimeUnit.SECONDS;
                    SynchronousQueue synchronousQueue2 = new SynchronousQueue();
                    String name2 = AbstractC11571b.f44696g + " Dispatcher";
                    AbstractC6405j.m14278f(name2, "name");
                    this.f43306c = new ThreadPoolExecutor(0, EnumC1814f0.EDITION_MAX_VALUE, 60L, timeUnit2, synchronousQueue2, new ThreadFactoryC11570a(name2, false));
                }
                ThreadPoolExecutor threadPoolExecutor2 = (ThreadPoolExecutor) this.f43306c;
                AbstractC6405j.m14275c(threadPoolExecutor2);
                runnableC13221f.getClass();
                C13224i c13224i2 = runnableC13221f.f48476c;
                byte[] bArr3 = AbstractC11571b.f44690a;
                threadPoolExecutor2.execute(runnableC13221f);
            }
        }
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: k */
    public int mo314k() {
        return this.f43305b;
    }

    @Override // h00.InterfaceC5227a0
    public void reset() {
        int i11 = 0;
        while (true) {
            byte[] bArr = (byte[]) this.f43307d;
            if (i11 >= bArr.length) {
                this.f43304a = 0;
                ((C12204c) this.f43308e).reset();
                return;
            } else {
                bArr[i11] = 0;
                i11++;
            }
        }
    }

    public C10874m(InterfaceC5232d interfaceC5232d, int i11, C7247b c7247b) {
        if (i11 % 8 != 0) {
            throw new IllegalArgumentException("MAC size must be multiple of 8");
        }
        this.f43308e = new C12204c(interfaceC5232d);
        this.f43309f = c7247b;
        this.f43305b = i11 / 8;
        this.f43306c = new byte[interfaceC5232d.mo11673p()];
        this.f43307d = new byte[interfaceC5232d.mo11673p()];
        this.f43304a = 0;
    }

    public C10874m() {
        this.f43304a = 64;
        this.f43305b = 5;
        this.f43307d = new ArrayDeque();
        this.f43308e = new ArrayDeque();
        this.f43309f = new ArrayDeque();
    }
}
