package p279l6;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import androidx.collection.LongSparseArray;
import androidx.core.widget.C0333t;
import aq.C0726b0;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.sdk.scs.base.utils.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import p083d4.AbstractC3880h0;
import p083d4.AbstractC3898n0;
import p083d4.C3908s;
import p509vt.C10806c;
import p600z.C12935e;

/* JADX INFO: renamed from: l6.u */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6651u implements Cloneable {

    /* JADX INFO: renamed from: s2 */
    public static final Animator[] f29000s2 = new Animator[0];

    /* JADX INFO: renamed from: t2 */
    public static final int[] f29001t2 = {2, 1, 3, 4};

    /* JADX INFO: renamed from: u2 */
    public static final C10806c f29002u2 = new C10806c(0, 9);

    /* JADX INFO: renamed from: v2 */
    public static final ThreadLocal f29003v2 = new ThreadLocal();

    /* JADX INFO: renamed from: Q */
    public ArrayList f29007Q;

    /* JADX INFO: renamed from: X */
    public ArrayList f29009X;

    /* JADX INFO: renamed from: Y */
    public InterfaceC6649s[] f29010Y;

    /* JADX INFO: renamed from: n2 */
    public C6636i f29024n2;

    /* JADX INFO: renamed from: p2 */
    public long f29026p2;

    /* JADX INFO: renamed from: q2 */
    public C6648r f29027q2;

    /* JADX INFO: renamed from: r2 */
    public long f29028r2;

    /* JADX INFO: renamed from: a */
    public final String f29012a = getClass().getName();

    /* JADX INFO: renamed from: b */
    public long f29013b = -1;

    /* JADX INFO: renamed from: c */
    public long f29014c = -1;

    /* JADX INFO: renamed from: d */
    public TimeInterpolator f29015d = null;

    /* JADX INFO: renamed from: e */
    public final ArrayList f29016e = new ArrayList();

    /* JADX INFO: renamed from: f */
    public final ArrayList f29017f = new ArrayList();

    /* JADX INFO: renamed from: s */
    public C0726b0 f29029s = new C0726b0(18);

    /* JADX INFO: renamed from: H */
    public C0726b0 f29004H = new C0726b0(18);

    /* JADX INFO: renamed from: L */
    public C6623b0 f29005L = null;

    /* JADX INFO: renamed from: M */
    public final int[] f29006M = f29001t2;

    /* JADX INFO: renamed from: Z */
    public final ArrayList f29011Z = new ArrayList();

    /* JADX INFO: renamed from: V1 */
    public Animator[] f29008V1 = f29000s2;

    /* JADX INFO: renamed from: h2 */
    public int f29018h2 = 0;

    /* JADX INFO: renamed from: i2 */
    public boolean f29019i2 = false;

    /* JADX INFO: renamed from: j2 */
    public boolean f29020j2 = false;

    /* JADX INFO: renamed from: k2 */
    public AbstractC6651u f29021k2 = null;

    /* JADX INFO: renamed from: l2 */
    public ArrayList f29022l2 = null;

    /* JADX INFO: renamed from: m2 */
    public ArrayList f29023m2 = new ArrayList();

    /* JADX INFO: renamed from: o2 */
    public C10806c f29025o2 = f29002u2;

    /* JADX INFO: renamed from: F */
    public static boolean m14726F(C6627d0 c6627d0, C6627d0 c6627d1, String str) {
        Object obj = c6627d0.f28934a.get(str);
        Object obj2 = c6627d1.f28934a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    /* JADX INFO: renamed from: c */
    public static void m14727c(C0726b0 c0726b0, View view, C6627d0 c6627d0) {
        C12935e c12935e = (C12935e) c0726b0.f3519b;
        C12935e c12935e2 = (C12935e) c0726b0.f3522e;
        SparseArray sparseArray = (SparseArray) c0726b0.f3520c;
        LongSparseArray longSparseArray = (LongSparseArray) c0726b0.f3521d;
        c12935e.put(view, c6627d0);
        int id2 = view.getId();
        if (id2 >= 0) {
            if (sparseArray.indexOfKey(id2) >= 0) {
                sparseArray.put(id2, null);
            } else {
                sparseArray.put(id2, view);
            }
        }
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        String strM11274d = AbstractC3880h0.m11274d(view);
        if (strM11274d != null) {
            if (c12935e2.containsKey(strM11274d)) {
                c12935e2.put(strM11274d, null);
            } else {
                c12935e2.put(strM11274d, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (longSparseArray.indexOfKey(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    longSparseArray.put(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) longSparseArray.get(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    longSparseArray.put(itemIdAtPosition, null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public static C12935e m14728v() {
        ThreadLocal threadLocal = f29003v2;
        C12935e c12935e = (C12935e) threadLocal.get();
        if (c12935e != null) {
            return c12935e;
        }
        C12935e c12935e2 = new C12935e(0);
        threadLocal.set(c12935e2);
        return c12935e2;
    }

    /* JADX INFO: renamed from: A */
    public boolean mo14683A() {
        return !this.f29011Z.isEmpty();
    }

    /* JADX INFO: renamed from: B */
    public abstract boolean mo14684B();

    /* JADX INFO: renamed from: C */
    public boolean mo14717C(C6627d0 c6627d0, C6627d0 c6627d1) {
        if (c6627d0 != null && c6627d1 != null) {
            String[] strArrMo14712w = mo14712w();
            if (strArrMo14712w != null) {
                for (String str : strArrMo14712w) {
                    if (m14726F(c6627d0, c6627d1, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = c6627d0.f28934a.keySet().iterator();
                while (it.hasNext()) {
                    if (m14726F(c6627d0, c6627d1, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: E */
    public final boolean m14729E(View view) {
        int id2 = view.getId();
        ArrayList arrayList = this.f29016e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f29017f;
        return (size == 0 && arrayList2.size() == 0) || arrayList.contains(Integer.valueOf(id2)) || arrayList2.contains(view);
    }

    /* JADX INFO: renamed from: G */
    public final void m14730G(AbstractC6651u abstractC6651u, InterfaceC6650t interfaceC6650t, boolean z9) {
        AbstractC6651u abstractC6651u2 = this.f29021k2;
        if (abstractC6651u2 != null) {
            abstractC6651u2.m14730G(abstractC6651u, interfaceC6650t, z9);
        }
        ArrayList arrayList = this.f29022l2;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.f29022l2.size();
        InterfaceC6649s[] interfaceC6649sArr = this.f29010Y;
        if (interfaceC6649sArr == null) {
            interfaceC6649sArr = new InterfaceC6649s[size];
        }
        this.f29010Y = null;
        InterfaceC6649s[] interfaceC6649sArr2 = (InterfaceC6649s[]) this.f29022l2.toArray(interfaceC6649sArr);
        for (int i11 = 0; i11 < size; i11++) {
            interfaceC6650t.mo11588b(interfaceC6649sArr2[i11], abstractC6651u, z9);
            interfaceC6649sArr2[i11] = null;
        }
        this.f29010Y = interfaceC6649sArr2;
    }

    /* JADX INFO: renamed from: H */
    public void mo14685H(View view) {
        if (this.f29020j2) {
            return;
        }
        ArrayList arrayList = this.f29011Z;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f29008V1);
        this.f29008V1 = f29000s2;
        for (int i11 = size - 1; i11 >= 0; i11--) {
            Animator animator = animatorArr[i11];
            animatorArr[i11] = null;
            animator.pause();
        }
        this.f29008V1 = animatorArr;
        m14730G(this, InterfaceC6650t.f28998H0, false);
        this.f29019i2 = true;
    }

    /* JADX INFO: renamed from: I */
    public void mo14686I() {
        C12935e c12935eM14728v = m14728v();
        this.f29026p2 = 0L;
        for (int i11 = 0; i11 < this.f29023m2.size(); i11++) {
            Animator animator = (Animator) this.f29023m2.get(i11);
            C6645o c6645o = (C6645o) c12935eM14728v.get(animator);
            if (animator != null && c6645o != null) {
                Animator animator2 = c6645o.f28985f;
                long j11 = this.f29014c;
                if (j11 >= 0) {
                    animator2.setDuration(j11);
                }
                long j12 = this.f29013b;
                if (j12 >= 0) {
                    animator2.setStartDelay(animator2.getStartDelay() + j12);
                }
                TimeInterpolator timeInterpolator = this.f29015d;
                if (timeInterpolator != null) {
                    animator2.setInterpolator(timeInterpolator);
                }
                this.f29011Z.add(animator);
                this.f29026p2 = Math.max(this.f29026p2, AbstractC6646p.m14723a(animator));
            }
        }
        this.f29023m2.clear();
    }

    /* JADX INFO: renamed from: J */
    public AbstractC6651u mo14687J(InterfaceC6649s interfaceC6649s) {
        AbstractC6651u abstractC6651u;
        ArrayList arrayList = this.f29022l2;
        if (arrayList != null) {
            if (!arrayList.remove(interfaceC6649s) && (abstractC6651u = this.f29021k2) != null) {
                abstractC6651u.mo14687J(interfaceC6649s);
            }
            if (this.f29022l2.size() == 0) {
                this.f29022l2 = null;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: K */
    public void mo14688K(View view) {
        this.f29017f.remove(view);
    }

    /* JADX INFO: renamed from: L */
    public void mo14689L(View view) {
        if (this.f29019i2) {
            if (!this.f29020j2) {
                ArrayList arrayList = this.f29011Z;
                int size = arrayList.size();
                Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f29008V1);
                this.f29008V1 = f29000s2;
                for (int i11 = size - 1; i11 >= 0; i11--) {
                    Animator animator = animatorArr[i11];
                    animatorArr[i11] = null;
                    animator.resume();
                }
                this.f29008V1 = animatorArr;
                m14730G(this, InterfaceC6650t.f28999I0, false);
            }
            this.f29019i2 = false;
        }
    }

    /* JADX INFO: renamed from: M */
    public void mo14690M() {
        m14731U();
        C12935e c12935eM14728v = m14728v();
        for (Animator animator : this.f29023m2) {
            if (c12935eM14728v.containsKey(animator)) {
                m14731U();
                if (animator != null) {
                    animator.addListener(new C3908s(2, this, c12935eM14728v, false));
                    long j11 = this.f29014c;
                    if (j11 >= 0) {
                        animator.setDuration(j11);
                    }
                    long j12 = this.f29013b;
                    if (j12 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j12);
                    }
                    TimeInterpolator timeInterpolator = this.f29015d;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new C0333t(4, this));
                    animator.start();
                }
            }
        }
        this.f29023m2.clear();
        m14736p();
    }

    /* JADX INFO: renamed from: N */
    public void mo14691N(long j11, long j12) {
        long j13 = this.f29026p2;
        int i11 = 0;
        boolean z9 = j11 < j12;
        if ((j12 < 0 && j11 >= 0) || (j12 > j13 && j11 <= j13)) {
            this.f29020j2 = false;
            m14730G(this, InterfaceC6650t.f28995E0, z9);
        }
        ArrayList arrayList = this.f29011Z;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f29008V1);
        this.f29008V1 = f29000s2;
        while (i11 < size) {
            Animator animator = animatorArr[i11];
            animatorArr[i11] = null;
            AbstractC6646p.m14724b(animator, Math.min(Math.max(0L, j11), AbstractC6646p.m14723a(animator)));
            i11++;
            j13 = j13;
        }
        long j14 = j13;
        this.f29008V1 = animatorArr;
        if ((j11 <= j14 || j12 > j14) && (j11 >= 0 || j12 < 0)) {
            return;
        }
        if (j11 > j14) {
            this.f29020j2 = true;
        }
        m14730G(this, InterfaceC6650t.f28996F0, z9);
    }

    /* JADX INFO: renamed from: O */
    public void mo14692O(long j11) {
        this.f29014c = j11;
    }

    /* JADX INFO: renamed from: P */
    public void mo14693P(C6636i c6636i) {
        this.f29024n2 = c6636i;
    }

    /* JADX INFO: renamed from: Q */
    public void mo14694Q(TimeInterpolator timeInterpolator) {
        this.f29015d = timeInterpolator;
    }

    /* JADX INFO: renamed from: R */
    public void mo14695R(C10806c c10806c) {
        if (c10806c == null) {
            this.f29025o2 = f29002u2;
        } else {
            this.f29025o2 = c10806c;
        }
    }

    /* JADX INFO: renamed from: S */
    public void mo14696S() {
    }

    /* JADX INFO: renamed from: T */
    public void mo14697T(long j11) {
        this.f29013b = j11;
    }

    /* JADX INFO: renamed from: U */
    public final void m14731U() {
        if (this.f29018h2 == 0) {
            m14730G(this, InterfaceC6650t.f28995E0, false);
            this.f29020j2 = false;
        }
        this.f29018h2++;
    }

    /* JADX INFO: renamed from: V */
    public String mo14698V(String str) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(getClass().getSimpleName());
        sb2.append(Log.TAG_SEPARATOR);
        sb2.append(Integer.toHexString(hashCode()));
        sb2.append(": ");
        if (this.f29014c != -1) {
            sb2.append("dur(");
            sb2.append(this.f29014c);
            sb2.append(") ");
        }
        if (this.f29013b != -1) {
            sb2.append("dly(");
            sb2.append(this.f29013b);
            sb2.append(") ");
        }
        if (this.f29015d != null) {
            sb2.append("interp(");
            sb2.append(this.f29015d);
            sb2.append(") ");
        }
        ArrayList arrayList = this.f29016e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f29017f;
        if (size > 0 || arrayList2.size() > 0) {
            sb2.append("tgts(");
            if (arrayList.size() > 0) {
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    if (i11 > 0) {
                        sb2.append(ArcCommonLog.TAG_COMMA);
                    }
                    sb2.append(arrayList.get(i11));
                }
            }
            if (arrayList2.size() > 0) {
                for (int i12 = 0; i12 < arrayList2.size(); i12++) {
                    if (i12 > 0) {
                        sb2.append(ArcCommonLog.TAG_COMMA);
                    }
                    sb2.append(arrayList2.get(i12));
                }
            }
            sb2.append(")");
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a */
    public void m14732a(InterfaceC6649s interfaceC6649s) {
        if (this.f29022l2 == null) {
            this.f29022l2 = new ArrayList();
        }
        this.f29022l2.add(interfaceC6649s);
    }

    /* JADX INFO: renamed from: b */
    public void mo14701b(View view) {
        this.f29017f.add(view);
    }

    public void cancel() {
        ArrayList arrayList = this.f29011Z;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f29008V1);
        this.f29008V1 = f29000s2;
        for (int i11 = size - 1; i11 >= 0; i11--) {
            Animator animator = animatorArr[i11];
            animatorArr[i11] = null;
            animator.cancel();
        }
        this.f29008V1 = animatorArr;
        m14730G(this, InterfaceC6650t.f28997G0, false);
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo14702d(C6627d0 c6627d0);

    /* JADX INFO: renamed from: e */
    public final void m14733e(View view, boolean z9) {
        if (view == null) {
            return;
        }
        view.getId();
        if (view.getParent() instanceof ViewGroup) {
            C6627d0 c6627d0 = new C6627d0(view);
            if (z9) {
                mo14704g(c6627d0);
            } else {
                mo14702d(c6627d0);
            }
            c6627d0.f28936c.add(this);
            mo14703f(c6627d0);
            if (z9) {
                m14727c(this.f29029s, view, c6627d0);
            } else {
                m14727c(this.f29004H, view, c6627d0);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                m14733e(viewGroup.getChildAt(i11), z9);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public void mo14703f(C6627d0 c6627d0) {
    }

    /* JADX INFO: renamed from: g */
    public abstract void mo14704g(C6627d0 c6627d0);

    /* JADX INFO: renamed from: i */
    public final void m14734i(ViewGroup viewGroup, boolean z9) {
        m14735k(z9);
        ArrayList arrayList = this.f29016e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f29017f;
        if (size <= 0 && arrayList2.size() <= 0) {
            m14733e(viewGroup, z9);
            return;
        }
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            View viewFindViewById = viewGroup.findViewById(((Integer) arrayList.get(i11)).intValue());
            if (viewFindViewById != null) {
                C6627d0 c6627d0 = new C6627d0(viewFindViewById);
                if (z9) {
                    mo14704g(c6627d0);
                } else {
                    mo14702d(c6627d0);
                }
                c6627d0.f28936c.add(this);
                mo14703f(c6627d0);
                if (z9) {
                    m14727c(this.f29029s, viewFindViewById, c6627d0);
                } else {
                    m14727c(this.f29004H, viewFindViewById, c6627d0);
                }
            }
        }
        for (int i12 = 0; i12 < arrayList2.size(); i12++) {
            View view = (View) arrayList2.get(i12);
            C6627d0 c6627d1 = new C6627d0(view);
            if (z9) {
                mo14704g(c6627d1);
            } else {
                mo14702d(c6627d1);
            }
            c6627d1.f28936c.add(this);
            mo14703f(c6627d1);
            if (z9) {
                m14727c(this.f29029s, view, c6627d1);
            } else {
                m14727c(this.f29004H, view, c6627d1);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m14735k(boolean z9) {
        if (z9) {
            ((C12935e) this.f29029s.f3519b).clear();
            ((SparseArray) this.f29029s.f3520c).clear();
            ((LongSparseArray) this.f29029s.f3521d).clear();
        } else {
            ((C12935e) this.f29004H.f3519b).clear();
            ((SparseArray) this.f29004H.f3520c).clear();
            ((LongSparseArray) this.f29004H.f3521d).clear();
        }
    }

    @Override // 
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public AbstractC6651u clone() {
        try {
            AbstractC6651u abstractC6651u = (AbstractC6651u) super.clone();
            abstractC6651u.f29023m2 = new ArrayList();
            abstractC6651u.f29029s = new C0726b0(18);
            abstractC6651u.f29004H = new C0726b0(18);
            abstractC6651u.f29007Q = null;
            abstractC6651u.f29009X = null;
            abstractC6651u.f29027q2 = null;
            abstractC6651u.f29021k2 = this;
            abstractC6651u.f29022l2 = null;
            return abstractC6651u;
        } catch (CloneNotSupportedException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX INFO: renamed from: n */
    public Animator mo14711n(ViewGroup viewGroup, C6627d0 c6627d0, C6627d0 c6627d1) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00df  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:71:0x0107 A[SYNTHETIC] */
    /* JADX INFO: renamed from: o */
    public void mo14706o(ViewGroup viewGroup, C0726b0 c0726b0, C0726b0 c0726b1, ArrayList arrayList, ArrayList arrayList2) {
        View view;
        Animator animator;
        C6627d0 c6627d0;
        Object obj;
        C12935e c12935eM14728v = m14728v();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        boolean z9 = m14738u().f29027q2 != null;
        int i11 = 0;
        while (i11 < size) {
            C6627d0 c6627d1 = (C6627d0) arrayList.get(i11);
            C6627d0 c6627d2 = (C6627d0) arrayList2.get(i11);
            if (c6627d1 != null && !c6627d1.f28936c.contains(this)) {
                c6627d1 = null;
            }
            if (c6627d2 != null && !c6627d2.f28936c.contains(this)) {
                c6627d2 = null;
            }
            if ((c6627d1 != null || c6627d2 != null) && (c6627d1 == null || c6627d2 == null || mo14717C(c6627d1, c6627d2))) {
                Animator animatorMo14711n = mo14711n(viewGroup, c6627d1, c6627d2);
                if (animatorMo14711n != null) {
                    String str = this.f29012a;
                    if (c6627d2 != null) {
                        view = c6627d2.f28935b;
                        String[] strArrMo14712w = mo14712w();
                        if (strArrMo14712w != null && strArrMo14712w.length > 0) {
                            c6627d0 = new C6627d0(view);
                            C6627d0 c6627d3 = (C6627d0) ((C12935e) c0726b1.f3519b).get(view);
                            size = size;
                            z9 = z9;
                            if (c6627d3 != null) {
                                for (String str2 : strArrMo14712w) {
                                    c6627d0.f28934a.put(str2, c6627d3.f28934a.get(str2));
                                }
                            }
                            int i12 = c12935eM14728v.f47858c;
                            int i13 = 0;
                            while (true) {
                                if (i13 >= i12) {
                                    animator = animatorMo14711n;
                                    break;
                                }
                                C6645o c6645o = (C6645o) c12935eM14728v.get((Animator) c12935eM14728v.m22432f(i13));
                                if (c6645o.f28982c != null && c6645o.f28980a == view && c6645o.f28981b.equals(str) && c6645o.f28982c.equals(c6627d0)) {
                                    animator = null;
                                    break;
                                }
                                i13++;
                            }
                        }
                        if (animator != null) {
                            WindowId windowId = viewGroup.getWindowId();
                            C6645o c6645o2 = new C6645o();
                            c6645o2.f28980a = view;
                            c6645o2.f28981b = str;
                            c6645o2.f28982c = c6627d0;
                            c6645o2.f28983d = windowId;
                            c6645o2.f28984e = this;
                            c6645o2.f28985f = animator;
                            obj = animator;
                            if (z9) {
                                AnimatorSet animatorSet = new AnimatorSet();
                                animatorSet.play(animator);
                                obj = animatorSet;
                            }
                            c12935eM14728v.put(obj, c6645o2);
                            this.f29023m2.add(obj);
                        }
                    } else {
                        view = c6627d1.f28935b;
                    }
                    animator = animatorMo14711n;
                    c6627d0 = null;
                    if (animator != null) {
                        WindowId windowId2 = viewGroup.getWindowId();
                        C6645o c6645o3 = new C6645o();
                        c6645o3.f28980a = view;
                        c6645o3.f28981b = str;
                        c6645o3.f28982c = c6627d0;
                        c6645o3.f28983d = windowId2;
                        c6645o3.f28984e = this;
                        c6645o3.f28985f = animator;
                        obj = animator;
                        if (z9) {
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            animatorSet2.play(animator);
                            obj = animatorSet2;
                        }
                        c12935eM14728v.put(obj, c6645o3);
                        this.f29023m2.add(obj);
                    }
                }
                i11++;
                size = size;
                z9 = z9;
            }
            size = size;
            z9 = z9;
            i11++;
            size = size;
            z9 = z9;
        }
        if (sparseIntArray.size() != 0) {
            for (int i14 = 0; i14 < sparseIntArray.size(); i14++) {
                C6645o c6645o4 = (C6645o) c12935eM14728v.get((Animator) this.f29023m2.get(sparseIntArray.keyAt(i14)));
                c6645o4.f28985f.setStartDelay(c6645o4.f28985f.getStartDelay() + (((long) sparseIntArray.valueAt(i14)) - Long.MAX_VALUE));
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m14736p() {
        int i11 = this.f29018h2 - 1;
        this.f29018h2 = i11;
        if (i11 == 0) {
            m14730G(this, InterfaceC6650t.f28996F0, false);
            for (int i12 = 0; i12 < ((LongSparseArray) this.f29029s.f3521d).size(); i12++) {
                View view = (View) ((LongSparseArray) this.f29029s.f3521d).valueAt(i12);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i13 = 0; i13 < ((LongSparseArray) this.f29004H.f3521d).size(); i13++) {
                View view2 = (View) ((LongSparseArray) this.f29004H.f3521d).valueAt(i13);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.f29020j2 = true;
        }
    }

    /* JADX INFO: renamed from: q */
    public final C6627d0 m14737q(View view, boolean z9) {
        C6623b0 c6623b0 = this.f29005L;
        if (c6623b0 != null) {
            return c6623b0.m14737q(view, z9);
        }
        ArrayList arrayList = z9 ? this.f29007Q : this.f29009X;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                i11 = -1;
                break;
            }
            C6627d0 c6627d0 = (C6627d0) arrayList.get(i11);
            if (c6627d0 == null) {
                return null;
            }
            if (c6627d0.f28935b == view) {
                break;
            }
            i11++;
        }
        if (i11 >= 0) {
            return (C6627d0) (z9 ? this.f29009X : this.f29007Q).get(i11);
        }
        return null;
    }

    public final String toString() {
        return mo14698V("");
    }

    /* JADX INFO: renamed from: u */
    public final AbstractC6651u m14738u() {
        C6623b0 c6623b0 = this.f29005L;
        return c6623b0 != null ? c6623b0.m14738u() : this;
    }

    /* JADX INFO: renamed from: w */
    public String[] mo14712w() {
        return null;
    }

    /* JADX INFO: renamed from: z */
    public final C6627d0 m14739z(View view, boolean z9) {
        C6623b0 c6623b0 = this.f29005L;
        if (c6623b0 != null) {
            return c6623b0.m14739z(view, z9);
        }
        return (C6627d0) ((C12935e) (z9 ? this.f29029s : this.f29004H).f3519b).get(view);
    }
}
