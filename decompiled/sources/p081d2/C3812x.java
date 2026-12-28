package p081d2;

import android.content.ClipDescription;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TtsSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.compose.p017ui.focus.C0298a;
import androidx.fragment.app.C0436e0;
import androidx.lifecycle.AbstractC0557q;
import androidx.lifecycle.C0573y;
import androidx.lifecycle.EnumC0555p;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import lu.InterfaceC6856e;
import mu.AbstractC7332o;
import mu.C7339v;
import p001a0.AbstractC0001a;
import p003a2.AbstractC0015b1;
import p003a2.InterfaceC0052r;
import p042c2.AbstractC1440j1;
import p042c2.C1433h0;
import p042c2.C1471u;
import p083d4.C3861b;
import p111e4.C4176b;
import p111e4.C4179e;
import p111e4.C4181g;
import p184h4.AbstractC5309a;
import p200hv.C5475d;
import p208i2.AbstractC5611h;
import p208i2.AbstractC5620q;
import p208i2.C5604a;
import p208i2.C5605b;
import p208i2.C5608e;
import p208i2.C5609f;
import p208i2.C5610g;
import p208i2.C5612i;
import p208i2.C5616m;
import p208i2.C5619p;
import p208i2.C5622s;
import p231j2.EnumC5994a;
import p256k2.AbstractC6287d;
import p256k2.AbstractC6294h;
import p256k2.C6283b;
import p256k2.C6285c;
import p256k2.C6290e0;
import p256k2.C6292f0;
import p256k2.C6293g;
import p256k2.C6309w;
import p256k2.C6312z;
import p257k3.AbstractC6317a;
import p274l1.C6519d;
import p274l1.C6521f;
import p299m1.AbstractC7044d0;
import p299m1.C7064p;
import p306m8.C7238b;
import p334o2.C7778i;
import p334o2.C7780k;
import p384q2.C8493b;
import p413r2.C8829f;
import p439s2.C9390a;
import p467u2.C10002c;
import p467u2.C10007h;
import p467u2.C10009j;
import p467u2.C10011l;
import p467u2.InterfaceC10010k;
import p474u9.AbstractC10129g7;
import p494v2.InterfaceC10641b;
import p522w9.AbstractC11112ia;
import p522w9.AbstractC11266qd;
import p522w9.AbstractC11304sd;
import p545x9.AbstractC11794l8;
import p578y9.AbstractC12396fa;
import p578y9.AbstractC12687ve;
import p600z.AbstractC12930b0;
import p600z.C12940g0;
import p600z.C12947n;
import p600z.C12948o;
import p600z.C12954u;

/* JADX INFO: renamed from: d2.x */
/* JADX INFO: loaded from: classes.dex */
public final class C3812x extends C4181g {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f20293b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3861b f20294c;

    public /* synthetic */ C3812x(C3861b c3861b, int i11) {
        this.f20293b = i11;
        this.f20294c = c3861b;
    }

