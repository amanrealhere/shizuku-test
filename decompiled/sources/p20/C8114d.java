package p20;

import android.graphics.Point;
import android.graphics.Rect;
import android.os.Looper;
import android.view.View;
import androidx.collection.LongSparseArray;
import androidx.fragment.app.C0436e0;
import androidx.room.C0656l;
import androidx.viewpager2.widget.ViewPager2;
import c10.C1388t0;
import c10.C1392u1;
import com.sec.spac.core.data.local.p075db.dao.TiledLogTileCacheDao;
import com.sec.spac.core.data.local.p075db.model.TiledLogTileCacheModel;
import com.sec.spac.core.domain.model.AnonymousTokens;
import cr.C3526c;
import g10.C5031p;
import h00.InterfaceC5227a0;
import h00.InterfaceC5238g;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import je.C6146a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CoroutineScope;
import l00.C6495k0;
import lu.C6858g;
import p015ak.C0270e;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0904m;
import p040c0.C1277g;
import p081d2.C3790r;
import p111e4.InterfaceC4189o;
import p195hi.C5422b;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p257k3.AbstractC6317a;
import p271kx.C6455o;
import p292lp.C6803g0;
import p334o2.C7783n;
import p336o4.C7801h;
import p376pp.C8243b;
import p386q4.C8508c;
import p413r2.C8833j;
import p416r6.C8908n;
import p430rr.C9122v2;
import p430rr.InterfaceC8990c3;
import p430rr.InterfaceC9010f2;
import p450t0.C9619a1;
import p450t0.C9629d;
import p450t0.C9664o0;
import p450t0.InterfaceC9698z1;
import p461tq.C9848m;
import p461tq.InterfaceC9846l;
import p504vm.C10762a;
import p517w1.C10909n;
import p517w1.C10910o;
import p517w1.C10911p;
import p522w9.AbstractC11267qe;
import p522w9.C11213nh;
import p557xo.C12050n;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12166p;
import p600z.AbstractC12934d0;
import p600z.C12957x;
import p600z.C12958y;
import r00.C8821d;
import r50.C8879o0;
import r50.C8882q;
import r50.InterfaceC8856d;
import r50.InterfaceC8862g;
import sc.C9450q;
import sc.InterfaceC9435b;
import sd.InterfaceC9451a;
import t00.C9699a;

