package g10;

import a10.C0009b;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.view.Choreographer;
import androidx.collection.LongSparseArray;
import b50.AbstractC1064d;
import c10.C1331a0;
import c10.C1334b0;
import c10.C1337c0;
import c10.C1347f1;
import c10.C1405z;
import cc.AbstractC1625g;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import h00.AbstractC5254o;
import h00.InterfaceC5238g;
import h00.InterfaceC5249l0;
import id.C5673a;
import io.grpc.Metadata;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import kotlinx.coroutines.CoroutineScope;
import md.AbstractC7255j;
import mu.AbstractC7332o;
import p021ay.AbstractC0878d0;
import p040c0.AbstractC1273e;
import p040c0.AbstractC1315z;
import p040c0.C1271d;
import p040c0.C1302s0;
import p042c2.C1433h0;
import p042c2.C1439j0;
import p042c2.C1465s;
import p042c2.C1471u;
import p081d2.C3790r;
import p088d9.C3973c;
import p134f0.C4454a;
import p134f0.C4455b;
import p134f0.C4456c;
import p134f0.C4457d;
import p134f0.C4458e;
import p134f0.C4459f;
import p134f0.C4460g;
import p134f0.InterfaceC4461h;
import p172g9.AbstractC5116s;
import p20.C8114d;
import p206i0.C5582w;
import p210i4.ChoreographerFrameCallbackC5635i;
import p274l1.C6518c;
import p274l1.C6521f;
import p281l8.C6658a;
import p281l8.C6660c;
import p292lp.C6803g0;
import p299m1.C7064p;
import p306m8.C7238b;
import p333o1.C7763b;
import p333o1.InterfaceC7765d;
import p334o2.C7783n;
import p363p0.AbstractC8089o;
import p363p0.C8080f;
import p363p0.C8095u;
import p371p9.BinderC8210b;
import p390q9.C8550a;
import p390q9.C8553d;
import p393qd.C8570b;
import p403qr.AbstractC8630h;
import p403qr.InterfaceC8636j;
import p423rd.C8949a;
import p430rr.AbstractC8986c;
import p430rr.C9062m5;
import p430rr.InterfaceC8995d1;
import p450t0.C9629d;
import p450t0.C9691x0;
import p457t9.AbstractC9763d;
import p457t9.C9761b;
import p457t9.C9766g;
import p477ud.C10373a;
import p492v0.C10629d;
import p499v8.C10725d;
import p517w1.AbstractC10914s;
import p517w1.C10901f;
import p517w1.C10909n;
import p522w9.AbstractBinderC11025e;
import p522w9.AbstractC11290s;
import p522w9.AbstractC11345v0;
import p522w9.AbstractC11346v1;
import p522w9.C10968b;
import p522w9.C10987c;
import p522w9.C11006d;
import p522w9.C11063g;
import p522w9.C11379wg;
import p522w9.C11431ze;
import p522w9.EnumC11076gc;
import p522w9.InterfaceC11044f;
import p545x9.AbstractC11891t9;
import p578y9.AbstractC12580pf;
import p578y9.AbstractC12593qa;
import r50.C8886s;
import sr.C9494l;
import t00.C9699a;
import td.AbstractC9786a;
import td.InterfaceC9791f;

