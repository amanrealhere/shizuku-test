package p081d2;

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.text.Layout;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.fragment.app.C0436e0;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.sdk.scs.p071ai.text.TextConstants;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import f10.C4522a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import lu.InterfaceC6856e;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7336s;
import mu.C7339v;
import p005a4.C0091c;
import p010a9.C0179d;
import p015ak.RunnableC0272g;
import p040c0.C1275f;
import p042c2.AbstractC1440j1;
import p042c2.C1433h0;
import p080d1.C3705k;
import p083d4.C3861b;
import p106dy.C4061j;
import p111e4.C4179e;
import p111e4.C4181g;
import p200hv.C5475d;
import p208i2.AbstractC5611h;
import p208i2.C5604a;
import p208i2.C5608e;
import p208i2.C5609f;
import p208i2.C5610g;
import p208i2.C5612i;
import p208i2.C5616m;
import p208i2.C5619p;
import p208i2.C5622s;
import p231j2.EnumC5994a;
import p256k2.C6284b0;
import p256k2.C6285c;
import p256k2.C6296j;
import p256k2.C6312z;
import p274l1.C6518c;
import p274l1.C6519d;
import p275l2.C6544u;
import p306m8.C7238b;
import p474u9.AbstractC10177l0;
import p474u9.AbstractC10326z6;
import p522w9.AbstractC11247pd;
import p522w9.AbstractC11339uc;
import p522w9.AbstractC11346v1;
import p578y9.AbstractC12649tc;
import p578y9.AbstractC12687ve;
import p600z.AbstractC12942i;
import p600z.AbstractC12943j;
import p600z.AbstractC12944k;
import p600z.C12937f;
import p600z.C12940g0;
import p600z.C12947n;
import p600z.C12948o;
import p600z.C12949p;
import p600z.C12950q;

