package p021ay;

import android.graphics.Rect;
import androidx.compose.foundation.layout.AbstractC0290c;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.settings.developermenu.ComposableSingletons$DeveloperMenuActivityKt;
import com.samsung.android.app.settings.developermenu.ComposableSingletons$DeveloperMenuComponentKt;
import com.samsung.android.app.settings.developermenu.ComposableSingletons$DeveloperMenuScreenshotHistoryKt;
import com.samsung.android.app.settings.developermenu.DeveloperMenuActivityKt;
import com.samsung.android.app.settings.developermenu.DeveloperMenuComponentKt;
import com.samsung.android.app.settings.developermenu.p059ui.theme.ThemeKt;
import com.samsung.android.app.smartcapture.aiassist.contextual.ContextualCapsuleAdaptor;
import com.samsung.android.app.smartcapture.aiassist.contextual.ContextualLayoutManager;
import com.samsung.android.app.smartcapture.solution.solutionadapter.table.TableIconColumnFilter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KClass;
import p191hb.C5374f;
import p203hy.C5538w;
import p224iv.InterfaceC5857u;
import p233j4.C6064j0;
import p330ny.InterfaceC7696a;
import p382q0.AbstractC8393g1;
import p382q0.AbstractC8454v2;
import p405qu.C8698b;
import p405qu.C8699c;
import p405qu.C8703g;
import p405qu.InterfaceC8700d;
import p405qu.InterfaceC8701e;
import p450t0.C9629d;
import p450t0.C9663o;
import p545x9.AbstractC11761j;
import p545x9.AbstractC11923w5;
import uy.AbstractC10489a;