/* JADX INFO: renamed from: g10.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C5020e implements InterfaceC5249l0, InterfaceC8995d1, InterfaceC9791f {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23657a;

    /* JADX INFO: renamed from: b */
    public Object f23658b;

    /* JADX INFO: renamed from: c */
    public boolean f23659c;

    /* JADX INFO: renamed from: d */
    public Object f23660d;

    /* JADX INFO: renamed from: e */
    public Object f23661e;

    /* JADX INFO: renamed from: f */
    public Object f23662f;

    public C5020e(byte[] bArr, int i11) {
        this.f23657a = i11;
        switch (i11) {
            case 1:
                this.f23660d = new C5019d((byte) 0, 2);
                if (bArr == null) {
                    throw new NullPointerException("'context' cannot be null");
                }
                this.f23658b = AbstractC1064d.m2647h(bArr);
                return;
            default:
                this.f23660d = new C5019d((byte) 0, 1);
                this.f23658b = AbstractC1064d.m2647h(bArr);
                return;
        }
    }

    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: a */
    public void mo1363a(boolean z9, InterfaceC5238g interfaceC5238g) {
        int i11 = this.f23657a;
        this.f23659c = z9;
        switch (i11) {
            case 0:
                C1331a0 c1331a0 = null;
                if (z9) {
                    this.f23661e = (C1405z) interfaceC5238g;
                } else {
                    this.f23661e = null;
                    c1331a0 = (C1331a0) interfaceC5238g;
                }
                this.f23662f = c1331a0;
                AbstractC11345v0.m20593b("Ed25519", interfaceC5238g, z9);
                AbstractC5254o.m12721a();
                ((C5019d) this.f23660d).reset();
                break;
            default:
                if (interfaceC5238g instanceof C1347f1) {
                    interfaceC5238g = ((C1347f1) interfaceC5238g).f5522b;
                }
                C1337c0 c1337c0 = null;
                if (z9) {
                    this.f23661e = (C1334b0) interfaceC5238g;
                } else {
                    this.f23661e = null;
                    c1337c0 = (C1337c0) interfaceC5238g;
                }
                this.f23662f = c1337c0;
                AbstractC11345v0.m20593b("Ed448", interfaceC5238g, z9);
                AbstractC5254o.m12721a();
                ((C5019d) this.f23660d).reset();
                break;
        }
    }

    @Override // p430rr.InterfaceC8995d1
    /* JADX INFO: renamed from: b */
    public InterfaceC8995d1 mo12449b(InterfaceC8636j interfaceC8636j) {
        return this;
    }

    @Override // td.InterfaceC9791f
    /* JADX INFO: renamed from: c */
    public ArrayList mo12450c(C10373a c10373a) throws C5673a {
        C11431ze[] c11431zeArr;
        if (((C10987c) this.f23662f) == null) {
            mo12453h();
        }
        C10987c c10987c = (C10987c) this.f23662f;
        if (c10987c == null) {
            throw new C5673a("Error initializing the legacy barcode scanner.", 14);
        }
        C11063g c11063g = new C11063g(c10373a.f41545b, c10373a.f41546c, 0, 0L, 0);
        try {
            int i11 = c10373a.f41547d;
            if (i11 == -1) {
                BinderC8210b binderC8210b = new BinderC8210b(c10373a.f41544a);
                Parcel parcelM18192x = c10987c.m18192x();
                int i12 = AbstractC11290s.f44149a;
                parcelM18192x.writeStrongBinder(binderC8210b);
                parcelM18192x.writeInt(1);
                c11063g.writeToParcel(parcelM18192x, 0);
                Parcel parcelM18188H = c10987c.m18188H(parcelM18192x, 2);
                c11431zeArr = (C11431ze[]) parcelM18188H.createTypedArray(C11431ze.CREATOR);
                parcelM18188H.recycle();
            } else if (i11 == 17) {
                BinderC8210b binderC8210b2 = new BinderC8210b(null);
                Parcel parcelM18192x2 = c10987c.m18192x();
                int i13 = AbstractC11290s.f44149a;
                parcelM18192x2.writeStrongBinder(binderC8210b2);
                parcelM18192x2.writeInt(1);
                c11063g.writeToParcel(parcelM18192x2, 0);
                Parcel parcelM18188H2 = c10987c.m18188H(parcelM18192x2, 1);
                c11431zeArr = (C11431ze[]) parcelM18188H2.createTypedArray(C11431ze.CREATOR);
                parcelM18188H2.recycle();
            } else {
                if (i11 == 35) {
                    AbstractC5116s.m12595e(null);
                    throw null;
                }
                if (i11 != 842094169) {
                    throw new C5673a("Unsupported image format: " + c10373a.f41547d, 3);
                }
                BinderC8210b binderC8210b3 = new BinderC8210b(AbstractC12593qa.m22122a(c10373a));
                Parcel parcelM18192x3 = c10987c.m18192x();
                int i14 = AbstractC11290s.f44149a;
                parcelM18192x3.writeStrongBinder(binderC8210b3);
                parcelM18192x3.writeInt(1);
                c11063g.writeToParcel(parcelM18192x3, 0);
                Parcel parcelM18188H3 = c10987c.m18188H(parcelM18192x3, 1);
                c11431zeArr = (C11431ze[]) parcelM18188H3.createTypedArray(C11431ze.CREATOR);
                parcelM18188H3.recycle();
            }
            ArrayList arrayList = new ArrayList();
            for (C11431ze c11431ze : c11431zeArr) {
                arrayList.add(new C8949a(new C8886s(c11431ze)));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new C5673a(13, e2, "Failed to detect with legacy barcode detector");
        }
    }

    @Override // p430rr.InterfaceC8995d1
    public void close() {
        this.f23659c = true;
        AbstractC12580pf.m22117n("Lack of request message. GET request is only supported for unary requests", ((byte[]) this.f23658b) != null);
        ((C9494l) ((AbstractC8986c) this.f23662f)).f39021n.m17131Q((Metadata) this.f23660d, (byte[]) this.f23658b);
        this.f23658b = null;
        this.f23660d = null;
    }

    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: d */
    public void mo1366d(byte b9) throws IOException {
        switch (this.f23657a) {
            case 0:
                ((C5019d) this.f23660d).write(b9);
                break;
            default:
                ((C5019d) this.f23660d).write(b9);
                break;
        }
    }

    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: e */
    public void mo1367e(int i11, int i12, byte[] bArr) throws IOException {
        switch (this.f23657a) {
            case 0:
                ((C5019d) this.f23660d).write(bArr, i11, i12);
                break;
            default:
                ((C5019d) this.f23660d).write(bArr, i11, i12);
                break;
        }
    }

    @Override // p430rr.InterfaceC8995d1
    /* JADX INFO: renamed from: f */
    public void mo12451f(int i11) {
    }

    @Override // p430rr.InterfaceC8995d1
    public void flush() {
    }

    @Override // td.InterfaceC9791f
    /* JADX INFO: renamed from: g */
    public void mo12452g() {
        C10987c c10987c = (C10987c) this.f23662f;
        if (c10987c != null) {
            try {
                c10987c.m18189I(c10987c.m18192x(), 3);
            } catch (RemoteException e2) {
                Log.e("LegacyBarcodeScanner", "Failed to release legacy barcode detector.", e2);
            }
            this.f23662f = null;
        }
    }

    @Override // td.InterfaceC9791f
    /* JADX INFO: renamed from: h */
    public boolean mo12453h() throws C5673a {
        InterfaceC11044f c11006d;
        C11379wg c11379wg = (C11379wg) this.f23661e;
        Context context = (Context) this.f23660d;
        if (((C10987c) this.f23662f) != null) {
            return false;
        }
        try {
            IBinder iBinderM17648b = C8553d.m17642c(context, C8553d.f36153b, "com.google.android.gms.vision.dynamite").m17648b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
            int i11 = AbstractBinderC11025e.f43795i;
            if (iBinderM17648b == null) {
                c11006d = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinderM17648b.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                c11006d = iInterfaceQueryLocalInterface instanceof InterfaceC11044f ? (InterfaceC11044f) iInterfaceQueryLocalInterface : new C11006d(iBinderM17648b, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", 2);
            }
            C10987c c10987cM20356J = ((C11006d) c11006d).m20356J(new BinderC8210b(context), (C10968b) this.f23658b);
            this.f23662f = c10987cM20356J;
            if (c10987cM20356J == null && !this.f23659c) {
                Log.d("LegacyBarcodeScanner", "Request optional module download.");
                C3973c[] c3973cArr = AbstractC7255j.f30721a;
                C9761b c9761b = AbstractC9763d.f40142b;
                Object[] objArr = {"barcode"};
                AbstractC11891t9.m21289a(1, objArr);
                AbstractC7255j.m15609b(context, new C9766g(1, objArr));
                this.f23659c = true;
                AbstractC9786a.m19029b(c11379wg, EnumC11076gc.OPTIONAL_MODULE_NOT_AVAILABLE);
                throw new C5673a("Waiting for the barcode module to be downloaded. Please wait.", 14);
            }
            AbstractC9786a.m19029b(c11379wg, EnumC11076gc.NO_ERROR);
            return false;
        } catch (RemoteException e2) {
            throw new C5673a(13, e2, "Failed to create legacy barcode detector.");
        } catch (C8550a e11) {
            throw new C5673a(13, e11, "Failed to load deprecated vision dynamite module.");
        }
    }

    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: i */
    public boolean mo1371i(byte[] bArr) {
        C1331a0 c1331a0;
        C1337c0 c1337c0;
        switch (this.f23657a) {
            case 0:
                if (this.f23659c || (c1331a0 = (C1331a0) this.f23662f) == null) {
                    throw new IllegalStateException("Ed25519ctxSigner not initialised for verification");
                }
                return ((C5019d) this.f23660d).m12447r(c1331a0, (byte[]) this.f23658b, bArr);
            default:
                if (this.f23659c || (c1337c0 = (C1337c0) this.f23662f) == null) {
                    throw new IllegalStateException("Ed448Signer not initialised for verification");
                }
                return ((C5019d) this.f23660d).m12448s(c1337c0, (byte[]) this.f23658b, bArr);
        }
    }

    @Override // p430rr.InterfaceC8995d1
    public boolean isClosed() {
        return this.f23659c;
    }

    @Override // p430rr.InterfaceC8995d1
    /* JADX INFO: renamed from: j */
    public void mo12454j(InputStream inputStream) {
        C9062m5 c9062m5 = (C9062m5) this.f23661e;
        AbstractC12580pf.m22117n("writePayload should not be called multiple times", ((byte[]) this.f23658b) == null);
        try {
            this.f23658b = AbstractC1625g.m3478b(inputStream);
            AbstractC8630h[] abstractC8630hArr = c9062m5.f37596a;
            AbstractC8630h[] abstractC8630hArr2 = c9062m5.f37596a;
            for (AbstractC8630h abstractC8630h : abstractC8630hArr) {
                abstractC8630h.mo17757j(0);
            }
            byte[] bArr = (byte[]) this.f23658b;
            long length = bArr.length;
            long length2 = bArr.length;
            for (AbstractC8630h abstractC8630h2 : c9062m5.f37596a) {
                abstractC8630h2.mo17758k(0, length, length2);
            }
            long length3 = ((byte[]) this.f23658b).length;
            for (AbstractC8630h abstractC8630h3 : abstractC8630hArr2) {
                abstractC8630h3.mo17759l(length3);
            }
            long length4 = ((byte[]) this.f23658b).length;
            for (AbstractC8630h abstractC8630h4 : abstractC8630hArr2) {
                abstractC8630h4.mo17760m(length4);
            }
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: k */
    public byte[] mo1373k() {
        C1405z c1405z;
        C1334b0 c1334b0;
        switch (this.f23657a) {
            case 0:
                if (!this.f23659c || (c1405z = (C1405z) this.f23661e) == null) {
                    throw new IllegalStateException("Ed25519ctxSigner not initialised for signature generation.");
                }
                return ((C5019d) this.f23660d).m12443e(c1405z, (byte[]) this.f23658b);
            default:
                if (!this.f23659c || (c1334b0 = (C1334b0) this.f23661e) == null) {
                    throw new IllegalStateException("Ed448Signer not initialised for signature generation.");
                }
                return ((C5019d) this.f23660d).m12444h(c1334b0, (byte[]) this.f23658b);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m12455l(String str) {
        C6660c c6660c = (C6660c) ((HashMap) this.f23660d).get(str);
        if (c6660c == null) {
            throw new IllegalArgumentException(AbstractC2834b.m8493j("springId ", str, " does not reference a registered spring"));
        }
        ((CopyOnWriteArraySet) this.f23658b).add(c6660c);
        if (this.f23659c) {
            this.f23659c = false;
            C6658a c6658a = (C6658a) this.f23661e;
            ChoreographerFrameCallbackC5635i choreographerFrameCallbackC5635i = c6658a.f29040c;
            Choreographer choreographer = c6658a.f29039b;
            if (c6658a.f29041d) {
                return;
            }
            c6658a.f29041d = true;
            c6658a.f29042e = SystemClock.uptimeMillis();
            choreographer.removeFrameCallback(choreographerFrameCallbackC5635i);
            choreographer.postFrameCallback(choreographerFrameCallbackC5635i);
        }
    }

    /* JADX INFO: renamed from: m */
    public void m12456m(C1439j0 c1439j0, float f11, long j11) {
        C7763b c7763b = c1439j0.f5805a;
        float fFloatValue = ((Number) ((C1271d) this.f23658b).m3001d()).floatValue();
        if (fFloatValue > 0.0f) {
            long jM15306b = C7064p.m15306b(j11, fFloatValue);
            if (!this.f23659c) {
                InterfaceC7765d.m16447A(c1439j0, jM15306b, f11, 0L, null, 124);
                return;
            }
            float fM14539d = C6521f.m14539d(c7763b.mo3204c());
            float fM14537b = C6521f.m14537b(c7763b.mo3204c());
            C7238b c7238b = c7763b.f32515b;
            long jM15570w = c7238b.m15570w();
            c7238b.m15564q().save();
            try {
                ((C7238b) ((C0009b) c7238b.f30697b).f33b).m15564q().mo15254l(0.0f, 0.0f, fM14539d, fM14537b, 1);
                InterfaceC7765d.m16447A(c1439j0, jM15306b, f11, 0L, null, 124);
            } finally {
                c7238b.m15564q().mo15256n();
                c7238b.m15550K(jM15570w);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    /* JADX INFO: renamed from: n */
    public void m12457n(InterfaceC4461h interfaceC4461h, CoroutineScope coroutineScope) {
        float f11;
        ArrayList arrayList = (ArrayList) this.f23661e;
        boolean z9 = interfaceC4461h instanceof C4459f;
        if (z9) {
            arrayList.add(interfaceC4461h);
        } else if (interfaceC4461h instanceof C4460g) {
            arrayList.remove(((C4460g) interfaceC4461h).f21986a);
        } else if (interfaceC4461h instanceof C4457d) {
            arrayList.add(interfaceC4461h);
        } else if (interfaceC4461h instanceof C4458e) {
            arrayList.remove(((C4458e) interfaceC4461h).f21985a);
        } else if (interfaceC4461h instanceof C4455b) {
            arrayList.add(interfaceC4461h);
        } else if (interfaceC4461h instanceof C4456c) {
            arrayList.remove(((C4456c) interfaceC4461h).f21984a);
        } else if (!(interfaceC4461h instanceof C4454a)) {
            return;
        } else {
            arrayList.remove(((C4454a) interfaceC4461h).f21983a);
        }
        InterfaceC4461h interfaceC4461h2 = (InterfaceC4461h) AbstractC7332o.m15730R(arrayList);
        if (AbstractC6405j.m14274b((InterfaceC4461h) this.f23662f, interfaceC4461h2)) {
            return;
        }
        Continuation continuation = null;
        if (interfaceC4461h2 != null) {
            C8080f c8080f = (C8080f) ((AbstractC6406k) this.f23660d).invoke();
            if (z9) {
                f11 = c8080f.f34165c;
            } else if (interfaceC4461h instanceof C4457d) {
                f11 = c8080f.f34164b;
            } else {
                f11 = interfaceC4461h instanceof C4455b ? c8080f.f34163a : 0.0f;
            }
            C1302s0 c1302s0 = AbstractC8089o.f34201a;
            if (!(interfaceC4461h2 instanceof C4459f) && ((interfaceC4461h2 instanceof C4457d) || (interfaceC4461h2 instanceof C4455b))) {
                c1302s0 = new C1302s0(45, AbstractC1315z.f5426c, 2);
            }
            AbstractC0878d0.m2345C(coroutineScope, null, null, new C8095u(this, f11, c1302s0, null), 3);
        } else {
            InterfaceC4461h interfaceC4461h3 = (InterfaceC4461h) this.f23662f;
            C1302s0 c1302s1 = AbstractC8089o.f34201a;
            if (!(interfaceC4461h3 instanceof C4459f) && !(interfaceC4461h3 instanceof C4457d) && (interfaceC4461h3 instanceof C4455b)) {
                c1302s1 = new C1302s0(150, AbstractC1315z.f5426c, 2);
            }
            AbstractC0878d0.m2345C(coroutineScope, null, null, new C6803g0(this, c1302s1, continuation, 5), 3);
        }
        this.f23662f = interfaceC4461h2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: o */
    public int m12458o(C9699a c9699a, C3790r c3790r, boolean z9) {
        int i11;
        Object[] objArr;
        int i12;
        C10725d c10725d = (C10725d) this.f23658b;
        C1465s c1465s = (C1465s) this.f23662f;
        if (this.f23659c) {
            return 0;
        }
        try {
            this.f23659c = true;
            C9699a c9699aM17201r = ((C8114d) this.f23661e).m17201r(c9699a, c3790r);
            LongSparseArray longSparseArray = (LongSparseArray) c9699aM17201r.f40026b;
            int size = longSparseArray.size();
            while (true) {
                if (i11 >= size) {
                    objArr = true;
                    break;
                }
                C10909n c10909n = (C10909n) longSparseArray.valueAt(i11);
                i11 = (c10909n.f43473d || c10909n.f43477h) ? 0 : i11 + 1;
                objArr = false;
                break;
            }
            int size2 = longSparseArray.size();
            for (int i13 = 0; i13 < size2; i13++) {
                C10909n c10909n2 = (C10909n) longSparseArray.valueAt(i13);
                if (objArr != false || AbstractC10914s.m20301a(c10909n2)) {
                    ((C1433h0) this.f23660d).m3188x(c10909n2.f43472c, (C1465s) this.f23662f, c10909n2.f43478i == 1, true);
                    if (!c1465s.isEmpty()) {
                        c10725d.m20061a(c10909n2.f43470a, c1465s, AbstractC10914s.m20301a(c10909n2));
                        c1465s.clear();
                    }
                }
            }
            ((C7783n) c10725d.f42840c).m16460C();
            boolean zM20062b = c10725d.m20062b(c9699aM17201r, z9);
            int size3 = longSparseArray.size();
            for (int i14 = 0; i14 < size3; i14++) {
                C10909n c10909n3 = (C10909n) longSparseArray.valueAt(i14);
                if (!C6518c.m14520b(AbstractC10914s.m20304d(c10909n3, true), 0L) && c10909n3.m20300b()) {
                    i12 = 2;
                    return (zM20062b ? 1 : 0) | i12;
                }
            }
            i12 = 0;
            return (zM20062b ? 1 : 0) | i12;
        } finally {
            this.f23659c = false;
        }
    }

    /* JADX INFO: renamed from: p */
    public void m12459p() {
        if (this.f23659c) {
            return;
        }
        ((LongSparseArray) ((C8114d) this.f23661e).f34309b).clear();
        C10725d c10725d = (C10725d) this.f23658b;
        C10629d c10629d = (C10629d) ((C7783n) c10725d.f42840c).f32546a;
        int i11 = c10629d.f42457c;
        if (i11 > 0) {
            Object[] objArr = c10629d.f42455a;
            int i12 = 0;
            do {
                ((C10901f) objArr[i12]).m20293P();
                i12++;
            } while (i12 < i11);
        }
        ((C10629d) ((C7783n) c10725d.f42840c).f32546a).m19935h();
    }

    /* JADX INFO: renamed from: q */
    public void m12460q(int i11, int i12) {
        if (i11 < 0.0f) {
            throw new IllegalArgumentException(("Index should be non-negative (" + i11 + ')').toString());
        }
        ((C9691x0) this.f23660d).m18966g(i11);
        C5582w c5582w = (C5582w) this.f23662f;
        if (i11 != c5582w.f25526b) {
            c5582w.f25526b = i11;
            int i13 = (i11 / 30) * 30;
            c5582w.f25525a.setValue(AbstractC11346v1.m20600g(Math.max(i13 - 100, 0), i13 + MOCRLang.THAI));
        }
        ((C9691x0) this.f23658b).m18966g(i12);
    }

    public C5020e(Context context, C8570b c8570b, C11379wg c11379wg) {
        this.f23657a = 8;
        C10968b c10968b = new C10968b();
        this.f23658b = c10968b;
        this.f23660d = context;
        c8570b.getClass();
        c10968b.f43617a = 0;
        this.f23661e = c11379wg;
    }

    public C5020e(int i11) {
        this.f23657a = i11;
        switch (i11) {
            case 6:
                break;
            default:
                this.f23660d = new ArrayBlockingQueue(SpenSettingSelectionInfo.FIND_TYPE_FORMULA);
                break;
        }
    }

    public C5020e(int i11, int i12) {
        this.f23657a = 2;
        this.f23660d = C9629d.m18747E(i11);
        this.f23658b = C9629d.m18747E(i12);
        this.f23662f = new C5582w(i11);
    }

    public C5020e(C6658a c6658a) {
        this.f23657a = 3;
        this.f23660d = new HashMap();
        this.f23658b = new CopyOnWriteArraySet();
        this.f23662f = new CopyOnWriteArraySet();
        this.f23659c = true;
        this.f23661e = c6658a;
        c6658a.f29038a = this;
    }

    public C5020e(C1433h0 c1433h0) {
        this.f23657a = 9;
        this.f23660d = c1433h0;
        this.f23658b = new C10725d((C1471u) c1433h0.f5763p2.f386c);
        this.f23661e = new C8114d(16);
        this.f23662f = new C1465s();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C5020e(boolean z9, Function0 function0) {
        this.f23657a = 5;
        this.f23659c = z9;
        this.f23660d = (AbstractC6406k) function0;
        this.f23658b = AbstractC1273e.m3003a(0.0f);
        this.f23661e = new ArrayList();
    }

    public C5020e(AbstractC8986c abstractC8986c, Metadata metadata, C9062m5 c9062m5) {
        this.f23657a = 7;
        this.f23662f = abstractC8986c;
        AbstractC12580pf.m22112i(metadata, Contract.HEADERS);
        this.f23660d = metadata;
        this.f23661e = c9062m5;
    }
}
