package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageView;
import c10.C1331a0;
import c10.C1347f1;
import c10.C1405z;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.google.protobuf.EnumC1814f0;
import g10.C5019d;
import h00.AbstractC5254o;
import h00.InterfaceC5238g;
import h00.InterfaceC5249l0;
import id.C5673a;
import java.io.IOException;
import java.util.AbstractList;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import md.AbstractC7255j;
import md.C7263r;
import p004a3.AbstractC0073a;
import p005a4.RunnableC0089a;
import p012ab.C0204p;
import p012ab.InterfaceC0188a;
import p012ab.ViewOnClickListenerC0202n;
import p012ab.ViewOnTouchListenerC0203o;
import p042c2.C1422d1;
import p050cb.C1616a;
import p050cb.C1617b;
import p083d4.AbstractC3898n0;
import p088d9.C3973c;
import p088d9.C3977g;
import p143f9.C4675h;
import p172g9.AbstractC5116s;
import p191hb.C5374f;
import p371p9.BinderC8210b;
import p390q9.C8550a;
import p390q9.C8553d;
import p457t9.AbstractC9763d;
import p457t9.C9761b;
import p457t9.C9766g;
import p477ud.C10373a;
import p495v3.AbstractC10659a;
import p499v8.C10725d;
import p509vt.C10806c;
import p522w9.AbstractC11178m1;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11345v0;
import p525wd.C11442b;
import p525wd.C11444d;
import p525wd.C11445e;
import p545x9.AbstractC11891t9;
import p578y9.AbstractBinderC12374e6;
import p578y9.AbstractC12308ac;
import p578y9.AbstractC12310ae;
import p578y9.AbstractC12346ce;
import p578y9.AbstractC12400fe;
import p578y9.AbstractC12546o;
import p578y9.AbstractC12636t;
import p578y9.C12298a2;
import p578y9.C12336c4;
import p578y9.C12355d5;
import p578y9.C12412g8;
import p578y9.C12510m;
import p578y9.C12672v;
import p578y9.C12738yb;
import p578y9.InterfaceC12393f7;
import p609zb.C13080g;
import p611zd.AbstractC13124b;
import p611zd.InterfaceC13125c;

