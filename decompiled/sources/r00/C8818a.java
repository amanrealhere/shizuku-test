package r00;

import ac.C0222h;
import android.graphics.Bitmap;
import b50.AbstractC1064d;
import c10.C1344e1;
import c10.C1388t0;
import com.google.protobuf.EnumC1814f0;
import cz.C3608q;
import dz.C4090m;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AbstractC6405j;
import o00.C7716a;
import p004a3.AbstractC0073a;
import p010a9.C0179d;
import p172g9.AbstractC5116s;
import p477ud.C10373a;
import p504vm.C10762a;
import p513vy.C10851a;
import p535wy.AbstractC11571b;
import p578y9.C12397fb;
import p578y9.C12422h0;
import p578y9.C12468jb;
import p578y9.C12633se;
import p578y9.C12669ue;
import p578y9.EnumC12379eb;
import p578y9.EnumC12648tb;
import p578y9.EnumC12666ub;
import p578y9.InterfaceC12473jg;
import p598yy.C12901c;
import p611zd.AbstractC13124b;
import p611zd.C13123a;
import p624zy.C13222g;
import p624zy.C13224i;
import p624zy.C13226k;
import q00.AbstractC8471a;
import r50.C8886s;
import t00.C9699a;
import y00.C12214m;
import y00.InterfaceC12203b;

