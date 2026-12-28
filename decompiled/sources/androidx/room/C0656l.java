package androidx.room;

import android.graphics.Rect;
import android.os.RemoteException;
import android.util.Log;
import android.view.FocusFinder;
import android.view.View;
import aq.C0723a;
import com.samsung.android.ocr.AbstractC2834b;
import com.sec.spac.shaded.google.protobuf.C3481n2;
import com.sec.spac.shaded.google.protobuf.InterfaceC3483o0;
import fo.C4765c0;
import fo.C4798n0;
import fo.C4823v1;
import fo.C4829y0;
import fo.C4831z0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6403h;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.Deferred;
import mu.AbstractC7315c0;
import mu.AbstractC7325h0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7341x;
import mx.C7397e;
import mx.C7398f;
import nu.C7660j;
import p004a3.C0080h;
import p021ay.AbstractC0876c1;
import p081d2.C3790r;
import p225iw.C5882n;
import p226ix.C5898d;
import p251jx.C6215h;
import p251jx.C6216i;
import p255k1.AbstractC6258e;
import p255k1.C6255b;
import p274l1.C6519d;
import p291ln.AbstractC6787x;
import p299m1.AbstractC7044d0;
import p360ox.InterfaceC8062d;
import p376pp.C8245d;
import p461tq.C9847l0;
import p489uw.C10473f;
import p492v0.C10629d;
import p513vy.AbstractC10866h0;
import p533ww.C11539k;
import p546xa.C12000s;
import p557xo.C12042f;
import p557xo.C12045i;
import p557xo.C12046j;
import p559xq.C12067g;
import p578y9.AbstractC12417gd;
import r50.C8879o0;