/* JADX INFO: renamed from: d2.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3739e0 extends C3861b {

    /* JADX INFO: renamed from: K */
    public static final C12948o f19966K;

    /* JADX INFO: renamed from: A */
    public final C12947n f19967A;

    /* JADX INFO: renamed from: B */
    public final String f19968B;

    /* JADX INFO: renamed from: C */
    public final String f19969C;

    /* JADX INFO: renamed from: D */
    public final C7238b f19970D;

    /* JADX INFO: renamed from: E */
    public final C12949p f19971E;

    /* JADX INFO: renamed from: F */
    public C3800t1 f19972F;

    /* JADX INFO: renamed from: G */
    public boolean f19973G;

    /* JADX INFO: renamed from: H */
    public final RunnableC0272g f19974H;

    /* JADX INFO: renamed from: I */
    public final ArrayList f19975I;

    /* JADX INFO: renamed from: J */
    public final C3731c0 f19976J;

    /* JADX INFO: renamed from: a */
    public final C3790r f19977a;

    /* JADX INFO: renamed from: b */
    public int f19978b = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: c */
    public final C3731c0 f19979c = new C3731c0(this, 0);

    /* JADX INFO: renamed from: d */
    public final AccessibilityManager f19980d;

    /* JADX INFO: renamed from: e */
    public long f19981e;

    /* JADX INFO: renamed from: f */
    public final AccessibilityManagerAccessibilityStateChangeListenerC3794s f19982f;

    /* JADX INFO: renamed from: g */
    public final AccessibilityManagerTouchExplorationStateChangeListenerC3798t f19983g;

    /* JADX INFO: renamed from: h */
    public List f19984h;

    /* JADX INFO: renamed from: i */
    public final Handler f19985i;

    /* JADX INFO: renamed from: j */
    public final C3812x f19986j;

    /* JADX INFO: renamed from: k */
    public int f19987k;

    /* JADX INFO: renamed from: l */
    public C4179e f19988l;

    /* JADX INFO: renamed from: m */
    public boolean f19989m;

    /* JADX INFO: renamed from: n */
    public final C12949p f19990n;

    /* JADX INFO: renamed from: o */
    public final C12949p f19991o;

    /* JADX INFO: renamed from: p */
    public final C12940g0 f19992p;

    /* JADX INFO: renamed from: q */
    public final C12940g0 f19993q;

    /* JADX INFO: renamed from: r */
    public int f19994r;

    /* JADX INFO: renamed from: s */
    public Integer f19995s;

    /* JADX INFO: renamed from: t */
    public final C12937f f19996t;

    /* JADX INFO: renamed from: u */
    public final C4061j f19997u;

    /* JADX INFO: renamed from: v */
    public boolean f19998v;

    /* JADX INFO: renamed from: w */
    public C3818z f19999w;

    /* JADX INFO: renamed from: x */
    public C12949p f20000x;

    /* JADX INFO: renamed from: y */
    public final C12950q f20001y;

    /* JADX INFO: renamed from: z */
    public final C12947n f20002z;

    static {
        int[] iArr = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
        int i11 = AbstractC12942i.f47864a;
        C12948o c12948o = new C12948o(32);
        int i12 = c12948o.f47878b;
        if (i12 < 0) {
            throw new IndexOutOfBoundsException("");
        }
        int i13 = i12 + 32;
        int[] iArr2 = c12948o.f47877a;
        if (iArr2.length < i13) {
            int[] iArrCopyOf = Arrays.copyOf(iArr2, Math.max(i13, (iArr2.length * 3) / 2));
            AbstractC6405j.m14277e(iArrCopyOf, "copyOf(...)");
            c12948o.f47877a = iArrCopyOf;
        }
        int[] iArr3 = c12948o.f47877a;
        int i14 = c12948o.f47878b;
        if (i12 != i14) {
            AbstractC7329l.m15692i(i13, i12, iArr3, iArr3, i14);
        }
        AbstractC7329l.m15696m(i12, 0, iArr, iArr3, 12);
        c12948o.f47878b += 32;
        f19966K = c12948o;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [d2.s] */
    public C3739e0(C3790r c3790r) {
        this.f19977a = c3790r;
        Object systemService = c3790r.getContext().getSystemService("accessibility");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        this.f19980d = accessibilityManager;
        this.f19981e = 100L;
        this.f19982f = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: d2.s
            @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
            public final void onAccessibilityStateChanged(boolean z9) {
                C3739e0 c3739e0 = this.f20252a;
                c3739e0.f19984h = z9 ? c3739e0.f19980d.getEnabledAccessibilityServiceList(-1) : C7339v.f30921a;
            }
        };
        this.f19983g = new AccessibilityManagerTouchExplorationStateChangeListenerC3798t(0, this);
        this.f19984h = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        this.f19985i = new Handler(Looper.getMainLooper());
        this.f19986j = new C3812x(this, 0);
        this.f19987k = Integer.MIN_VALUE;
        this.f19990n = new C12949p();
        this.f19991o = new C12949p();
        this.f19992p = new C12940g0(0);
        this.f19993q = new C12940g0(0);
        this.f19994r = -1;
        this.f19996t = new C12937f(null);
        this.f19997u = AbstractC10326z6.m19579a(1, 6, null);
        this.f19998v = true;
        C12949p c12949p = AbstractC12943j.f47865a;
        AbstractC6405j.m14276d(c12949p, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f20000x = c12949p;
        this.f20001y = new C12950q();
        this.f20002z = new C12947n();
        this.f19967A = new C12947n();
        this.f19968B = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.f19969C = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.f19970D = new C7238b(16);
        this.f19971E = new C12949p();
        C5616m c5616mM13139a = c3790r.getSemanticsOwner().m13139a();
        AbstractC6405j.m14276d(c12949p, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f19972F = new C3800t1(c5616mM13139a, c12949p);
        c3790r.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC3802u(0, this));
        this.f19974H = new RunnableC0272g(18, this);
        this.f19975I = new ArrayList();
        this.f19976J = new C3731c0(this, 1);
    }

    /* JADX INFO: renamed from: G */
    public static CharSequence m11042G(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            int length = charSequence.length();
            int i11 = TextConstants.MAX_INPUT_LENGTH;
            if (length > 100000) {
                if (Character.isHighSurrogate(charSequence.charAt(EnumC1814f0.EDITION_99999_TEST_ONLY_VALUE)) && Character.isLowSurrogate(charSequence.charAt(TextConstants.MAX_INPUT_LENGTH))) {
                    i11 = 99999;
                }
                CharSequence charSequenceSubSequence = charSequence.subSequence(0, i11);
                AbstractC6405j.m14276d(charSequenceSubSequence, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize");
                return charSequenceSubSequence;
            }
        }
        return charSequence;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m11043l(C5616m c5616m) {
        Object obj = c5616m.f25625d.f25615a.get(C5619p.f25673z);
        if (obj == null) {
            obj = null;
        }
        EnumC5994a enumC5994a = (EnumC5994a) obj;
        LinkedHashMap linkedHashMap = c5616m.f25625d.f25615a;
        Object obj2 = linkedHashMap.get(C5619p.f25665r);
        if (obj2 == null) {
            obj2 = null;
        }
        C5609f c5609f = (C5609f) obj2;
        boolean z9 = enumC5994a != null;
        Object obj3 = linkedHashMap.get(C5619p.f25672y);
        if (((Boolean) (obj3 != null ? obj3 : null)) == null || (c5609f != null && c5609f.f25586a == 4)) {
            return z9;
        }
        return true;
    }

    /* JADX INFO: renamed from: n */
    public static String m11044n(C5616m c5616m) {
        C6285c c6285c;
        if (c5616m != null) {
            C5612i c5612i = c5616m.f25625d;
            LinkedHashMap linkedHashMap = c5612i.f25615a;
            C5622s c5622s = C5619p.f25648a;
            if (linkedHashMap.containsKey(c5622s)) {
                return AbstractC12649tc.m22168a(",", (List) c5612i.m13121e(c5622s));
            }
            C5622s c5622s2 = C5619p.f25670w;
            if (linkedHashMap.containsKey(c5622s2)) {
                Object obj = linkedHashMap.get(c5622s2);
                if (obj == null) {
                    obj = null;
                }
                C6285c c6285c2 = (C6285c) obj;
                if (c6285c2 != null) {
                    return c6285c2.f27776a;
                }
            } else {
                Object obj2 = linkedHashMap.get(C5619p.f25667t);
                if (obj2 == null) {
                    obj2 = null;
                }
                List list = (List) obj2;
                if (list != null && (c6285c = (C6285c) AbstractC7332o.m15722J(list)) != null) {
                    return c6285c.f27776a;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    /* JADX WARN: Type inference failed for: r3v2, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    /* JADX INFO: renamed from: r */
    public static final boolean m11045r(C5610g c5610g, float f11) {
        ?? r1 = c5610g.f25587a;
        if (f11 >= 0.0f || ((Number) r1.invoke()).floatValue() <= 0.0f) {
            return f11 > 0.0f && ((Number) r1.invoke()).floatValue() < ((Number) c5610g.f25588b.invoke()).floatValue();
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    /* JADX WARN: Type inference failed for: r3v1, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    /* JADX INFO: renamed from: s */
    public static final boolean m11046s(C5610g c5610g) {
        ?? r1 = c5610g.f25587a;
        if (((Number) r1.invoke()).floatValue() > 0.0f) {
            return true;
        }
        ((Number) r1.invoke()).floatValue();
        ((Number) c5610g.f25588b.invoke()).floatValue();
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    /* JADX INFO: renamed from: t */
    public static final boolean m11047t(C5610g c5610g) {
        ?? r1 = c5610g.f25587a;
        if (((Number) r1.invoke()).floatValue() < ((Number) c5610g.f25588b.invoke()).floatValue()) {
            return true;
        }
        ((Number) r1.invoke()).floatValue();
        return false;
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m11048y(C3739e0 c3739e0, int i11, int i12, Integer num, int i13) {
        if ((i13 & 4) != 0) {
            num = null;
        }
        c3739e0.m11074x(i11, i12, num, null);
    }

    /* JADX INFO: renamed from: A */
    public final void m11049A(int i11) {
        C3818z c3818z = this.f19999w;
        if (c3818z != null) {
            C5616m c5616m = c3818z.f20303a;
            if (i11 != c5616m.f25628g) {
                return;
            }
            if (SystemClock.uptimeMillis() - c3818z.f20308f <= 1000) {
                AccessibilityEvent accessibilityEventM11061f = m11061f(m11071u(c5616m.f25628g), SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH);
                accessibilityEventM11061f.setFromIndex(c3818z.f20306d);
                accessibilityEventM11061f.setToIndex(c3818z.f20307e);
                accessibilityEventM11061f.setAction(c3818z.f20304b);
                accessibilityEventM11061f.setMovementGranularity(c3818z.f20305c);
                accessibilityEventM11061f.getText().add(m11044n(c5616m));
                m11073w(accessibilityEventM11061f);
            }
        }
        this.f19999w = null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x020e  */
    /* JADX WARN: Code duplicated, block: B:101:0x021c  */
    /* JADX WARN: Code duplicated, block: B:102:0x0231  */
    /* JADX WARN: Code duplicated, block: B:105:0x0254  */
    /* JADX WARN: Code duplicated, block: B:109:0x026b  */
    /* JADX WARN: Code duplicated, block: B:111:0x0271  */
    /* JADX WARN: Code duplicated, block: B:115:0x0278  */
    /* JADX WARN: Code duplicated, block: B:118:0x0280  */
    /* JADX WARN: Code duplicated, block: B:122:0x0287  */
    /* JADX WARN: Code duplicated, block: B:125:0x029b  */
    /* JADX WARN: Code duplicated, block: B:126:0x029d  */
    /* JADX WARN: Code duplicated, block: B:130:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:133:0x02b2 A[LOOP:4: B:128:0x02a1->B:133:0x02b2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:138:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:141:0x02d4 A[LOOP:5: B:136:0x02bc->B:141:0x02d4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:145:0x02f3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:148:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:150:0x02fe A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:153:0x0305  */
    /* JADX WARN: Code duplicated, block: B:155:0x0309 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:158:0x032e  */
    /* JADX WARN: Code duplicated, block: B:161:0x034d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:162:0x034f  */
    /* JADX WARN: Code duplicated, block: B:163:0x036c  */
    /* JADX WARN: Code duplicated, block: B:164:0x0382  */
    /* JADX WARN: Code duplicated, block: B:168:0x0397  */
    /* JADX WARN: Code duplicated, block: B:171:0x039d  */
    /* JADX WARN: Code duplicated, block: B:176:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:178:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:179:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:183:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:186:0x0407 A[LOOP:3: B:182:0x03f4->B:186:0x0407, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:190:0x0415  */
    /* JADX WARN: Code duplicated, block: B:193:0x0423  */
    /* JADX WARN: Code duplicated, block: B:197:0x0433  */
    /* JADX WARN: Code duplicated, block: B:198:0x0446  */
    /* JADX WARN: Code duplicated, block: B:202:0x045f  */
    /* JADX WARN: Code duplicated, block: B:203:0x046d  */
    /* JADX WARN: Code duplicated, block: B:205:0x047a  */
    /* JADX WARN: Code duplicated, block: B:207:0x0482  */
    /* JADX WARN: Code duplicated, block: B:209:0x048e  */
    /* JADX WARN: Code duplicated, block: B:214:0x049f  */
    /* JADX WARN: Code duplicated, block: B:216:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:218:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:222:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:228:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:233:0x050c  */
    /* JADX WARN: Code duplicated, block: B:235:0x0523  */
    /* JADX WARN: Code duplicated, block: B:238:0x0528  */
    /* JADX WARN: Code duplicated, block: B:241:0x052d  */
    /* JADX WARN: Code duplicated, block: B:244:0x053c  */
    /* JADX WARN: Code duplicated, block: B:251:0x0549  */
    /* JADX WARN: Code duplicated, block: B:254:0x054e  */
    /* JADX WARN: Code duplicated, block: B:269:0x059f  */
    /* JADX WARN: Code duplicated, block: B:279:0x04db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:280:0x04cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:288:0x04f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:289:0x0391 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:290:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:291:0x011e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:292:0x03ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:0x0147 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:294:0x0166 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:295:0x0185 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:296:0x044e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:297:0x0503 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:298:0x0494 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:299:0x04bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:300:0x023d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:301:0x0263 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:305:0x040a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:306:0x0400 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:307:0x02b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:308:0x02bb A[EDGE_INSN: B:308:0x02bb->B:135:0x02bb BREAK  A[LOOP:4: B:128:0x02a1->B:133:0x02b2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:309:0x02d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:310:0x02d9 A[EDGE_INSN: B:310:0x02d9->B:143:0x02d9 BREAK  A[LOOP:5: B:136:0x02bc->B:141:0x02d4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:49:0x0110  */
    /* JADX WARN: Code duplicated, block: B:53:0x012f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0135  */
    /* JADX WARN: Code duplicated, block: B:56:0x013d  */
    /* JADX WARN: Code duplicated, block: B:57:0x013f  */
    /* JADX WARN: Code duplicated, block: B:60:0x015a  */
    /* JADX WARN: Code duplicated, block: B:63:0x017a  */
    /* JADX WARN: Code duplicated, block: B:67:0x018d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0193  */
    /* JADX WARN: Code duplicated, block: B:71:0x0195  */
    /* JADX WARN: Code duplicated, block: B:75:0x019c  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:85:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:86:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:89:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:93:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:95:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:97:0x01fd  */
    /* JADX INFO: renamed from: B */
    public final void m11050B(C12949p c12949p) {
        Integer num;
        ArrayList arrayList;
        int[] iArr;
        long[] jArr;
        int i11;
        int i12;
        Integer num2;
        Integer num3;
        ArrayList arrayList2;
        int[] iArr2;
        long[] jArr2;
        int i13;
        int i14;
        int i15;
        Integer num4;
        C3796s1 c3796s1;
        boolean z9;
        C5622s c5622s;
        C5622s c5622s2;
        String str;
        boolean zM14274b;
        ArrayList arrayList3;
        C5622s c5622s3;
        Object obj;
        C5609f c5609f;
        boolean z11;
        C5616m c5616m;
        Object obj2;
        AccessibilityEvent accessibilityEventM11061f;
        Object obj3;
        List list;
        String strM22168a;
        Object obj4;
        List list2;
        String strM22168a2;
        int i16;
        C5622s c5622s4;
        String str2;
        Object obj5;
        C6285c c6285c;
        Object obj6;
        CharSequence charSequence;
        CharSequence charSequenceM11042G;
        int length;
        int length2;
        Integer num5;
        int i17;
        int i18;
        int i19;
        int i21;
        int i22;
        int i23;
        boolean zContainsKey;
        boolean z12;
        boolean z13;
        AccessibilityEvent accessibilityEventM11062g;
        C5622s c5622s5;
        Object obj7;
        C6285c c6285c2;
        String str3;
        boolean zM14274b2;
        int size;
        int i24;
        C3796s1 c3796s2;
        Object obj8;
        Object obj9;
        Object value;
        int i25;
        C5622s c5622s6;
        C5604a c5604a;
        Object obj10;
        boolean z14;
        String str4;
        C5604a c5604a2;
        InterfaceC6856e interfaceC6856e;
        List list3;
        Object obj11;
        List list4;
        LinkedHashSet linkedHashSet;
        LinkedHashSet linkedHashSet2;
        Object value2;
        Object obj12;
        C12949p c12949p2 = c12949p;
        Integer num6 = 64;
        ArrayList arrayList4 = this.f19975I;
        ArrayList arrayList5 = new ArrayList(arrayList4);
        arrayList4.clear();
        int[] iArr3 = c12949p2.f47880b;
        long[] jArr3 = c12949p2.f47879a;
        int i26 = 2;
        int length3 = jArr3.length - 2;
        int i27 = 0;
        Integer num7 = 0;
        if (length3 < 0) {
            return;
        }
        int i28 = 0;
        while (true) {
            long j11 = jArr3[i28];
            int i29 = i26;
            int i31 = length3;
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i32 = 8;
                int i33 = 8 - ((~(i28 - i31)) >>> 31);
                long j12 = j11;
                int i34 = i27;
                while (i34 < i33) {
                    if ((j12 & 255) < 128) {
                        int i35 = iArr3[(i28 << 3) + i34];
                        C3800t1 c3800t1 = (C3800t1) this.f19971E.m22453d(i35);
                        if (c3800t1 == null) {
                            i34 = i34;
                            num3 = num6;
                            arrayList2 = arrayList5;
                            iArr2 = iArr3;
                            jArr2 = jArr3;
                            i13 = i32;
                            i14 = i27;
                            i15 = i28;
                            num4 = num7;
                        } else {
                            C5612i c5612i = c3800t1.f20279a;
                            LinkedHashMap linkedHashMap = c5612i.f25615a;
                            C3804u1 c3804u1 = (C3804u1) c12949p2.m22453d(i35);
                            C5616m c5616m2 = c3804u1 != null ? c3804u1.f20287a : null;
                            if (c5616m2 == null) {
                                AbstractC12687ve.m22204c("no value for specified key");
                                throw null;
                            }
                            C1433h0 c1433h0 = c5616m2.f25624c;
                            C5612i c5612i2 = c5616m2.f25625d;
                            iArr2 = iArr3;
                            int i36 = c5616m2.f25628g;
                            jArr2 = jArr3;
                            LinkedHashMap linkedHashMap2 = c5612i2.f25615a;
                            Iterator it = c5612i2.iterator();
                            boolean z15 = false;
                            while (true) {
                                i34 = i34;
                                if (!it.hasNext()) {
                                    C5612i c5612i3 = c5612i;
                                    num3 = num6;
                                    arrayList2 = arrayList5;
                                    C5616m c5616m3 = c5616m2;
                                    i15 = i28;
                                    num4 = num7;
                                    int i37 = i35;
                                    i14 = 0;
                                    if (!z15) {
                                        Iterator it2 = c5612i3.iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                z15 = false;
                                                break;
                                            }
                                            if (!c5616m3.m13132i().f25615a.containsKey((C5622s) ((Map.Entry) it2.next()).getKey())) {
                                                z15 = true;
                                                break;
                                            }
                                        }
                                    }
                                    if (!z15) {
                                        i13 = 8;
                                        break;
                                    } else {
                                        i13 = 8;
                                        m11048y(this, m11071u(i37), SpenSettingSelectionInfo.FIND_TYPE_TABLE, num4, 8);
                                        break;
                                    }
                                }
                                Map.Entry entry = (Map.Entry) it.next();
                                Object key = entry.getKey();
                                c5612i = c5612i;
                                C5622s c5622s7 = C5619p.f25662o;
                                if (AbstractC6405j.m14274b(key, c5622s7)) {
                                    i28 = i28;
                                } else {
                                    i28 = i28;
                                    if (!AbstractC6405j.m14274b(entry.getKey(), C5619p.f25663p)) {
                                        z9 = false;
                                    }
                                    if (z9) {
                                        c5622s = (C5622s) entry.getKey();
                                        c5622s2 = C5619p.f25651d;
                                        if (AbstractC6405j.m14274b(c5622s, c5622s2)) {
                                            Object value3 = entry.getValue();
                                            AbstractC6405j.m14276d(value3, "null cannot be cast to non-null type kotlin.String");
                                            str = (String) value3;
                                            if (linkedHashMap.containsKey(c5622s2)) {
                                                m11075z(i35, 8, str);
                                            }
                                        } else {
                                            if (AbstractC6405j.m14274b(c5622s, C5619p.f25649b)) {
                                                zM14274b = true;
                                            } else {
                                                zM14274b = AbstractC6405j.m14274b(c5622s, C5619p.f25673z);
                                            }
                                            if (zM14274b) {
                                                m11048y(this, m11071u(i35), SpenSettingSelectionInfo.FIND_TYPE_TABLE, num6, 8);
                                                m11048y(this, m11071u(i35), SpenSettingSelectionInfo.FIND_TYPE_TABLE, num7, 8);
                                            } else {
                                                arrayList3 = arrayList5;
                                                if (AbstractC6405j.m14274b(c5622s, C5619p.f25650c)) {
                                                    m11048y(this, m11071u(i35), SpenSettingSelectionInfo.FIND_TYPE_TABLE, num6, 8);
                                                    m11048y(this, m11071u(i35), SpenSettingSelectionInfo.FIND_TYPE_TABLE, num7, 8);
                                                    c5616m = c5616m2;
                                                    i16 = i35;
                                                    linkedHashMap = linkedHashMap;
                                                    i35 = i16;
                                                    linkedHashMap = linkedHashMap;
                                                    num7 = num7;
                                                    c5616m2 = c5616m;
                                                    arrayList5 = arrayList3;
                                                    num6 = num6;
                                                } else {
                                                    c5622s3 = C5619p.f25672y;
                                                    if (AbstractC6405j.m14274b(c5622s, c5622s3)) {
                                                        obj = linkedHashMap2.get(C5619p.f25665r);
                                                        if (obj == null) {
                                                            obj = null;
                                                        }
                                                        c5609f = (C5609f) obj;
                                                        if (c5609f == null) {
                                                            z11 = false;
                                                        } else {
                                                            z11 = true;
                                                        }
                                                        if (z11) {
                                                            obj2 = linkedHashMap2.get(c5622s3);
                                                            if (obj2 == null) {
                                                                obj2 = null;
                                                            }
                                                            if (AbstractC6405j.m14274b(obj2, Boolean.TRUE)) {
                                                                accessibilityEventM11061f = m11061f(m11071u(i35), 4);
                                                                C5616m c5616m4 = new C5616m(c5616m2.f25622a, true, c1433h0, c5612i2);
                                                                obj3 = c5616m4.m13132i().f25615a.get(C5619p.f25648a);
                                                                if (obj3 == null) {
                                                                    obj3 = null;
                                                                }
                                                                list = (List) obj3;
                                                                if (list != null) {
                                                                    strM22168a = AbstractC12649tc.m22168a(",", list);
                                                                } else {
                                                                    strM22168a = null;
                                                                }
                                                                c5616m = c5616m2;
                                                                obj4 = c5616m4.m13132i().f25615a.get(C5619p.f25667t);
                                                                if (obj4 == null) {
                                                                    obj4 = null;
                                                                }
                                                                list2 = (List) obj4;
                                                                if (list2 != null) {
                                                                    strM22168a2 = AbstractC12649tc.m22168a(",", list2);
                                                                } else {
                                                                    strM22168a2 = null;
                                                                }
                                                                if (strM22168a != null) {
                                                                    accessibilityEventM11061f.setContentDescription(strM22168a);
                                                                }
                                                                if (strM22168a2 != null) {
                                                                    accessibilityEventM11061f.getText().add(strM22168a2);
                                                                }
                                                                m11073w(accessibilityEventM11061f);
                                                            } else {
                                                                c5616m = c5616m2;
                                                                m11048y(this, m11071u(i35), SpenSettingSelectionInfo.FIND_TYPE_TABLE, num7, 8);
                                                            }
                                                        } else {
                                                            c5616m = c5616m2;
                                                            m11048y(this, m11071u(i35), SpenSettingSelectionInfo.FIND_TYPE_TABLE, num6, 8);
                                                            m11048y(this, m11071u(i35), SpenSettingSelectionInfo.FIND_TYPE_TABLE, num7, 8);
                                                        }
                                                    } else {
                                                        c5616m = c5616m2;
                                                        if (AbstractC6405j.m14274b(c5622s, C5619p.f25648a)) {
                                                            int iM11071u = m11071u(i35);
                                                            Object value4 = entry.getValue();
                                                            AbstractC6405j.m14276d(value4, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                                            m11074x(iM11071u, SpenSettingSelectionInfo.FIND_TYPE_TABLE, 4, (List) value4);
                                                        } else {
                                                            c5622s4 = C5619p.f25670w;
                                                            str2 = "";
                                                            if (AbstractC6405j.m14274b(c5622s, c5622s4)) {
                                                                num7 = num7;
                                                                linkedHashMap = linkedHashMap;
                                                                num6 = num6;
                                                                i16 = i35;
                                                                c5622s5 = C5619p.f25671x;
                                                                if (AbstractC6405j.m14274b(c5622s, c5622s5)) {
                                                                    obj7 = linkedHashMap2.get(c5622s4);
                                                                    if (obj7 == null) {
                                                                        obj7 = null;
                                                                    }
                                                                    c6285c2 = (C6285c) obj7;
                                                                    if (c6285c2 != null) {
                                                                        str2 = str3;
                                                                    }
                                                                    long j13 = ((C6284b0) c5612i2.m13121e(c5622s5)).f27775a;
                                                                    m11073w(m11062g(m11071u(i16), Integer.valueOf((int) (j13 >> 32)), Integer.valueOf((int) (j13 & SeslTokenColorPrimitives.basic_token_gray_white)), Integer.valueOf(str2.length()), m11042G(str2)));
                                                                    m11049A(i36);
                                                                } else {
                                                                    if (AbstractC6405j.m14274b(c5622s, c5622s7)) {
                                                                        zM14274b2 = true;
                                                                    } else {
                                                                        zM14274b2 = AbstractC6405j.m14274b(c5622s, C5619p.f25663p);
                                                                    }
                                                                    if (zM14274b2) {
                                                                        m11070q(c1433h0);
                                                                        size = arrayList4.size();
                                                                        i24 = 0;
                                                                        while (true) {
                                                                            if (i24 < size) {
                                                                                c3796s2 = null;
                                                                                break;
                                                                            } else {
                                                                                if (((C3796s1) arrayList4.get(i24)).f20254a == i16) {
                                                                                    c3796s2 = (C3796s1) arrayList4.get(i24);
                                                                                    break;
                                                                                }
                                                                                i24++;
                                                                            }
                                                                        }
                                                                        AbstractC6405j.m14275c(c3796s2);
                                                                        obj8 = linkedHashMap2.get(c5622s7);
                                                                        if (obj8 == null) {
                                                                            obj8 = null;
                                                                        }
                                                                        c3796s2.f20258e = (C5610g) obj8;
                                                                        obj9 = linkedHashMap2.get(C5619p.f25663p);
                                                                        if (obj9 == null) {
                                                                            obj9 = null;
                                                                        }
                                                                        c3796s2.f20259f = (C5610g) obj9;
                                                                        if (c3796s2.f20255b.contains(c3796s2)) {
                                                                            this.f19977a.getSnapshotObserver().m3304a(c3796s2, this.f19976J, new C1275f(6, c3796s2, this));
                                                                        }
                                                                    } else if (AbstractC6405j.m14274b(c5622s, C5619p.f25658k)) {
                                                                        value = entry.getValue();
                                                                        AbstractC6405j.m14276d(value, "null cannot be cast to non-null type kotlin.Boolean");
                                                                        if (((Boolean) value).booleanValue()) {
                                                                            i25 = 8;
                                                                            m11073w(m11061f(m11071u(i36), 8));
                                                                        } else {
                                                                            i25 = 8;
                                                                        }
                                                                        m11048y(this, m11071u(i36), SpenSettingSelectionInfo.FIND_TYPE_TABLE, num7, i25);
                                                                    } else {
                                                                        c5622s6 = AbstractC5611h.f25609u;
                                                                        if (AbstractC6405j.m14274b(c5622s, c5622s6)) {
                                                                            list3 = (List) c5612i2.m13121e(c5622s6);
                                                                            obj11 = linkedHashMap.get(c5622s6);
                                                                            if (obj11 == null) {
                                                                                obj11 = null;
                                                                            }
                                                                            list4 = (List) obj11;
                                                                            if (list4 != null) {
                                                                                linkedHashSet = new LinkedHashSet();
                                                                                if (list3.size() <= 0) {
                                                                                    list3.get(0).getClass();
                                                                                    throw new ClassCastException();
                                                                                }
                                                                                linkedHashSet2 = new LinkedHashSet();
                                                                                if (list4.size() <= 0) {
                                                                                    list4.get(0).getClass();
                                                                                    throw new ClassCastException();
                                                                                }
                                                                                if (linkedHashSet.containsAll(linkedHashSet2)) {
                                                                                    z15 = true;
                                                                                } else {
                                                                                    z15 = true;
                                                                                }
                                                                            } else if (!list3.isEmpty()) {
                                                                                i35 = i16;
                                                                                linkedHashMap = linkedHashMap;
                                                                                num7 = num7;
                                                                                c5616m2 = c5616m;
                                                                                arrayList5 = arrayList3;
                                                                                num6 = num6;
                                                                                z15 = true;
                                                                            }
                                                                            i35 = i16;
                                                                            linkedHashMap = linkedHashMap;
                                                                            num7 = num7;
                                                                            c5616m2 = c5616m;
                                                                            arrayList5 = arrayList3;
                                                                            num6 = num6;
                                                                        } else {
                                                                            if (entry.getValue() instanceof C5604a) {
                                                                                Object value5 = entry.getValue();
                                                                                AbstractC6405j.m14276d(value5, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                                                                                c5604a = (C5604a) value5;
                                                                                obj10 = linkedHashMap.get((C5622s) entry.getKey());
                                                                                if (obj10 == null) {
                                                                                    obj10 = null;
                                                                                }
                                                                                if (c5604a != obj10) {
                                                                                    if (obj10 instanceof C5604a) {
                                                                                        str4 = c5604a.f25576a;
                                                                                        c5604a2 = (C5604a) obj10;
                                                                                        InterfaceC6856e interfaceC6856e2 = c5604a2.f25577b;
                                                                                        if (AbstractC6405j.m14274b(str4, c5604a2.f25576a)) {
                                                                                            z14 = true;
                                                                                        }
                                                                                    }
                                                                                    z14 = false;
                                                                                } else {
                                                                                    z14 = true;
                                                                                }
                                                                                if (z14) {
                                                                                    z15 = false;
                                                                                } else {
                                                                                    z15 = true;
                                                                                }
                                                                            } else {
                                                                                z15 = true;
                                                                            }
                                                                            i35 = i16;
                                                                            linkedHashMap = linkedHashMap;
                                                                            num7 = num7;
                                                                            c5616m2 = c5616m;
                                                                            arrayList5 = arrayList3;
                                                                            num6 = num6;
                                                                        }
                                                                    }
                                                                }
                                                            } else if (linkedHashMap2.containsKey(AbstractC5611h.f25597i)) {
                                                                obj5 = linkedHashMap.get(c5622s4);
                                                                if (obj5 == null) {
                                                                    obj5 = null;
                                                                }
                                                                c6285c = (C6285c) obj5;
                                                                if (c6285c == null) {
                                                                    c6285c = "";
                                                                }
                                                                obj6 = linkedHashMap2.get(c5622s4);
                                                                if (obj6 == null) {
                                                                    obj6 = null;
                                                                }
                                                                charSequence = (C6285c) obj6;
                                                                if (charSequence == null) {
                                                                    charSequence = "";
                                                                }
                                                                charSequenceM11042G = m11042G(charSequence);
                                                                length = c6285c.length();
                                                                length2 = charSequence.length();
                                                                num5 = num7;
                                                                if (length > length2) {
                                                                    i17 = length2;
                                                                } else {
                                                                    i17 = length;
                                                                }
                                                                num6 = num6;
                                                                i18 = 0;
                                                                while (true) {
                                                                    i19 = i17;
                                                                    if (i18 < i17) {
                                                                        i21 = length;
                                                                        break;
                                                                    }
                                                                    i21 = length;
                                                                    if (c6285c.charAt(i18) != charSequence.charAt(i18)) {
                                                                        break;
                                                                        break;
                                                                    } else {
                                                                        i18++;
                                                                        i17 = i19;
                                                                        length = i21;
                                                                    }
                                                                }
                                                                i22 = 0;
                                                                while (true) {
                                                                    if (i22 < i19 - i18) {
                                                                        i23 = i22;
                                                                        break;
                                                                    }
                                                                    i23 = i22;
                                                                    if (c6285c.charAt((i21 - 1) - i22) != charSequence.charAt((length2 - 1) - i23)) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    i22 = i23 + 1;
                                                                }
                                                                int i38 = (i21 - i23) - i18;
                                                                int i39 = (length2 - i23) - i18;
                                                                C5622s c5622s8 = C5619p.f25643A;
                                                                boolean zContainsKey2 = linkedHashMap.containsKey(c5622s8);
                                                                boolean zContainsKey3 = linkedHashMap2.containsKey(c5622s8);
                                                                zContainsKey = linkedHashMap.containsKey(C5619p.f25670w);
                                                                if (zContainsKey) {
                                                                    z12 = false;
                                                                } else {
                                                                    z12 = false;
                                                                }
                                                                if (zContainsKey) {
                                                                    z13 = false;
                                                                } else {
                                                                    z13 = false;
                                                                }
                                                                if (z12) {
                                                                    i16 = i35;
                                                                    accessibilityEventM11062g = m11062g(m11071u(i35), num5, num5, Integer.valueOf(length2), charSequenceM11042G);
                                                                    num7 = num5;
                                                                } else {
                                                                    i16 = i35;
                                                                    accessibilityEventM11062g = m11062g(m11071u(i35), num5, num5, Integer.valueOf(length2), charSequenceM11042G);
                                                                    num7 = num5;
                                                                }
                                                                accessibilityEventM11062g.setClassName("android.widget.EditText");
                                                                m11073w(accessibilityEventM11062g);
                                                                if (z12) {
                                                                    long j14 = ((C6284b0) c5612i2.m13121e(C5619p.f25671x)).f27775a;
                                                                    accessibilityEventM11062g.setFromIndex((int) (j14 >> 32));
                                                                    accessibilityEventM11062g.setToIndex((int) (j14 & SeslTokenColorPrimitives.basic_token_gray_white));
                                                                    m11073w(accessibilityEventM11062g);
                                                                } else {
                                                                    long j15 = ((C6284b0) c5612i2.m13121e(C5619p.f25671x)).f27775a;
                                                                    accessibilityEventM11062g.setFromIndex((int) (j15 >> 32));
                                                                    accessibilityEventM11062g.setToIndex((int) (j15 & SeslTokenColorPrimitives.basic_token_gray_white));
                                                                    m11073w(accessibilityEventM11062g);
                                                                }
                                                            } else {
                                                                num7 = num7;
                                                                linkedHashMap = linkedHashMap;
                                                                num6 = num6;
                                                                i16 = i35;
                                                                m11048y(this, m11071u(i16), SpenSettingSelectionInfo.FIND_TYPE_TABLE, Integer.valueOf(i29), 8);
                                                            }
                                                            i35 = i16;
                                                            linkedHashMap = linkedHashMap;
                                                            num7 = num7;
                                                            c5616m2 = c5616m;
                                                            arrayList5 = arrayList3;
                                                            num6 = num6;
                                                        }
                                                    }
                                                    num7 = num7;
                                                    linkedHashMap = linkedHashMap;
                                                    num6 = num6;
                                                    i16 = i35;
                                                    i35 = i16;
                                                    linkedHashMap = linkedHashMap;
                                                    num7 = num7;
                                                    c5616m2 = c5616m;
                                                    arrayList5 = arrayList3;
                                                    num6 = num6;
                                                }
                                            }
                                        }
                                        arrayList3 = arrayList5;
                                        c5616m = c5616m2;
                                        i16 = i35;
                                        linkedHashMap = linkedHashMap;
                                        i35 = i16;
                                        linkedHashMap = linkedHashMap;
                                        num7 = num7;
                                        c5616m2 = c5616m;
                                        arrayList5 = arrayList3;
                                        num6 = num6;
                                    } else {
                                        value2 = entry.getValue();
                                        obj12 = linkedHashMap.get((C5622s) entry.getKey());
                                        if (obj12 == null) {
                                            obj12 = null;
                                        }
                                        if (AbstractC6405j.m14274b(value2, obj12)) {
                                            c5622s = (C5622s) entry.getKey();
                                            c5622s2 = C5619p.f25651d;
                                            if (AbstractC6405j.m14274b(c5622s, c5622s2)) {
                                                Object value6 = entry.getValue();
                                                AbstractC6405j.m14276d(value6, "null cannot be cast to non-null type kotlin.String");
                                                str = (String) value6;
                                                if (linkedHashMap.containsKey(c5622s2)) {
                                                    m11075z(i35, 8, str);
                                                }
                                            } else {
                                                if (AbstractC6405j.m14274b(c5622s, C5619p.f25649b)) {
                                                    zM14274b = true;
                                                } else {
                                                    zM14274b = AbstractC6405j.m14274b(c5622s, C5619p.f25673z);
                                                }
                                                if (zM14274b) {
                                                    m11048y(this, m11071u(i35), SpenSettingSelectionInfo.FIND_TYPE_TABLE, num6, 8);
                                                    m11048y(this, m11071u(i35), SpenSettingSelectionInfo.FIND_TYPE_TABLE, num7, 8);
                                                } else {
                                                    arrayList3 = arrayList5;
                                                    if (AbstractC6405j.m14274b(c5622s, C5619p.f25650c)) {
                                                        m11048y(this, m11071u(i35), SpenSettingSelectionInfo.FIND_TYPE_TABLE, num6, 8);
                                                        m11048y(this, m11071u(i35), SpenSettingSelectionInfo.FIND_TYPE_TABLE, num7, 8);
                                                        c5616m = c5616m2;
                                                        i16 = i35;
                                                        linkedHashMap = linkedHashMap;
                                                        i35 = i16;
                                                        linkedHashMap = linkedHashMap;
                                                        num7 = num7;
                                                        c5616m2 = c5616m;
                                                        arrayList5 = arrayList3;
                                                        num6 = num6;
                                                    } else {
                                                        c5622s3 = C5619p.f25672y;
                                                        if (AbstractC6405j.m14274b(c5622s, c5622s3)) {
                                                            obj = linkedHashMap2.get(C5619p.f25665r);
                                                            if (obj == null) {
                                                                obj = null;
                                                            }
                                                            c5609f = (C5609f) obj;
                                                            if (c5609f == null && c5609f.f25586a == 4) {
                                                                z11 = true;
                                                            } else {
                                                                z11 = false;
                                                            }
                                                            if (z11) {
                                                                obj2 = linkedHashMap2.get(c5622s3);
                                                                if (obj2 == null) {
                                                                    obj2 = null;
                                                                }
                                                                if (AbstractC6405j.m14274b(obj2, Boolean.TRUE)) {
                                                                    accessibilityEventM11061f = m11061f(m11071u(i35), 4);
                                                                    C5616m c5616m5 = new C5616m(c5616m2.f25622a, true, c1433h0, c5612i2);
                                                                    obj3 = c5616m5.m13132i().f25615a.get(C5619p.f25648a);
                                                                    if (obj3 == null) {
                                                                        obj3 = null;
                                                                    }
                                                                    list = (List) obj3;
                                                                    if (list != null) {
                                                                        strM22168a = AbstractC12649tc.m22168a(",", list);
                                                                    } else {
                                                                        strM22168a = null;
                                                                    }
                                                                    c5616m = c5616m2;
                                                                    obj4 = c5616m5.m13132i().f25615a.get(C5619p.f25667t);
                                                                    if (obj4 == null) {
                                                                        obj4 = null;
                                                                    }
                                                                    list2 = (List) obj4;
                                                                    if (list2 != null) {
                                                                        strM22168a2 = AbstractC12649tc.m22168a(",", list2);
                                                                    } else {
                                                                        strM22168a2 = null;
                                                                    }
                                                                    if (strM22168a != null) {
                                                                        accessibilityEventM11061f.setContentDescription(strM22168a);
                                                                    }
                                                                    if (strM22168a2 != null) {
                                                                        accessibilityEventM11061f.getText().add(strM22168a2);
                                                                    }
                                                                    m11073w(accessibilityEventM11061f);
                                                                } else {
                                                                    c5616m = c5616m2;
                                                                    m11048y(this, m11071u(i35), SpenSettingSelectionInfo.FIND_TYPE_TABLE, num7, 8);
                                                                }
                                                            } else {
                                                                c5616m = c5616m2;
                                                                m11048y(this, m11071u(i35), SpenSettingSelectionInfo.FIND_TYPE_TABLE, num6, 8);
                                                                m11048y(this, m11071u(i35), SpenSettingSelectionInfo.FIND_TYPE_TABLE, num7, 8);
                                                            }
                                                        } else {
                                                            c5616m = c5616m2;
                                                            if (AbstractC6405j.m14274b(c5622s, C5619p.f25648a)) {
                                                                int iM11071u2 = m11071u(i35);
                                                                Object value7 = entry.getValue();
                                                                AbstractC6405j.m14276d(value7, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                                                m11074x(iM11071u2, SpenSettingSelectionInfo.FIND_TYPE_TABLE, 4, (List) value7);
                                                            } else {
                                                                c5622s4 = C5619p.f25670w;
                                                                str2 = "";
                                                                if (AbstractC6405j.m14274b(c5622s, c5622s4)) {
                                                                    num7 = num7;
                                                                    linkedHashMap = linkedHashMap;
                                                                    num6 = num6;
                                                                    i16 = i35;
                                                                    c5622s5 = C5619p.f25671x;
                                                                    if (AbstractC6405j.m14274b(c5622s, c5622s5)) {
                                                                        obj7 = linkedHashMap2.get(c5622s4);
                                                                        if (obj7 == null) {
                                                                            obj7 = null;
                                                                        }
                                                                        c6285c2 = (C6285c) obj7;
                                                                        if (c6285c2 != null && (str3 = c6285c2.f27776a) != null) {
                                                                            str2 = str3;
                                                                        }
                                                                        long j16 = ((C6284b0) c5612i2.m13121e(c5622s5)).f27775a;
                                                                        m11073w(m11062g(m11071u(i16), Integer.valueOf((int) (j16 >> 32)), Integer.valueOf((int) (j16 & SeslTokenColorPrimitives.basic_token_gray_white)), Integer.valueOf(str2.length()), m11042G(str2)));
                                                                        m11049A(i36);
                                                                    } else {
                                                                        if (AbstractC6405j.m14274b(c5622s, c5622s7)) {
                                                                            zM14274b2 = true;
                                                                        } else {
                                                                            zM14274b2 = AbstractC6405j.m14274b(c5622s, C5619p.f25663p);
                                                                        }
                                                                        if (zM14274b2) {
                                                                            m11070q(c1433h0);
                                                                            size = arrayList4.size();
                                                                            i24 = 0;
                                                                            while (true) {
                                                                                if (i24 < size) {
                                                                                    c3796s2 = null;
                                                                                    break;
                                                                                } else {
                                                                                    if (((C3796s1) arrayList4.get(i24)).f20254a == i16) {
                                                                                        c3796s2 = (C3796s1) arrayList4.get(i24);
                                                                                        break;
                                                                                    }
                                                                                    i24++;
                                                                                }
                                                                            }
                                                                            AbstractC6405j.m14275c(c3796s2);
                                                                            obj8 = linkedHashMap2.get(c5622s7);
                                                                            if (obj8 == null) {
                                                                                obj8 = null;
                                                                            }
                                                                            c3796s2.f20258e = (C5610g) obj8;
                                                                            obj9 = linkedHashMap2.get(C5619p.f25663p);
                                                                            if (obj9 == null) {
                                                                                obj9 = null;
                                                                            }
                                                                            c3796s2.f20259f = (C5610g) obj9;
                                                                            if (c3796s2.f20255b.contains(c3796s2)) {
                                                                                this.f19977a.getSnapshotObserver().m3304a(c3796s2, this.f19976J, new C1275f(6, c3796s2, this));
                                                                            }
                                                                        } else if (AbstractC6405j.m14274b(c5622s, C5619p.f25658k)) {
                                                                            value = entry.getValue();
                                                                            AbstractC6405j.m14276d(value, "null cannot be cast to non-null type kotlin.Boolean");
                                                                            if (((Boolean) value).booleanValue()) {
                                                                                i25 = 8;
                                                                                m11073w(m11061f(m11071u(i36), 8));
                                                                            } else {
                                                                                i25 = 8;
                                                                            }
                                                                            m11048y(this, m11071u(i36), SpenSettingSelectionInfo.FIND_TYPE_TABLE, num7, i25);
                                                                        } else {
                                                                            c5622s6 = AbstractC5611h.f25609u;
                                                                            if (AbstractC6405j.m14274b(c5622s, c5622s6)) {
                                                                                list3 = (List) c5612i2.m13121e(c5622s6);
                                                                                obj11 = linkedHashMap.get(c5622s6);
                                                                                if (obj11 == null) {
                                                                                    obj11 = null;
                                                                                }
                                                                                list4 = (List) obj11;
                                                                                if (list4 != null) {
                                                                                    linkedHashSet = new LinkedHashSet();
                                                                                    if (list3.size() <= 0) {
                                                                                        list3.get(0).getClass();
                                                                                        throw new ClassCastException();
                                                                                    }
                                                                                    linkedHashSet2 = new LinkedHashSet();
                                                                                    if (list4.size() <= 0) {
                                                                                        list4.get(0).getClass();
                                                                                        throw new ClassCastException();
                                                                                    }
                                                                                    if (linkedHashSet.containsAll(linkedHashSet2) || !linkedHashSet2.containsAll(linkedHashSet)) {
                                                                                        z15 = true;
                                                                                    } else {
                                                                                        z15 = false;
                                                                                    }
                                                                                } else if (!list3.isEmpty()) {
                                                                                    i35 = i16;
                                                                                    linkedHashMap = linkedHashMap;
                                                                                    num7 = num7;
                                                                                    c5616m2 = c5616m;
                                                                                    arrayList5 = arrayList3;
                                                                                    num6 = num6;
                                                                                    z15 = true;
                                                                                }
                                                                                i35 = i16;
                                                                                linkedHashMap = linkedHashMap;
                                                                                num7 = num7;
                                                                                c5616m2 = c5616m;
                                                                                arrayList5 = arrayList3;
                                                                                num6 = num6;
                                                                            } else {
                                                                                if (entry.getValue() instanceof C5604a) {
                                                                                    Object value8 = entry.getValue();
                                                                                    AbstractC6405j.m14276d(value8, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                                                                                    c5604a = (C5604a) value8;
                                                                                    obj10 = linkedHashMap.get((C5622s) entry.getKey());
                                                                                    if (obj10 == null) {
                                                                                        obj10 = null;
                                                                                    }
                                                                                    if (c5604a != obj10) {
                                                                                        if (obj10 instanceof C5604a) {
                                                                                            str4 = c5604a.f25576a;
                                                                                            c5604a2 = (C5604a) obj10;
                                                                                            InterfaceC6856e interfaceC6856e3 = c5604a2.f25577b;
                                                                                            if (AbstractC6405j.m14274b(str4, c5604a2.f25576a) && (((interfaceC6856e = c5604a.f25577b) != null || interfaceC6856e3 == null) && (interfaceC6856e == null || interfaceC6856e3 != null))) {
                                                                                                z14 = true;
                                                                                            }
                                                                                        }
                                                                                        z14 = false;
                                                                                    } else {
                                                                                        z14 = true;
                                                                                    }
                                                                                    if (z14) {
                                                                                        z15 = true;
                                                                                    } else {
                                                                                        z15 = false;
                                                                                    }
                                                                                } else {
                                                                                    z15 = true;
                                                                                }
                                                                                i35 = i16;
                                                                                linkedHashMap = linkedHashMap;
                                                                                num7 = num7;
                                                                                c5616m2 = c5616m;
                                                                                arrayList5 = arrayList3;
                                                                                num6 = num6;
                                                                            }
                                                                        }
                                                                    }
                                                                } else if (linkedHashMap2.containsKey(AbstractC5611h.f25597i)) {
                                                                    obj5 = linkedHashMap.get(c5622s4);
                                                                    if (obj5 == null) {
                                                                        obj5 = null;
                                                                    }
                                                                    c6285c = (C6285c) obj5;
                                                                    if (c6285c == null) {
                                                                        c6285c = "";
                                                                    }
                                                                    obj6 = linkedHashMap2.get(c5622s4);
                                                                    if (obj6 == null) {
                                                                        obj6 = null;
                                                                    }
                                                                    charSequence = (C6285c) obj6;
                                                                    if (charSequence == null) {
                                                                        charSequence = "";
                                                                    }
                                                                    charSequenceM11042G = m11042G(charSequence);
                                                                    length = c6285c.length();
                                                                    length2 = charSequence.length();
                                                                    num5 = num7;
                                                                    if (length > length2) {
                                                                        i17 = length2;
                                                                    } else {
                                                                        i17 = length;
                                                                    }
                                                                    num6 = num6;
                                                                    i18 = 0;
                                                                    while (true) {
                                                                        i19 = i17;
                                                                        if (i18 < i17) {
                                                                            i21 = length;
                                                                            break;
                                                                        }
                                                                        i21 = length;
                                                                        if (c6285c.charAt(i18) != charSequence.charAt(i18)) {
                                                                            break;
                                                                        }
                                                                        i18++;
                                                                        i17 = i19;
                                                                        length = i21;
                                                                    }
                                                                    i22 = 0;
                                                                    while (true) {
                                                                        if (i22 < i19 - i18) {
                                                                            i23 = i22;
                                                                            break;
                                                                        }
                                                                        i23 = i22;
                                                                        if (c6285c.charAt((i21 - 1) - i22) != charSequence.charAt((length2 - 1) - i23)) {
                                                                            break;
                                                                        } else {
                                                                            i22 = i23 + 1;
                                                                        }
                                                                    }
                                                                    int i310 = (i21 - i23) - i18;
                                                                    int i311 = (length2 - i23) - i18;
                                                                    C5622s c5622s9 = C5619p.f25643A;
                                                                    boolean zContainsKey4 = linkedHashMap.containsKey(c5622s9);
                                                                    boolean zContainsKey5 = linkedHashMap2.containsKey(c5622s9);
                                                                    zContainsKey = linkedHashMap.containsKey(C5619p.f25670w);
                                                                    if (zContainsKey || zContainsKey4 || !zContainsKey5) {
                                                                        z12 = false;
                                                                    } else {
                                                                        z12 = true;
                                                                    }
                                                                    if (zContainsKey || !zContainsKey4 || zContainsKey5) {
                                                                        z13 = false;
                                                                    } else {
                                                                        z13 = true;
                                                                    }
                                                                    if (z12 || z13) {
                                                                        i16 = i35;
                                                                        accessibilityEventM11062g = m11062g(m11071u(i35), num5, num5, Integer.valueOf(length2), charSequenceM11042G);
                                                                        num7 = num5;
                                                                    } else {
                                                                        accessibilityEventM11062g = m11061f(m11071u(i35), 16);
                                                                        accessibilityEventM11062g.setFromIndex(i18);
                                                                        accessibilityEventM11062g.setRemovedCount(i310);
                                                                        accessibilityEventM11062g.setAddedCount(i311);
                                                                        accessibilityEventM11062g.setBeforeText(c6285c);
                                                                        accessibilityEventM11062g.getText().add(charSequenceM11042G);
                                                                        i16 = i35;
                                                                        num7 = num5;
                                                                    }
                                                                    accessibilityEventM11062g.setClassName("android.widget.EditText");
                                                                    m11073w(accessibilityEventM11062g);
                                                                    if (z12 || z13) {
                                                                        long j17 = ((C6284b0) c5612i2.m13121e(C5619p.f25671x)).f27775a;
                                                                        accessibilityEventM11062g.setFromIndex((int) (j17 >> 32));
                                                                        accessibilityEventM11062g.setToIndex((int) (j17 & SeslTokenColorPrimitives.basic_token_gray_white));
                                                                        m11073w(accessibilityEventM11062g);
                                                                    }
                                                                } else {
                                                                    num7 = num7;
                                                                    linkedHashMap = linkedHashMap;
                                                                    num6 = num6;
                                                                    i16 = i35;
                                                                    m11048y(this, m11071u(i16), SpenSettingSelectionInfo.FIND_TYPE_TABLE, Integer.valueOf(i29), 8);
                                                                }
                                                                i35 = i16;
                                                                linkedHashMap = linkedHashMap;
                                                                num7 = num7;
                                                                c5616m2 = c5616m;
                                                                arrayList5 = arrayList3;
                                                                num6 = num6;
                                                            }
                                                        }
                                                        num7 = num7;
                                                        linkedHashMap = linkedHashMap;
                                                        num6 = num6;
                                                        i16 = i35;
                                                        i35 = i16;
                                                        linkedHashMap = linkedHashMap;
                                                        num7 = num7;
                                                        c5616m2 = c5616m;
                                                        arrayList5 = arrayList3;
                                                        num6 = num6;
                                                    }
                                                }
                                            }
                                        }
                                        arrayList3 = arrayList5;
                                        c5616m = c5616m2;
                                        i16 = i35;
                                        linkedHashMap = linkedHashMap;
                                        i35 = i16;
                                        linkedHashMap = linkedHashMap;
                                        num7 = num7;
                                        c5616m2 = c5616m;
                                        arrayList5 = arrayList3;
                                        num6 = num6;
                                    }
                                }
                                int size2 = arrayList5.size();
                                int i41 = 0;
                                while (true) {
                                    if (i41 >= size2) {
                                        c3796s1 = null;
                                        break;
                                    }
                                    int i42 = size2;
                                    if (((C3796s1) arrayList5.get(i41)).f20254a == i35) {
                                        c3796s1 = (C3796s1) arrayList5.get(i41);
                                        break;
                                    } else {
                                        i41++;
                                        size2 = i42;
                                    }
                                }
                                if (c3796s1 != null) {
                                    z9 = false;
                                } else {
                                    c3796s1 = new C3796s1(i35, arrayList4);
                                    z9 = true;
                                }
                                arrayList4.add(c3796s1);
                                if (z9) {
                                    value2 = entry.getValue();
                                    obj12 = linkedHashMap.get((C5622s) entry.getKey());
                                    if (obj12 == null) {
                                        obj12 = null;
                                    }
                                    if (AbstractC6405j.m14274b(value2, obj12)) {
                                        c5622s = (C5622s) entry.getKey();
                                        c5622s2 = C5619p.f25651d;
                                        if (AbstractC6405j.m14274b(c5622s, c5622s2)) {
                                            Object value9 = entry.getValue();
                                            AbstractC6405j.m14276d(value9, "null cannot be cast to non-null type kotlin.String");
                                            str = (String) value9;
                                            if (linkedHashMap.containsKey(c5622s2)) {
                                                m11075z(i35, 8, str);
                                            }
                                        } else {
                                            if (AbstractC6405j.m14274b(c5622s, C5619p.f25649b)) {
                                                zM14274b = true;
                                            } else {
                                                zM14274b = AbstractC6405j.m14274b(c5622s, C5619p.f25673z);
                                            }
                                            if (zM14274b) {
                                                m11048y(this, m11071u(i35), SpenSettingSelectionInfo.FIND_TYPE_TABLE, num6, 8);
                                                m11048y(this, m11071u(i35), SpenSettingSelectionInfo.FIND_TYPE_TABLE, num7, 8);
                                            } else {
                                                arrayList3 = arrayList5;
                                                if (AbstractC6405j.m14274b(c5622s, C5619p.f25650c)) {
                                                    m11048y(this, m11071u(i35), SpenSettingSelectionInfo.FIND_TYPE_TABLE, num6, 8);
                                                    m11048y(this, m11071u(i35), SpenSettingSelectionInfo.FIND_TYPE_TABLE, num7, 8);
                                                    c5616m = c5616m2;
                                                    i16 = i35;
                                                    linkedHashMap = linkedHashMap;
                                                    i35 = i16;
                                                    linkedHashMap = linkedHashMap;
                                                    num7 = num7;
                                                    c5616m2 = c5616m;
                                                    arrayList5 = arrayList3;
                                                    num6 = num6;
                                                } else {
                                                    c5622s3 = C5619p.f25672y;
                                                    if (AbstractC6405j.m14274b(c5622s, c5622s3)) {
                                                        obj = linkedHashMap2.get(C5619p.f25665r);
                                                        if (obj == null) {
                                                            obj = null;
                                                        }
                                                        c5609f = (C5609f) obj;
                                                        if (c5609f == null) {
                                                            z11 = false;
                                                        } else {
                                                            z11 = true;
                                                        }
                                                        if (z11) {
                                                            obj2 = linkedHashMap2.get(c5622s3);
                                                            if (obj2 == null) {
                                                                obj2 = null;
                                                            }
                                                            if (AbstractC6405j.m14274b(obj2, Boolean.TRUE)) {
                                                                accessibilityEventM11061f = m11061f(m11071u(i35), 4);
                                                                C5616m c5616m6 = new C5616m(c5616m2.f25622a, true, c1433h0, c5612i2);
                                                                obj3 = c5616m6.m13132i().f25615a.get(C5619p.f25648a);
                                                                if (obj3 == null) {
                                                                    obj3 = null;
                                                                }
                                                                list = (List) obj3;
                                                                if (list != null) {
                                                                    strM22168a = AbstractC12649tc.m22168a(",", list);
                                                                } else {
                                                                    strM22168a = null;
                                                                }
                                                                c5616m = c5616m2;
                                                                obj4 = c5616m6.m13132i().f25615a.get(C5619p.f25667t);
                                                                if (obj4 == null) {
                                                                    obj4 = null;
                                                                }
                                                                list2 = (List) obj4;
                                                                if (list2 != null) {
                                                                    strM22168a2 = AbstractC12649tc.m22168a(",", list2);
                                                                } else {
                                                                    strM22168a2 = null;
                                                                }
                                                                if (strM22168a != null) {
                                                                    accessibilityEventM11061f.setContentDescription(strM22168a);
                                                                }
                                                                if (strM22168a2 != null) {
                                                                    accessibilityEventM11061f.getText().add(strM22168a2);
                                                                }
                                                                m11073w(accessibilityEventM11061f);
                                                            } else {
                                                                c5616m = c5616m2;
                                                                m11048y(this, m11071u(i35), SpenSettingSelectionInfo.FIND_TYPE_TABLE, num7, 8);
                                                            }
                                                        } else {
                                                            c5616m = c5616m2;
                                                            m11048y(this, m11071u(i35), SpenSettingSelectionInfo.FIND_TYPE_TABLE, num6, 8);
                                                            m11048y(this, m11071u(i35), SpenSettingSelectionInfo.FIND_TYPE_TABLE, num7, 8);
                                                        }
                                                    } else {
                                                        c5616m = c5616m2;
                                                        if (AbstractC6405j.m14274b(c5622s, C5619p.f25648a)) {
                                                            int iM11071u3 = m11071u(i35);
                                                            Object value10 = entry.getValue();
                                                            AbstractC6405j.m14276d(value10, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                                            m11074x(iM11071u3, SpenSettingSelectionInfo.FIND_TYPE_TABLE, 4, (List) value10);
                                                        } else {
                                                            c5622s4 = C5619p.f25670w;
                                                            str2 = "";
                                                            if (AbstractC6405j.m14274b(c5622s, c5622s4)) {
                                                                num7 = num7;
                                                                linkedHashMap = linkedHashMap;
                                                                num6 = num6;
                                                                i16 = i35;
                                                                c5622s5 = C5619p.f25671x;
                                                                if (AbstractC6405j.m14274b(c5622s, c5622s5)) {
                                                                    obj7 = linkedHashMap2.get(c5622s4);
                                                                    if (obj7 == null) {
                                                                        obj7 = null;
                                                                    }
                                                                    c6285c2 = (C6285c) obj7;
                                                                    if (c6285c2 != null) {
                                                                        str2 = str3;
                                                                    }
                                                                    long j18 = ((C6284b0) c5612i2.m13121e(c5622s5)).f27775a;
                                                                    m11073w(m11062g(m11071u(i16), Integer.valueOf((int) (j18 >> 32)), Integer.valueOf((int) (j18 & SeslTokenColorPrimitives.basic_token_gray_white)), Integer.valueOf(str2.length()), m11042G(str2)));
                                                                    m11049A(i36);
                                                                } else {
                                                                    if (AbstractC6405j.m14274b(c5622s, c5622s7)) {
                                                                        zM14274b2 = true;
                                                                    } else {
                                                                        zM14274b2 = AbstractC6405j.m14274b(c5622s, C5619p.f25663p);
                                                                    }
                                                                    if (zM14274b2) {
                                                                        m11070q(c1433h0);
                                                                        size = arrayList4.size();
                                                                        i24 = 0;
                                                                        while (true) {
                                                                            if (i24 < size) {
                                                                                c3796s2 = null;
                                                                                break;
                                                                            } else {
                                                                                if (((C3796s1) arrayList4.get(i24)).f20254a == i16) {
                                                                                    c3796s2 = (C3796s1) arrayList4.get(i24);
                                                                                    break;
                                                                                }
                                                                                i24++;
                                                                            }
                                                                        }
                                                                        AbstractC6405j.m14275c(c3796s2);
                                                                        obj8 = linkedHashMap2.get(c5622s7);
                                                                        if (obj8 == null) {
                                                                            obj8 = null;
                                                                        }
                                                                        c3796s2.f20258e = (C5610g) obj8;
                                                                        obj9 = linkedHashMap2.get(C5619p.f25663p);
                                                                        if (obj9 == null) {
                                                                            obj9 = null;
                                                                        }
                                                                        c3796s2.f20259f = (C5610g) obj9;
                                                                        if (c3796s2.f20255b.contains(c3796s2)) {
                                                                            this.f19977a.getSnapshotObserver().m3304a(c3796s2, this.f19976J, new C1275f(6, c3796s2, this));
                                                                        }
                                                                    } else if (AbstractC6405j.m14274b(c5622s, C5619p.f25658k)) {
                                                                        value = entry.getValue();
                                                                        AbstractC6405j.m14276d(value, "null cannot be cast to non-null type kotlin.Boolean");
                                                                        if (((Boolean) value).booleanValue()) {
                                                                            i25 = 8;
                                                                            m11073w(m11061f(m11071u(i36), 8));
                                                                        } else {
                                                                            i25 = 8;
                                                                        }
                                                                        m11048y(this, m11071u(i36), SpenSettingSelectionInfo.FIND_TYPE_TABLE, num7, i25);
                                                                    } else {
                                                                        c5622s6 = AbstractC5611h.f25609u;
                                                                        if (AbstractC6405j.m14274b(c5622s, c5622s6)) {
                                                                            list3 = (List) c5612i2.m13121e(c5622s6);
                                                                            obj11 = linkedHashMap.get(c5622s6);
                                                                            if (obj11 == null) {
                                                                                obj11 = null;
                                                                            }
                                                                            list4 = (List) obj11;
                                                                            if (list4 != null) {
                                                                                linkedHashSet = new LinkedHashSet();
                                                                                if (list3.size() <= 0) {
                                                                                    list3.get(0).getClass();
                                                                                    throw new ClassCastException();
                                                                                }
                                                                                linkedHashSet2 = new LinkedHashSet();
                                                                                if (list4.size() <= 0) {
                                                                                    list4.get(0).getClass();
                                                                                    throw new ClassCastException();
                                                                                }
                                                                                if (linkedHashSet.containsAll(linkedHashSet2)) {
                                                                                    z15 = true;
                                                                                } else {
                                                                                    z15 = true;
                                                                                }
                                                                            } else if (!list3.isEmpty()) {
                                                                                i35 = i16;
                                                                                linkedHashMap = linkedHashMap;
                                                                                num7 = num7;
                                                                                c5616m2 = c5616m;
                                                                                arrayList5 = arrayList3;
                                                                                num6 = num6;
                                                                                z15 = true;
                                                                            }
                                                                            i35 = i16;
                                                                            linkedHashMap = linkedHashMap;
                                                                            num7 = num7;
                                                                            c5616m2 = c5616m;
                                                                            arrayList5 = arrayList3;
                                                                            num6 = num6;
                                                                        } else {
                                                                            if (entry.getValue() instanceof C5604a) {
                                                                                Object value11 = entry.getValue();
                                                                                AbstractC6405j.m14276d(value11, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                                                                                c5604a = (C5604a) value11;
                                                                                obj10 = linkedHashMap.get((C5622s) entry.getKey());
                                                                                if (obj10 == null) {
                                                                                    obj10 = null;
                                                                                }
                                                                                if (c5604a != obj10) {
                                                                                    if (obj10 instanceof C5604a) {
                                                                                        str4 = c5604a.f25576a;
                                                                                        c5604a2 = (C5604a) obj10;
                                                                                        InterfaceC6856e interfaceC6856e4 = c5604a2.f25577b;
                                                                                        if (AbstractC6405j.m14274b(str4, c5604a2.f25576a)) {
                                                                                            z14 = true;
                                                                                        }
                                                                                    }
                                                                                    z14 = false;
                                                                                } else {
                                                                                    z14 = true;
                                                                                }
                                                                                if (z14) {
                                                                                    z15 = true;
                                                                                } else {
                                                                                    z15 = false;
                                                                                }
                                                                            } else {
                                                                                z15 = true;
                                                                            }
                                                                            i35 = i16;
                                                                            linkedHashMap = linkedHashMap;
                                                                            num7 = num7;
                                                                            c5616m2 = c5616m;
                                                                            arrayList5 = arrayList3;
                                                                            num6 = num6;
                                                                        }
                                                                    }
                                                                }
                                                            } else if (linkedHashMap2.containsKey(AbstractC5611h.f25597i)) {
                                                                obj5 = linkedHashMap.get(c5622s4);
                                                                if (obj5 == null) {
                                                                    obj5 = null;
                                                                }
                                                                c6285c = (C6285c) obj5;
                                                                if (c6285c == null) {
                                                                    c6285c = "";
                                                                }
                                                                obj6 = linkedHashMap2.get(c5622s4);
                                                                if (obj6 == null) {
                                                                    obj6 = null;
                                                                }
                                                                charSequence = (C6285c) obj6;
                                                                if (charSequence == null) {
                                                                    charSequence = "";
                                                                }
                                                                charSequenceM11042G = m11042G(charSequence);
                                                                length = c6285c.length();
                                                                length2 = charSequence.length();
                                                                num5 = num7;
                                                                if (length > length2) {
                                                                    i17 = length2;
                                                                } else {
                                                                    i17 = length;
                                                                }
                                                                num6 = num6;
                                                                i18 = 0;
                                                                while (true) {
                                                                    i19 = i17;
                                                                    if (i18 < i17) {
                                                                        i21 = length;
                                                                        break;
                                                                    }
                                                                    i21 = length;
                                                                    if (c6285c.charAt(i18) != charSequence.charAt(i18)) {
                                                                        break;
                                                                        break;
                                                                    } else {
                                                                        i18++;
                                                                        i17 = i19;
                                                                        length = i21;
                                                                    }
                                                                }
                                                                i22 = 0;
                                                                while (true) {
                                                                    if (i22 < i19 - i18) {
                                                                        i23 = i22;
                                                                        break;
                                                                    }
                                                                    i23 = i22;
                                                                    if (c6285c.charAt((i21 - 1) - i22) != charSequence.charAt((length2 - 1) - i23)) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    i22 = i23 + 1;
                                                                }
                                                                int i312 = (i21 - i23) - i18;
                                                                int i313 = (length2 - i23) - i18;
                                                                C5622s c5622s10 = C5619p.f25643A;
                                                                boolean zContainsKey6 = linkedHashMap.containsKey(c5622s10);
                                                                boolean zContainsKey7 = linkedHashMap2.containsKey(c5622s10);
                                                                zContainsKey = linkedHashMap.containsKey(C5619p.f25670w);
                                                                if (zContainsKey) {
                                                                    z12 = false;
                                                                } else {
                                                                    z12 = false;
                                                                }
                                                                if (zContainsKey) {
                                                                    z13 = false;
                                                                } else {
                                                                    z13 = false;
                                                                }
                                                                if (z12) {
                                                                    i16 = i35;
                                                                    accessibilityEventM11062g = m11062g(m11071u(i35), num5, num5, Integer.valueOf(length2), charSequenceM11042G);
                                                                    num7 = num5;
                                                                } else {
                                                                    i16 = i35;
                                                                    accessibilityEventM11062g = m11062g(m11071u(i35), num5, num5, Integer.valueOf(length2), charSequenceM11042G);
                                                                    num7 = num5;
                                                                }
                                                                accessibilityEventM11062g.setClassName("android.widget.EditText");
                                                                m11073w(accessibilityEventM11062g);
                                                                if (z12) {
                                                                    long j19 = ((C6284b0) c5612i2.m13121e(C5619p.f25671x)).f27775a;
                                                                    accessibilityEventM11062g.setFromIndex((int) (j19 >> 32));
                                                                    accessibilityEventM11062g.setToIndex((int) (j19 & SeslTokenColorPrimitives.basic_token_gray_white));
                                                                    m11073w(accessibilityEventM11062g);
                                                                } else {
                                                                    long j110 = ((C6284b0) c5612i2.m13121e(C5619p.f25671x)).f27775a;
                                                                    accessibilityEventM11062g.setFromIndex((int) (j110 >> 32));
                                                                    accessibilityEventM11062g.setToIndex((int) (j110 & SeslTokenColorPrimitives.basic_token_gray_white));
                                                                    m11073w(accessibilityEventM11062g);
                                                                }
                                                            } else {
                                                                num7 = num7;
                                                                linkedHashMap = linkedHashMap;
                                                                num6 = num6;
                                                                i16 = i35;
                                                                m11048y(this, m11071u(i16), SpenSettingSelectionInfo.FIND_TYPE_TABLE, Integer.valueOf(i29), 8);
                                                            }
                                                            i35 = i16;
                                                            linkedHashMap = linkedHashMap;
                                                            num7 = num7;
                                                            c5616m2 = c5616m;
                                                            arrayList5 = arrayList3;
                                                            num6 = num6;
                                                        }
                                                    }
                                                    num7 = num7;
                                                    linkedHashMap = linkedHashMap;
                                                    num6 = num6;
                                                    i16 = i35;
                                                    i35 = i16;
                                                    linkedHashMap = linkedHashMap;
                                                    num7 = num7;
                                                    c5616m2 = c5616m;
                                                    arrayList5 = arrayList3;
                                                    num6 = num6;
                                                }
                                            }
                                        }
                                    }
                                    arrayList3 = arrayList5;
                                    c5616m = c5616m2;
                                    i16 = i35;
                                    linkedHashMap = linkedHashMap;
                                    i35 = i16;
                                    linkedHashMap = linkedHashMap;
                                    num7 = num7;
                                    c5616m2 = c5616m;
                                    arrayList5 = arrayList3;
                                    num6 = num6;
                                } else {
                                    c5622s = (C5622s) entry.getKey();
                                    c5622s2 = C5619p.f25651d;
                                    if (AbstractC6405j.m14274b(c5622s, c5622s2)) {
                                        Object value12 = entry.getValue();
                                        AbstractC6405j.m14276d(value12, "null cannot be cast to non-null type kotlin.String");
                                        str = (String) value12;
                                        if (linkedHashMap.containsKey(c5622s2)) {
                                            m11075z(i35, 8, str);
                                        }
                                    } else {
                                        if (AbstractC6405j.m14274b(c5622s, C5619p.f25649b)) {
                                            zM14274b = true;
                                        } else {
                                            zM14274b = AbstractC6405j.m14274b(c5622s, C5619p.f25673z);
                                        }
                                        if (zM14274b) {
                                            m11048y(this, m11071u(i35), SpenSettingSelectionInfo.FIND_TYPE_TABLE, num6, 8);
                                            m11048y(this, m11071u(i35), SpenSettingSelectionInfo.FIND_TYPE_TABLE, num7, 8);
                                        } else {
                                            arrayList3 = arrayList5;
                                            if (AbstractC6405j.m14274b(c5622s, C5619p.f25650c)) {
                                                m11048y(this, m11071u(i35), SpenSettingSelectionInfo.FIND_TYPE_TABLE, num6, 8);
                                                m11048y(this, m11071u(i35), SpenSettingSelectionInfo.FIND_TYPE_TABLE, num7, 8);
                                                c5616m = c5616m2;
                                                i16 = i35;
                                                linkedHashMap = linkedHashMap;
                                                i35 = i16;
                                                linkedHashMap = linkedHashMap;
                                                num7 = num7;
                                                c5616m2 = c5616m;
                                                arrayList5 = arrayList3;
                                                num6 = num6;
                                            } else {
                                                c5622s3 = C5619p.f25672y;
                                                if (AbstractC6405j.m14274b(c5622s, c5622s3)) {
                                                    obj = linkedHashMap2.get(C5619p.f25665r);
                                                    if (obj == null) {
                                                        obj = null;
                                                    }
                                                    c5609f = (C5609f) obj;
                                                    if (c5609f == null) {
                                                        z11 = false;
                                                    } else {
                                                        z11 = true;
                                                    }
                                                    if (z11) {
                                                        obj2 = linkedHashMap2.get(c5622s3);
                                                        if (obj2 == null) {
                                                            obj2 = null;
                                                        }
                                                        if (AbstractC6405j.m14274b(obj2, Boolean.TRUE)) {
                                                            accessibilityEventM11061f = m11061f(m11071u(i35), 4);
                                                            C5616m c5616m7 = new C5616m(c5616m2.f25622a, true, c1433h0, c5612i2);
                                                            obj3 = c5616m7.m13132i().f25615a.get(C5619p.f25648a);
                                                            if (obj3 == null) {
                                                                obj3 = null;
                                                            }
                                                            list = (List) obj3;
                                                            if (list != null) {
                                                                strM22168a = AbstractC12649tc.m22168a(",", list);
                                                            } else {
                                                                strM22168a = null;
                                                            }
                                                            c5616m = c5616m2;
                                                            obj4 = c5616m7.m13132i().f25615a.get(C5619p.f25667t);
                                                            if (obj4 == null) {
                                                                obj4 = null;
                                                            }
                                                            list2 = (List) obj4;
                                                            if (list2 != null) {
                                                                strM22168a2 = AbstractC12649tc.m22168a(",", list2);
                                                            } else {
                                                                strM22168a2 = null;
                                                            }
                                                            if (strM22168a != null) {
                                                                accessibilityEventM11061f.setContentDescription(strM22168a);
                                                            }
                                                            if (strM22168a2 != null) {
                                                                accessibilityEventM11061f.getText().add(strM22168a2);
                                                            }
                                                            m11073w(accessibilityEventM11061f);
                                                        } else {
                                                            c5616m = c5616m2;
                                                            m11048y(this, m11071u(i35), SpenSettingSelectionInfo.FIND_TYPE_TABLE, num7, 8);
                                                        }
                                                    } else {
                                                        c5616m = c5616m2;
                                                        m11048y(this, m11071u(i35), SpenSettingSelectionInfo.FIND_TYPE_TABLE, num6, 8);
                                                        m11048y(this, m11071u(i35), SpenSettingSelectionInfo.FIND_TYPE_TABLE, num7, 8);
                                                    }
                                                } else {
                                                    c5616m = c5616m2;
                                                    if (AbstractC6405j.m14274b(c5622s, C5619p.f25648a)) {
                                                        int iM11071u4 = m11071u(i35);
                                                        Object value13 = entry.getValue();
                                                        AbstractC6405j.m14276d(value13, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                                        m11074x(iM11071u4, SpenSettingSelectionInfo.FIND_TYPE_TABLE, 4, (List) value13);
                                                    } else {
                                                        c5622s4 = C5619p.f25670w;
                                                        str2 = "";
                                                        if (AbstractC6405j.m14274b(c5622s, c5622s4)) {
                                                            num7 = num7;
                                                            linkedHashMap = linkedHashMap;
                                                            num6 = num6;
                                                            i16 = i35;
                                                            c5622s5 = C5619p.f25671x;
                                                            if (AbstractC6405j.m14274b(c5622s, c5622s5)) {
                                                                obj7 = linkedHashMap2.get(c5622s4);
                                                                if (obj7 == null) {
                                                                    obj7 = null;
                                                                }
                                                                c6285c2 = (C6285c) obj7;
                                                                if (c6285c2 != null) {
                                                                    str2 = str3;
                                                                }
                                                                long j111 = ((C6284b0) c5612i2.m13121e(c5622s5)).f27775a;
                                                                m11073w(m11062g(m11071u(i16), Integer.valueOf((int) (j111 >> 32)), Integer.valueOf((int) (j111 & SeslTokenColorPrimitives.basic_token_gray_white)), Integer.valueOf(str2.length()), m11042G(str2)));
                                                                m11049A(i36);
                                                            } else {
                                                                if (AbstractC6405j.m14274b(c5622s, c5622s7)) {
                                                                    zM14274b2 = true;
                                                                } else {
                                                                    zM14274b2 = AbstractC6405j.m14274b(c5622s, C5619p.f25663p);
                                                                }
                                                                if (zM14274b2) {
                                                                    m11070q(c1433h0);
                                                                    size = arrayList4.size();
                                                                    i24 = 0;
                                                                    while (true) {
                                                                        if (i24 < size) {
                                                                            c3796s2 = null;
                                                                            break;
                                                                        } else {
                                                                            if (((C3796s1) arrayList4.get(i24)).f20254a == i16) {
                                                                                c3796s2 = (C3796s1) arrayList4.get(i24);
                                                                                break;
                                                                            }
                                                                            i24++;
                                                                        }
                                                                    }
                                                                    AbstractC6405j.m14275c(c3796s2);
                                                                    obj8 = linkedHashMap2.get(c5622s7);
                                                                    if (obj8 == null) {
                                                                        obj8 = null;
                                                                    }
                                                                    c3796s2.f20258e = (C5610g) obj8;
                                                                    obj9 = linkedHashMap2.get(C5619p.f25663p);
                                                                    if (obj9 == null) {
                                                                        obj9 = null;
                                                                    }
                                                                    c3796s2.f20259f = (C5610g) obj9;
                                                                    if (c3796s2.f20255b.contains(c3796s2)) {
                                                                        this.f19977a.getSnapshotObserver().m3304a(c3796s2, this.f19976J, new C1275f(6, c3796s2, this));
                                                                    }
                                                                } else if (AbstractC6405j.m14274b(c5622s, C5619p.f25658k)) {
                                                                    value = entry.getValue();
                                                                    AbstractC6405j.m14276d(value, "null cannot be cast to non-null type kotlin.Boolean");
                                                                    if (((Boolean) value).booleanValue()) {
                                                                        i25 = 8;
                                                                        m11073w(m11061f(m11071u(i36), 8));
                                                                    } else {
                                                                        i25 = 8;
                                                                    }
                                                                    m11048y(this, m11071u(i36), SpenSettingSelectionInfo.FIND_TYPE_TABLE, num7, i25);
                                                                } else {
                                                                    c5622s6 = AbstractC5611h.f25609u;
                                                                    if (AbstractC6405j.m14274b(c5622s, c5622s6)) {
                                                                        list3 = (List) c5612i2.m13121e(c5622s6);
                                                                        obj11 = linkedHashMap.get(c5622s6);
                                                                        if (obj11 == null) {
                                                                            obj11 = null;
                                                                        }
                                                                        list4 = (List) obj11;
                                                                        if (list4 != null) {
                                                                            linkedHashSet = new LinkedHashSet();
                                                                            if (list3.size() <= 0) {
                                                                                list3.get(0).getClass();
                                                                                throw new ClassCastException();
                                                                            }
                                                                            linkedHashSet2 = new LinkedHashSet();
                                                                            if (list4.size() <= 0) {
                                                                                list4.get(0).getClass();
                                                                                throw new ClassCastException();
                                                                            }
                                                                            if (linkedHashSet.containsAll(linkedHashSet2)) {
                                                                                z15 = true;
                                                                            } else {
                                                                                z15 = true;
                                                                            }
                                                                        } else if (!list3.isEmpty()) {
                                                                            i35 = i16;
                                                                            linkedHashMap = linkedHashMap;
                                                                            num7 = num7;
                                                                            c5616m2 = c5616m;
                                                                            arrayList5 = arrayList3;
                                                                            num6 = num6;
                                                                            z15 = true;
                                                                        }
                                                                        i35 = i16;
                                                                        linkedHashMap = linkedHashMap;
                                                                        num7 = num7;
                                                                        c5616m2 = c5616m;
                                                                        arrayList5 = arrayList3;
                                                                        num6 = num6;
                                                                    } else {
                                                                        if (entry.getValue() instanceof C5604a) {
                                                                            Object value14 = entry.getValue();
                                                                            AbstractC6405j.m14276d(value14, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                                                                            c5604a = (C5604a) value14;
                                                                            obj10 = linkedHashMap.get((C5622s) entry.getKey());
                                                                            if (obj10 == null) {
                                                                                obj10 = null;
                                                                            }
                                                                            if (c5604a != obj10) {
                                                                                if (obj10 instanceof C5604a) {
                                                                                    str4 = c5604a.f25576a;
                                                                                    c5604a2 = (C5604a) obj10;
                                                                                    InterfaceC6856e interfaceC6856e5 = c5604a2.f25577b;
                                                                                    if (AbstractC6405j.m14274b(str4, c5604a2.f25576a)) {
                                                                                        z14 = true;
                                                                                    }
                                                                                }
                                                                                z14 = false;
                                                                            } else {
                                                                                z14 = true;
                                                                            }
                                                                            if (z14) {
                                                                                z15 = true;
                                                                            } else {
                                                                                z15 = false;
                                                                            }
                                                                        } else {
                                                                            z15 = true;
                                                                        }
                                                                        i35 = i16;
                                                                        linkedHashMap = linkedHashMap;
                                                                        num7 = num7;
                                                                        c5616m2 = c5616m;
                                                                        arrayList5 = arrayList3;
                                                                        num6 = num6;
                                                                    }
                                                                }
                                                            }
                                                        } else if (linkedHashMap2.containsKey(AbstractC5611h.f25597i)) {
                                                            obj5 = linkedHashMap.get(c5622s4);
                                                            if (obj5 == null) {
                                                                obj5 = null;
                                                            }
                                                            c6285c = (C6285c) obj5;
                                                            if (c6285c == null) {
                                                                c6285c = "";
                                                            }
                                                            obj6 = linkedHashMap2.get(c5622s4);
                                                            if (obj6 == null) {
                                                                obj6 = null;
                                                            }
                                                            charSequence = (C6285c) obj6;
                                                            if (charSequence == null) {
                                                                charSequence = "";
                                                            }
                                                            charSequenceM11042G = m11042G(charSequence);
                                                            length = c6285c.length();
                                                            length2 = charSequence.length();
                                                            num5 = num7;
                                                            if (length > length2) {
                                                                i17 = length2;
                                                            } else {
                                                                i17 = length;
                                                            }
                                                            num6 = num6;
                                                            i18 = 0;
                                                            while (true) {
                                                                i19 = i17;
                                                                if (i18 < i17) {
                                                                    i21 = length;
                                                                    break;
                                                                }
                                                                i21 = length;
                                                                if (c6285c.charAt(i18) != charSequence.charAt(i18)) {
                                                                    break;
                                                                    break;
                                                                } else {
                                                                    i18++;
                                                                    i17 = i19;
                                                                    length = i21;
                                                                }
                                                            }
                                                            i22 = 0;
                                                            while (true) {
                                                                if (i22 < i19 - i18) {
                                                                    i23 = i22;
                                                                    break;
                                                                }
                                                                i23 = i22;
                                                                if (c6285c.charAt((i21 - 1) - i22) != charSequence.charAt((length2 - 1) - i23)) {
                                                                    break;
                                                                    break;
                                                                }
                                                                i22 = i23 + 1;
                                                            }
                                                            int i314 = (i21 - i23) - i18;
                                                            int i315 = (length2 - i23) - i18;
                                                            C5622s c5622s11 = C5619p.f25643A;
                                                            boolean zContainsKey8 = linkedHashMap.containsKey(c5622s11);
                                                            boolean zContainsKey9 = linkedHashMap2.containsKey(c5622s11);
                                                            zContainsKey = linkedHashMap.containsKey(C5619p.f25670w);
                                                            if (zContainsKey) {
                                                                z12 = false;
                                                            } else {
                                                                z12 = false;
                                                            }
                                                            if (zContainsKey) {
                                                                z13 = false;
                                                            } else {
                                                                z13 = false;
                                                            }
                                                            if (z12) {
                                                                i16 = i35;
                                                                accessibilityEventM11062g = m11062g(m11071u(i35), num5, num5, Integer.valueOf(length2), charSequenceM11042G);
                                                                num7 = num5;
                                                            } else {
                                                                i16 = i35;
                                                                accessibilityEventM11062g = m11062g(m11071u(i35), num5, num5, Integer.valueOf(length2), charSequenceM11042G);
                                                                num7 = num5;
                                                            }
                                                            accessibilityEventM11062g.setClassName("android.widget.EditText");
                                                            m11073w(accessibilityEventM11062g);
                                                            if (z12) {
                                                                long j112 = ((C6284b0) c5612i2.m13121e(C5619p.f25671x)).f27775a;
                                                                accessibilityEventM11062g.setFromIndex((int) (j112 >> 32));
                                                                accessibilityEventM11062g.setToIndex((int) (j112 & SeslTokenColorPrimitives.basic_token_gray_white));
                                                                m11073w(accessibilityEventM11062g);
                                                            } else {
                                                                long j113 = ((C6284b0) c5612i2.m13121e(C5619p.f25671x)).f27775a;
                                                                accessibilityEventM11062g.setFromIndex((int) (j113 >> 32));
                                                                accessibilityEventM11062g.setToIndex((int) (j113 & SeslTokenColorPrimitives.basic_token_gray_white));
                                                                m11073w(accessibilityEventM11062g);
                                                            }
                                                        } else {
                                                            num7 = num7;
                                                            linkedHashMap = linkedHashMap;
                                                            num6 = num6;
                                                            i16 = i35;
                                                            m11048y(this, m11071u(i16), SpenSettingSelectionInfo.FIND_TYPE_TABLE, Integer.valueOf(i29), 8);
                                                        }
                                                        i35 = i16;
                                                        linkedHashMap = linkedHashMap;
                                                        num7 = num7;
                                                        c5616m2 = c5616m;
                                                        arrayList5 = arrayList3;
                                                        num6 = num6;
                                                    }
                                                }
                                                num7 = num7;
                                                linkedHashMap = linkedHashMap;
                                                num6 = num6;
                                                i16 = i35;
                                                i35 = i16;
                                                linkedHashMap = linkedHashMap;
                                                num7 = num7;
                                                c5616m2 = c5616m;
                                                arrayList5 = arrayList3;
                                                num6 = num6;
                                            }
                                        }
                                    }
                                    arrayList3 = arrayList5;
                                    c5616m = c5616m2;
                                    i16 = i35;
                                    linkedHashMap = linkedHashMap;
                                    i35 = i16;
                                    linkedHashMap = linkedHashMap;
                                    num7 = num7;
                                    c5616m2 = c5616m;
                                    arrayList5 = arrayList3;
                                    num6 = num6;
                                }
                            }
                        }
                    } else {
                        i34 = i34;
                        num3 = num6;
                        arrayList2 = arrayList5;
                        iArr2 = iArr3;
                        jArr2 = jArr3;
                        i13 = i32;
                        i14 = i27;
                        i15 = i28;
                        num4 = num7;
                    }
                    j12 >>= i13;
                    i34++;
                    c12949p2 = c12949p;
                    i27 = i14;
                    i32 = i13;
                    num7 = num4;
                    iArr3 = iArr2;
                    jArr3 = jArr2;
                    i28 = i15;
                    arrayList5 = arrayList2;
                    num6 = num3;
                }
                num = num6;
                arrayList = arrayList5;
                iArr = iArr3;
                jArr = jArr3;
                i11 = i27;
                i12 = i28;
                num2 = num7;
                if (i33 != i32) {
                    return;
                }
            } else {
                num = num6;
                arrayList = arrayList5;
                iArr = iArr3;
                jArr = jArr3;
                i11 = i27;
                i12 = i28;
                num2 = num7;
            }
            int i43 = i12;
            if (i43 == i31) {
                return;
            }
            Integer num8 = num2;
            i28 = i43 + 1;
            num7 = num8;
            c12949p2 = c12949p;
            length3 = i31;
            i27 = i11;
            i26 = i29;
            iArr3 = iArr;
            jArr3 = jArr;
            arrayList5 = arrayList;
            num6 = num;
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m11051C(C1433h0 c1433h0, C12950q c12950q) {
        C5612i c5612iM3180p;
        if (c1433h0.m3150E() && !this.f19977a.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(c1433h0)) {
            C1433h0 c1433h1 = null;
            if (!c1433h0.f5763p2.m365g(8)) {
                c1433h0 = c1433h0.m3184t();
                while (true) {
                    if (c1433h0 == null) {
                        c1433h0 = null;
                        break;
                    } else if (c1433h0.f5763p2.m365g(8)) {
                        break;
                    } else {
                        c1433h0 = c1433h0.m3184t();
                    }
                }
            }
            if (c1433h0 == null || (c5612iM3180p = c1433h0.m3180p()) == null) {
                return;
            }
            if (!c5612iM3180p.f25616b) {
                for (C1433h0 c1433h0M3184t = c1433h0.m3184t(); c1433h0M3184t != null; c1433h0M3184t = c1433h0M3184t.m3184t()) {
                    C5612i c5612iM3180p2 = c1433h0M3184t.m3180p();
                    if (c5612iM3180p2 != null && c5612iM3180p2.f25616b) {
                        c1433h1 = c1433h0M3184t;
                        break;
                    }
                }
                if (c1433h1 != null) {
                    c1433h0 = c1433h1;
                }
            }
            int i11 = c1433h0.f5750b;
            if (c12950q.m22457a(i11)) {
                m11048y(this, m11071u(i11), SpenSettingSelectionInfo.FIND_TYPE_TABLE, 1, 8);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    /* JADX WARN: Type inference failed for: r0v18, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    /* JADX WARN: Type inference failed for: r0v8, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    /* JADX INFO: renamed from: D */
    public final void m11052D(C1433h0 c1433h0) {
        if (c1433h0.m3150E() && !this.f19977a.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(c1433h0)) {
            int i11 = c1433h0.f5750b;
            C5610g c5610g = (C5610g) this.f19990n.m22453d(i11);
            C5610g c5610g2 = (C5610g) this.f19991o.m22453d(i11);
            if (c5610g == null && c5610g2 == null) {
                return;
            }
            AccessibilityEvent accessibilityEventM11061f = m11061f(i11, SpenSettingSelectionInfo.FIND_TYPE_WEB);
            if (c5610g != null) {
                accessibilityEventM11061f.setScrollX((int) ((Number) c5610g.f25587a.invoke()).floatValue());
                accessibilityEventM11061f.setMaxScrollX((int) ((Number) c5610g.f25588b.invoke()).floatValue());
            }
            if (c5610g2 != null) {
                accessibilityEventM11061f.setScrollY((int) ((Number) c5610g2.f25587a.invoke()).floatValue());
                accessibilityEventM11061f.setMaxScrollY((int) ((Number) c5610g2.f25588b.invoke()).floatValue());
            }
            m11073w(accessibilityEventM11061f);
        }
    }

    /* JADX INFO: renamed from: E */
    public final boolean m11053E(C5616m c5616m, int i11, int i12, boolean z9) {
        String strM11044n;
        C5612i c5612i = c5616m.f25625d;
        int i13 = c5616m.f25628g;
        C5622s c5622s = AbstractC5611h.f25596h;
        if (c5612i.f25615a.containsKey(c5622s) && AbstractC3763k0.m11088f(c5616m)) {
            Function3 function3 = (Function3) ((C5604a) c5616m.f25625d.m13121e(c5622s)).f25577b;
            if (function3 != null) {
                return ((Boolean) function3.invoke(Integer.valueOf(i11), Integer.valueOf(i12), Boolean.valueOf(z9))).booleanValue();
            }
        } else if ((i11 != i12 || i12 != this.f19994r) && (strM11044n = m11044n(c5616m)) != null) {
            if (i11 < 0 || i11 != i12 || i12 > strM11044n.length()) {
                i11 = -1;
            }
            this.f19994r = i11;
            boolean z11 = strM11044n.length() > 0;
            m11073w(m11062g(m11071u(i13), z11 ? Integer.valueOf(this.f19994r) : null, z11 ? Integer.valueOf(this.f19994r) : null, z11 ? Integer.valueOf(strM11044n.length()) : null, strM11044n));
            m11049A(i13);
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00ba A[EDGE_INSN: B:28:0x00ba->B:29:0x00ce BREAK  A[LOOP:2: B:17:0x0052->B:27:0x00b7]] */
    /* JADX INFO: renamed from: F */
    public final ArrayList m11054F(ArrayList arrayList, boolean z9) {
        C12949p c12949p = AbstractC12943j.f47865a;
        C12949p c12949p2 = new C12949p();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            m11063h((C5616m) arrayList.get(i11), arrayList2, c12949p2);
        }
        ArrayList arrayList3 = new ArrayList();
        int iM15778h = AbstractC7333p.m15778h(arrayList2);
        int i12 = 1;
        if (iM15778h >= 0) {
            int i13 = 0;
            while (true) {
                C5616m c5616m = (C5616m) arrayList2.get(i13);
                if (i13 == 0) {
                    arrayList3.add(new Pair(c5616m.m13130f(), AbstractC7333p.m15782l(c5616m)));
                    break;
                }
                float f11 = c5616m.m13130f().f28599b;
                float f12 = c5616m.m13130f().f28601d;
                boolean z11 = f11 >= f12;
                int iM15778h2 = AbstractC7333p.m15778h(arrayList3);
                if (iM15778h2 < 0) {
                    arrayList3.add(new Pair(c5616m.m13130f(), AbstractC7333p.m15782l(c5616m)));
                    break;
                }
                int i14 = 0;
                while (true) {
                    C6519d c6519d = (C6519d) ((Pair) arrayList3.get(i14)).f28131a;
                    float f13 = c6519d.f28599b;
                    float f14 = c6519d.f28601d;
                    boolean z12 = f13 >= f14;
                    if (!z11 && !z12 && Math.max(f11, f13) < Math.min(f12, f14)) {
                        arrayList3.set(i14, new Pair(new C6519d(Math.max(c6519d.f28598a, 0.0f), Math.max(c6519d.f28599b, f11), Math.min(c6519d.f28600c, Float.POSITIVE_INFINITY), Math.min(f14, f12)), ((Pair) arrayList3.get(i14)).f28132b));
                        ((List) ((Pair) arrayList3.get(i14)).f28132b).add(c5616m);
                        break;
                    }
                    if (i14 == iM15778h2) {
                        arrayList3.add(new Pair(c5616m.m13130f(), AbstractC7333p.m15782l(c5616m)));
                        break;
                    }
                    i14++;
                }
                if (i13 == iM15778h) {
                    break;
                }
                i13++;
            }
        }
        AbstractC7336s.m15787q(arrayList3, C3815y.f20299d);
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        for (int i15 = 0; i15 < size2; i15++) {
            Pair pair = (Pair) arrayList3.get(i15);
            AbstractC7336s.m15787q((List) pair.f28132b, new C3735d0(i12, new C3735d0(z9 ? C3815y.f20298c : C3815y.f20297b)));
            arrayList4.addAll((Collection) pair.f28132b);
        }
        AbstractC7336s.m15787q(arrayList4, new C0091c(5));
        int size3 = 0;
        while (size3 <= AbstractC7333p.m15778h(arrayList4)) {
            List list = (List) c12949p2.m22453d(((C5616m) arrayList4.get(size3)).f25628g);
            if (list != null) {
                if (m11069p((C5616m) arrayList4.get(size3))) {
                    size3++;
                } else {
                    arrayList4.remove(size3);
                }
                arrayList4.addAll(size3, list);
                size3 += list.size();
            } else {
                size3++;
            }
        }
        return arrayList4;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0064  */
    /* JADX WARN: Code duplicated, block: B:20:0x006f  */
    /* JADX WARN: Code duplicated, block: B:23:0x007c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: H */
    public final void m11055H() {
        long j11;
        long j12;
        long j13;
        char c11;
        long[] jArr;
        long[] jArr2;
        long j14;
        int i11;
        int iNumberOfTrailingZeros;
        char c12;
        C3800t1 c3800t1;
        C12950q c12950q = new C12950q();
        C12950q c12950q2 = this.f20001y;
        int[] iArr = c12950q2.f47886b;
        long[] jArr3 = c12950q2.f47885a;
        int length = jArr3.length - 2;
        C12949p c12949p = this.f19971E;
        int i12 = 8;
        if (length >= 0) {
            int i13 = 0;
            j11 = 128;
            j12 = 255;
            while (true) {
                long j15 = jArr3[i13];
                char c13 = 7;
                j13 = -9187201950435737472L;
                if ((((~j15) << 7) & j15 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i14 = 8 - ((~(i13 - length)) >>> 31);
                    int i15 = 0;
                    while (i15 < i14) {
                        if ((j15 & 255) < 128) {
                            int i16 = iArr[(i13 << 3) + i15];
                            c12 = c13;
                            C3804u1 c3804u1 = (C3804u1) m11066k().m22453d(i16);
                            Object obj = null;
                            C5616m c5616m = c3804u1 != null ? c3804u1.f20287a : null;
                            if (c5616m != null) {
                                if (!c5616m.f25625d.f25615a.containsKey(C5619p.f25651d)) {
                                    c12950q.m22457a(i16);
                                    c3800t1 = (C3800t1) c12949p.m22453d(i16);
                                    if (c3800t1 != null) {
                                        Object obj2 = c3800t1.f20279a.f25615a.get(C5619p.f25651d);
                                        obj = (String) (obj2 != null ? obj2 : null);
                                    }
                                    m11075z(i16, 32, obj);
                                }
                            } else {
                                c12950q.m22457a(i16);
                                c3800t1 = (C3800t1) c12949p.m22453d(i16);
                                if (c3800t1 != null) {
                                    Object obj3 = c3800t1.f20279a.f25615a.get(C5619p.f25651d);
                                    obj = (String) (obj3 != null ? obj3 : null);
                                }
                                m11075z(i16, 32, obj);
                            }
                        } else {
                            c12 = c13;
                        }
                        j15 >>= 8;
                        i15++;
                        c13 = c12;
                    }
                    c11 = c13;
                    if (i14 != 8) {
                        break;
                    }
                } else {
                    c11 = 7;
                }
                if (i13 == length) {
                    break;
                } else {
                    i13++;
                }
            }
        } else {
            j11 = 128;
            j12 = 255;
            j13 = -9187201950435737472L;
            c11 = 7;
        }
        int[] iArr2 = c12950q.f47886b;
        long[] jArr4 = c12950q.f47885a;
        int length2 = jArr4.length - 2;
        if (length2 >= 0) {
            int i17 = 0;
            while (true) {
                long j16 = jArr4[i17];
                if ((((~j16) << c11) & j16 & j13) != j13) {
                    int i18 = 8 - ((~(i17 - length2)) >>> 31);
                    int i19 = 0;
                    while (i19 < i18) {
                        if ((j16 & j12) < j11) {
                            int i21 = iArr2[(i17 << 3) + i19];
                            int iHashCode = Integer.hashCode(i21) * (-862048943);
                            int i22 = iHashCode ^ (iHashCode << 16);
                            int i23 = i22 & 127;
                            int i24 = c12950q2.f47887c;
                            int i25 = (i22 >>> 7) & i24;
                            i11 = i12;
                            int i26 = 0;
                            while (true) {
                                long[] jArr5 = c12950q2.f47885a;
                                int i27 = i25 >> 3;
                                jArr2 = jArr4;
                                int i28 = (i25 & 7) << 3;
                                j14 = j16;
                                long j17 = (jArr5[i27] >>> i28) | ((jArr5[i27 + 1] << (64 - i28)) & ((-i28) >> 63));
                                int i29 = i24;
                                long j18 = (((long) i23) * 72340172838076673L) ^ j17;
                                long j19 = (j18 - 72340172838076673L) & (~j18) & j13;
                                while (j19 != 0) {
                                    iNumberOfTrailingZeros = (i25 + (Long.numberOfTrailingZeros(j19) >> 3)) & i29;
                                    int i31 = i29;
                                    if (c12950q2.f47886b[iNumberOfTrailingZeros] == i21) {
                                        break;
                                    }
                                    j19 &= j19 - 1;
                                    i29 = i31;
                                }
                                int i32 = i29;
                                if ((j17 & ((~j17) << 6) & j13) != 0) {
                                    iNumberOfTrailingZeros = -1;
                                    break;
                                }
                                i26 += 8;
                                i25 = (i25 + i26) & i32;
                                jArr4 = jArr2;
                                i24 = i32;
                                j16 = j14;
                            }
                            int i33 = iNumberOfTrailingZeros;
                            if (i33 >= 0) {
                                c12950q2.m22462f(i33);
                            }
                        } else {
                            jArr2 = jArr4;
                            j14 = j16;
                            i11 = i12;
                        }
                        j16 = j14 >> i11;
                        i19++;
                        i12 = i11;
                        jArr4 = jArr2;
                    }
                    jArr = jArr4;
                    if (i18 != i12) {
                        break;
                    }
                } else {
                    jArr = jArr4;
                }
                if (i17 == length2) {
                    break;
                }
                i17++;
                jArr4 = jArr;
                i12 = 8;
            }
        }
        c12949p.m22450a();
        C12949p c12949pM11066k = m11066k();
        int[] iArr3 = c12949pM11066k.f47880b;
        Object[] objArr = c12949pM11066k.f47881c;
        long[] jArr6 = c12949pM11066k.f47879a;
        int length3 = jArr6.length - 2;
        if (length3 >= 0) {
            int i34 = 0;
            while (true) {
                long j21 = jArr6[i34];
                if ((((~j21) << c11) & j21 & j13) != j13) {
                    int i35 = 8 - ((~(i34 - length3)) >>> 31);
                    for (int i36 = 0; i36 < i35; i36++) {
                        if ((j21 & j12) < j11) {
                            int i37 = (i34 << 3) + i36;
                            int i38 = iArr3[i37];
                            C5616m c5616m2 = ((C3804u1) objArr[i37]).f20287a;
                            C5612i c5612i = c5616m2.f25625d;
                            C5622s c5622s = C5619p.f25651d;
                            if (c5612i.f25615a.containsKey(c5622s) && c12950q2.m22457a(i38)) {
                                m11075z(i38, 16, (String) c5616m2.f25625d.m13121e(c5622s));
                            }
                            c12949p.m22456g(i38, new C3800t1(c5616m2, m11066k()));
                        }
                        j21 >>= 8;
                    }
                    if (i35 != 8) {
                        break;
                    }
                }
                if (i34 == length3) {
                    break;
                } else {
                    i34++;
                }
            }
        }
        this.f19972F = new C3800t1(this.f19977a.getSemanticsOwner().m13139a(), m11066k());
    }

    /* JADX INFO: renamed from: a */
    public final void m11056a(int i11, C4179e c4179e, String str, Bundle bundle) {
        C5616m c5616m;
        float fM14586h;
        float fM14586h2;
        float fM14585g;
        float fM14585g2;
        RectF rectF;
        AccessibilityNodeInfo accessibilityNodeInfo = c4179e.f21294a;
        C3804u1 c3804u1 = (C3804u1) m11066k().m22453d(i11);
        if (c3804u1 == null || (c5616m = c3804u1.f20287a) == null) {
            return;
        }
        C5612i c5612i = c5616m.f25625d;
        LinkedHashMap linkedHashMap = c5612i.f25615a;
        String strM11044n = m11044n(c5616m);
        if (AbstractC6405j.m14274b(str, this.f19968B)) {
            C12947n c12947n = this.f20002z;
            int iM22444c = c12947n.m22444c(i11);
            int i12 = iM22444c >= 0 ? c12947n.f47873c[iM22444c] : -1;
            if (i12 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, i12);
                return;
            }
            return;
        }
        if (AbstractC6405j.m14274b(str, this.f19969C)) {
            C12947n c12947n2 = this.f19967A;
            int iM22444c2 = c12947n2.m22444c(i11);
            int i13 = iM22444c2 >= 0 ? c12947n2.f47873c[iM22444c2] : -1;
            if (i13 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, i13);
                return;
            }
            return;
        }
        boolean z9 = false;
        if (!linkedHashMap.containsKey(AbstractC5611h.f25589a) || bundle == null || !AbstractC6405j.m14274b(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            C5622s c5622s = C5619p.f25666s;
            if (!linkedHashMap.containsKey(c5622s) || bundle == null || !AbstractC6405j.m14274b(str, "androidx.compose.ui.semantics.testTag")) {
                if (AbstractC6405j.m14274b(str, "androidx.compose.ui.semantics.id")) {
                    accessibilityNodeInfo.getExtras().putInt(str, c5616m.f25628g);
                    return;
                }
                return;
            } else {
                Object obj = linkedHashMap.get(c5622s);
                String str2 = (String) (obj == null ? null : obj);
                if (str2 != null) {
                    accessibilityNodeInfo.getExtras().putCharSequence(str, str2);
                    return;
                }
                return;
            }
        }
        int i14 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
        int i15 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
        if (i15 > 0 && i14 >= 0) {
            if (i14 < (strM11044n != null ? strM11044n.length() : EnumC1814f0.EDITION_MAX_VALUE)) {
                C6312z c6312zM11093k = AbstractC3763k0.m11093k(c5612i);
                if (c6312zM11093k == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                int i16 = 0;
                while (i16 < i15) {
                    int i17 = i14 + i16;
                    if (i17 >= c6312zM11093k.f27915a.f27905a.f27776a.length()) {
                        arrayList.add(z9);
                        accessibilityNodeInfo = accessibilityNodeInfo;
                    } else {
                        C3705k c3705k = c6312zM11093k.f27916b;
                        C6285c c6285c = (C6285c) ((C0179d) c3705k.f19837c).f523b;
                        if (i17 < 0 || i17 >= c6285c.f27776a.length()) {
                            StringBuilder sbM19444j = AbstractC10177l0.m19444j(i17, "offset(", ") is out of bounds [0, ");
                            sbM19444j.append(c6285c.f27776a.length());
                            sbM19444j.append(')');
                            throw new IllegalArgumentException(sbM19444j.toString().toString());
                        }
                        ArrayList arrayList2 = (ArrayList) c3705k.f19839e;
                        C6296j c6296j = (C6296j) arrayList2.get(AbstractC11339uc.m20581a(i17, arrayList2));
                        C4522a c4522a = c6296j.f27794a;
                        int iM14132a = c6296j.m14132a(i17);
                        CharSequence charSequence = (CharSequence) c4522a.f22186e;
                        if (iM14132a < 0 || iM14132a >= charSequence.length()) {
                            StringBuilder sbM19444j2 = AbstractC10177l0.m19444j(iM14132a, "offset(", ") is out of bounds [0,");
                            sbM19444j2.append(charSequence.length());
                            sbM19444j2.append(')');
                            throw new IllegalArgumentException(sbM19444j2.toString().toString());
                        }
                        C6544u c6544u = (C6544u) c4522a.f22185d;
                        Layout layout = c6544u.f28656d;
                        int lineForOffset = layout.getLineForOffset(iM14132a);
                        float fM14584f = c6544u.m14584f(lineForOffset);
                        float fM14582d = c6544u.m14582d(lineForOffset);
                        boolean z11 = layout.getParagraphDirection(lineForOffset) == 1;
                        boolean zIsRtlCharAt = layout.isRtlCharAt(iM14132a);
                        if (!z11 || zIsRtlCharAt) {
                            if (z11 && zIsRtlCharAt) {
                                fM14585g = c6544u.m14586h(iM14132a, false);
                                fM14585g2 = c6544u.m14586h(iM14132a + 1, true);
                            } else if (zIsRtlCharAt) {
                                fM14585g = c6544u.m14585g(iM14132a, false);
                                fM14585g2 = c6544u.m14585g(iM14132a + 1, true);
                            } else {
                                fM14586h = c6544u.m14586h(iM14132a, false);
                                fM14586h2 = c6544u.m14586h(iM14132a + 1, true);
                            }
                            float f11 = fM14585g;
                            fM14586h = fM14585g2;
                            fM14586h2 = f11;
                        } else {
                            fM14586h = c6544u.m14585g(iM14132a, false);
                            fM14586h2 = c6544u.m14585g(iM14132a + 1, true);
                        }
                        RectF rectF2 = new RectF(fM14586h, fM14584f, fM14586h2, fM14582d);
                        float f12 = rectF2.left;
                        float f13 = rectF2.top;
                        float f14 = rectF2.right;
                        float f15 = rectF2.bottom;
                        long jM20526a = AbstractC11247pd.m20526a(0.0f, c6296j.f27799f);
                        float fM14522d = C6518c.m14522d(jM20526a) + f12;
                        float fM14523e = C6518c.m14523e(jM20526a) + f13;
                        float fM14522d2 = C6518c.m14522d(jM20526a) + f14;
                        float fM14523e2 = C6518c.m14523e(jM20526a) + f15;
                        AbstractC1440j1 abstractC1440j1M13127c = c5616m.m13127c();
                        long jM3219K0 = 0;
                        if (abstractC1440j1M13127c != null) {
                            if (!abstractC1440j1M13127c.mo3073B0().f22173Y) {
                                abstractC1440j1M13127c = null;
                            }
                            if (abstractC1440j1M13127c != null) {
                                jM3219K0 = abstractC1440j1M13127c.m3219K0(0L);
                            }
                        }
                        float fM14522d3 = C6518c.m14522d(jM3219K0) + fM14522d;
                        float fM14523e3 = C6518c.m14523e(jM3219K0) + fM14523e;
                        float fM14522d4 = C6518c.m14522d(jM3219K0) + fM14522d2;
                        float fM14523e4 = C6518c.m14523e(jM3219K0) + fM14523e2;
                        C6519d c6519dM13129e = c5616m.m13129e();
                        float f16 = c6519dM13129e.f28601d;
                        float f17 = c6519dM13129e.f28599b;
                        float f18 = c6519dM13129e.f28600c;
                        float f19 = c6519dM13129e.f28598a;
                        C6519d c6519d = (fM14522d4 <= f19 || f18 <= fM14522d3 || fM14523e4 <= f17 || f16 <= fM14523e3) ? null : new C6519d(Math.max(fM14522d3, f19), Math.max(fM14523e3, f17), Math.min(fM14522d4, f18), Math.min(fM14523e4, f16));
                        if (c6519d != null) {
                            long jM20526a2 = AbstractC11247pd.m20526a(c6519d.f28598a, c6519d.f28599b);
                            C3790r c3790r = this.f19977a;
                            long jM11135m = c3790r.m11135m(jM20526a2);
                            long jM11135m2 = c3790r.m11135m(AbstractC11247pd.m20526a(c6519d.f28600c, c6519d.f28601d));
                            rectF = new RectF(C6518c.m14522d(jM11135m), C6518c.m14523e(jM11135m), C6518c.m14522d(jM11135m2), C6518c.m14523e(jM11135m2));
                        } else {
                            rectF = null;
                        }
                        arrayList.add(rectF);
                    }
                    i16++;
                    i14 = i14;
                    accessibilityNodeInfo = accessibilityNodeInfo;
                    z9 = false;
                }
                accessibilityNodeInfo.getExtras().putParcelableArray(str, (Parcelable[]) arrayList.toArray(new RectF[0]));
                return;
            }
        }
        Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
    }

    /* JADX INFO: renamed from: b */
    public final Rect m11057b(C3804u1 c3804u1) {
        Rect rect = c3804u1.f20288b;
        long jM20526a = AbstractC11247pd.m20526a(rect.left, rect.top);
        C3790r c3790r = this.f19977a;
        long jM11135m = c3790r.m11135m(jM20526a);
        long jM11135m2 = c3790r.m11135m(AbstractC11247pd.m20526a(rect.right, rect.bottom));
        return new Rect((int) Math.floor(C6518c.m14522d(jM11135m)), (int) Math.floor(C6518c.m14523e(jM11135m)), (int) Math.ceil(C6518c.m14522d(jM11135m2)), (int) Math.ceil(C6518c.m14523e(jM11135m2)));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:27:0x006d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0078 A[Catch: all -> 0x0097, TRY_LEAVE, TryCatch #1 {all -> 0x0097, blocks: (B:24:0x005e, B:28:0x0070, B:30:0x0078, B:33:0x0083, B:35:0x0088, B:38:0x009b, B:40:0x00a2, B:41:0x00ab, B:23:0x004f), top: B:50:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0083 A[Catch: all -> 0x0097, TRY_ENTER, TryCatch #1 {all -> 0x0097, blocks: (B:24:0x005e, B:28:0x0070, B:30:0x0078, B:33:0x0083, B:35:0x0088, B:38:0x009b, B:40:0x00a2, B:41:0x00ab, B:23:0x004f), top: B:50:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0088 A[Catch: all -> 0x0097, LOOP:0: B:34:0x0086->B:35:0x0088, LOOP_END, TryCatch #1 {all -> 0x0097, blocks: (B:24:0x005e, B:28:0x0070, B:30:0x0078, B:33:0x0083, B:35:0x0088, B:38:0x009b, B:40:0x00a2, B:41:0x00ab, B:23:0x004f), top: B:50:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a2 A[Catch: all -> 0x0097, TryCatch #1 {all -> 0x0097, blocks: (B:24:0x005e, B:28:0x0070, B:30:0x0078, B:33:0x0083, B:35:0x0088, B:38:0x009b, B:40:0x00a2, B:41:0x00ab, B:23:0x004f), top: B:50:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00c9 -> B:24:0x005e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.dex.attributes.nodes.LoopInfo.getExitEdges(LoopInfo.java:64)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:265)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        */
    /* JADX INFO: renamed from: c */
    public final java.lang.Object m11058c(su.AbstractC9529c r11) {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p081d2.C3739e0.m11058c(su.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00ca  */
    /* JADX WARN: Type inference failed for: r1v24, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    /* JADX WARN: Type inference failed for: r2v4, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    /* JADX INFO: renamed from: d */
    public final boolean m11059d(int i11, long j11, boolean z9) {
        C5622s c5622s;
        long[] jArr;
        long[] jArr2;
        int i12;
        if (!AbstractC6405j.m14274b(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return false;
        }
        C12949p c12949pM11066k = m11066k();
        if (C6518c.m14520b(j11, 9205357640488583168L) || !C6518c.m14524f(j11)) {
            return false;
        }
        if (z9) {
            c5622s = C5619p.f25663p;
        } else {
            if (z9) {
                throw new C0436e0(7);
            }
            c5622s = C5619p.f25662o;
        }
        Object[] objArr = c12949pM11066k.f47881c;
        long[] jArr3 = c12949pM11066k.f47879a;
        int length = jArr3.length - 2;
        if (length < 0) {
            return false;
        }
        int i13 = 0;
        boolean z11 = false;
        while (true) {
            long j12 = jArr3[i13];
            if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i14 = 8;
                int i15 = 8 - ((~(i13 - length)) >>> 31);
                int i16 = 0;
                while (i16 < i15) {
                    if ((255 & j12) < 128) {
                        C3804u1 c3804u1 = (C3804u1) objArr[(i13 << 3) + i16];
                        Rect rect = c3804u1.f20288b;
                        float f11 = rect.left;
                        i12 = i14;
                        float f12 = rect.top;
                        jArr2 = jArr3;
                        float f13 = rect.right;
                        float f14 = rect.bottom;
                        if (C6518c.m14522d(j11) >= f11 && C6518c.m14522d(j11) < f13 && C6518c.m14523e(j11) >= f12 && C6518c.m14523e(j11) < f14) {
                            Object obj = c3804u1.f20287a.f25625d.f25615a.get(c5622s);
                            if (obj == null) {
                                obj = null;
                            }
                            C5610g c5610g = (C5610g) obj;
                            if (c5610g != null) {
                                ?? r5 = c5610g.f25587a;
                                if (i11 < 0) {
                                    if (((Number) r5.invoke()).floatValue() > 0.0f) {
                                        z11 = true;
                                    }
                                } else if (((Number) r5.invoke()).floatValue() < ((Number) c5610g.f25588b.invoke()).floatValue()) {
                                    z11 = true;
                                }
                            }
                        }
                    } else {
                        jArr2 = jArr3;
                        i12 = i14;
                    }
                    j12 >>= i12;
                    i16++;
                    i14 = i12;
                    jArr3 = jArr2;
                }
                jArr = jArr3;
                if (i15 != i14) {
                    return z11;
                }
            } else {
                jArr = jArr3;
            }
            if (i13 == length) {
                return z11;
            }
            i13++;
            jArr3 = jArr;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m11060e() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (m11068o()) {
                m11072v(this.f19977a.getSemanticsOwner().m13139a(), this.f19972F);
            }
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                m11050B(m11066k());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    m11055H();
                } finally {
                    Trace.endSection();
                }
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: f */
    public final AccessibilityEvent m11061f(int i11, int i12) {
        C3804u1 c3804u1;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i12);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        C3790r c3790r = this.f19977a;
        accessibilityEventObtain.setPackageName(c3790r.getContext().getPackageName());
        accessibilityEventObtain.setSource(c3790r, i11);
        if (m11068o() && (c3804u1 = (C3804u1) m11066k().m22453d(i11)) != null) {
            accessibilityEventObtain.setPassword(c3804u1.f20287a.f25625d.f25615a.containsKey(C5619p.f25643A));
        }
        return accessibilityEventObtain;
    }

    /* JADX INFO: renamed from: g */
    public final AccessibilityEvent m11062g(int i11, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEventM11061f = m11061f(i11, SpenSettingSelectionInfo.FIND_TYPE_PAINTING);
        if (num != null) {
            accessibilityEventM11061f.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventM11061f.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventM11061f.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventM11061f.getText().add(charSequence);
        }
        return accessibilityEventM11061f;
    }

    @Override // p083d4.C3861b
    public final C4181g getAccessibilityNodeProvider(View view) {
        return this.f19986j;
    }

    /* JADX INFO: renamed from: h */
    public final void m11063h(C5616m c5616m, ArrayList arrayList, C12949p c12949p) {
        boolean zM11089g = AbstractC3763k0.m11089g(c5616m);
        int i11 = c5616m.f25628g;
        C5612i c5612i = c5616m.f25625d;
        Object obj = c5612i.f25615a.get(C5619p.f25659l);
        if (obj == null) {
            obj = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if ((zBooleanValue || m11069p(c5616m)) && m11066k().m22451b(i11)) {
            arrayList.add(c5616m);
        }
        if (zBooleanValue) {
            c12949p.m22456g(i11, m11054F(AbstractC7332o.m15766x0(C5616m.m13124h(c5616m, 7)), zM11089g));
            return;
        }
        List listM13124h = C5616m.m13124h(c5616m, 7);
        int size = listM13124h.size();
        for (int i12 = 0; i12 < size; i12++) {
            m11063h((C5616m) listM13124h.get(i12), arrayList, c12949p);
        }
    }

    /* JADX INFO: renamed from: i */
    public final int m11064i(C5616m c5616m) {
        C5612i c5612i = c5616m.f25625d;
        if (!c5612i.f25615a.containsKey(C5619p.f25648a)) {
            C5622s c5622s = C5619p.f25671x;
            if (c5612i.f25615a.containsKey(c5622s)) {
                return (int) (((C6284b0) c5612i.m13121e(c5622s)).f27775a & SeslTokenColorPrimitives.basic_token_gray_white);
            }
        }
        return this.f19994r;
    }

    /* JADX INFO: renamed from: j */
    public final int m11065j(C5616m c5616m) {
        C5612i c5612i = c5616m.f25625d;
        if (!c5612i.f25615a.containsKey(C5619p.f25648a)) {
            C5622s c5622s = C5619p.f25671x;
            if (c5612i.f25615a.containsKey(c5622s)) {
                return (int) (((C6284b0) c5612i.m13121e(c5622s)).f27775a >> 32);
            }
        }
        return this.f19994r;
    }

    /* JADX INFO: renamed from: k */
    public final C12949p m11066k() {
        if (this.f19998v) {
            this.f19998v = false;
            this.f20000x = AbstractC3763k0.m11091i(this.f19977a.getSemanticsOwner());
            if (m11068o()) {
                C12947n c12947n = this.f20002z;
                c12947n.m22442a();
                C12947n c12947n2 = this.f19967A;
                c12947n2.m22442a();
                C3804u1 c3804u1 = (C3804u1) m11066k().m22453d(-1);
                C5616m c5616m = c3804u1 != null ? c3804u1.f20287a : null;
                AbstractC6405j.m14275c(c5616m);
                ArrayList arrayListM11054F = m11054F(AbstractC7333p.m15782l(c5616m), AbstractC3763k0.m11089g(c5616m));
                int iM15778h = AbstractC7333p.m15778h(arrayListM11054F);
                int i11 = 1;
                if (1 <= iM15778h) {
                    while (true) {
                        int i12 = ((C5616m) arrayListM11054F.get(i11 - 1)).f25628g;
                        int i13 = ((C5616m) arrayListM11054F.get(i11)).f25628g;
                        c12947n.m22446e(i12, i13);
                        c12947n2.m22446e(i13, i12);
                        if (i11 == iM15778h) {
                            break;
                        }
                        i11++;
                    }
                }
            }
        }
        return this.f20000x;
    }

    /* JADX INFO: renamed from: m */
    public final String m11067m(C5616m c5616m) {
        int iM20596c;
        C5612i c5612i = c5616m.f25625d;
        C5612i c5612i2 = c5616m.f25625d;
        Object string = c5612i.f25615a.get(C5619p.f25649b);
        String string2 = null;
        if (string == null) {
            string = null;
        }
        LinkedHashMap linkedHashMap = c5612i2.f25615a;
        Object obj = linkedHashMap.get(C5619p.f25673z);
        if (obj == null) {
            obj = null;
        }
        EnumC5994a enumC5994a = (EnumC5994a) obj;
        Object obj2 = linkedHashMap.get(C5619p.f25665r);
        if (obj2 == null) {
            obj2 = null;
        }
        C5609f c5609f = (C5609f) obj2;
        C3790r c3790r = this.f19977a;
        if (enumC5994a != null) {
            int i11 = AbstractC3723a0.f19911a[enumC5994a.ordinal()];
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 == 3 && string == null) {
                        string = c3790r.getContext().getResources().getString(R.string.indeterminate);
                    }
                } else if (c5609f != null && c5609f.f25586a == 2 && string == null) {
                    string = c3790r.getContext().getResources().getString(R.string.state_off);
                }
            } else if (c5609f != null && c5609f.f25586a == 2 && string == null) {
                string = c3790r.getContext().getResources().getString(R.string.state_on);
            }
        }
        Object obj3 = linkedHashMap.get(C5619p.f25672y);
        if (obj3 == null) {
            obj3 = null;
        }
        Boolean bool = (Boolean) obj3;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if ((c5609f == null || c5609f.f25586a != 4) && string == null) {
                string = zBooleanValue ? c3790r.getContext().getResources().getString(R.string.selected) : c3790r.getContext().getResources().getString(R.string.not_selected);
            }
        }
        Object obj4 = linkedHashMap.get(C5619p.f25650c);
        if (obj4 == null) {
            obj4 = null;
        }
        C5608e c5608e = (C5608e) obj4;
        if (c5608e != null) {
            if (c5608e != C5608e.f25583c) {
                if (string == null) {
                    C5475d c5475d = c5608e.f25585b;
                    float f11 = c5475d.f25221b;
                    float f12 = c5475d.f25220a;
                    float f13 = f11 - f12 == 0.0f ? 0.0f : (c5608e.f25584a - f12) / (f11 - f12);
                    if (f13 < 0.0f) {
                        f13 = 0.0f;
                    }
                    if (f13 > 1.0f) {
                        f13 = 1.0f;
                    }
                    if (f13 == 0.0f) {
                        iM20596c = 0;
                    } else {
                        iM20596c = f13 == 1.0f ? 100 : AbstractC11346v1.m20596c(Math.round(f13 * 100), 1, 99);
                    }
                    string = c3790r.getContext().getResources().getString(R.string.template_percent, Integer.valueOf(iM20596c));
                }
            } else if (string == null) {
                string = c3790r.getContext().getResources().getString(R.string.in_progress);
            }
        }
        C5622s c5622s = C5619p.f25670w;
        if (linkedHashMap.containsKey(c5622s)) {
            LinkedHashMap linkedHashMap2 = new C5616m(c5616m.f25622a, true, c5616m.f25624c, c5612i2).m13132i().f25615a;
            Object obj5 = linkedHashMap2.get(C5619p.f25648a);
            if (obj5 == null) {
                obj5 = null;
            }
            Collection collection = (Collection) obj5;
            if (collection == null || collection.isEmpty()) {
                Object obj6 = linkedHashMap2.get(C5619p.f25667t);
                if (obj6 == null) {
                    obj6 = null;
                }
                Collection collection2 = (Collection) obj6;
                if (collection2 == null || collection2.isEmpty()) {
                    Object obj7 = linkedHashMap2.get(c5622s);
                    if (obj7 == null) {
                        obj7 = null;
                    }
                    CharSequence charSequence = (CharSequence) obj7;
                    if (charSequence == null || charSequence.length() == 0) {
                        string2 = c3790r.getContext().getResources().getString(R.string.state_empty);
                    }
                }
            }
            string = string2;
        }
        return (String) string;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m11068o() {
        return this.f19980d.isEnabled() && !this.f19984h.isEmpty();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX INFO: renamed from: p */
    public final boolean m11069p(C5616m c5616m) {
        boolean z9;
        C5612i c5612i = c5616m.f25625d;
        C5612i c5612i2 = c5616m.f25625d;
        Object obj = c5612i.f25615a.get(C5619p.f25648a);
        if (obj == null) {
            obj = null;
        }
        List list = (List) obj;
        if ((list != null ? (String) AbstractC7332o.m15722J(list) : null) == null) {
            Object obj2 = c5612i2.f25615a.get(C5619p.f25670w);
            if (obj2 == null) {
                obj2 = null;
            }
            C6285c c6285c = (C6285c) obj2;
            Object obj3 = c5612i2.f25615a.get(C5619p.f25667t);
            if (obj3 == null) {
                obj3 = null;
            }
            List list2 = (List) obj3;
            C6285c c6285c2 = list2 != null ? (C6285c) AbstractC7332o.m15722J(list2) : null;
            if (c6285c == null) {
                c6285c = c6285c2;
            }
            if (c6285c == null && m11067m(c5616m) == null && !m11043l(c5616m)) {
                z9 = false;
            } else {
                z9 = true;
            }
        } else {
            z9 = true;
        }
        return AbstractC3763k0.m11098p(c5616m) && (c5612i2.f25616b || (c5616m.m13136m() && z9));
    }

    /* JADX INFO: renamed from: q */
    public final void m11070q(C1433h0 c1433h0) {
        if (this.f19996t.add(c1433h0)) {
            this.f19997u.mo11473c(Unit.f28134a);
        }
    }

    /* JADX INFO: renamed from: u */
    public final int m11071u(int i11) {
        if (i11 == this.f19977a.getSemanticsOwner().m13139a().f25628g) {
            return -1;
        }
        return i11;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0088 A[LOOP:1: B:15:0x004c->B:28:0x0088, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x008b A[EDGE_INSN: B:42:0x008b->B:29:0x008b BREAK  A[LOOP:1: B:15:0x004c->B:28:0x0088], SYNTHETIC] */
    /* JADX INFO: renamed from: v */
    public final void m11072v(C5616m c5616m, C3800t1 c3800t1) {
        int[] iArr = AbstractC12944k.f47866a;
        C12950q c12950q = new C12950q();
        List listM13124h = C5616m.m13124h(c5616m, 4);
        C1433h0 c1433h0 = c5616m.f25624c;
        int size = listM13124h.size();
        for (int i11 = 0; i11 < size; i11++) {
            C5616m c5616m2 = (C5616m) listM13124h.get(i11);
            C12949p c12949pM11066k = m11066k();
            int i12 = c5616m2.f25628g;
            if (c12949pM11066k.m22451b(i12)) {
                if (!c3800t1.f20280b.m22459c(i12)) {
                    m11070q(c1433h0);
                    return;
                }
                c12950q.m22457a(i12);
            }
        }
        C12950q c12950q2 = c3800t1.f20280b;
        int[] iArr2 = c12950q2.f47886b;
        long[] jArr = c12950q2.f47885a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i13 = 0;
            while (true) {
                long j11 = jArr[i13];
                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i13 != length) {
                        break;
                        break;
                    }
                    i13++;
                } else {
                    int i14 = 8 - ((~(i13 - length)) >>> 31);
                    for (int i15 = 0; i15 < i14; i15++) {
                        if ((255 & j11) < 128 && !c12950q.m22459c(iArr2[(i13 << 3) + i15])) {
                            m11070q(c1433h0);
                            return;
                        }
                        j11 >>= 8;
                    }
                    if (i14 != 8) {
                        break;
                    } else if (i13 != length) {
                        break;
                    } else {
                        i13++;
                    }
                }
            }
        }
        List listM13124h2 = C5616m.m13124h(c5616m, 4);
        int size2 = listM13124h2.size();
        for (int i16 = 0; i16 < size2; i16++) {
            C5616m c5616m3 = (C5616m) listM13124h2.get(i16);
            if (m11066k().m22451b(c5616m3.f25628g)) {
                Object objM22453d = this.f19971E.m22453d(c5616m3.f25628g);
                AbstractC6405j.m14275c(objM22453d);
                m11072v(c5616m3, (C3800t1) objM22453d);
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public final boolean m11073w(AccessibilityEvent accessibilityEvent) {
        if (!m11068o()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.f19989m = true;
        }
        try {
            return ((Boolean) this.f19979c.invoke(accessibilityEvent)).booleanValue();
        } finally {
            this.f19989m = false;
        }
    }

    /* JADX INFO: renamed from: x */
    public final boolean m11074x(int i11, int i12, Integer num, List list) {
        if (i11 == Integer.MIN_VALUE || !m11068o()) {
            return false;
        }
        AccessibilityEvent accessibilityEventM11061f = m11061f(i11, i12);
        if (num != null) {
            accessibilityEventM11061f.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventM11061f.setContentDescription(AbstractC12649tc.m22168a(",", list));
        }
        Trace.beginSection("sendEvent");
        try {
            return m11073w(accessibilityEventM11061f);
        } finally {
            Trace.endSection();
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m11075z(int i11, int i12, String str) {
        AccessibilityEvent accessibilityEventM11061f = m11061f(m11071u(i11), 32);
        accessibilityEventM11061f.setContentChangeTypes(i12);
        if (str != null) {
            accessibilityEventM11061f.getText().add(str);
        }
        m11073w(accessibilityEventM11061f);
    }
}