    @Override // p111e4.C4181g
    /* JADX INFO: renamed from: a */
    public void mo11164a(int i11, C4179e c4179e, String str, Bundle bundle) {
        switch (this.f20293b) {
            case 0:
                ((C3739e0) this.f20294c).m11056a(i11, c4179e, str, bundle);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004f  */
    /* JADX WARN: Code duplicated, block: B:316:0x0634  */
    /* JADX WARN: Code duplicated, block: B:411:0x07b4  */
    /* JADX WARN: Code duplicated, block: B:413:0x07bc  */
    /* JADX WARN: Code duplicated, block: B:423:0x07db  */
    /* JADX WARN: Code duplicated, block: B:425:0x07e1  */
    /* JADX WARN: Code duplicated, block: B:427:0x07eb  */
    /* JADX WARN: Code duplicated, block: B:429:0x07f4  */
    /* JADX WARN: Code duplicated, block: B:431:0x07f7  */
    /* JADX WARN: Code duplicated, block: B:518:0x09ab  */
    /* JADX WARN: Code duplicated, block: B:553:0x0a38  */
    /* JADX WARN: Code duplicated, block: B:615:0x0bc9  */
    /* JADX WARN: Code duplicated, block: B:674:0x07d7 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [d2.e0] */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [android.view.accessibility.AccessibilityNodeInfo] */
    /* JADX WARN: Type inference failed for: r3v124 */
    /* JADX WARN: Type inference failed for: r3v125, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v141, types: [c2.h0] */
    /* JADX WARN: Type inference failed for: r3v142 */
    /* JADX WARN: Type inference failed for: r3v143, types: [c2.h0] */
    /* JADX WARN: Type inference failed for: r3v237 */
    /* JADX WARN: Type inference failed for: r3v238 */
    /* JADX WARN: Type inference failed for: r3v239 */
    /* JADX WARN: Type inference failed for: r3v63, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [e4.e] */
    /* JADX WARN: Type inference failed for: r4v124, types: [mu.v] */
    /* JADX WARN: Type inference failed for: r4v125, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v126, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v13, types: [k2.c] */
    /* JADX WARN: Type inference failed for: r4v136 */
    /* JADX WARN: Type inference failed for: r4v14, types: [k2.c] */
    /* JADX WARN: Type inference failed for: r4v156 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r4v67 */
    /* JADX WARN: Type inference failed for: r5v1, types: [e4.e] */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v30, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v41, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v42, types: [java.util.ArrayList] */
    @Override // p111e4.C4181g
    /* JADX INFO: renamed from: b */
    public final C4179e mo11165b(int i11) throws Throwable {
        int i12;
        ?? r5;
        Throwable th2;
        C12940g0 c12940g0;
        C5616m c5616m;
        C5612i c5612i;
        C5612i c5612i2;
        C5609f c5609f;
        AccessibilityNodeInfo accessibilityNodeInfo;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        ?? r1;
        ?? r11;
        C5609f c5609f2;
        int i13;
        C5612i c5612i3;
        boolean z9;
        C3790r c3790r;
        boolean z11;
        boolean z12;
        ?? M3184t;
        C5612i c5612iM3180p;
        boolean zM14274b;
        Object obj;
        C5612i c5612iM3180p2;
        boolean z13;
        boolean z14;
        boolean zBooleanValue;
        ?? arrayList;
        ?? arrayList2;
        int i14;
        int i15;
        AbstractC0557q lifecycle;
        int i16 = this.f20293b;
        C3861b c3861b = this.f20294c;
        switch (i16) {
            case 0:
                ?? r12 = (C3739e0) c3861b;
                C3790r c3790r2 = r12.f19977a;
                C3762k viewTreeOwners = c3790r2.getViewTreeOwners();
                if (((viewTreeOwners == null || (lifecycle = viewTreeOwners.f20048a.getLifecycle()) == null) ? null : ((C0573y) lifecycle).f2218d) == EnumC0555p.DESTROYED) {
                    i12 = i11;
                    r5 = 0;
                } else {
                    AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
                    ?? c4179e = new C4179e(accessibilityNodeInfoObtain);
                    C3804u1 c3804u1 = (C3804u1) r12.m11066k().m22453d(i11);
                    if (c3804u1 == null) {
                        i12 = i11;
                        r5 = 0;
                    } else {
                        C5616m c5616m2 = c3804u1.f20287a;
                        if (i11 == -1) {
                            Object parentForAccessibility = c3790r2.getParentForAccessibility();
                            View view = parentForAccessibility instanceof View ? (View) parentForAccessibility : null;
                            c4179e.f21295b = -1;
                            accessibilityNodeInfoObtain.setParent(view);
                        } else {
                            C5616m c5616mM13133j = c5616m2.m13133j();
                            Integer numValueOf = c5616mM13133j != null ? Integer.valueOf(c5616mM13133j.f25628g) : null;
                            if (numValueOf == null) {
                                AbstractC12687ve.m22204c("semanticsNode " + i11 + " has null parent");
                                throw null;
                            }
                            int iIntValue = numValueOf.intValue();
                            if (iIntValue == c3790r2.getSemanticsOwner().m13139a().f25628g) {
                                iIntValue = -1;
                            }
                            c4179e.f21295b = iIntValue;
                            accessibilityNodeInfoObtain.setParent(c3790r2, iIntValue);
                        }
                        c4179e.f21296c = i11;
                        accessibilityNodeInfoObtain.setSource(c3790r2, i11);
                        accessibilityNodeInfoObtain.setBoundsInScreen(r12.m11057b(c3804u1));
                        C12940g0 c12940g1 = r12.f19993q;
                        c4179e.m11583f("android.view.View");
                        C5612i c5612i4 = c5616m2.f25625d;
                        C5612i c5612i5 = c5616m2.f25625d;
                        LinkedHashMap linkedHashMap = c5612i4.f25615a;
                        if (linkedHashMap.containsKey(C5619p.f25670w)) {
                            c4179e.m11583f("android.widget.EditText");
                        }
                        if (linkedHashMap.containsKey(C5619p.f25667t)) {
                            c4179e.m11583f("android.widget.TextView");
                        }
                        Object obj2 = linkedHashMap.get(C5619p.f25665r);
                        if (obj2 == null) {
                            obj2 = null;
                        }
                        C5609f c5609f3 = (C5609f) obj2;
                        if (c5609f3 != null) {
                            int i17 = c5609f3.f25586a;
                            th2 = null;
                            if (c5616m2.f25626e || C5616m.m13124h(c5616m2, 4).isEmpty()) {
                                if (i17 == 4) {
                                    c4179e.m11585h(c3790r2.getContext().getResources().getString(R.string.tab));
                                } else if (i17 == 2) {
                                    c4179e.m11585h(c3790r2.getContext().getResources().getString(R.string.switch_role));
                                } else {
                                    String strM11102t = AbstractC3763k0.m11102t(i17);
                                    if (i17 != 5 || c5616m2.m13136m() || c5612i4.f25616b) {
                                        c4179e.m11583f(strM11102t);
                                    }
                                }
                            }
                        } else {
                            th2 = null;
                        }
                        accessibilityNodeInfoObtain.setPackageName(c3790r2.getContext().getPackageName());
                        accessibilityNodeInfoObtain.setImportantForAccessibility(AbstractC3763k0.m11095m(c5616m2));
                        List listM13124h = C5616m.m13124h(c5616m2, 4);
                        int size = listM13124h.size();
                        int i18 = 0;
                        while (true) {
                            AccessibilityNodeInfo accessibilityNodeInfo3 = c4179e.f21294a;
                            if (i18 < size) {
                                C5616m c5616m3 = (C5616m) listM13124h.get(i18);
                                List list = listM13124h;
                                int i19 = i18;
                                if (r12.m11066k().m22451b(c5616m3.f25628g)) {
                                    if (c3790r2.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(c5616m3.f25624c) != null) {
                                        throw new ClassCastException();
                                    }
                                    int i21 = c5616m3.f25628g;
                                    if (i21 != -1) {
                                        accessibilityNodeInfo3.addChild(c3790r2, i21);
                                    }
                                }
                                i18 = i19 + 1;
                                listM13124h = list;
                            } else {
                                if (i11 == r12.f19987k) {
                                    accessibilityNodeInfo3.setAccessibilityFocused(true);
                                    c4179e.m11580b(C4176b.f21276g);
                                } else {
                                    accessibilityNodeInfo3.setAccessibilityFocused(false);
                                    c4179e.m11580b(C4176b.f21275f);
                                }
                                Object obj3 = c5612i5.f25615a.get(C5619p.f25670w);
                                if (obj3 == null) {
                                    obj3 = th2;
                                }
                                ?? r13 = (C6285c) obj3;
                                Object obj4 = c5612i5.f25615a.get(C5619p.f25667t);
                                if (obj4 == null) {
                                    obj4 = th2;
                                }
                                List list2 = (List) obj4;
                                Object obj5 = list2 != null ? (C6285c) AbstractC7332o.m15722J(list2) : th2;
                                if (r13 == 0) {
                                    r13 = obj5;
                                }
                                if (r13 != 0) {
                                    c3790r2.getFontFamilyResolver();
                                    InterfaceC10641b density = c3790r2.getDensity();
                                    C7238b c7238b = r12.f19970D;
                                    String str = r13.f27776a;
                                    List list3 = r13.f27779d;
                                    SpannableString spannableString = new SpannableString(str);
                                    List list4 = r13.f27777b;
                                    if (list4 != null) {
                                        int size2 = list4.size();
                                        int i22 = 0;
                                        while (i22 < size2) {
                                            int i23 = i22;
                                            C6283b c6283b = (C6283b) list4.get(i22);
                                            List list5 = list4;
                                            C6309w c6309w = (C6309w) c6283b.f27769a;
                                            int i24 = size2;
                                            int i25 = c6283b.f27770b;
                                            int i26 = c6283b.f27771c;
                                            C12940g0 c12940g2 = c12940g1;
                                            C5612i c5612i6 = c5612i4;
                                            C5612i c5612i7 = c5612i5;
                                            long jMo19279a = c6309w.f27886a.mo19279a();
                                            C5616m c5616m4 = c5616m2;
                                            long j11 = c6309w.f27887b;
                                            C7780k c7780k = c6309w.f27888c;
                                            C7778i c7778i = c6309w.f27889d;
                                            C10011l c10011l = c6309w.f27895j;
                                            C5609f c5609f4 = c5609f3;
                                            C8493b c8493b = c6309w.f27896k;
                                            C7238b c7238b2 = c7238b;
                                            AccessibilityNodeInfo accessibilityNodeInfo4 = accessibilityNodeInfo3;
                                            long j12 = c6309w.f27897l;
                                            C10007h c10007h = c6309w.f27898m;
                                            InterfaceC10010k interfaceC10010k = c6309w.f27886a;
                                            AccessibilityNodeInfo accessibilityNodeInfo5 = accessibilityNodeInfoObtain;
                                            AbstractC11794l8.m21100a(spannableString, (C7064p.m15307c(jMo19279a, interfaceC10010k.mo19279a()) ? interfaceC10010k : jMo19279a != 16 ? new C10002c(jMo19279a) : C10009j.f40945a).mo19279a(), i25, i26);
                                            SpannableString spannableString2 = spannableString;
                                            AbstractC11794l8.m21101b(spannableString2, j11, density, i25, i26);
                                            if (c7780k == null && c7778i == null) {
                                                i15 = 33;
                                            } else {
                                                C7780k c7780k2 = c7780k == null ? C7780k.f32541c : c7780k;
                                                int i27 = c7778i != null ? c7778i.f32538a : 0;
                                                boolean z15 = AbstractC6405j.m14279g(c7780k2.f32544a, C7780k.f32540b.f32544a) >= 0;
                                                boolean z16 = i27 == 1;
                                                if (z16 && z15) {
                                                    i14 = 3;
                                                } else if (z15) {
                                                    i14 = 1;
                                                } else {
                                                    i14 = z16 ? 2 : 0;
                                                }
                                                StyleSpan styleSpan = new StyleSpan(i14);
                                                i15 = 33;
                                                spannableString2.setSpan(styleSpan, i25, i26, 33);
                                            }
                                            if (c10007h != null) {
                                                int i28 = c10007h.f40943a;
                                                if ((i28 | 1) == i28) {
                                                    spannableString2.setSpan(new UnderlineSpan(), i25, i26, i15);
                                                }
                                                if ((i28 | 2) == i28) {
                                                    spannableString2.setSpan(new StrikethroughSpan(), i25, i26, i15);
                                                }
                                            }
                                            if (c10011l != null) {
                                                spannableString2.setSpan(new ScaleXSpan(c10011l.f40947a), i25, i26, i15);
                                            }
                                            if (c8493b != null) {
                                                spannableString2.setSpan(C9390a.f38698a.m18529a(c8493b), i25, i26, i15);
                                            }
                                            if (j12 != 16) {
                                                spannableString2.setSpan(new BackgroundColorSpan(AbstractC7044d0.m15280t(j12)), i25, i26, i15);
                                            }
                                            spannableString = spannableString2;
                                            i22 = i23 + 1;
                                            accessibilityNodeInfoObtain = accessibilityNodeInfo5;
                                            list4 = list5;
                                            size2 = i24;
                                            c12940g1 = c12940g2;
                                            c5612i4 = c5612i6;
                                            c5612i5 = c5612i7;
                                            c5616m2 = c5616m4;
                                            c5609f3 = c5609f4;
                                            accessibilityNodeInfo3 = accessibilityNodeInfo4;
                                            c7238b = c7238b2;
                                        }
                                    }
                                    c12940g0 = c12940g1;
                                    c5616m = c5616m2;
                                    c5612i = c5612i4;
                                    c5612i2 = c5612i5;
                                    c5609f = c5609f3;
                                    SpannableString spannableString3 = spannableString;
                                    C7238b c7238b3 = c7238b;
                                    accessibilityNodeInfo = accessibilityNodeInfo3;
                                    accessibilityNodeInfo2 = accessibilityNodeInfoObtain;
                                    int length = str.length();
                                    ?? arrayList3 = C7339v.f30921a;
                                    if (list3 != null) {
                                        arrayList = new ArrayList(list3.size());
                                        int size3 = list3.size();
                                        for (int i29 = 0; i29 < size3; i29++) {
                                            Object obj6 = list3.get(i29);
                                            C6283b c6283b2 = (C6283b) obj6;
                                            if ((c6283b2.f27769a instanceof C6292f0) && AbstractC6287d.m14131b(0, length, c6283b2.f27770b, c6283b2.f27771c)) {
                                                arrayList.add(obj6);
                                            }
                                        }
                                    } else {
                                        arrayList = arrayList3;
                                    }
                                    int size4 = arrayList.size();
                                    for (int i31 = 0; i31 < size4; i31++) {
                                        C6283b c6283b3 = (C6283b) arrayList.get(i31);
                                        C6292f0 c6292f0 = (C6292f0) c6283b3.f27769a;
                                        int i32 = c6283b3.f27770b;
                                        int i33 = c6283b3.f27771c;
                                        if (!(c6292f0 instanceof C6292f0)) {
                                            throw new C0436e0(7);
                                        }
                                        spannableString3.setSpan(new TtsSpan.VerbatimBuilder(c6292f0.f27789a).build(), i32, i33, 33);
                                    }
                                    int length2 = str.length();
                                    if (list3 != null) {
                                        arrayList2 = new ArrayList(list3.size());
                                        int size5 = list3.size();
                                        for (int i34 = 0; i34 < size5; i34++) {
                                            Object obj7 = list3.get(i34);
                                            C6283b c6283b4 = (C6283b) obj7;
                                            if ((c6283b4.f27769a instanceof C6290e0) && AbstractC6287d.m14131b(0, length2, c6283b4.f27770b, c6283b4.f27771c)) {
                                                arrayList2.add(obj7);
                                            }
                                        }
                                    } else {
                                        arrayList2 = arrayList3;
                                    }
                                    int i35 = 0;
                                    for (int size6 = arrayList2.size(); i35 < size6; size6 = size6) {
                                        C6283b c6283b5 = (C6283b) arrayList2.get(i35);
                                        C6290e0 c6290e0 = (C6290e0) c6283b5.f27769a;
                                        int i36 = c6283b5.f27770b;
                                        int i37 = c6283b5.f27771c;
                                        C7238b c7238b4 = c7238b3;
                                        WeakHashMap weakHashMap = (WeakHashMap) c7238b4.f30697b;
                                        Object uRLSpan = weakHashMap.get(c6290e0);
                                        if (uRLSpan == null) {
                                            uRLSpan = new URLSpan(c6290e0.f27786a);
                                            weakHashMap.put(c6290e0, uRLSpan);
                                        }
                                        spannableString3.setSpan((URLSpan) uRLSpan, i36, i37, 33);
                                        i35++;
                                        c7238b3 = c7238b4;
                                    }
                                    C7238b c7238b5 = c7238b3;
                                    int length3 = str.length();
                                    if (list3 != null) {
                                        arrayList3 = new ArrayList(list3.size());
                                        int size7 = list3.size();
                                        for (int i38 = 0; i38 < size7; i38++) {
                                            Object obj8 = list3.get(i38);
                                            C6283b c6283b6 = (C6283b) obj8;
                                            if ((c6283b6.f27769a instanceof AbstractC6294h) && AbstractC6287d.m14131b(0, length3, c6283b6.f27770b, c6283b6.f27771c)) {
                                                arrayList3.add(obj8);
                                            }
                                        }
                                    }
                                    int size8 = arrayList3.size();
                                    for (int i39 = 0; i39 < size8; i39++) {
                                        C6283b c6283b7 = (C6283b) arrayList3.get(i39);
                                        int i41 = c6283b7.f27770b;
                                        Object obj9 = c6283b7.f27769a;
                                        int i42 = c6283b7.f27771c;
                                        if (i41 != i42) {
                                            AbstractC6294h abstractC6294h = (AbstractC6294h) obj9;
                                            if (abstractC6294h instanceof C6293g) {
                                                AbstractC6405j.m14276d(obj9, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
                                                C6293g c6293g = (C6293g) obj9;
                                                C6283b c6283b8 = new C6283b(i41, i42, c6293g);
                                                WeakHashMap weakHashMap2 = (WeakHashMap) c7238b5.f30698c;
                                                Object uRLSpan2 = weakHashMap2.get(c6283b8);
                                                if (uRLSpan2 == null) {
                                                    uRLSpan2 = new URLSpan(c6293g.f27790a);
                                                    weakHashMap2.put(c6283b8, uRLSpan2);
                                                }
                                                spannableString3.setSpan((URLSpan) uRLSpan2, i41, i42, 33);
                                            } else {
                                                WeakHashMap weakHashMap3 = (WeakHashMap) c7238b5.f30699d;
                                                Object c8829f = weakHashMap3.get(c6283b7);
                                                if (c8829f == null) {
                                                    c8829f = new C8829f(abstractC6294h);
                                                    weakHashMap3.put(c6283b7, c8829f);
                                                }
                                                spannableString3.setSpan((ClickableSpan) c8829f, i41, i42, 33);
                                            }
                                        }
                                    }
                                    r1 = (SpannableString) C3739e0.m11042G(spannableString3);
                                } else {
                                    c12940g0 = c12940g1;
                                    c5616m = c5616m2;
                                    c5612i = c5612i4;
                                    c5612i2 = c5612i5;
                                    c5609f = c5609f3;
                                    accessibilityNodeInfo = accessibilityNodeInfo3;
                                    accessibilityNodeInfo2 = accessibilityNodeInfoObtain;
                                    r1 = th2;
                                }
                                c4179e.m11587j(r1);
                                C5622s c5622s = C5619p.f25644B;
                                if (linkedHashMap.containsKey(c5622s)) {
                                    accessibilityNodeInfo2.setContentInvalid(true);
                                    Object obj10 = linkedHashMap.get(c5622s);
                                    if (obj10 == null) {
                                        obj10 = th2;
                                    }
                                    AccessibilityNodeInfo accessibilityNodeInfo6 = accessibilityNodeInfo;
                                    accessibilityNodeInfo6.setError((CharSequence) obj10);
                                    r11 = accessibilityNodeInfo6;
                                } else {
                                    r11 = accessibilityNodeInfo;
                                }
                                C5616m c5616m5 = c5616m;
                                r11.setStateDescription(r12.m11067m(c5616m5));
                                r11.setCheckable(C3739e0.m11043l(c5616m5));
                                Object obj11 = linkedHashMap.get(C5619p.f25673z);
                                if (obj11 == null) {
                                    obj11 = th2;
                                }
                                EnumC5994a enumC5994a = (EnumC5994a) obj11;
                                if (enumC5994a != null) {
                                    if (enumC5994a == EnumC5994a.f26855On) {
                                        r11.setChecked(true);
                                    } else if (enumC5994a == EnumC5994a.Off) {
                                        r11.setChecked(false);
                                    }
                                }
                                Object obj12 = linkedHashMap.get(C5619p.f25672y);
                                if (obj12 == null) {
                                    obj12 = th2;
                                }
                                Boolean bool = (Boolean) obj12;
                                if (bool != null) {
                                    boolean zBooleanValue2 = bool.booleanValue();
                                    if (c5609f == null) {
                                        c5609f2 = c5609f;
                                        i13 = 4;
                                    } else {
                                        c5609f2 = c5609f;
                                        i13 = 4;
                                        if (c5609f2.f25586a == 4) {
                                            accessibilityNodeInfo2.setSelected(zBooleanValue2);
                                        }
                                    }
                                    r11.setChecked(zBooleanValue2);
                                } else {
                                    c5609f2 = c5609f;
                                    i13 = 4;
                                }
                                C5612i c5612i8 = c5612i;
                                if (!c5612i8.f25616b || C5616m.m13124h(c5616m5, i13).isEmpty()) {
                                    Object obj13 = linkedHashMap.get(C5619p.f25648a);
                                    if (obj13 == null) {
                                        obj13 = th2;
                                    }
                                    List list6 = (List) obj13;
                                    r11.setContentDescription(list6 != null ? (String) AbstractC7332o.m15722J(list6) : th2);
                                }
                                Object obj14 = linkedHashMap.get(C5619p.f25666s);
                                if (obj14 == null) {
                                    obj14 = th2;
                                }
                                String str2 = (String) obj14;
                                if (str2 != null) {
                                    C5616m c5616mM13133j2 = c5616m5;
                                    while (true) {
                                        if (c5616mM13133j2 != null) {
                                            C5612i c5612i9 = c5616mM13133j2.f25625d;
                                            C5622s c5622s2 = AbstractC5620q.f25674a;
                                            if (c5612i9.f25615a.containsKey(c5622s2)) {
                                                zBooleanValue = ((Boolean) c5612i9.m13121e(c5622s2)).booleanValue();
                                            } else {
                                                c5616mM13133j2 = c5616mM13133j2.m13133j();
                                            }
                                        } else {
                                            zBooleanValue = false;
                                        }
                                    }
                                    if (zBooleanValue) {
                                        accessibilityNodeInfo2.setViewIdResourceName(str2);
                                    }
                                }
                                C5622s c5622s3 = C5619p.f25648a;
                                Object obj15 = linkedHashMap.get(C5619p.f25655h);
                                if (obj15 == null) {
                                    obj15 = th2;
                                }
                                if (((Unit) obj15) != null) {
                                    r11.setHeading(true);
                                }
                                accessibilityNodeInfo2.setPassword(linkedHashMap.containsKey(C5619p.f25643A));
                                accessibilityNodeInfo2.setEditable(linkedHashMap.containsKey(C5619p.f25646D));
                                Object obj16 = linkedHashMap.get(C5619p.f25647E);
                                if (obj16 == null) {
                                    obj16 = th2;
                                }
                                Integer num = (Integer) obj16;
                                r11.setMaxTextLength(num != null ? num.intValue() : -1);
                                r11.setEnabled(AbstractC3763k0.m11088f(c5616m5));
                                C5622s c5622s4 = C5619p.f25658k;
                                r11.setFocusable(linkedHashMap.containsKey(c5622s4));
                                if (accessibilityNodeInfo2.isFocusable()) {
                                    r11.setFocused(((Boolean) c5612i8.m13121e(c5622s4)).booleanValue());
                                    if (accessibilityNodeInfo2.isFocused()) {
                                        c4179e.m11579a(2);
                                    } else {
                                        c4179e.m11579a(1);
                                    }
                                }
                                r11.setVisibleToUser(AbstractC3763k0.m11098p(c5616m5));
                                Object obj17 = linkedHashMap.get(C5619p.f25657j);
                                if (obj17 == null) {
                                    obj17 = th2;
                                }
                                if (obj17 != null) {
                                    throw new ClassCastException();
                                }
                                r11.setClickable(false);
                                Object obj18 = linkedHashMap.get(AbstractC5611h.f25590b);
                                if (obj18 == null) {
                                    obj18 = th2;
                                }
                                C5604a c5604a = (C5604a) obj18;
                                if (c5604a != null) {
                                    Object obj19 = linkedHashMap.get(C5619p.f25672y);
                                    if (obj19 == null) {
                                        obj19 = th2;
                                    }
                                    boolean zM14274b2 = AbstractC6405j.m14274b(obj19, Boolean.TRUE);
                                    if (c5609f2 != null && c5609f2.f25586a == 4) {
                                        z14 = true;
                                    } else if (c5609f2 != null && c5609f2.f25586a == 3) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    r11.setClickable(!z14 || (z14 && !zM14274b2));
                                    if (AbstractC3763k0.m11088f(c5616m5) && accessibilityNodeInfo2.isClickable()) {
                                        c4179e.m11580b(new C4176b(16, c5604a.f25576a));
                                    }
                                }
                                r11.setLongClickable(false);
                                Object obj20 = linkedHashMap.get(AbstractC5611h.f25591c);
                                if (obj20 == null) {
                                    obj20 = th2;
                                }
                                C5604a c5604a2 = (C5604a) obj20;
                                if (c5604a2 != null) {
                                    r11.setLongClickable(true);
                                    if (AbstractC3763k0.m11088f(c5616m5)) {
                                        c4179e.m11580b(new C4176b(32, c5604a2.f25576a));
                                    }
                                }
                                Object obj21 = linkedHashMap.get(AbstractC5611h.f25602n);
                                if (obj21 == null) {
                                    obj21 = th2;
                                }
                                C5604a c5604a3 = (C5604a) obj21;
                                if (c5604a3 != null) {
                                    c4179e.m11580b(new C4176b(16384, c5604a3.f25576a));
                                }
                                if (AbstractC3763k0.m11088f(c5616m5)) {
                                    Object obj22 = linkedHashMap.get(AbstractC5611h.f25597i);
                                    if (obj22 == null) {
                                        obj22 = th2;
                                    }
                                    C5604a c5604a4 = (C5604a) obj22;
                                    if (c5604a4 != null) {
                                        c4179e.m11580b(new C4176b(2097152, c5604a4.f25576a));
                                    }
                                    Object obj23 = linkedHashMap.get(AbstractC5611h.f25601m);
                                    if (obj23 == null) {
                                        obj23 = th2;
                                    }
                                    C5604a c5604a5 = (C5604a) obj23;
                                    if (c5604a5 != null) {
                                        c4179e.m11580b(new C4176b(android.R.id.accessibilityActionImeEnter, c5604a5.f25576a));
                                    }
                                    Object obj24 = linkedHashMap.get(AbstractC5611h.f25603o);
                                    if (obj24 == null) {
                                        obj24 = th2;
                                    }
                                    C5604a c5604a6 = (C5604a) obj24;
                                    if (c5604a6 != null) {
                                        c4179e.m11580b(new C4176b(SpenSettingSelectionInfo.FIND_TYPE_LINK, c5604a6.f25576a));
                                    }
                                    Object obj25 = linkedHashMap.get(AbstractC5611h.f25604p);
                                    if (obj25 == null) {
                                        obj25 = th2;
                                    }
                                    C5604a c5604a7 = (C5604a) obj25;
                                    if (c5604a7 != null && accessibilityNodeInfo2.isFocused()) {
                                        ClipDescription primaryClipDescription = c3790r2.getClipboardManager().f20039a.getPrimaryClipDescription();
                                        if (primaryClipDescription != null ? primaryClipDescription.hasMimeType("text/*") : false) {
                                            c4179e.m11580b(new C4176b(SpenSettingSelectionInfo.FIND_TYPE_VIDEO, c5604a7.f25576a));
                                        }
                                    }
                                }
                                String strM11044n = C3739e0.m11044n(c5616m5);
                                if (strM11044n == null || strM11044n.length() == 0) {
                                    c5612i3 = c5612i2;
                                } else {
                                    r11.setTextSelection(r12.m11065j(c5616m5), r12.m11064i(c5616m5));
                                    Object obj26 = linkedHashMap.get(AbstractC5611h.f25596h);
                                    if (obj26 == null) {
                                        obj26 = th2;
                                    }
                                    C5604a c5604a8 = (C5604a) obj26;
                                    c4179e.m11580b(new C4176b(SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH, (String) (c5604a8 != null ? c5604a8.f25576a : th2)));
                                    c4179e.m11579a(256);
                                    c4179e.m11579a(512);
                                    r11.setMovementGranularities(11);
                                    c5612i3 = c5612i2;
                                    Object obj27 = c5612i3.f25615a.get(C5619p.f25648a);
                                    if (obj27 == null) {
                                        obj27 = th2;
                                    }
                                    List list7 = (List) obj27;
                                    if (list7 == null || list7.isEmpty()) {
                                        if (c5612i3.f25615a.containsKey(AbstractC5611h.f25589a)) {
                                            if (c5612i3.f25615a.containsKey(C5619p.f25670w)) {
                                                Object obj28 = c5612i3.f25615a.get(c5622s4);
                                                if (obj28 == null) {
                                                    obj28 = th2;
                                                }
                                                if (AbstractC6405j.m14274b(obj28, Boolean.TRUE)) {
                                                    M3184t = c5616m5.f25624c.m3184t();
                                                    while (true) {
                                                        if (M3184t == 0) {
                                                            M3184t = th2;
                                                        } else {
                                                            c5612iM3180p2 = M3184t.m3180p();
                                                            if (c5612iM3180p2 == null) {
                                                            }
                                                            M3184t = M3184t.m3184t();
                                                        }
                                                    }
                                                    if (M3184t != 0) {
                                                        c5612iM3180p = M3184t.m3180p();
                                                        if (c5612iM3180p != null) {
                                                            obj = c5612iM3180p.f25615a.get(C5619p.f25658k);
                                                            if (obj == null) {
                                                                obj = th2;
                                                            }
                                                            zM14274b = AbstractC6405j.m14274b(obj, Boolean.TRUE);
                                                        } else {
                                                            zM14274b = false;
                                                        }
                                                        if (zM14274b) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                M3184t = c5616m5.f25624c.m3184t();
                                                while (true) {
                                                    if (M3184t == 0) {
                                                        M3184t = th2;
                                                    } else {
                                                        c5612iM3180p2 = M3184t.m3180p();
                                                        if (c5612iM3180p2 == null && c5612iM3180p2.f25616b) {
                                                            if (c5612iM3180p2.f25615a.containsKey(C5619p.f25670w)) {
                                                            }
                                                        }
                                                        M3184t = M3184t.m3184t();
                                                    }
                                                }
                                                if (M3184t != 0) {
                                                    c5612iM3180p = M3184t.m3180p();
                                                    if (c5612iM3180p != null) {
                                                        obj = c5612iM3180p.f25615a.get(C5619p.f25658k);
                                                        if (obj == null) {
                                                            obj = th2;
                                                        }
                                                        zM14274b = AbstractC6405j.m14274b(obj, Boolean.TRUE);
                                                    } else {
                                                        zM14274b = false;
                                                    }
                                                    z13 = zM14274b ? false : true;
                                                }
                                            }
                                            if (!z13) {
                                                r11.setMovementGranularities(r11.getMovementGranularities() | 20);
                                            }
                                        }
                                    }
                                }
                                ArrayList arrayList4 = new ArrayList();
                                arrayList4.add("androidx.compose.ui.semantics.id");
                                CharSequence charSequenceM11582e = c4179e.m11582e();
                                if (!(charSequenceM11582e == null || charSequenceM11582e.length() == 0)) {
                                    if (c5612i3.f25615a.containsKey(AbstractC5611h.f25589a)) {
                                        arrayList4.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                                    }
                                }
                                if (c5612i3.f25615a.containsKey(C5619p.f25666s)) {
                                    arrayList4.add("androidx.compose.ui.semantics.testTag");
                                }
                                r11.setAvailableExtraData(arrayList4);
                                Object obj29 = c5612i3.f25615a.get(C5619p.f25650c);
                                if (obj29 == null) {
                                    obj29 = th2;
                                }
                                C5608e c5608e = (C5608e) obj29;
                                if (c5608e != null) {
                                    float f11 = c5608e.f25584a;
                                    C5475d c5475d = c5608e.f25585b;
                                    C5622s c5622s5 = AbstractC5611h.f25595g;
                                    if (c5612i3.f25615a.containsKey(c5622s5)) {
                                        c4179e.m11583f("android.widget.SeekBar");
                                    } else {
                                        c4179e.m11583f("android.widget.ProgressBar");
                                    }
                                    if (c5608e != C5608e.f25583c) {
                                        r11.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, Float.valueOf(c5475d.f25220a).floatValue(), Float.valueOf(c5475d.f25221b).floatValue(), f11));
                                    }
                                    if (c5612i3.f25615a.containsKey(c5622s5) && AbstractC3763k0.m11088f(c5616m5)) {
                                        float fFloatValue = Float.valueOf(c5475d.f25221b).floatValue();
                                        float fFloatValue2 = Float.valueOf(c5475d.f25220a).floatValue();
                                        if (fFloatValue < fFloatValue2) {
                                            fFloatValue = fFloatValue2;
                                        }
                                        if (f11 < fFloatValue) {
                                            c4179e.m11580b(C4176b.f21277h);
                                        }
                                        float fFloatValue3 = Float.valueOf(c5475d.f25220a).floatValue();
                                        float fFloatValue4 = Float.valueOf(c5475d.f25221b).floatValue();
                                        if (fFloatValue3 > fFloatValue4) {
                                            fFloatValue3 = fFloatValue4;
                                        }
                                        if (f11 > fFloatValue3) {
                                            c4179e.m11580b(C4176b.f21278i);
                                        }
                                    }
                                }
                                AbstractC3806v.m11161a(c4179e, c5616m5);
                                Object obj30 = c5616m5.m13132i().f25615a.get(C5619p.f25653f);
                                if (obj30 == null) {
                                    obj30 = th2;
                                }
                                C5605b c5605b = (C5605b) obj30;
                                if (c5605b != null) {
                                    r11.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(c5605b.f25578a, c5605b.f25579b, false, 0));
                                } else {
                                    ArrayList arrayList5 = new ArrayList();
                                    Object obj31 = c5616m5.m13132i().f25615a.get(C5619p.f25652e);
                                    if (obj31 == null) {
                                        obj31 = th2;
                                    }
                                    if (obj31 != null) {
                                        List listM13124h2 = C5616m.m13124h(c5616m5, 4);
                                        int size9 = listM13124h2.size();
                                        for (int i43 = 0; i43 < size9; i43++) {
                                            C5616m c5616m6 = (C5616m) listM13124h2.get(i43);
                                            if (c5616m6.m13132i().f25615a.containsKey(C5619p.f25672y)) {
                                                arrayList5.add(c5616m6);
                                            }
                                        }
                                    }
                                    if (!arrayList5.isEmpty()) {
                                        boolean zM19372a = AbstractC10129g7.m19372a(arrayList5);
                                        r11.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(zM19372a ? 1 : arrayList5.size(), zM19372a ? arrayList5.size() : 1, false, 0));
                                    }
                                }
                                AbstractC10129g7.m19373b(c4179e, c5616m5);
                                C5610g c5610g = (C5610g) AbstractC11112ia.m20408a(c5616m5.m13134k(), C5619p.f25662o);
                                C5604a c5604a9 = (C5604a) AbstractC11112ia.m20408a(c5616m5.m13134k(), AbstractC5611h.f25592d);
                                if (c5610g != null && c5604a9 != null) {
                                    Object obj32 = c5616m5.m13132i().f25615a.get(C5619p.f25653f);
                                    if (obj32 == null) {
                                        obj32 = th2;
                                    }
                                    if (obj32 == null) {
                                        Object obj33 = c5616m5.m13132i().f25615a.get(C5619p.f25652e);
                                        if (obj33 == null) {
                                            obj33 = th2;
                                        }
                                        if (obj33 != null) {
                                            z12 = true;
                                        } else {
                                            z12 = false;
                                        }
                                    } else {
                                        z12 = true;
                                    }
                                    if (!z12) {
                                        c4179e.m11583f("android.widget.HorizontalScrollView");
                                    }
                                    if (((Number) c5610g.m13120a().invoke()).floatValue() > 0.0f) {
                                        c4179e.m11586i(true);
                                    }
                                    if (AbstractC3763k0.m11088f(c5616m5)) {
                                        if (C3739e0.m11047t(c5610g)) {
                                            c4179e.m11580b(C4176b.f21277h);
                                            c4179e.m11580b(!AbstractC3763k0.m11089g(c5616m5) ? C4176b.f21286q : C4176b.f21284o);
                                        }
                                        if (C3739e0.m11046s(c5610g)) {
                                            c4179e.m11580b(C4176b.f21278i);
                                            c4179e.m11580b(!AbstractC3763k0.m11089g(c5616m5) ? C4176b.f21284o : C4176b.f21286q);
                                        }
                                    }
                                }
                                C5610g c5610g2 = (C5610g) AbstractC11112ia.m20408a(c5616m5.m13134k(), C5619p.f25663p);
                                if (c5610g2 == null || c5604a9 == null) {
                                    z9 = true;
                                } else {
                                    Object obj34 = c5616m5.m13132i().f25615a.get(C5619p.f25653f);
                                    if (obj34 == null) {
                                        obj34 = th2;
                                    }
                                    if (obj34 == null) {
                                        Object obj35 = c5616m5.m13132i().f25615a.get(C5619p.f25652e);
                                        if (obj35 == null) {
                                            obj35 = th2;
                                        }
                                        if (obj35 != null) {
                                            z11 = true;
                                        } else {
                                            z11 = false;
                                        }
                                    } else {
                                        z11 = true;
                                    }
                                    if (!z11) {
                                        c4179e.m11583f("android.widget.ScrollView");
                                    }
                                    z9 = true;
                                    if (((Number) c5610g2.m13120a().invoke()).floatValue() > 0.0f) {
                                        c4179e.m11586i(true);
                                    }
                                    if (AbstractC3763k0.m11088f(c5616m5)) {
                                        if (C3739e0.m11047t(c5610g2)) {
                                            c4179e.m11580b(C4176b.f21277h);
                                            c4179e.m11580b(C4176b.f21285p);
                                        }
                                        if (C3739e0.m11046s(c5610g2)) {
                                            c4179e.m11580b(C4176b.f21278i);
                                            c4179e.m11580b(C4176b.f21283n);
                                        }
                                    }
                                }
                                AbstractC3809w.m11163a(c4179e, c5616m5);
                                r11.setPaneTitle((CharSequence) AbstractC11112ia.m20408a(c5616m5.m13134k(), C5619p.f25651d));
                                if (AbstractC3763k0.m11088f(c5616m5)) {
                                    C5604a c5604a10 = (C5604a) AbstractC11112ia.m20408a(c5616m5.m13134k(), AbstractC5611h.f25605q);
                                    if (c5604a10 != null) {
                                        c4179e.m11580b(new C4176b(SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN, c5604a10.f25576a));
                                    }
                                    C5604a c5604a11 = (C5604a) AbstractC11112ia.m20408a(c5616m5.m13134k(), AbstractC5611h.f25606r);
                                    if (c5604a11 != null) {
                                        c4179e.m11580b(new C4176b(SpenSettingSelectionInfo.FIND_TYPE_PLOT, c5604a11.f25576a));
                                    }
                                    C5604a c5604a12 = (C5604a) AbstractC11112ia.m20408a(c5616m5.m13134k(), AbstractC5611h.f25607s);
                                    if (c5604a12 != null) {
                                        c4179e.m11580b(new C4176b(SpenSettingSelectionInfo.FIND_TYPE_MATH, c5604a12.f25576a));
                                    }
                                    C5612i c5612iM13134k = c5616m5.m13134k();
                                    C5622s c5622s6 = AbstractC5611h.f25609u;
                                    if (c5612iM13134k.f25615a.containsKey(c5622s6)) {
                                        List list8 = (List) c5616m5.m13134k().m13121e(c5622s6);
                                        int size10 = list8.size();
                                        C12948o c12948o = C3739e0.f19966K;
                                        if (size10 >= c12948o.f47878b) {
                                            throw new IllegalStateException(AbstractC6317a.m14169m(new StringBuilder("Can't have more than "), c12948o.f47878b, " custom actions for one widget"));
                                        }
                                        C12940g0 c12940g3 = new C12940g0(0);
                                        C12954u c12954u = AbstractC12930b0.f47841a;
                                        C12954u c12954u2 = new C12954u();
                                        C12940g0 c12940g4 = c12940g0;
                                        i12 = i11;
                                        if (AbstractC0001a.m3a(c12940g4.f47862c, i12, c12940g4.f47860a) < 0) {
                                            z9 = false;
                                        }
                                        if (z9) {
                                            C12954u c12954u3 = (C12954u) c12940g4.m22438b(i12);
                                            int[] iArr = c12948o.f47877a;
                                            int i44 = c12948o.f47878b;
                                            int[] iArr2 = new int[16];
                                            int i45 = 0;
                                            int i46 = 0;
                                            while (i45 < i44) {
                                                int i47 = iArr[i45];
                                                int i48 = i45;
                                                int i49 = i46 + 1;
                                                int i51 = i44;
                                                if (iArr2.length < i49) {
                                                    int[] iArrCopyOf = Arrays.copyOf(iArr2, Math.max(i49, (iArr2.length * 3) / 2));
                                                    AbstractC6405j.m14277e(iArrCopyOf, "copyOf(...)");
                                                    iArr2 = iArrCopyOf;
                                                }
                                                iArr2[i46] = i47;
                                                i46 = i49;
                                                i45 = i48 + 1;
                                                i44 = i51;
                                            }
                                            ArrayList arrayList6 = new ArrayList();
                                            if (list8.size() > 0) {
                                                AbstractC2834b.m8509z(list8.get(0));
                                                AbstractC6405j.m14275c(c12954u3);
                                                throw th2;
                                            }
                                            if (arrayList6.size() > 0) {
                                                AbstractC2834b.m8509z(arrayList6.get(0));
                                                if (i46 <= 0) {
                                                    throw new IndexOutOfBoundsException("Index must be between 0 and size");
                                                }
                                                int i52 = iArr2[0];
                                                throw th2;
                                            }
                                        } else if (list8.size() > 0) {
                                            AbstractC2834b.m8509z(list8.get(0));
                                            c12948o.m22448b(0);
                                            throw th2;
                                        }
                                        r12.f19992p.m22439c(i12, c12940g3);
                                        c12940g4.m22439c(i12, c12954u2);
                                    } else {
                                        i12 = i11;
                                    }
                                } else {
                                    i12 = i11;
                                }
                                r11.setScreenReaderFocusable(r12.m11069p(c5616m5));
                                C12947n c12947n = r12.f20002z;
                                int iM22444c = c12947n.m22444c(i12);
                                int i53 = iM22444c >= 0 ? c12947n.f47873c[iM22444c] : -1;
                                if (i53 != -1) {
                                    AbstractC3763k0.m11100r(c3790r2.getAndroidViewsHandler$ui_release(), i53);
                                    c3790r = c3790r2;
                                    r11.setTraversalBefore(c3790r, i53);
                                    r12.m11056a(i12, c4179e, r12.f19968B, th2);
                                } else {
                                    c3790r = c3790r2;
                                }
                                C12947n c12947n2 = r12.f19967A;
                                int iM22444c2 = c12947n2.m22444c(i12);
                                int i54 = iM22444c2 >= 0 ? c12947n2.f47873c[iM22444c2] : -1;
                                if (i54 != -1) {
                                    AbstractC3763k0.m11100r(c3790r.getAndroidViewsHandler$ui_release(), i54);
                                }
                                r5 = c4179e;
                            }
                        }
                    }
                }
                if (r12.f19989m && i12 == r12.f19987k) {
                    r12.f19988l = r5;
                }
                return r5;
            default:
                return new C4179e(AccessibilityNodeInfo.obtain(((AbstractC5309a) c3861b).m12768i(i11).f21294a));
        }
    }

    @Override // p111e4.C4181g
    /* JADX INFO: renamed from: c */
    public final C4179e mo11166c(int i11) {
        switch (this.f20293b) {
            case 0:
                return mo11165b(((C3739e0) this.f20294c).f19987k);
            default:
                AbstractC5309a abstractC5309a = (AbstractC5309a) this.f20294c;
                int i12 = i11 == 2 ? abstractC5309a.f24627h : abstractC5309a.f24628i;
                if (i12 == Integer.MIN_VALUE) {
                    return null;
                }
                return mo11165b(i12);
        }
    }

    /* JADX WARN: Code duplicated, block: B:162:0x025d  */
    /* JADX WARN: Code duplicated, block: B:499:0x06e1  */
    /* JADX WARN: Code duplicated, block: B:504:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:511:0x070d  */
    /* JADX WARN: Code duplicated, block: B:513:0x0711  */
    /* JADX WARN: Code duplicated, block: B:515:0x0725  */
    /* JADX WARN: Code duplicated, block: B:517:0x0729  */
    /* JADX WARN: Code restructure failed: missing block: B:577:0x01fd, code lost:
    
        r1 = null;
     */
    @Override // p111e4.C4181g
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo11167d(int i11, int i12, Bundle bundle) {
        C5616m c5616m;
        boolean z9;
        int i13;
        AbstractC3726b abstractC3726b;
        int iM11065j;
        int i14;
        C6312z c6312zM11093k;
        Function0 function0;
        Function0 function1;
        Function0 function2;
        Function0 function3;
        C5604a c5604a;
        Function0 function4;
        C5604a c5604a2;
        Function0 function5;
        Function1 function6;
        Function0 function7;
        Function0 function8;
        Function0 function9;
        Function0 function10;
        Function0 function11;
        Function1 function12;
        C5604a c5604a3;
        long jM3219K0;
        Function2 function13;
        Function1 function14;
        Function0 function15;
        Function0 function16;
        Function0 function17;
        Function0 function18;
        Function0 function19;
        int i15;
        switch (this.f20293b) {
            case 0:
                C3739e0 c3739e0 = (C3739e0) this.f20294c;
                Float fValueOf = Float.valueOf(0.0f);
                C3790r c3790r = c3739e0.f19977a;
                C3804u1 c3804u1 = (C3804u1) c3739e0.m11066k().m22453d(i11);
                if (c3804u1 == null || (c5616m = c3804u1.f20287a) == null) {
                    return false;
                }
                int i16 = c5616m.f25628g;
                C5612i c5612i = c5616m.f25625d;
                LinkedHashMap linkedHashMap = c5612i.f25615a;
                boolean z11 = true;
                if (i12 == 64) {
                    z9 = true;
                    AccessibilityManager accessibilityManager = c3739e0.f19980d;
                    if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled() || (i13 = c3739e0.f19987k) == i11) {
                        return false;
                    }
                    if (i13 != Integer.MIN_VALUE) {
                        C3739e0.m11048y(c3739e0, i13, SpenSettingSelectionInfo.FIND_TYPE_LINK, null, 12);
                    }
                    c3739e0.f19987k = i11;
                    c3790r.invalidate();
                    C3739e0.m11048y(c3739e0, i11, SpenSettingSelectionInfo.FIND_TYPE_VIDEO, null, 12);
                } else if (i12 != 128) {
                    if (i12 != 256 && i12 != 512) {
                        if (i12 == 16384) {
                            Object obj = linkedHashMap.get(AbstractC5611h.f25602n);
                            C5604a c5604a4 = (C5604a) (obj == null ? null : obj);
                            if (c5604a4 == null || (function0 = (Function0) c5604a4.f25577b) == null) {
                                return false;
                            }
                            return ((Boolean) function0.invoke()).booleanValue();
                        }
                        if (i12 == 131072) {
                            boolean zM11053E = c3739e0.m11053E(c5616m, bundle != null ? bundle.getInt("ACTION_ARGUMENT_SELECTION_START_INT", -1) : -1, bundle != null ? bundle.getInt("ACTION_ARGUMENT_SELECTION_END_INT", -1) : -1, false);
                            if (zM11053E) {
                                C3739e0.m11048y(c3739e0, c3739e0.m11071u(i16), 0, null, 12);
                            }
                            return zM11053E;
                        }
                        if (!AbstractC3763k0.m11088f(c5616m)) {
                            return false;
                        }
                        if (i12 == 1) {
                            Object obj2 = linkedHashMap.get(AbstractC5611h.f25608t);
                            C5604a c5604a5 = (C5604a) (obj2 == null ? null : obj2);
                            if (c5604a5 == null || (function1 = (Function0) c5604a5.f25577b) == null) {
                                return false;
                            }
                            return ((Boolean) function1.invoke()).booleanValue();
                        }
                        if (i12 == 2) {
                            Object obj3 = linkedHashMap.get(C5619p.f25658k);
                            if (!AbstractC6405j.m14274b(obj3 == null ? null : obj3, Boolean.TRUE)) {
                                return false;
                            }
                            ((C0298a) c3790r.getFocusOwner()).m777a(8, false, true);
                            return true;
                        }
                        switch (i12) {
                            case 16:
                                Object obj4 = linkedHashMap.get(AbstractC5611h.f25590b);
                                if (obj4 == null) {
                                    obj4 = null;
                                }
                                C5604a c5604a6 = (C5604a) obj4;
                                Boolean bool = (c5604a6 == null || (function2 = (Function0) c5604a6.f25577b) == null) ? null : (Boolean) function2.invoke();
                                C3739e0.m11048y(c3739e0, i11, 1, null, 12);
                                if (bool != null) {
                                    return bool.booleanValue();
                                }
                                return false;
                            case 32:
                                Object obj5 = linkedHashMap.get(AbstractC5611h.f25591c);
                                C5604a c5604a7 = (C5604a) (obj5 == null ? null : obj5);
                                if (c5604a7 == null || (function3 = (Function0) c5604a7.f25577b) == null) {
                                    return false;
                                }
                                return ((Boolean) function3.invoke()).booleanValue();
                            case SpenSettingSelectionInfo.FIND_TYPE_WEB /* 4096 */:
                            case SpenSettingSelectionInfo.FIND_TYPE_PAINTING /* 8192 */:
                                break;
                            case SpenSettingSelectionInfo.FIND_TYPE_VIDEO /* 32768 */:
                                Object obj6 = linkedHashMap.get(AbstractC5611h.f25604p);
                                C5604a c5604a8 = (C5604a) (obj6 == null ? null : obj6);
                                if (c5604a8 == null || (function7 = (Function0) c5604a8.f25577b) == null) {
                                    return false;
                                }
                                return ((Boolean) function7.invoke()).booleanValue();
                            case SpenSettingSelectionInfo.FIND_TYPE_LINK /* 65536 */:
                                Object obj7 = linkedHashMap.get(AbstractC5611h.f25603o);
                                C5604a c5604a9 = (C5604a) (obj7 == null ? null : obj7);
                                if (c5604a9 == null || (function8 = (Function0) c5604a9.f25577b) == null) {
                                    return false;
                                }
                                return ((Boolean) function8.invoke()).booleanValue();
                            case SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN /* 262144 */:
                                Object obj8 = linkedHashMap.get(AbstractC5611h.f25605q);
                                C5604a c5604a10 = (C5604a) (obj8 == null ? null : obj8);
                                if (c5604a10 == null || (function9 = (Function0) c5604a10.f25577b) == null) {
                                    return false;
                                }
                                return ((Boolean) function9.invoke()).booleanValue();
                            case SpenSettingSelectionInfo.FIND_TYPE_PLOT /* 524288 */:
                                Object obj9 = linkedHashMap.get(AbstractC5611h.f25606r);
                                C5604a c5604a11 = (C5604a) (obj9 == null ? null : obj9);
                                if (c5604a11 == null || (function10 = (Function0) c5604a11.f25577b) == null) {
                                    return false;
                                }
                                return ((Boolean) function10.invoke()).booleanValue();
                            case SpenSettingSelectionInfo.FIND_TYPE_MATH /* 1048576 */:
                                Object obj10 = linkedHashMap.get(AbstractC5611h.f25607s);
                                C5604a c5604a12 = (C5604a) (obj10 == null ? null : obj10);
                                if (c5604a12 == null || (function11 = (Function0) c5604a12.f25577b) == null) {
                                    return false;
                                }
                                return ((Boolean) function11.invoke()).booleanValue();
                            case 2097152:
                                String string = bundle != null ? bundle.getString("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE") : null;
                                Object obj11 = linkedHashMap.get(AbstractC5611h.f25597i);
                                if (obj11 == null) {
                                    obj11 = null;
                                }
                                C5604a c5604a13 = (C5604a) obj11;
                                if (c5604a13 == null || (function12 = (Function1) c5604a13.f25577b) == null) {
                                    return false;
                                }
                                if (string == null) {
                                    string = "";
                                }
                                return ((Boolean) function12.invoke(new C6285c(string, null, null, null))).booleanValue();
                            case android.R.id.accessibilityActionShowOnScreen:
                                C5616m c5616mM13133j = c5616m.m13133j();
                                if (c5616mM13133j != null) {
                                    Object obj12 = c5616mM13133j.f25625d.f25615a.get(AbstractC5611h.f25592d);
                                    if (obj12 == null) {
                                        obj12 = null;
                                    }
                                    c5604a3 = (C5604a) obj12;
                                    while (c5616mM13133j != null && c5604a3 == null) {
                                        c5616mM13133j = c5616mM13133j.m13133j();
                                        if (c5616mM13133j != null) {
                                            Object obj13 = c5616mM13133j.f25625d.f25615a.get(AbstractC5611h.f25592d);
                                            if (obj13 == null) {
                                                obj13 = null;
                                            }
                                            c5604a3 = (C5604a) obj13;
                                        } else {
                                            c5604a3 = null;
                                        }
                                    }
                                    if (c5616mM13133j == null) {
                                        return false;
                                    }
                                    LinkedHashMap linkedHashMap2 = c5616mM13133j.f25625d.f25615a;
                                    C1433h0 c1433h0 = c5616mM13133j.f25624c;
                                    C6519d c6519dM60d = AbstractC0015b1.m60d((C1471u) c1433h0.f5763p2.f386c);
                                    InterfaceC0052r interfaceC0052rMo83G = ((C1471u) c1433h0.f5763p2.f386c).mo83G();
                                    C6519d c6519dM14533e = c6519dM60d.m14533e(interfaceC0052rMo83G != null ? ((AbstractC1440j1) interfaceC0052rMo83G).m3219K0(0L) : 0L);
                                    AbstractC1440j1 abstractC1440j1M13127c = c5616m.m13127c();
                                    if (abstractC1440j1M13127c == null) {
                                        jM3219K0 = 0;
                                    } else {
                                        if (!abstractC1440j1M13127c.mo3073B0().f22173Y) {
                                            abstractC1440j1M13127c = null;
                                        }
                                        if (abstractC1440j1M13127c != null) {
                                            jM3219K0 = abstractC1440j1M13127c.m3219K0(0L);
                                        } else {
                                            jM3219K0 = 0;
                                        }
                                    }
                                    AbstractC1440j1 abstractC1440j1M13127c2 = c5616m.m13127c();
                                    C6519d c6519dM20540a = AbstractC11266qd.m20540a(jM3219K0, AbstractC12396fa.m21910b(abstractC1440j1M13127c2 != null ? abstractC1440j1M13127c2.f106c : 0L));
                                    Object obj14 = linkedHashMap2.get(C5619p.f25662o);
                                    if (obj14 == null) {
                                        obj14 = null;
                                    }
                                    Object obj15 = linkedHashMap2.get(C5619p.f25663p);
                                    float f11 = c6519dM20540a.f28598a - c6519dM14533e.f28598a;
                                    float f12 = c6519dM20540a.f28600c - c6519dM14533e.f28600c;
                                    if (Math.signum(f11) != Math.signum(f12)) {
                                        f11 = 0.0f;
                                    } else if (Math.abs(f11) >= Math.abs(f12)) {
                                        f11 = f12;
                                    }
                                    if (AbstractC3763k0.m11089g(c5616m)) {
                                        f11 = -f11;
                                    }
                                    float f13 = c6519dM20540a.f28599b - c6519dM14533e.f28599b;
                                    float f14 = c6519dM20540a.f28601d - c6519dM14533e.f28601d;
                                    if (Math.signum(f13) != Math.signum(f14)) {
                                        f13 = 0.0f;
                                    } else if (Math.abs(f13) >= Math.abs(f14)) {
                                        f13 = f14;
                                    }
                                    if (c5604a3 == null || (function13 = (Function2) c5604a3.f25577b) == null) {
                                        return false;
                                    }
                                    return ((Boolean) function13.invoke(Float.valueOf(f11), Float.valueOf(f13))).booleanValue();
                                }
                                c5604a3 = null;
                                break;
                            case android.R.id.accessibilityActionSetProgress:
                                if (bundle == null || !bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                                    return false;
                                }
                                Object obj16 = linkedHashMap.get(AbstractC5611h.f25595g);
                                C5604a c5604a14 = (C5604a) (obj16 == null ? null : obj16);
                                if (c5604a14 == null || (function14 = (Function1) c5604a14.f25577b) == null) {
                                    return false;
                                }
                                return ((Boolean) function14.invoke(Float.valueOf(bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")))).booleanValue();
                            case android.R.id.accessibilityActionImeEnter:
                                Object obj17 = linkedHashMap.get(AbstractC5611h.f25601m);
                                C5604a c5604a15 = (C5604a) (obj17 == null ? null : obj17);
                                if (c5604a15 == null || (function15 = (Function0) c5604a15.f25577b) == null) {
                                    return false;
                                }
                                return ((Boolean) function15.invoke()).booleanValue();
                            default:
                                switch (i12) {
                                    case android.R.id.accessibilityActionScrollUp:
                                    case android.R.id.accessibilityActionScrollLeft:
                                    case android.R.id.accessibilityActionScrollDown:
                                    case android.R.id.accessibilityActionScrollRight:
                                        break;
                                    default:
                                        switch (i12) {
                                            case android.R.id.accessibilityActionPageUp:
                                                Object obj18 = linkedHashMap.get(AbstractC5611h.f25610v);
                                                C5604a c5604a16 = (C5604a) (obj18 == null ? null : obj18);
                                                if (c5604a16 == null || (function16 = (Function0) c5604a16.f25577b) == null) {
                                                    return false;
                                                }
                                                return ((Boolean) function16.invoke()).booleanValue();
                                            case android.R.id.accessibilityActionPageDown:
                                                Object obj19 = linkedHashMap.get(AbstractC5611h.f25612x);
                                                C5604a c5604a17 = (C5604a) (obj19 == null ? null : obj19);
                                                if (c5604a17 == null || (function17 = (Function0) c5604a17.f25577b) == null) {
                                                    return false;
                                                }
                                                return ((Boolean) function17.invoke()).booleanValue();
                                            case android.R.id.accessibilityActionPageLeft:
                                                Object obj20 = linkedHashMap.get(AbstractC5611h.f25611w);
                                                C5604a c5604a18 = (C5604a) (obj20 == null ? null : obj20);
                                                if (c5604a18 == null || (function18 = (Function0) c5604a18.f25577b) == null) {
                                                    return false;
                                                }
                                                return ((Boolean) function18.invoke()).booleanValue();
                                            case android.R.id.accessibilityActionPageRight:
                                                Object obj21 = linkedHashMap.get(AbstractC5611h.f25613y);
                                                C5604a c5604a19 = (C5604a) (obj21 == null ? null : obj21);
                                                if (c5604a19 == null || (function19 = (Function0) c5604a19.f25577b) == null) {
                                                    return false;
                                                }
                                                return ((Boolean) function19.invoke()).booleanValue();
                                            default:
                                                C12940g0 c12940g0 = (C12940g0) c3739e0.f19992p.m22438b(i11);
                                                if (c12940g0 == null || ((CharSequence) c12940g0.m22438b(i12)) == null) {
                                                    return false;
                                                }
                                                Object obj22 = linkedHashMap.get(AbstractC5611h.f25609u);
                                                List list = (List) (obj22 == null ? null : obj22);
                                                if (list == null || list.size() <= 0) {
                                                    return false;
                                                }
                                                list.get(0).getClass();
                                                throw new ClassCastException();
                                        }
                                }
                                break;
                        }
                        boolean z12 = i12 == 4096;
                        boolean z13 = i12 == 8192;
                        boolean z14 = i12 == 16908345;
                        boolean z15 = i12 == 16908347;
                        boolean z16 = i12 == 16908344;
                        boolean z17 = i12 == 16908346;
                        boolean z18 = z14 || z15 || z12 || z13;
                        if (!z16 && !z17 && !z12 && !z13) {
                            z11 = false;
                        }
                        if (z12 || z13) {
                            Object obj23 = linkedHashMap.get(C5619p.f25650c);
                            if (obj23 == null) {
                                obj23 = null;
                            }
                            C5608e c5608e = (C5608e) obj23;
                            Object obj24 = linkedHashMap.get(AbstractC5611h.f25595g);
                            if (obj24 == null) {
                                obj24 = null;
                            }
                            C5604a c5604a20 = (C5604a) obj24;
                            if (c5608e != null) {
                                C5475d c5475d = c5608e.f25585b;
                                if (c5604a20 != null) {
                                    float f15 = c5475d.f25221b;
                                    float f16 = c5475d.f25220a;
                                    float f17 = f15 < f16 ? f16 : f15;
                                    if (f16 <= f15) {
                                        f15 = f16;
                                    }
                                    float f18 = (f17 - f15) / 20;
                                    if (z13) {
                                        f18 = -f18;
                                    }
                                    Function1 function20 = (Function1) c5604a20.f25577b;
                                    if (function20 != null) {
                                        return ((Boolean) function20.invoke(Float.valueOf(c5608e.f25584a + f18))).booleanValue();
                                    }
                                    return false;
                                }
                            }
                        }
                        C6519d c6519dM60d2 = AbstractC0015b1.m60d((C1471u) c5616m.f25624c.f5763p2.f386c);
                        long jM20561a = AbstractC11304sd.m20561a(c6519dM60d2.m14531c(), c6519dM60d2.m14530b());
                        ArrayList arrayList = new ArrayList();
                        Object obj25 = linkedHashMap.get(AbstractC5611h.f25614z);
                        if (obj25 == null) {
                            obj25 = null;
                        }
                        C5604a c5604a21 = (C5604a) obj25;
                        Float f19 = (c5604a21 == null || (function6 = (Function1) c5604a21.f25577b) == null || !((Boolean) function6.invoke(arrayList)).booleanValue()) ? null : (Float) arrayList.get(0);
                        Object obj26 = linkedHashMap.get(AbstractC5611h.f25592d);
                        if (obj26 == null) {
                            obj26 = null;
                        }
                        C5604a c5604a22 = (C5604a) obj26;
                        if (c5604a22 == null) {
                            return false;
                        }
                        InterfaceC6856e interfaceC6856e = c5604a22.f25577b;
                        Object obj27 = linkedHashMap.get(C5619p.f25662o);
                        if (obj27 == null) {
                            obj27 = null;
                        }
                        C5610g c5610g = (C5610g) obj27;
                        if (c5610g != null && z18) {
                            float fFloatValue = f19 != null ? f19.floatValue() : C6521f.m14539d(jM20561a);
                            if (z14 || z13) {
                                fFloatValue = -fFloatValue;
                            }
                            if (AbstractC3763k0.m11089g(c5616m) && (z14 || z15)) {
                                fFloatValue = -fFloatValue;
                            }
                            if (C3739e0.m11045r(c5610g, fFloatValue)) {
                                C5622s c5622s = AbstractC5611h.f25611w;
                                if (!linkedHashMap.containsKey(c5622s) && !linkedHashMap.containsKey(AbstractC5611h.f25613y)) {
                                    Function2 function21 = (Function2) interfaceC6856e;
                                    if (function21 != null) {
                                        return ((Boolean) function21.invoke(Float.valueOf(fFloatValue), fValueOf)).booleanValue();
                                    }
                                    return false;
                                }
                                if (fFloatValue > 0.0f) {
                                    Object obj28 = linkedHashMap.get(AbstractC5611h.f25613y);
                                    c5604a2 = (C5604a) (obj28 == null ? null : obj28);
                                } else {
                                    Object obj29 = linkedHashMap.get(c5622s);
                                    c5604a2 = (C5604a) (obj29 == null ? null : obj29);
                                }
                                if (c5604a2 == null || (function5 = (Function0) c5604a2.f25577b) == null) {
                                    return false;
                                }
                                return ((Boolean) function5.invoke()).booleanValue();
                            }
                        }
                        Object obj30 = linkedHashMap.get(C5619p.f25663p);
                        if (obj30 == null) {
                            obj30 = null;
                        }
                        C5610g c5610g2 = (C5610g) obj30;
                        if (c5610g2 == null || !z11) {
                            return false;
                        }
                        float fFloatValue2 = f19 != null ? f19.floatValue() : C6521f.m14537b(jM20561a);
                        if (z16 || z13) {
                            fFloatValue2 = -fFloatValue2;
                        }
                        if (!C3739e0.m11045r(c5610g2, fFloatValue2)) {
                            return false;
                        }
                        C5622s c5622s2 = AbstractC5611h.f25610v;
                        if (!linkedHashMap.containsKey(c5622s2) && !linkedHashMap.containsKey(AbstractC5611h.f25612x)) {
                            Function2 function22 = (Function2) interfaceC6856e;
                            if (function22 != null) {
                                return ((Boolean) function22.invoke(fValueOf, Float.valueOf(fFloatValue2))).booleanValue();
                            }
                            return false;
                        }
                        if (fFloatValue2 > 0.0f) {
                            Object obj31 = linkedHashMap.get(AbstractC5611h.f25612x);
                            c5604a = (C5604a) (obj31 == null ? null : obj31);
                        } else {
                            Object obj32 = linkedHashMap.get(c5622s2);
                            c5604a = (C5604a) (obj32 == null ? null : obj32);
                        }
                        if (c5604a == null || (function4 = (Function0) c5604a.f25577b) == null) {
                            return false;
                        }
                        return ((Boolean) function4.invoke()).booleanValue();
                    }
                    if (bundle == null) {
                        return false;
                    }
                    int i17 = bundle.getInt("ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT");
                    boolean z19 = bundle.getBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN");
                    boolean z21 = i12 == 256;
                    Integer num = c3739e0.f19995s;
                    if (num == null || i16 != num.intValue()) {
                        c3739e0.f19994r = -1;
                        c3739e0.f19995s = Integer.valueOf(i16);
                    }
                    String strM11044n = C3739e0.m11044n(c5616m);
                    if (strM11044n == null || strM11044n.length() == 0) {
                        return false;
                    }
                    String strM11044n2 = C3739e0.m11044n(c5616m);
                    if (strM11044n2 == null || strM11044n2.length() == 0) {
                        abstractC3726b = null;
                    } else if (i17 == 1) {
                        Locale locale = c3790r.getContext().getResources().getConfiguration().locale;
                        if (C3730c.f19926f == null) {
                            C3730c c3730c = new C3730c(0);
                            c3730c.f19929e = BreakIterator.getCharacterInstance(locale);
                            C3730c.f19926f = c3730c;
                        }
                        C3730c c3730c2 = C3730c.f19926f;
                        AbstractC6405j.m14276d(c3730c2, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator");
                        c3730c2.m11038z(strM11044n2);
                        abstractC3726b = c3730c2;
                    } else if (i17 == 2) {
                        Locale locale2 = c3790r.getContext().getResources().getConfiguration().locale;
                        if (C3730c.f19927g == null) {
                            C3730c c3730c3 = new C3730c(1);
                            c3730c3.f19929e = BreakIterator.getWordInstance(locale2);
                            C3730c.f19927g = c3730c3;
                        }
                        C3730c c3730c4 = C3730c.f19927g;
                        AbstractC6405j.m14276d(c3730c4, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator");
                        c3730c4.m11038z(strM11044n2);
                        abstractC3726b = c3730c4;
                    } else if (i17 == 4) {
                        if (linkedHashMap.containsKey(AbstractC5611h.f25589a) || (c6312zM11093k = AbstractC3763k0.m11093k(c5612i)) == null) {
                            abstractC3726b = null;
                        } else if (i17 == 4) {
                            if (C3734d.f19953e == null) {
                                C3734d.f19953e = new C3734d(0);
                            }
                            C3734d c3734d = C3734d.f19953e;
                            AbstractC6405j.m14276d(c3734d, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator");
                            c3734d.f19914b = strM11044n2;
                            c3734d.f19956d = c6312zM11093k;
                            abstractC3726b = c3734d;
                        } else {
                            if (C3738e.f19961f == null) {
                                C3738e c3738e = new C3738e(0);
                                new Rect();
                                C3738e.f19961f = c3738e;
                            }
                            C3738e c3738e2 = C3738e.f19961f;
                            AbstractC6405j.m14276d(c3738e2, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator");
                            c3738e2.f19914b = strM11044n2;
                            c3738e2.f19964d = c6312zM11093k;
                            c3738e2.f19965e = c5616m;
                            abstractC3726b = c3738e2;
                        }
                    } else if (i17 == 8) {
                        if (C3742f.f20024d == null) {
                            C3742f.f20024d = new C3742f(0);
                        }
                        C3742f c3742f = C3742f.f20024d;
                        AbstractC6405j.m14276d(c3742f, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.ParagraphTextSegmentIterator");
                        c3742f.f19914b = strM11044n2;
                        abstractC3726b = c3742f;
                    } else if (i17 != 16) {
                        abstractC3726b = null;
                    } else if (linkedHashMap.containsKey(AbstractC5611h.f25589a)) {
                        abstractC3726b = null;
                    } else if (i17 == 4) {
                        if (C3734d.f19953e == null) {
                            C3734d.f19953e = new C3734d(0);
                        }
                        C3734d c3734d2 = C3734d.f19953e;
                        AbstractC6405j.m14276d(c3734d2, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator");
                        c3734d2.f19914b = strM11044n2;
                        c3734d2.f19956d = c6312zM11093k;
                        abstractC3726b = c3734d2;
                    } else {
                        if (C3738e.f19961f == null) {
                            C3738e c3738e3 = new C3738e(0);
                            new Rect();
                            C3738e.f19961f = c3738e3;
                        }
                        C3738e c3738e4 = C3738e.f19961f;
                        AbstractC6405j.m14276d(c3738e4, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator");
                        c3738e4.f19914b = strM11044n2;
                        c3738e4.f19964d = c6312zM11093k;
                        c3738e4.f19965e = c5616m;
                        abstractC3726b = c3738e4;
                    }
                    if (abstractC3726b == null) {
                        return false;
                    }
                    int iM11064i = c3739e0.m11064i(c5616m);
                    if (iM11064i == -1) {
                        iM11064i = z21 ? 0 : strM11044n.length();
                    }
                    int[] iArrMo11019j = z21 ? abstractC3726b.mo11019j(iM11064i) : abstractC3726b.mo11033x(iM11064i);
                    if (iArrMo11019j == null) {
                        return false;
                    }
                    int i18 = iArrMo11019j[0];
                    int i19 = iArrMo11019j[1];
                    if (z19 && !linkedHashMap.containsKey(C5619p.f25648a) && linkedHashMap.containsKey(C5619p.f25670w)) {
                        iM11065j = c3739e0.m11065j(c5616m);
                        if (iM11065j == -1) {
                            iM11065j = z21 ? i18 : i19;
                        }
                        i14 = z21 ? i19 : i18;
                    } else {
                        iM11065j = z21 ? i19 : i18;
                        i14 = iM11065j;
                    }
                    int i21 = z21 ? 256 : 512;
                    z9 = true;
                    c3739e0.f19999w = new C3818z(c5616m, i21, i17, i18, i19, SystemClock.uptimeMillis());
                    c3739e0.m11053E(c5616m, iM11065j, i14, true);
                } else {
                    z9 = true;
                    if (c3739e0.f19987k != i11) {
                        return false;
                    }
                    c3739e0.f19987k = Integer.MIN_VALUE;
                    c3739e0.f19988l = null;
                    c3790r.invalidate();
                    C3739e0.m11048y(c3739e0, i11, SpenSettingSelectionInfo.FIND_TYPE_LINK, null, 12);
                }
                return z9;
            default:
                AbstractC5309a abstractC5309a = (AbstractC5309a) this.f20294c;
                View view = abstractC5309a.f24625f;
                abstractC5309a.seslNotifyPerformAction(i11, i12, bundle);
                if (i11 == -1) {
                    return view.performAccessibilityAction(i12, bundle);
                }
                if (i12 == 1) {
                    return abstractC5309a.m12770m(i11);
                }
                if (i12 == 2) {
                    return abstractC5309a.m12762a(i11);
                }
                if (i12 == 64) {
                    AccessibilityManager accessibilityManager2 = abstractC5309a.f24624e;
                    if (accessibilityManager2.isEnabled() && accessibilityManager2.isTouchExplorationEnabled() && (i15 = abstractC5309a.f24627h) != i11) {
                        if (i15 != Integer.MIN_VALUE) {
                            abstractC5309a.f24627h = Integer.MIN_VALUE;
                            view.invalidate();
                            abstractC5309a.m12771n(i15, SpenSettingSelectionInfo.FIND_TYPE_LINK);
                        }
                        abstractC5309a.f24627h = i11;
                        view.invalidate();
                        abstractC5309a.m12771n(i11, SpenSettingSelectionInfo.FIND_TYPE_VIDEO);
                        return true;
                    }
                } else {
                    if (i12 != 128) {
                        return abstractC5309a.mo6178j(i11, i12);
                    }
                    if (abstractC5309a.f24627h == i11) {
                        abstractC5309a.f24627h = Integer.MIN_VALUE;
                        view.invalidate();
                        abstractC5309a.m12771n(i11, SpenSettingSelectionInfo.FIND_TYPE_LINK);
                        return true;
                    }
                }
                return false;
        }
    }
}