/* JADX INFO: renamed from: p20.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C8114d implements InterfaceC8862g, InterfaceC4189o, InterfaceC9010f2, InterfaceC8990c3, InterfaceC9435b, InterfaceC9451a, InterfaceC5227a0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f34308a;

    /* JADX INFO: renamed from: b */
    public Object f34309b;

    public C8114d(int i11, int i12) {
        this.f34308a = 18;
        this.f34309b = new C6495k0(i11, i12);
    }

    @Override // r50.InterfaceC8862g
    /* JADX INFO: renamed from: H */
    public void mo11602H(InterfaceC8856d interfaceC8856d, Throwable th2) {
        ((C0904m) this.f34309b).resumeWith(AbstractC11267qe.m20541a(th2));
    }

    @Override // r50.InterfaceC8862g
    /* JADX INFO: renamed from: I */
    public void mo11603I(InterfaceC8856d interfaceC8856d, C8879o0 c8879o0) {
        C0904m c0904m = (C0904m) this.f34309b;
        if (!c8879o0.f37021a.m16616d()) {
            c0904m.resumeWith(AbstractC11267qe.m20541a(new C0436e0(c8879o0)));
            return;
        }
        Object obj = c8879o0.f37022b;
        if (obj != null) {
            c0904m.resumeWith(obj);
            return;
        }
        C10762a c10762aMo18137D = interfaceC8856d.mo18137D();
        c10762aMo18137D.getClass();
        Object objCast = C8882q.class.cast(((Map) c10762aMo18137D.f42938f).get(C8882q.class));
        AbstractC6405j.m14275c(objCast);
        c0904m.resumeWith(AbstractC11267qe.m20541a(new C6858g("Response from " + InterfaceC9846l.class.getName() + '.' + ((C8882q) objCast).f37031b.getName() + " was null but response body type was declared as non-null")));
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: a */
    public void mo307a(InterfaceC5238g interfaceC5238g) {
        C1392u1 c1392u1;
        if (interfaceC5238g instanceof C1392u1) {
            c1392u1 = (C1392u1) interfaceC5238g;
        } else {
            if (!(interfaceC5238g instanceof C1388t0)) {
                throw new IllegalArgumentException(AbstractC6317a.m14166j(interfaceC5238g, "Invalid parameter passed to Skein MAC init - "));
            }
            Hashtable hashtable = new Hashtable();
            byte[] bArr = ((C1388t0) interfaceC5238g).f5653a;
            if (bArr == null) {
                throw new IllegalArgumentException("Parameter value must not be null.");
            }
            hashtable.put(0, bArr);
            c1392u1 = new C1392u1();
            c1392u1.f5658a = hashtable;
        }
        if (((byte[]) c1392u1.f5658a.get(0)) == null) {
            throw new IllegalArgumentException("Skein MAC requires a key parameter.");
        }
        ((C6495k0) this.f34309b).m14434c(c1392u1);
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: b */
    public String mo308b() {
        StringBuilder sb2 = new StringBuilder("Skein-MAC-");
        C6495k0 c6495k0 = (C6495k0) this.f34309b;
        sb2.append(c6495k0.f28441a.f32353a * 8);
        sb2.append("-");
        sb2.append(c6495k0.f28442b * 8);
        return sb2.toString();
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: c */
    public int mo309c(int i11, byte[] bArr) {
        return ((C6495k0) this.f34309b).m14433b(0, bArr);
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: d */
    public void mo310d(byte b9) {
        C6495k0 c6495k0 = (C6495k0) this.f34309b;
        byte[] bArr = c6495k0.f28440L;
        bArr[0] = b9;
        C5031p c5031p = c6495k0.f28439H;
        if (c5031p == null) {
            throw new IllegalArgumentException("Skein engine is not initialised.");
        }
        c5031p.m12494O(bArr, 0, 1, c6495k0.f28443c);
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: e */
    public void mo311e(int i11, int i12, byte[] bArr) {
        C6495k0 c6495k0 = (C6495k0) this.f34309b;
        C5031p c5031p = c6495k0.f28439H;
        if (c5031p == null) {
            throw new IllegalArgumentException("Skein engine is not initialised.");
        }
        c5031p.m12494O(bArr, i11, i12, c6495k0.f28443c);
    }

    @Override // sd.InterfaceC9451a
    /* JADX INFO: renamed from: f */
    public Rect mo17191f() {
        Point[] pointArr = ((C11213nh) this.f34309b).f44060e;
        if (pointArr == null) {
            return null;
        }
        int iMax = Integer.MIN_VALUE;
        int iMin = Integer.MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        for (Point point : pointArr) {
            iMin = Math.min(iMin, point.x);
            iMax = Math.max(iMax, point.x);
            iMin2 = Math.min(iMin2, point.y);
            iMax2 = Math.max(iMax2, point.y);
        }
        return new Rect(iMin, iMin2, iMax, iMax2);
    }

    @Override // sd.InterfaceC9451a
    /* JADX INFO: renamed from: g */
    public String mo17192g() {
        return ((C11213nh) this.f34309b).f44058c;
    }

    @Override // sd.InterfaceC9451a
    public int getFormat() {
        return ((C11213nh) this.f34309b).f44056a;
    }

    @Override // p111e4.InterfaceC4189o
    /* JADX INFO: renamed from: h */
    public boolean mo312h(View view) {
        C8908n c8908n = (C8908n) this.f34309b;
        int currentItem = ((ViewPager2) view).getCurrentItem() + 1;
        ViewPager2 viewPager2 = c8908n.f37095d;
        if (viewPager2.f3405m2) {
            viewPager2.m2130g(currentItem, true);
        }
        return true;
    }

    @Override // p430rr.InterfaceC9010f2
    /* JADX INFO: renamed from: i */
    public void mo17193i() {
        ((AtomicLong) this.f34309b).getAndAdd(1L);
    }

    @Override // sd.InterfaceC9451a
    /* JADX INFO: renamed from: j */
    public int mo17194j() {
        return ((C11213nh) this.f34309b).f44061f;
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: k */
    public int mo314k() {
        return ((C6495k0) this.f34309b).f28442b;
    }

    @Override // sd.InterfaceC9451a
    /* JADX INFO: renamed from: l */
    public Point[] mo17195l() {
        return ((C11213nh) this.f34309b).f44060e;
    }

    /* JADX INFO: renamed from: m */
    public C3526c m17196m(C12050n c12050n, AnonymousTokens anonymousTokens, List list, C5422b c5422b) {
        Exception exc;
        C6455o c6455o = (C6455o) this.f34309b;
        C3526c c3526c = new C3526c();
        synchronized (c3526c.f19304e) {
            c3526c.f19303d = c5422b;
            exc = c3526c.f19305f;
            c3526c.f19305f = null;
        }
        if (exc != null) {
            c5422b.invoke(exc);
        }
        C6146a c6146a = new C6146a(6);
        c3526c.f19302c = new C0270e(18, c6146a, AbstractC0878d0.m2345C((CoroutineScope) c6455o.f28243c, null, null, new C1277g(c6455o, c12050n, anonymousTokens, list, c6146a, c3526c, null, 3), 3));
        return c3526c;
    }

    /* JADX INFO: renamed from: n */
    public byte[] m17197n(String url, C0656l c0656l) {
        byte[] tileAndTouch;
        C9848m c9848m = (C9848m) this.f34309b;
        AbstractC6405j.m14278f(url, "url");
        if (!AbstractC12165o.m21672s(url, "/tile/", false)) {
            return (byte[]) c0656l.invoke(url);
        }
        if (c9848m != null && (tileAndTouch = c9848m.f40384a.getTileAndTouch(url, ((Number) c9848m.f40385b.invoke()).longValue())) != null) {
            return tileAndTouch;
        }
        byte[] bArr = (byte[]) c0656l.invoke(url);
        if (c9848m != null) {
            long jLongValue = ((Number) c9848m.f40385b.invoke()).longValue();
            TiledLogTileCacheDao tiledLogTileCacheDao = c9848m.f40384a;
            tiledLogTileCacheDao.upsert(new TiledLogTileCacheModel(url, bArr, jLongValue));
            tiledLogTileCacheDao.deleteUnusedBefore(jLongValue - C9848m.f40383c);
            int iCountTiles = tiledLogTileCacheDao.countTiles() - 32;
            if (iCountTiles > 0) {
                List<String> oldestTileUrls = tiledLogTileCacheDao.getOldestTileUrls(iCountTiles);
                if (!oldestTileUrls.isEmpty()) {
                    tiledLogTileCacheDao.deleteByUrls(oldestTileUrls);
                }
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: o */
    public void m17198o(Object obj, Object obj2) {
        C12957x c12957x = (C12957x) this.f34309b;
        int iM22489d = c12957x.m22489d(obj);
        boolean z9 = iM22489d < 0;
        Object obj3 = z9 ? null : c12957x.f47923c[iM22489d];
        if (obj3 != null) {
            if (obj3 instanceof C12958y) {
                ((C12958y) obj3).m22495a(obj2);
            } else if (obj3 != obj2) {
                C12958y c12958y = new C12958y();
                c12958y.m22495a(obj3);
                c12958y.m22495a(obj2);
                obj2 = c12958y;
            }
            obj2 = obj3;
        }
        if (!z9) {
            c12957x.f47923c[iM22489d] = obj2;
            return;
        }
        int i11 = ~iM22489d;
        c12957x.f47922b[i11] = obj;
        c12957x.f47923c[i11] = obj2;
    }

    /* JADX INFO: renamed from: p */
    public C3526c m17199p(C12050n c12050n) {
        Continuation continuation = null;
        if (AbstractC6405j.m14274b(Looper.getMainLooper(), Looper.myLooper())) {
            throw new C8243b(800300, "Main thread violation: ".concat("This method cannot be called from the main thread as it uses runBlocking. Please call it from a background thread."), (Throwable) null);
        }
        C6237f c6237f = AbstractC0899k0.f3948a;
        return (C3526c) AbstractC0878d0.m2349G(ExecutorC6236e.f27668c, new C6803g0(this, c12050n, continuation, 9));
    }

    /* JADX INFO: renamed from: q */
    public InterfaceC9698z1 m17200q() {
        C7801h c7801hM16533a = C7801h.m16533a();
        if (c7801hM16533a.m16535b() == 1) {
            return new C8833j(true);
        }
        C9619a1 c9619a1M18748F = C9629d.m18748F(Boolean.FALSE, C9664o0.f39924f);
        c7801hM16533a.m16539g(new C8508c(c9619a1M18748F, this));
        return c9619a1M18748F;
    }

    /* JADX INFO: renamed from: r */
    public C9699a m17201r(C9699a c9699a, C3790r c3790r) {
        long j11;
        boolean z9;
        long jM11148z;
        LongSparseArray longSparseArray = (LongSparseArray) this.f34309b;
        List list = (List) c9699a.f40026b;
        LongSparseArray longSparseArray2 = new LongSparseArray(list.size());
        int size = list.size();
        int i11 = 0;
        while (i11 < size) {
            C10911p c10911p = (C10911p) list.get(i11);
            long j12 = c10911p.f43486a;
            C10910o c10910o = (C10910o) longSparseArray.get(j12);
            if (c10910o == null) {
                j11 = c10911p.f43487b;
                jM11148z = c10911p.f43489d;
                z9 = false;
            } else {
                long j13 = c10910o.f43483a;
                j11 = j13;
                z9 = c10910o.f43485c;
                jM11148z = c3790r.m11148z(c10910o.f43484b);
            }
            long j14 = c10911p.f43486a;
            int i12 = i11;
            List list2 = list;
            int i13 = size;
            longSparseArray2.put(j14, new C10909n(j14, c10911p.f43487b, c10911p.f43489d, c10911p.f43490e, c10911p.f43491f, j11, jM11148z, z9, c10911p.f43492g, c10911p.f43494i, c10911p.f43495j, c10911p.f43496k));
            boolean z11 = c10911p.f43490e;
            if (z11) {
                longSparseArray.put(j12, new C10910o(c10911p.f43487b, c10911p.f43488c, z11));
            } else {
                longSparseArray.remove(j12);
            }
            i11 = i12 + 1;
            list = list2;
            size = i13;
        }
        return new C9699a(12, longSparseArray2, c9699a, false);
    }

    @Override // h00.InterfaceC5227a0
    public void reset() {
        C6495k0 c6495k0 = (C6495k0) this.f34309b;
        long[] jArr = c6495k0.f28444d;
        long[] jArr2 = c6495k0.f28443c;
        System.arraycopy(jArr, 0, jArr2, 0, jArr2.length);
        c6495k0.m14436h(48);
    }

    /* JADX INFO: renamed from: s */
    public boolean m17202s(Object obj, Object obj2) {
        C12957x c12957x = (C12957x) this.f34309b;
        Object objM22490e = c12957x.m22490e(obj);
        if (objM22490e == null) {
            return false;
        }
        if (!(objM22490e instanceof C12958y)) {
            if (!objM22490e.equals(obj2)) {
                return false;
            }
            c12957x.m22492g(obj);
            return true;
        }
        C12958y c12958y = (C12958y) objM22490e;
        boolean zM22504j = c12958y.m22504j(obj2);
        if (zM22504j && c12958y.m22501g()) {
            c12957x.m22492g(obj);
        }
        return zM22504j;
    }

    /* JADX INFO: renamed from: t */
    public void m17203t(Object obj) {
        boolean zM22501g;
        C12957x c12957x = (C12957x) this.f34309b;
        long[] jArr = c12957x.f47921a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            long j11 = jArr[i11];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8 - ((~(i11 - length)) >>> 31);
                for (int i13 = 0; i13 < i12; i13++) {
                    if ((255 & j11) < 128) {
                        int i14 = (i11 << 3) + i13;
                        Object obj2 = c12957x.f47922b[i14];
                        Object obj3 = c12957x.f47923c[i14];
                        if (obj3 instanceof C12958y) {
                            C12958y c12958y = (C12958y) obj3;
                            c12958y.m22504j(obj);
                            zM22501g = c12958y.m22501g();
                        } else {
                            zM22501g = obj3 == obj;
                        }
                        if (zM22501g) {
                            c12957x.m22493h(i14);
                        }
                    }
                    j11 >>= 8;
                }
                if (i12 != 8) {
                    return;
                }
            }
            if (i11 == length) {
                return;
            } else {
                i11++;
            }
        }
    }

    public String toString() {
        switch (this.f34308a) {
            case 20:
                return AbstractC12166p.m21682c("\n              [Media Type]: message/protobuf chunked request\n              [Kem Id]: 16\n              [Kdf Id]: 1\n              [Aead Id]: 1\n            ");
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public void m17204u(boolean z9) {
        C9122v2 c9122v2 = (C9122v2) this.f34309b;
        c9122v2.f37849k0.m2710T0(c9122v2.f37824N, z9);
        if (z9) {
            c9122v2.m18428a0();
        }
    }

    @Override // sc.InterfaceC9435b
    /* JADX INFO: renamed from: w */
    public Object mo11427w(C9450q c9450q) {
        return this.f34309b;
    }

    public /* synthetic */ C8114d(int i11, Object obj) {
        this.f34308a = i11;
        this.f34309b = obj;
    }

    public /* synthetic */ C8114d(int i11, boolean z9) {
        this.f34308a = i11;
    }

    public C8114d(int i11) {
        this.f34308a = i11;
        DefaultConstructorMarker defaultConstructorMarker = null;
        switch (i11) {
            case 14:
                this.f34309b = new AtomicReference(null);
                break;
            case 15:
                long[] jArr = AbstractC12934d0.f47848a;
                this.f34309b = new C12957x();
                break;
            case 16:
                this.f34309b = new LongSparseArray(0, 1, defaultConstructorMarker);
                break;
            case 17:
            case 18:
            case 19:
            default:
                this.f34309b = new AtomicLong();
                break;
            case 20:
                this.f34309b = new C8821d((short) 16);
                new C8821d((short) 32);
                break;
            case 21:
                this.f34309b = new C7783n(this);
                break;
        }
    }
}