/* JADX INFO: renamed from: androidx.room.l */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0656l extends AbstractC6403h implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3219a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0656l(int i11, Object obj, Class cls, String str, String str2, int i12, int i13) {
        super(i11, i12, cls, obj, str, str2);
        this.f3219a = i13;
    }

    /* JADX WARN: Code duplicated, block: B:78:0x01ca  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws IOException {
        C12045i c12045iM2211e;
        C12042f c12042fM2209c;
        boolean zM14082D;
        switch (this.f3219a) {
            case 0:
                Set p3 = (Set) obj;
                AbstractC6405j.m14278f(p3, "p0");
                InvalidationTracker invalidationTracker = (InvalidationTracker) this.receiver;
                ReentrantLock reentrantLock = invalidationTracker.f3105e;
                reentrantLock.lock();
                try {
                    List<C0686y> listM15762v0 = AbstractC7332o.m15762v0(invalidationTracker.f3104d.values());
                    reentrantLock.unlock();
                    for (C0686y c0686y : listM15762v0) {
                        c0686y.getClass();
                        int[] iArr = c0686y.f3322b;
                        int length = iArr.length;
                        Collection tables = C7341x.f30923a;
                        if (length != 0) {
                            if (length != 1) {
                                C7660j c7660j = new C7660j();
                                int length2 = iArr.length;
                                int i11 = 0;
                                int i12 = 0;
                                while (i11 < length2) {
                                    int i13 = i12 + 1;
                                    if (p3.contains(Integer.valueOf(iArr[i11]))) {
                                        c7660j.add(c0686y.f3323c[i12]);
                                    }
                                    i11++;
                                    i12 = i13;
                                }
                                tables = AbstractC7325h0.m15653a(c7660j);
                            } else if (p3.contains(Integer.valueOf(iArr[0]))) {
                                tables = c0686y.f3324d;
                            }
                        }
                        if (!tables.isEmpty()) {
                            C0080h c0080h = c0686y.f3321a;
                            c0080h.getClass();
                            AbstractC6405j.m14278f(tables, "tables");
                            C0674s c0674s = (C0674s) c0080h.f203c;
                            if (!c0674s.f3285e.get()) {
                                try {
                                    InterfaceC0653k interfaceC0653k = c0674s.f3287g;
                                    if (interfaceC0653k != null) {
                                        interfaceC0653k.mo2074A((String[]) tables.toArray(new String[0]), c0674s.f3286f);
                                    }
                                } catch (RemoteException e2) {
                                    Log.w("ROOM", "Cannot broadcast invalidation", e2);
                                }
                            }
                        }
                    }
                    return Unit.f28134a;
                } catch (Throwable th2) {
                    reentrantLock.unlock();
                    throw th2;
                }
            case 1:
                byte[] p11 = (byte[]) obj;
                AbstractC6405j.m14278f(p11, "p0");
                ((C0723a) this.receiver).getClass();
                try {
                    C4831z0 c4831z0M12282s = C4823v1.m12281t(p11).m12282s();
                    if (c4831z0M12282s == null) {
                        throw new C8245d("No chat completion chunk found", 800009, 0);
                    }
                    String strM12314w = c4831z0M12282s.m12314w();
                    AbstractC6405j.m14277e(strM12314w, "getId(...)");
                    String strM12317z = c4831z0M12282s.m12317z();
                    AbstractC6405j.m14275c(strM12317z);
                    LinkedHashMap linkedHashMap = null;
                    if (strM12317z.length() <= 0) {
                        strM12317z = null;
                    }
                    if (strM12317z == null) {
                        strM12317z = "chat.completion.chunk";
                    }
                    long jM12312t = c4831z0M12282s.m12312t();
                    Long lValueOf = jM12312t != 0 ? Long.valueOf(jM12312t) : null;
                    String strM12316y = c4831z0M12282s.m12316y();
                    AbstractC6405j.m14277e(strM12316y, "getModel(...)");
                    InterfaceC3483o0<C4765c0> interfaceC3483o0M12311s = c4831z0M12282s.m12311s();
                    AbstractC6405j.m14277e(interfaceC3483o0M12311s, "getChoicesList(...)");
                    ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(interfaceC3483o0M12311s, 10));
                    for (C4765c0 c4765c0 : interfaceC3483o0M12311s) {
                        AbstractC6405j.m14275c(c4765c0);
                        arrayList.add(C0723a.m2208b(c4765c0));
                    }
                    if (c4831z0M12282s.m12310D()) {
                        C4829y0 c4829y0M12308B = c4831z0M12282s.m12308B();
                        AbstractC6405j.m14277e(c4829y0M12308B, "getUsage(...)");
                        c12045iM2211e = C0723a.m2211e(c4829y0M12308B);
                    } else {
                        c12045iM2211e = null;
                    }
                    String strM12307A = c4831z0M12282s.m12307A();
                    AbstractC6405j.m14275c(strM12307A);
                    String str = strM12307A.length() > 0 ? strM12307A : null;
                    if (c4831z0M12282s.m12309C()) {
                        C4798n0 c4798n0M12315x = c4831z0M12282s.m12315x();
                        AbstractC6405j.m14277e(c4798n0M12315x, "getMetadata(...)");
                        c12042fM2209c = C0723a.m2209c(c4798n0M12315x);
                    } else {
                        c12042fM2209c = null;
                    }
                    Map mapM12313v = c4831z0M12282s.m12313v();
                    AbstractC6405j.m14275c(mapM12313v);
                    if (mapM12313v.isEmpty()) {
                        mapM12313v = null;
                    }
                    if (mapM12313v != null) {
                        linkedHashMap = new LinkedHashMap(AbstractC7315c0.m15647a(mapM12313v.size()));
                        for (Map.Entry entry : mapM12313v.entrySet()) {
                            linkedHashMap.put(entry.getKey(), AbstractC6787x.m14981b((C3481n2) entry.getValue()));
                        }
                    }
                    return new C12046j(strM12314w, strM12317z, lValueOf, strM12316y, arrayList, c12045iM2211e, str, c12042fM2209c, linkedHashMap);
                } catch (C8245d e11) {
                    throw e11;
                } catch (Exception e12) {
                    throw new C8245d(AbstractC2834b.m8492i("Failed to parse Jieum response: ", e12.getMessage()), 800009, 0);
                }
            case 2:
                ((AbstractC0876c1) this.receiver).mo2337k((Throwable) obj);
                return Unit.f28134a;
            case 3:
                Function0 function0 = (Function0) obj;
                C10629d c10629d = ((C3790r) this.receiver).f20206g3;
                if (!c10629d.m19936i(function0)) {
                    c10629d.m19930b(function0);
                }
                return Unit.f28134a;
            case 4:
                int i14 = ((C6255b) obj).f27702a;
                C3790r c3790r = (C3790r) this.receiver;
                c3790r.getClass();
                if (i14 == 7 || i14 == 8) {
                    zM14082D = false;
                } else {
                    Integer numM14087I = AbstractC6258e.m14087I(i14);
                    if (numM14087I == null) {
                        throw new IllegalStateException("Invalid focus direction");
                    }
                    int iIntValue = numM14087I.intValue();
                    C6519d c6519dM11140r = c3790r.m11140r();
                    Rect rectM15278r = c6519dM11140r != null ? AbstractC7044d0.m15278r(c6519dM11140r) : null;
                    FocusFinder focusFinder = FocusFinder.getInstance();
                    View viewFindNextFocus = rectM15278r == null ? focusFinder.findNextFocus(c3790r, c3790r.findFocus(), iIntValue) : focusFinder.findNextFocusFromRect(c3790r, rectM15278r, iIntValue);
                    if (viewFindNextFocus != null) {
                        zM14082D = AbstractC6258e.m14082D(viewFindNextFocus, Integer.valueOf(iIntValue), rectM15278r);
                    } else {
                        zM14082D = false;
                    }
                }
                return Boolean.valueOf(zM14082D);
            case 5:
                C10473f p12 = (C10473f) obj;
                AbstractC6405j.m14278f(p12, "p0");
                return ((C5882n) this.receiver).m13470N(p12);
            case 6:
                C10473f p13 = (C10473f) obj;
                AbstractC6405j.m14278f(p13, "p0");
                return ((C5882n) this.receiver).m13471O(p13);
            case 7:
                String p14 = (String) obj;
                AbstractC6405j.m14278f(p14, "p0");
                ((C5898d) this.receiver).getClass();
                return C5898d.m13483a(p14);
            case 8:
                C10473f p15 = (C10473f) obj;
                AbstractC6405j.m14278f(p15, "p0");
                return ((C6216i) this.receiver).m14040a0(p15);
            case 9:
                C7398f p16 = (C7398f) obj;
                AbstractC6405j.m14278f(p16, "p0");
                return new C6215h((C6216i) this.receiver, p16);
            case 10:
                String p17 = (String) obj;
                AbstractC6405j.m14278f(p17, "p0");
                ((C12067g) this.receiver).m21503t(p17);
                return Unit.f28134a;
            case 11:
                String p18 = (String) obj;
                AbstractC6405j.m14278f(p18, "p0");
                ((C12067g) this.receiver).m21504u(p18);
                return Unit.f28134a;
            case 12:
                String p19 = (String) obj;
                AbstractC6405j.m14278f(p19, "p0");
                ((C12067g) this.receiver).m21506x(p19);
                return Unit.f28134a;
            case 13:
                String p21 = (String) obj;
                AbstractC6405j.m14278f(p21, "p0");
                ((C12067g) this.receiver).m21502s(p21);
                return Unit.f28134a;
            case 14:
                String p22 = (String) obj;
                AbstractC6405j.m14278f(p22, "p0");
                ((C12067g) this.receiver).m21507y(p22);
                return Unit.f28134a;
            case 15:
                String p23 = (String) obj;
                AbstractC6405j.m14278f(p23, "p0");
                ((C12067g) this.receiver).m21507y(p23);
                return Unit.f28134a;
            case 16:
                InterfaceC8062d p24 = (InterfaceC8062d) obj;
                AbstractC6405j.m14278f(p24, "p0");
                return ((C7397e) this.receiver).m15878a(p24);
            case 17:
                String p25 = (String) obj;
                AbstractC6405j.m14278f(p25, "p0");
                C8879o0 c8879o0Execute = ((C9847l0) this.receiver).f40379c.m19069a(p25).execute();
                if (!c8879o0Execute.f37021a.m16616d()) {
                    AbstractC10866h0 abstractC10866h0 = c8879o0Execute.f37023c;
                    if (abstractC10866h0 != null) {
                        abstractC10866h0.close();
                    }
                    throw new IOException("HTTP " + c8879o0Execute.f37021a.f32778d + " for " + p25);
                }
                AbstractC10866h0 abstractC10866h1 = (AbstractC10866h0) c8879o0Execute.f37022b;
                if (abstractC10866h1 == null) {
                    throw new IOException("empty body for ".concat(p25));
                }
                try {
                    byte[] bArrM20247a = abstractC10866h1.m20247a();
                    abstractC10866h1.close();
                    return bArrM20247a;
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        AbstractC12417gd.m21935a(abstractC10866h1, th3);
                        throw th4;
                    }
                }
            case 18:
                String p26 = (String) obj;
                AbstractC6405j.m14278f(p26, "p0");
                return ((C9847l0) this.receiver).m19071b(p26);
            case 19:
                String p27 = (String) obj;
                AbstractC6405j.m14278f(p27, "p0");
                return ((C11539k) this.receiver).m20790o(p27);
            case 20:
                View p28 = (View) obj;
                AbstractC6405j.m14278f(p28, "p0");
                C12000s c12000s = (C12000s) this.receiver;
                String str2 = (String) c12000s.f45671e.get(p28);
                return Boolean.valueOf(str2 != null ? str2.equals(c12000s.f45670d) : true);
            default:
                return ((Deferred) this.receiver).mo2387x((Continuation) obj);
        }
    }
}