/* JADX INFO: renamed from: ay.w */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0934w implements Function2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3990a;

    public /* synthetic */ C0934w(int i11) {
        this.f3990a = i11;
    }

    /* JADX WARN: Code duplicated, block: B:78:0x0225  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C8698b c8698b;
        int i11 = this.f3990a;
        C5374f c5374f = AbstractC10489a.f41945a;
        boolean z9 = false;
        z = false;
        boolean z11 = false;
        z9 = false;
        final int i12 = 1;
        Unit unit = Unit.f28134a;
        switch (i11) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 1:
                return ((CoroutineContext) obj).mo2091j((InterfaceC8701e) obj2);
            case 2:
                return ((CoroutineContext) obj).mo2091j((InterfaceC8701e) obj2);
            case 3:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 4:
                InterfaceC8701e interfaceC8701e = (InterfaceC8701e) obj2;
                if (!(interfaceC8701e instanceof InterfaceC0924s1)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue = num != null ? num.intValue() : 1;
                return iIntValue == 0 ? interfaceC8701e : Integer.valueOf(iIntValue + 1);
            case 5:
                InterfaceC0924s1 interfaceC0924s1 = (InterfaceC0924s1) obj;
                InterfaceC8701e interfaceC8701e2 = (InterfaceC8701e) obj2;
                if (interfaceC0924s1 != null) {
                    return interfaceC0924s1;
                }
                if (interfaceC8701e2 instanceof InterfaceC0924s1) {
                    return (InterfaceC0924s1) interfaceC8701e2;
                }
                return null;
            case 6:
                C5538w c5538w = (C5538w) obj;
                InterfaceC8701e interfaceC8701e3 = (InterfaceC8701e) obj2;
                if (interfaceC8701e3 instanceof InterfaceC0924s1) {
                    InterfaceC0924s1 interfaceC0924s2 = (InterfaceC0924s1) interfaceC8701e3;
                    Object objMo2468a0 = interfaceC0924s2.mo2468a0(c5538w.f25405a);
                    Object[] objArr = c5538w.f25406b;
                    int i13 = c5538w.f25408d;
                    objArr[i13] = objMo2468a0;
                    InterfaceC0924s1[] interfaceC0924s1Arr = c5538w.f25407c;
                    c5538w.f25408d = i13 + 1;
                    interfaceC0924s1Arr[i13] = interfaceC0924s2;
                }
                return c5538w;
            case 7:
                C6064j0 msg = (C6064j0) obj;
                Throwable cancellationException = (Throwable) obj2;
                AbstractC6405j.m14278f(msg, "msg");
                C0919r c0919r = msg.f27046b;
                if (cancellationException == null) {
                    cancellationException = new CancellationException("DataStore scope was cancelled before updateData could complete");
                }
                c0919r.mo2465L(cancellationException);
                return unit;
            case 8:
                Rect band = (Rect) obj;
                Rect box = (Rect) obj2;
                TableIconColumnFilter tableIconColumnFilter = TableIconColumnFilter.f17535a;
                AbstractC6405j.m14278f(band, "band");
                AbstractC6405j.m14278f(box, "box");
                int iCenterX = box.centerX();
                int i14 = band.left;
                if (iCenterX < i14 && i14 - box.right <= box.width() * 0.5f) {
                    z9 = true;
                }
                return Boolean.valueOf(z9);
            case 9:
                Rect band2 = (Rect) obj;
                Rect box2 = (Rect) obj2;
                TableIconColumnFilter tableIconColumnFilter2 = TableIconColumnFilter.f17535a;
                AbstractC6405j.m14278f(band2, "band");
                AbstractC6405j.m14278f(box2, "box");
                int iCenterX2 = box2.centerX();
                int i15 = band2.right;
                if (iCenterX2 > i15 && box2.left - i15 <= box2.width() * 0.5f) {
                    z11 = true;
                }
                return Boolean.valueOf(z11);
            case 10:
                KClass clazz = (KClass) obj;
                final List types = (List) obj2;
                AbstractC6405j.m14278f(clazz, "clazz");
                AbstractC6405j.m14278f(types, "types");
                ArrayList arrayListM21077d = AbstractC11761j.m21077d(c5374f, types, true);
                AbstractC6405j.m14275c(arrayListM21077d);
                final int i16 = z9 ? 1 : 0;
                return AbstractC11761j.m21074a(clazz, arrayListM21077d, new Function0() { // from class: ny.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i17 = i16;
                        List list = types;
                        switch (i17) {
                            case 0:
                                break;
                        }
                        return ((InterfaceC5857u) list.get(0)).mo13406e();
                    }
                });
            case 11:
                KClass clazz2 = (KClass) obj;
                final List types2 = (List) obj2;
                AbstractC6405j.m14278f(clazz2, "clazz");
                AbstractC6405j.m14278f(types2, "types");
                ArrayList arrayListM21077d2 = AbstractC11761j.m21077d(c5374f, types2, true);
                AbstractC6405j.m14275c(arrayListM21077d2);
                InterfaceC7696a interfaceC7696aM21074a = AbstractC11761j.m21074a(clazz2, arrayListM21077d2, new Function0() { // from class: ny.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i17 = i12;
                        List list = types2;
                        switch (i17) {
                            case 0:
                                break;
                        }
                        return ((InterfaceC5857u) list.get(0)).mo13406e();
                    }
                });
                if (interfaceC7696aM21074a != null) {
                    return AbstractC11923w5.m21310a(interfaceC7696aM21074a);
                }
                return null;
            case 12:
                C9663o c9663o = (C9663o) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ComposableSingletons$DeveloperMenuActivityKt composableSingletons$DeveloperMenuActivityKt = ComposableSingletons$DeveloperMenuActivityKt.f10048a;
                if ((iIntValue2 & 3) == 2 && c9663o.m18879x()) {
                    c9663o.m18838L();
                } else {
                    DeveloperMenuComponentKt.m5531m(c9663o, 6);
                }
                return unit;
            case 13:
                C9663o c9663o2 = (C9663o) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                ComposableSingletons$DeveloperMenuActivityKt composableSingletons$DeveloperMenuActivityKt2 = ComposableSingletons$DeveloperMenuActivityKt.f10048a;
                if ((iIntValue3 & 3) == 2 && c9663o2.m18879x()) {
                    c9663o2.m18838L();
                } else {
                    AbstractC8393g1.m17499a(AbstractC0290c.f1290b, ComposableSingletons$DeveloperMenuActivityKt.f10049b, null, null, null, 0, 0L, 0L, null, ComposableSingletons$DeveloperMenuActivityKt.f10050c, c9663o2, 805306422);
                }
                return unit;
            case 14:
                C9663o c9663o3 = (C9663o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2) {
                    ComposableSingletons$DeveloperMenuActivityKt composableSingletons$DeveloperMenuActivityKt3 = ComposableSingletons$DeveloperMenuActivityKt.f10048a;
                    if (c9663o3.m18879x()) {
                        c9663o3.m18838L();
                    } else {
                        ThemeKt.m5535a(false, ComposableSingletons$DeveloperMenuActivityKt.f10051d, c9663o3, 48);
                    }
                } else {
                    ThemeKt.m5535a(false, ComposableSingletons$DeveloperMenuActivityKt.f10051d, c9663o3, 48);
                }
                return unit;
            case 15:
                C9663o c9663o4 = (C9663o) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                ComposableSingletons$DeveloperMenuActivityKt composableSingletons$DeveloperMenuActivityKt4 = ComposableSingletons$DeveloperMenuActivityKt.f10048a;
                if ((iIntValue4 & 3) == 2 && c9663o4.m18879x()) {
                    c9663o4.m18838L();
                } else {
                    AbstractC8454v2.m17528b("Need restart app", null, 0L, 0L, 0L, 0L, 0, false, 0, 0, null, c9663o4, 6, 131070);
                }
                return unit;
            case 16:
                C9663o c9663o5 = (C9663o) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                ComposableSingletons$DeveloperMenuActivityKt composableSingletons$DeveloperMenuActivityKt5 = ComposableSingletons$DeveloperMenuActivityKt.f10048a;
                if ((iIntValue5 & 3) == 2 && c9663o5.m18879x()) {
                    c9663o5.m18838L();
                } else {
                    AbstractC8454v2.m17528b("Want to restart app now?", null, 0L, 0L, 0L, 0L, 0, false, 0, 0, null, c9663o5, 6, 131070);
                }
                return unit;
            case 17:
                C9663o c9663o6 = (C9663o) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                ComposableSingletons$DeveloperMenuComponentKt composableSingletons$DeveloperMenuComponentKt = ComposableSingletons$DeveloperMenuComponentKt.f10058a;
                if ((iIntValue6 & 3) == 2 && c9663o6.m18879x()) {
                    c9663o6.m18838L();
                }
                return unit;
            case 18:
                C9663o c9663o7 = (C9663o) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                ComposableSingletons$DeveloperMenuScreenshotHistoryKt composableSingletons$DeveloperMenuScreenshotHistoryKt = ComposableSingletons$DeveloperMenuScreenshotHistoryKt.f10061a;
                if ((iIntValue7 & 3) == 2 && c9663o7.m18879x()) {
                    c9663o7.m18838L();
                } else {
                    AbstractC8454v2.m17528b("Screenshot History", null, 0L, 0L, 0L, 0L, 0, false, 0, 0, null, c9663o7, 6, 131070);
                }
                return unit;
            case 19:
                ((Integer) obj2).getClass();
                DeveloperMenuActivityKt.m5515l((C9663o) obj, C9629d.m18758P(1));
                return unit;
            case 20:
                ((Integer) obj2).getClass();
                DeveloperMenuActivityKt.m5510g((C9663o) obj, C9629d.m18758P(1));
                return unit;
            case 21:
                ((Integer) obj2).getClass();
                DeveloperMenuActivityKt.m5509f((C9663o) obj, C9629d.m18758P(1));
                return unit;
            case 22:
                C9663o c9663o8 = (C9663o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && c9663o8.m18879x()) {
                    c9663o8.m18838L();
                } else {
                    AbstractC8454v2.m17528b("Developer Menu", null, 0L, 0L, 0L, 0L, 0, false, 0, 0, null, c9663o8, 0, 131070);
                }
                return unit;
            case 23:
                ((Integer) obj2).getClass();
                DeveloperMenuComponentKt.m5521c((C9663o) obj, C9629d.m18758P(1));
                return unit;
            case 24:
                ((Integer) obj2).getClass();
                DeveloperMenuComponentKt.m5531m((C9663o) obj, C9629d.m18758P(7));
                return unit;
            case 25:
                String acc = (String) obj;
                InterfaceC8701e element = (InterfaceC8701e) obj2;
                AbstractC6405j.m14278f(acc, "acc");
                AbstractC6405j.m14278f(element, "element");
                if (acc.length() == 0) {
                    return element.toString();
                }
                return acc + ArcCommonLog.TAG_COMMA + element;
            case 26:
                CoroutineContext acc2 = (CoroutineContext) obj;
                InterfaceC8701e element2 = (InterfaceC8701e) obj2;
                AbstractC6405j.m14278f(acc2, "acc");
                AbstractC6405j.m14278f(element2, "element");
                CoroutineContext coroutineContextMo2088F = acc2.mo2088F(element2.getKey());
                C8703g c8703g = C8703g.f36530a;
                if (coroutineContextMo2088F == c8703g) {
                    return element2;
                }
                C8699c c8699c = C8699c.f36529a;
                InterfaceC8700d interfaceC8700d = (InterfaceC8700d) coroutineContextMo2088F.mo2090U(c8699c);
                if (interfaceC8700d == null) {
                    c8698b = new C8698b(coroutineContextMo2088F, element2);
                } else {
                    CoroutineContext coroutineContextMo2088F2 = coroutineContextMo2088F.mo2088F(c8699c);
                    if (coroutineContextMo2088F2 == c8703g) {
                        return new C8698b(element2, interfaceC8700d);
                    }
                    c8698b = new C8698b(new C8698b(coroutineContextMo2088F2, element2), interfaceC8700d);
                }
                return c8698b;
            default:
                int i17 = ContextualLayoutManager.f10255e;
                return Integer.valueOf(((ContextualCapsuleAdaptor) obj).f10241l.getPriority().compareTo(((ContextualCapsuleAdaptor) obj2).f10241l.getPriority()));
        }
    }
}