/* JADX INFO: renamed from: androidx.fragment.app.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0468m0 implements InterfaceC0188a, InterfaceC5249l0, InterfaceC13125c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1979a;

    /* JADX INFO: renamed from: b */
    public boolean f1980b;

    /* JADX INFO: renamed from: c */
    public final Object f1981c;

    /* JADX INFO: renamed from: d */
    public Object f1982d;

    /* JADX INFO: renamed from: e */
    public Object f1983e;

    public C0468m0(int i11) {
        this.f1979a = i11;
        switch (i11) {
            case 4:
                this.f1981c = new Object();
                this.f1982d = new ArrayDeque();
                this.f1983e = new AtomicReference();
                break;
            case 5:
                this.f1981c = new Object();
                this.f1982d = new ArrayList();
                this.f1983e = new ArrayList();
                this.f1980b = true;
                break;
            default:
                this.f1981c = new C5019d((byte) 0, 0);
                break;
        }
    }

    /* JADX INFO: renamed from: n */
    public static boolean m1362n(View view, MotionEvent motionEvent) {
        AbstractC6405j.m14278f(view, "view");
        Rect rect = new Rect();
        AbstractC12308ac.m21837a(rect, view);
        return rect.contains((int) motionEvent.getX(), (int) motionEvent.getY());
    }

    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: a */
    public void mo1363a(boolean z9, InterfaceC5238g interfaceC5238g) {
        this.f1980b = z9;
        if (interfaceC5238g instanceof C1347f1) {
            interfaceC5238g = ((C1347f1) interfaceC5238g).f5522b;
        }
        C1331a0 c1331a0 = null;
        if (z9) {
            this.f1982d = (C1405z) interfaceC5238g;
        } else {
            this.f1982d = null;
            c1331a0 = (C1331a0) interfaceC5238g;
        }
        this.f1983e = c1331a0;
        AbstractC11345v0.m20593b("Ed25519", interfaceC5238g, z9);
        AbstractC5254o.m12721a();
        ((C5019d) this.f1981c).reset();
    }

    /* JADX INFO: renamed from: b */
    public void m1364b(int i11, String str) {
        m1375m(str, String.valueOf(i11));
    }

    /* JADX WARN: Code duplicated, block: B:76:0x02d6  */
    @Override // p611zd.InterfaceC13125c
    /* JADX INFO: renamed from: c */
    public C11445e mo1365c(C10373a c10373a) throws C5673a {
        Bitmap bitmapCreateBitmap;
        String str;
        if (((C12336c4) this.f1983e) == null) {
            mo1369g();
        }
        if (((C12336c4) this.f1983e) == null) {
            throw new C5673a("Waiting for the text recognition module to be downloaded. Please wait.", 14);
        }
        int i11 = c10373a.f41547d;
        byte b9 = 0;
        if (i11 == -1) {
            bitmapCreateBitmap = c10373a.f41544a;
        } else {
            if (i11 != -1) {
                if (i11 == 17) {
                    AbstractC5116s.m12595e(null);
                    throw null;
                }
                if (i11 == 35) {
                    AbstractC5116s.m12595e(null);
                    throw null;
                }
                if (i11 != 842094169) {
                    throw new C5673a("Unsupported image format", 13);
                }
                AbstractC5116s.m12595e(null);
                throw null;
            }
            Bitmap bitmap = c10373a.f41544a;
            AbstractC5116s.m12595e(bitmap);
            bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, c10373a.f41545b, c10373a.f41546c);
        }
        BinderC8210b binderC8210b = new BinderC8210b(bitmapCreateBitmap);
        int i12 = c10373a.f41545b;
        int i13 = c10373a.f41546c;
        try {
            C12336c4 c12336c4 = (C12336c4) this.f1983e;
            AbstractC5116s.m12595e(c12336c4);
            Parcel parcelM18192x = c12336c4.m18192x();
            int i14 = AbstractC12636t.f47053a;
            parcelM18192x.writeStrongBinder(binderC8210b);
            int i15 = 1;
            parcelM18192x.writeInt(1);
            int iM20482f = AbstractC11178m1.m20482f(parcelM18192x, 20293);
            int i16 = 4;
            char c11 = 2;
            AbstractC11178m1.m20484h(parcelM18192x, 2, 4);
            parcelM18192x.writeInt(i12);
            char c12 = 3;
            AbstractC11178m1.m20484h(parcelM18192x, 3, 4);
            parcelM18192x.writeInt(i13);
            AbstractC11178m1.m20484h(parcelM18192x, 4, 4);
            parcelM18192x.writeInt(0);
            AbstractC11178m1.m20484h(parcelM18192x, 5, 8);
            parcelM18192x.writeLong(0L);
            AbstractC11178m1.m20484h(parcelM18192x, 6, 4);
            parcelM18192x.writeInt(0);
            AbstractC11178m1.m20483g(parcelM18192x, iM20482f);
            Parcel parcelM18188H = c12336c4.m18188H(parcelM18192x, 1);
            C12412g8[] c12412g8Arr = (C12412g8[]) parcelM18188H.createTypedArray(C12412g8.CREATOR);
            parcelM18188H.recycle();
            SparseArray sparseArray = new SparseArray();
            for (C12412g8 c12412g8 : c12412g8Arr) {
                SparseArray sparseArray2 = (SparseArray) sparseArray.get(c12412g8.f46699M);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray();
                    sparseArray.append(c12412g8.f46699M, sparseArray2);
                }
                sparseArray2.append(c12412g8.f46700Q, c12412g8);
            }
            Object[] objArrCopyOf = new Object[4];
            int i17 = 0;
            int i18 = 0;
            while (i17 < sparseArray.size()) {
                SparseArray sparseArray3 = (SparseArray) sparseArray.valueAt(i17);
                Object[] objArrCopyOf2 = new Object[i16];
                int i19 = b9;
                int i21 = i19;
                while (i19 < sparseArray3.size()) {
                    C12412g8 c12412g9 = (C12412g8) sparseArray3.valueAt(i19);
                    c12412g9.getClass();
                    int i22 = i21 + 1;
                    char c13 = c12;
                    int length = objArrCopyOf2.length;
                    if (length < i22) {
                        int i23 = length + (length >> 1) + i15;
                        if (i23 < i22) {
                            int iHighestOneBit = Integer.highestOneBit(i21);
                            i23 = iHighestOneBit + iHighestOneBit;
                        }
                        objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, i23 < 0 ? EnumC1814f0.EDITION_MAX_VALUE : i23);
                    }
                    objArrCopyOf2[i21] = c12412g9;
                    i19++;
                    c12 = c13;
                    i21 = i22;
                }
                char c14 = c12;
                C12672v c12672vM22076l = AbstractC12546o.m22076l(i21, objArrCopyOf2);
                AbstractList abstractListM21842a = AbstractC12310ae.m21842a(c12672vM22076l, new C3977g(22));
                C12298a2 c12298a2 = ((C12412g8) c12672vM22076l.get(b9)).f46702b;
                C12510m c12510mM22077q = c12672vM22076l.listIterator(b9);
                int iMax = Integer.MIN_VALUE;
                int i24 = i15;
                int iMax2 = Integer.MIN_VALUE;
                int iMin = EnumC1814f0.EDITION_MAX_VALUE;
                int iMin2 = EnumC1814f0.EDITION_MAX_VALUE;
                while (c12510mM22077q.hasNext()) {
                    char c15 = c11;
                    C12298a2 c12298a3 = ((C12412g8) c12510mM22077q.next()).f46702b;
                    int i25 = c12298a2.f46600a;
                    byte b11 = b9;
                    float f11 = c12298a2.f46604e;
                    int i26 = -c12298a2.f46601b;
                    double d11 = f11;
                    double dSin = Math.sin(Math.toRadians(d11));
                    double dCos = Math.cos(Math.toRadians(d11));
                    SparseArray sparseArray4 = sparseArray;
                    Point[] pointArr = new Point[4];
                    C12510m c12510m = c12510mM22077q;
                    int i27 = c12298a3.f46600a;
                    int i28 = i17;
                    int i29 = c12298a3.f46603d;
                    int i31 = c12298a3.f46602c;
                    Point point = new Point(i27, c12298a3.f46601b);
                    pointArr[b11] = point;
                    point.offset(-i25, i26);
                    Point point2 = pointArr[b11];
                    int i32 = point2.x;
                    double d12 = ((double) i32) * dCos;
                    double d13 = point2.y;
                    int i33 = (int) (d12 + (d13 * dSin));
                    point2.x = i33;
                    int i34 = (int) ((((double) (-i32)) * dSin) + (d13 * dCos));
                    point2.y = i34;
                    int i35 = i31 + i33;
                    pointArr[i24] = new Point(i35, i34);
                    int i36 = i34 + i29;
                    pointArr[c15] = new Point(i35, i36);
                    pointArr[c14] = new Point(i33, i36);
                    for (int i37 = b11; i37 < 4; i37++) {
                        Point point3 = pointArr[i37];
                        iMin2 = Math.min(iMin2, point3.x);
                        iMax = Math.max(iMax, point3.x);
                        iMin = Math.min(iMin, point3.y);
                        iMax2 = Math.max(iMax2, point3.y);
                    }
                    c12510mM22077q = c12510m;
                    c11 = c15;
                    b9 = b11;
                    sparseArray = sparseArray4;
                    i17 = i28;
                }
                SparseArray sparseArray5 = sparseArray;
                int i38 = i17;
                byte b12 = b9;
                char c16 = c11;
                int i39 = c12298a2.f46600a;
                float f12 = c12298a2.f46604e;
                int i41 = c12298a2.f46601b;
                double d14 = f12;
                double dSin2 = Math.sin(Math.toRadians(d14));
                double dCos2 = Math.cos(Math.toRadians(d14));
                Point[] pointArr2 = {new Point(iMin2, iMin), new Point(iMax, iMin), new Point(iMax, iMax2), new Point(iMin2, iMax2)};
                int i42 = b12;
                while (i42 < 4) {
                    Point point4 = pointArr2[i42];
                    double d15 = point4.x;
                    double d16 = point4.y;
                    point4.x = (int) ((d15 * dCos2) - (d16 * dSin2));
                    point4.y = (int) ((d15 * dSin2) + (d16 * dCos2));
                    point4.offset(i39, i41);
                    i42++;
                    i18 = i18;
                }
                int i43 = i18;
                List listAsList = Arrays.asList(pointArr2);
                String strM21880a = AbstractC12346ce.m21880a(AbstractC12310ae.m21842a(abstractListM21842a, new C5374f(22)));
                Rect rectM22601b = AbstractC13124b.m22601b(listAsList);
                HashMap map = new HashMap();
                Iterator it = abstractListM21842a.iterator();
                while (it.hasNext()) {
                    String str2 = (String) ((C11442b) it.next()).f18771d;
                    map.put(str2, Integer.valueOf((map.containsKey(str2) ? ((Integer) map.get(str2)).intValue() : b12) + 1));
                }
                Set setEntrySet = map.entrySet();
                if (setEntrySet.isEmpty()) {
                    str = "und";
                } else {
                    str = (String) ((Map.Entry) Collections.max(setEntrySet, AbstractC13124b.f48326a)).getKey();
                    if (AbstractC12400fe.m21917b(str)) {
                        str = "und";
                    }
                }
                C11444d c11444d = new C11444d(strM21880a, rectM22601b, listAsList, str, abstractListM21842a);
                i18 = i43 + 1;
                int length2 = objArrCopyOf.length;
                if (length2 < i18) {
                    int i44 = length2 + (length2 >> 1) + 1;
                    if (i44 < i18) {
                        int iHighestOneBit2 = Integer.highestOneBit(i43);
                        i44 = iHighestOneBit2 + iHighestOneBit2;
                    }
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, i44 < 0 ? EnumC1814f0.EDITION_MAX_VALUE : i44);
                }
                objArrCopyOf[i43] = c11444d;
                i17 = i38 + 1;
                c12 = c14;
                i15 = i24;
                c11 = c16;
                b9 = b12;
                sparseArray = sparseArray5;
                i16 = 4;
            }
            C12672v c12672vM22076l2 = AbstractC12546o.m22076l(i18, objArrCopyOf);
            AbstractC12346ce.m21880a(AbstractC12310ae.m21842a(c12672vM22076l2, new C10806c(b9, 21)));
            return new C11445e(c12672vM22076l2);
        } catch (RemoteException e2) {
            throw new C5673a(13, e2, "Failed to run legacy text recognizer.");
        }
    }

    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: d */
    public void mo1366d(byte b9) throws IOException {
        ((C5019d) this.f1981c).write(b9);
    }

    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: e */
    public void mo1367e(int i11, int i12, byte[] bArr) throws IOException {
        ((C5019d) this.f1981c).write(bArr, i11, i12);
    }

    /* JADX INFO: renamed from: f */
    public void m1368f(long j11, String str) {
        m1375m(str, String.valueOf(j11));
    }

    @Override // p611zd.InterfaceC13125c
    /* JADX INFO: renamed from: g */
    public void mo1369g() throws C5673a {
        InterfaceC12393f7 c12355d5;
        Context context = (Context) this.f1981c;
        if (((C12336c4) this.f1983e) != null) {
            return;
        }
        try {
            IBinder iBinderM17648b = C8553d.m17642c(context, C8553d.f36153b, "com.google.android.gms.vision.dynamite").m17648b("com.google.android.gms.vision.text.ChimeraNativeTextRecognizerCreator");
            int i11 = AbstractBinderC12374e6.f46664i;
            if (iBinderM17648b == null) {
                c12355d5 = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinderM17648b.queryLocalInterface("com.google.android.gms.vision.text.internal.client.INativeTextRecognizerCreator");
                c12355d5 = iInterfaceQueryLocalInterface instanceof InterfaceC12393f7 ? (InterfaceC12393f7) iInterfaceQueryLocalInterface : new C12355d5(iBinderM17648b, "com.google.android.gms.vision.text.internal.client.INativeTextRecognizerCreator", 3);
            }
            C12336c4 c12336c4M21884J = ((C12355d5) c12355d5).m21884J(new BinderC8210b(context), (C12738yb) this.f1982d);
            this.f1983e = c12336c4M21884J;
            if (c12336c4M21884J != null || this.f1980b) {
                return;
            }
            Log.d("LegacyTextDelegate", "Request OCR optional module download.");
            C3973c[] c3973cArr = AbstractC7255j.f30721a;
            C9761b c9761b = AbstractC9763d.f40142b;
            Object[] objArr = {"ocr"};
            AbstractC11891t9.m21289a(1, objArr);
            AbstractC7255j.m15609b(context, new C9766g(1, objArr));
            this.f1980b = true;
        } catch (RemoteException e2) {
            throw new C5673a(13, e2, "Failed to create legacy text recognizer.");
        } catch (C8550a e11) {
            throw new C5673a(13, e11, "Failed to load deprecated vision dynamite module.");
        }
    }

    @Override // p458ta.InterfaceC9782a
    public String getLogTag() {
        return "DragHandlerController";
    }

    @Override // p611zd.InterfaceC13125c
    /* JADX INFO: renamed from: h */
    public void mo1370h() {
        switch (this.f1979a) {
            case 4:
                synchronized (this.f1981c) {
                    try {
                        if (((ArrayDeque) this.f1982d).isEmpty()) {
                            this.f1980b = false;
                            return;
                        }
                        C7263r c7263r = (C7263r) ((ArrayDeque) this.f1982d).remove();
                        m1378q(c7263r.f30747b, c7263r.f30746a);
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            default:
                C12336c4 c12336c4 = (C12336c4) this.f1983e;
                if (c12336c4 != null) {
                    try {
                        c12336c4.m18189I(c12336c4.m18192x(), 2);
                        break;
                    } catch (RemoteException e2) {
                        Log.e("LegacyTextDelegate", "Failed to release legacy text recognizer.", e2);
                    }
                    this.f1983e = null;
                    return;
                }
                return;
        }
    }

    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: i */
    public boolean mo1371i(byte[] bArr) {
        C1331a0 c1331a0;
        if (this.f1980b || (c1331a0 = (C1331a0) this.f1983e) == null) {
            throw new IllegalStateException("Ed25519Signer not initialised for verification");
        }
        return ((C5019d) this.f1981c).m12446l(c1331a0, bArr);
    }

    /* JADX INFO: renamed from: j */
    public void m1372j(Object obj, String str) {
        C10725d c10725d = new C10725d(15, false);
        ((C10725d) this.f1983e).f42841d = c10725d;
        this.f1983e = c10725d;
        c10725d.f42840c = obj;
        c10725d.f42839b = str;
    }

    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: k */
    public byte[] mo1373k() {
        C1405z c1405z;
        if (!this.f1980b || (c1405z = (C1405z) this.f1982d) == null) {
            throw new IllegalStateException("Ed25519Signer not initialised for signature generation.");
        }
        return ((C5019d) this.f1981c).m12442d(c1405z);
    }

    /* JADX INFO: renamed from: l */
    public void m1374l(String str, boolean z9) {
        m1375m(str, String.valueOf(z9));
    }

    /* JADX INFO: renamed from: m */
    public void m1375m(String str, String str2) {
        C13080g c13080g = new C13080g(15, false);
        ((C10725d) this.f1983e).f42841d = c13080g;
        this.f1983e = c13080g;
        c13080g.f42840c = str2;
        c13080g.f42839b = str;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007c  */
    /* JADX INFO: renamed from: o */
    public boolean m1376o(MotionEvent motionEvent, C1616a c1616a) {
        boolean z9;
        boolean zOnTouchEvent;
        if (motionEvent.getAction() == 0) {
            this.f1980b = m1362n((ImageView) this.f1981c, motionEvent);
        }
        if (this.f1980b) {
            int i11 = c1616a.f6551a;
            C0468m0 c0468m0 = c1616a.f6552b;
            switch (i11) {
                case 0:
                    zOnTouchEvent = ((GestureDetector) ((C6866o) c0468m0.f1983e).getValue()).onTouchEvent(motionEvent);
                    String msg = AbstractC0073a.m164p("onInterceptTouchEventInternal result=", zOnTouchEvent);
                    boolean z11 = AbstractC10659a.f42561a;
                    AbstractC6405j.m14278f(msg, "msg");
                    break;
                default:
                    boolean zOnTouchEvent2 = ((GestureDetector) ((C6866o) c0468m0.f1983e).getValue()).onTouchEvent(motionEvent);
                    StringBuilder sb2 = new StringBuilder("onTouchEventInternal value=");
                    sb2.append(zOnTouchEvent2);
                    sb2.append(" result=");
                    sb2.append(motionEvent.getAction() != 0 && zOnTouchEvent2);
                    String msg2 = sb2.toString();
                    boolean z12 = AbstractC10659a.f42561a;
                    AbstractC6405j.m14278f(msg2, "msg");
                    zOnTouchEvent = motionEvent.getAction() != 0 && zOnTouchEvent2;
                    break;
            }
            if (zOnTouchEvent) {
                z9 = true;
            } else {
                z9 = false;
            }
        } else {
            z9 = false;
        }
        if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1) {
            return z9;
        }
        this.f1980b = false;
        return z9;
    }

    /* JADX INFO: renamed from: p */
    public void m1377p(Runnable runnable, Executor executor) {
        synchronized (this.f1981c) {
            try {
                if (this.f1980b) {
                    ((ArrayDeque) this.f1982d).add(new C7263r(runnable, executor));
                } else {
                    this.f1980b = true;
                    m1378q(runnable, executor);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public void m1378q(Runnable runnable, Executor executor) {
        try {
            executor.execute(new RunnableC0089a(23, this, runnable));
        } catch (RejectedExecutionException unused) {
            mo1370h();
        }
    }

    public String toString() {
        switch (this.f1979a) {
            case 6:
                boolean z9 = this.f1980b;
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.f1981c);
                sb2.append('{');
                String str = "";
                for (C10725d c10725d = (C10725d) ((C10725d) this.f1982d).f42841d; c10725d != null; c10725d = (C10725d) c10725d.f42841d) {
                    Object obj = c10725d.f42840c;
                    if ((c10725d instanceof C13080g) || obj != null || !z9) {
                        sb2.append(str);
                        String str2 = (String) c10725d.f42839b;
                        if (str2 != null) {
                            sb2.append(str2);
                            sb2.append('=');
                        }
                        if (obj == null || !obj.getClass().isArray()) {
                            sb2.append(obj);
                        } else {
                            String strDeepToString = Arrays.deepToString(new Object[]{obj});
                            sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                        }
                        str = ArcCommonLog.TAG_COMMA;
                    }
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public C0468m0(C1422d1 c1422d1, C4675h c4675h, C3973c[] c3973cArr, boolean z9, int i11) {
        this.f1979a = 2;
        this.f1983e = c1422d1;
        this.f1981c = c4675h;
        this.f1982d = c3973cArr;
        this.f1980b = z9;
    }

    public C0468m0(Context context) {
        this.f1979a = 7;
        this.f1982d = new C12738yb(null);
        this.f1981c = context;
    }

    public C0468m0(ImageView imageView, ViewOnTouchListenerC0203o viewOnTouchListenerC0203o, ViewOnClickListenerC0202n viewOnClickListenerC0202n, C0204p c0204p) {
        this.f1979a = 1;
        this.f1981c = imageView;
        this.f1982d = imageView.getContext();
        this.f1983e = AbstractC11248pe.m20529b(new C0459k(this, viewOnTouchListenerC0203o, viewOnClickListenerC0202n, c0204p, 2));
        AbstractC3898n0.m11322h(imageView, new C1617b(0, this));
    }

    public C0468m0(String str) {
        this.f1979a = 6;
        C10725d c10725d = new C10725d(15, false);
        this.f1982d = c10725d;
        this.f1983e = c10725d;
        this.f1980b = false;
        this.f1981c = str;
    }

    public C0468m0(Animation animation) {
        this.f1979a = 0;
        this.f1981c = animation;
        this.f1982d = null;
        this.f1983e = null;
        this.f1980b = false;
    }

    public C0468m0(Animator animator) {
        this.f1979a = 0;
        this.f1981c = null;
        AnimatorSet animatorSet = new AnimatorSet();
        this.f1982d = animatorSet;
        animatorSet.play(animator);
        this.f1983e = null;
        this.f1980b = false;
    }

    public C0468m0(Animator animator, int i11) {
        this.f1979a = 0;
        this.f1981c = null;
        AnimatorSet animatorSet = new AnimatorSet();
        this.f1982d = animatorSet;
        animatorSet.play(animator);
        if (animator != null) {
            this.f1983e = null;
            this.f1980b = true;
            return;
        }
        throw new IllegalStateException("Animator cannot be null");
    }

    public C0468m0(Animator animator, Animator animator2) {
        this.f1979a = 0;
        this.f1981c = null;
        AnimatorSet animatorSet = new AnimatorSet();
        this.f1982d = animatorSet;
        animatorSet.play(animator);
        if (animator != null) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.f1983e = animatorSet2;
            animatorSet2.play(animator2);
            if (animator2 != null) {
                this.f1980b = true;
                return;
            }
            throw new IllegalStateException("animatorForCommit cannot be null");
        }
        throw new IllegalStateException("Animator cannot be null");
    }
}