/* JADX INFO: renamed from: r00.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C8818a implements InterfaceC12473jg {

    /* JADX INFO: renamed from: a */
    public long f36768a;

    /* JADX INFO: renamed from: b */
    public final Object f36769b;

    /* JADX INFO: renamed from: c */
    public final Object f36770c;

    /* JADX INFO: renamed from: d */
    public final Object f36771d;

    public /* synthetic */ C8818a(C13123a c13123a, long j11, EnumC12666ub enumC12666ub, C10373a c10373a) {
        this.f36769b = c13123a;
        this.f36768a = j11;
        this.f36770c = enumC12666ub;
        this.f36771d = c10373a;
    }

    @Override // p578y9.InterfaceC12473jg
    /* JADX INFO: renamed from: a */
    public C0222h mo2547a() {
        int allocationByteCount;
        EnumC12379eb enumC12379eb;
        C13123a c13123a = (C13123a) this.f36769b;
        long j11 = this.f36768a;
        EnumC12666ub enumC12666ub = (EnumC12666ub) this.f36770c;
        C10373a c10373a = (C10373a) this.f36771d;
        C12422h0 c12422h0 = new C12422h0();
        C0179d c0179d = new C0179d(20, false);
        c0179d.f523b = Long.valueOf(j11 & Long.MAX_VALUE);
        c0179d.f524c = enumC12666ub;
        c0179d.f525d = Boolean.valueOf(C13123a.f48321j);
        Boolean bool = Boolean.TRUE;
        c0179d.f526e = bool;
        c0179d.f527f = bool;
        c12422h0.f46713a = new C12468jb(c0179d);
        int i11 = c10373a.f41547d;
        if (i11 == -1) {
            Bitmap bitmap = c10373a.f41544a;
            AbstractC5116s.m12595e(bitmap);
            allocationByteCount = bitmap.getAllocationByteCount();
        } else {
            if (i11 == 17 || i11 == 842094169) {
                AbstractC5116s.m12595e(null);
                throw null;
            }
            if (i11 == 35) {
                AbstractC5116s.m12595e(null);
                throw null;
            }
            allocationByteCount = 0;
        }
        C9699a c9699a = new C9699a((char) 0, 21);
        if (i11 == -1) {
            enumC12379eb = EnumC12379eb.BITMAP;
        } else if (i11 == 35) {
            enumC12379eb = EnumC12379eb.YUV_420_888;
        } else if (i11 == 842094169) {
            enumC12379eb = EnumC12379eb.YV12;
        } else if (i11 != 16) {
            enumC12379eb = i11 != 17 ? EnumC12379eb.UNKNOWN_FORMAT : EnumC12379eb.NV21;
        } else {
            enumC12379eb = EnumC12379eb.NV16;
        }
        c9699a.f40026b = enumC12379eb;
        c9699a.f40027c = Integer.valueOf(allocationByteCount & EnumC1814f0.EDITION_MAX_VALUE);
        c12422h0.f46714b = new C12397fb(c9699a);
        C8886s c8886s = new C8886s();
        c8886s.f37036a = AbstractC13124b.m22602c(c13123a.f48325h.mo562d());
        c12422h0.f46715c = new C12669ue(c8886s);
        C12633se c12633se = new C12633se(c12422h0);
        C10762a c10762a = new C10762a(11);
        c10762a.f42936d = c13123a.f48325h.mo565g() ? EnumC12648tb.TYPE_THICK : EnumC12648tb.TYPE_THIN;
        c10762a.f42937e = c12633se;
        return new C0222h(c10762a, 0, (byte) 0);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x002e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0033 A[SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public boolean m18063b(C10851a c10851a, C13224i c13224i, ArrayList arrayList, boolean z9) {
        Iterator it = ((ConcurrentLinkedQueue) this.f36771d).iterator();
        while (true) {
            if (!it.hasNext()) {
                return false;
            }
            C13226k connection = (C13226k) it.next();
            AbstractC6405j.m14277e(connection, "connection");
            synchronized (connection) {
                if (z9) {
                    try {
                        if (!(connection.f48503g != null)) {
                            continue;
                        } else if (connection.m22697h(c10851a, arrayList)) {
                            c13224i.m22682b(connection);
                            return true;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } else if (connection.m22697h(c10851a, arrayList)) {
                    c13224i.m22682b(connection);
                    return true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public byte[] m18064c(boolean z9, byte[] bArr, byte[] bArr2, int i11) {
        InterfaceC12203b interfaceC12203b = (InterfaceC12203b) this.f36771d;
        byte[] bArr3 = (byte[]) this.f36769b;
        C1388t0 c1388t0 = new C1388t0(0, bArr3.length, bArr3);
        long j11 = this.f36768a;
        this.f36768a = 1 + j11;
        byte[] bArr4 = new byte[8];
        AbstractC1064d.m2629Q(j11, 0, bArr4);
        byte[] bArrM2647h = AbstractC1064d.m2647h((byte[]) this.f36770c);
        AbstractC1064d.m2640a0(bArr4, 8, 0, bArrM2647h, bArrM2647h.length - 8);
        interfaceC12203b.mo21736a(z9, new C1344e1(c1388t0, bArrM2647h, 0, bArrM2647h.length));
        interfaceC12203b.mo21742h(0, bArr.length, bArr);
        int iMo21741g = interfaceC12203b.mo21741g(i11);
        byte[] bArr5 = new byte[iMo21741g];
        int iMo21739d = ((InterfaceC12203b) this.f36771d).mo21739d(bArr2, 0, i11, bArr5, 0);
        if (interfaceC12203b.mo21738c(iMo21739d, bArr5) + iMo21739d == iMo21741g) {
            return bArr5;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: d */
    public int m18065d(C13226k c13226k, long j11) {
        byte[] bArr = AbstractC11571b.f44690a;
        ArrayList arrayList = c13226k.f48512p;
        int i11 = 0;
        while (i11 < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i11);
            if (reference.get() != null) {
                i11++;
            } else {
                String message = "A connection to " + c13226k.f48498b.f43281a.f43188h + " was leaked. Did you forget to close a response body?";
                C4090m c4090m = C4090m.f20986a;
                C4090m c4090m2 = C4090m.f20986a;
                Object obj = ((C13222g) reference).f48477a;
                c4090m2.getClass();
                AbstractC6405j.m14278f(message, "message");
                if (obj == null) {
                    message = message.concat(" To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
                }
                C4090m.m11530g(5, message, (Throwable) obj);
                arrayList.remove(i11);
                c13226k.f48506j = true;
                if (arrayList.isEmpty()) {
                    c13226k.f48513q = j11 - this.f36768a;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }

    public C8818a(byte[] bArr, byte[] bArr2) {
        this.f36769b = bArr;
        this.f36770c = bArr2;
        this.f36768a = 0L;
        this.f36771d = C12214m.m21755p(C7716a.m16260e());
    }

    public C8818a(C12901c taskRunner, long j11, TimeUnit timeUnit) {
        AbstractC6405j.m14278f(taskRunner, "taskRunner");
        AbstractC6405j.m14278f(timeUnit, "timeUnit");
        this.f36768a = timeUnit.toNanos(j11);
        this.f36769b = taskRunner.m22393e();
        this.f36770c = new C3608q(this, AbstractC0073a.m167s(new StringBuilder(), AbstractC11571b.f44696g, " ConnectionPool"));
        this.f36771d = new ConcurrentLinkedQueue();
        if (j11 <= 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17547h(j11, "keepAliveDuration <= 0: ").toString());
        }
    }
}
