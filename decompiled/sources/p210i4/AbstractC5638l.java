package p210i4;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.C0573y;
import androidx.lifecycle.EnumC0555p;
import androidx.lifecycle.LifecycleOwner;
import com.samsung.android.aidrawing.databinding.RootLayoutBindingImpl;
import com.samsung.android.app.smartcapture.R;
import java.lang.ref.ReferenceQueue;
import p004a3.C0076d;
import p012ab.RunnableC0209u;
import p257k3.AbstractC6317a;
import p509vt.C10806c;

/* JADX INFO: renamed from: i4.l */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5638l extends AbstractC5627a {

    /* JADX INFO: renamed from: Y */
    public static final boolean f25705Y = true;

    /* JADX INFO: renamed from: H */
    public final ChoreographerFrameCallbackC5635i f25708H;

    /* JADX INFO: renamed from: L */
    public final Handler f25709L;

    /* JADX INFO: renamed from: M */
    public RootLayoutBindingImpl f25710M;

    /* JADX INFO: renamed from: Q */
    public LifecycleOwner f25711Q;

    /* JADX INFO: renamed from: X */
    public C5636j f25712X;

    /* JADX INFO: renamed from: b */
    public final RunnableC0209u f25713b;

    /* JADX INFO: renamed from: c */
    public boolean f25714c;

    /* JADX INFO: renamed from: d */
    public final C5639m[] f25715d;

    /* JADX INFO: renamed from: e */
    public final View f25716e;

    /* JADX INFO: renamed from: f */
    public boolean f25717f;

    /* JADX INFO: renamed from: s */
    public final Choreographer f25718s;

    /* JADX INFO: renamed from: Z */
    public static final C10806c f25706Z = new C10806c(0, 5);

    /* JADX INFO: renamed from: V1 */
    public static final ReferenceQueue f25704V1 = new ReferenceQueue();

    /* JADX INFO: renamed from: h2 */
    public static final ViewOnAttachStateChangeListenerC5634h f25707h2 = new ViewOnAttachStateChangeListenerC5634h(0);

    public AbstractC5638l(Object obj, View view, int i11) {
        if (obj != null) {
            throw new IllegalArgumentException("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
        }
        this.f25713b = new RunnableC0209u(14, this);
        this.f25714c = false;
        this.f25715d = new C5639m[i11];
        this.f25716e = view;
        if (Looper.myLooper() == null) {
            throw new IllegalStateException("DataBinding must be created in view's UI Thread");
        }
        if (f25705Y) {
            this.f25718s = Choreographer.getInstance();
            this.f25708H = new ChoreographerFrameCallbackC5635i(0, this);
        } else {
            this.f25708H = null;
            this.f25709L = new Handler(Looper.myLooper());
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:46:0x0097  */
    /* JADX INFO: renamed from: i */
    public static void m13161i(View view, Object[] objArr, C0076d c0076d, SparseIntArray sparseIntArray, boolean z9) {
        int iCharAt;
        boolean z11;
        int i11;
        String str;
        int i12;
        int i13;
        String str2;
        int id2;
        int i14;
        int i15;
        int length;
        if ((view != null ? (AbstractC5638l) view.getTag(R.id.dataBinding) : null) != null) {
            return;
        }
        Object tag = view.getTag();
        String str3 = tag instanceof String ? (String) tag : null;
        String str4 = "layout";
        int i16 = 1;
        if (z9 && str3 != null && str3.startsWith("layout")) {
            int iLastIndexOf = str3.lastIndexOf(95);
            if (iLastIndexOf > 0 && (length = str3.length()) != (i15 = iLastIndexOf + 1)) {
                int i17 = i15;
                while (true) {
                    if (i17 >= length) {
                        int length2 = str3.length();
                        iCharAt = 0;
                        while (i15 < length2) {
                            iCharAt = (iCharAt * 10) + (str3.charAt(i15) - '0');
                            i15++;
                        }
                        if (objArr[iCharAt] == null) {
                            objArr[iCharAt] = view;
                        }
                        if (c0076d == null) {
                            iCharAt = -1;
                        }
                        z11 = true;
                    } else if (Character.isDigit(str3.charAt(i17))) {
                        i17++;
                    }
                }
            }
            iCharAt = -1;
            z11 = false;
        } else if (str3 == null || !str3.startsWith("binding_")) {
            iCharAt = -1;
            z11 = false;
        } else {
            int length3 = str3.length();
            iCharAt = 0;
            for (int i18 = 8; i18 < length3; i18++) {
                iCharAt = (iCharAt * 10) + (str3.charAt(i18) - '0');
            }
            if (objArr[iCharAt] == null) {
                objArr[iCharAt] = view;
            }
            if (c0076d == null) {
                iCharAt = -1;
            }
            z11 = true;
        }
        if (!z11 && (id2 = view.getId()) > 0 && sparseIntArray != null && (i14 = sparseIntArray.get(id2, -1)) >= 0 && objArr[i14] == null) {
            objArr[i14] = view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            int i19 = 0;
            int i21 = 0;
            while (i19 < childCount) {
                View childAt = viewGroup.getChildAt(i19);
                if (iCharAt < 0 || !(childAt.getTag() instanceof String)) {
                    i11 = childCount;
                    str = str4;
                    i12 = i16;
                    i13 = 0;
                } else {
                    String str5 = (String) childAt.getTag();
                    if (str5.endsWith("_0") && str5.startsWith(str4) && str5.indexOf(47) > 0) {
                        CharSequence charSequenceSubSequence = str5.subSequence(str5.indexOf(47) + i16, str5.length() - 2);
                        String[] strArr = ((String[][]) c0076d.f178b)[iCharAt];
                        int length4 = strArr.length;
                        int i22 = i21;
                        while (true) {
                            if (i22 >= length4) {
                                i22 = -1;
                                break;
                            } else if (TextUtils.equals(charSequenceSubSequence, strArr[i22])) {
                                break;
                            } else {
                                i22++;
                            }
                        }
                        if (i22 >= 0) {
                            i21 = i22 + 1;
                            int i23 = ((int[][]) c0076d.f179c)[iCharAt][i22];
                            int i24 = ((int[][]) c0076d.f180d)[iCharAt][i22];
                            String str6 = (String) viewGroup.getChildAt(i19).getTag();
                            String strM14162f = AbstractC6317a.m14162f(i16, 0, str6);
                            int length5 = strM14162f.length();
                            i12 = i16;
                            int childCount2 = viewGroup.getChildCount();
                            i11 = childCount;
                            int i25 = i19;
                            int i26 = i19 + 1;
                            while (true) {
                                if (i26 >= childCount2) {
                                    str = str4;
                                    break;
                                }
                                View childAt2 = viewGroup.getChildAt(i26);
                                int i27 = i26;
                                String str7 = childAt2.getTag() instanceof String ? (String) childAt2.getTag() : null;
                                if (str7 != null && str7.startsWith(strM14162f)) {
                                    str = str4;
                                    str2 = str6;
                                    if (str7.length() == str2.length() && str7.charAt(str7.length() - 1) == '0') {
                                        break;
                                    }
                                    int length6 = str7.length();
                                    if (length6 != length5) {
                                        int i28 = length5;
                                        while (true) {
                                            if (i28 >= length6) {
                                                i25 = i27;
                                                break;
                                            } else if (!Character.isDigit(str7.charAt(i28))) {
                                                break;
                                            } else {
                                                i28++;
                                            }
                                        }
                                    }
                                } else {
                                    str = str4;
                                    str2 = str6;
                                }
                                i26 = i27 + 1;
                                str4 = str;
                                str6 = str2;
                            }
                            if (i25 == i19) {
                                objArr[i23] = AbstractC5631e.m13148a(childAt, i24);
                                i13 = i12;
                            } else {
                                int i29 = i25 - i19;
                                int i31 = i29 + 1;
                                View[] viewArr = new View[i31];
                                for (int i32 = 0; i32 < i31; i32++) {
                                    viewArr[i32] = viewGroup.getChildAt(i19 + i32);
                                }
                                objArr[i23] = AbstractC5631e.f25691a.getDataBinder((InterfaceC5630d) null, viewArr, i24);
                                i19 += i29;
                                i13 = i12;
                            }
                        } else {
                            i11 = childCount;
                            str = str4;
                            i12 = i16;
                            i13 = 0;
                        }
                    } else {
                        i11 = childCount;
                        str = str4;
                        i12 = i16;
                        i13 = 0;
                    }
                }
                if (i13 == 0) {
                    m13161i(childAt, objArr, c0076d, sparseIntArray, false);
                }
                i19++;
                childCount = i11;
                i16 = i12;
                str4 = str;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static Object[] m13162j(View view, int i11, C0076d c0076d, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i11];
        m13161i(view, objArr, c0076d, sparseIntArray, true);
        return objArr;
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo4922d();

    /* JADX INFO: renamed from: e */
    public final void m13163e() {
        if (this.f25717f) {
            m13166n();
        } else if (mo4923g()) {
            this.f25717f = true;
            mo4922d();
            this.f25717f = false;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m13164f() {
        RootLayoutBindingImpl rootLayoutBindingImpl = this.f25710M;
        if (rootLayoutBindingImpl == null) {
            m13163e();
        } else {
            rootLayoutBindingImpl.m13164f();
        }
    }

    /* JADX INFO: renamed from: g */
    public abstract boolean mo4923g();

    /* JADX INFO: renamed from: h */
    public abstract void mo4924h();

    /* JADX INFO: renamed from: k */
    public abstract boolean mo4925k(int i11, Object obj);

    /* JADX INFO: renamed from: l */
    public final void m13165l(C5632f c5632f, C10806c c10806c) {
        C5639m[] c5639mArr = this.f25715d;
        if (c5632f == null) {
            return;
        }
        C5639m c5639m = c5639mArr[0];
        if (c5639m == null) {
            ReferenceQueue referenceQueue = f25704V1;
            c10806c.getClass();
            c5639m = new C5637k(this, referenceQueue).f25703a;
            c5639mArr[0] = c5639m;
            if (this.f25711Q != null) {
                c5639m.f25719a.getClass();
            }
        }
        c5639m.m13169a();
        c5639m.f25720b = c5632f;
        C5637k c5637k = c5639m.f25719a;
        c5637k.getClass();
        C5632f c5632f2 = c5632f;
        synchronized (c5632f2) {
            try {
                if (c5632f2.f25690a == null) {
                    c5632f2.f25690a = new C5633g();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C5633g c5633g = c5632f2.f25690a;
        synchronized (c5633g) {
            try {
                int iLastIndexOf = c5633g.f25694a.lastIndexOf(c5637k);
                if (iLastIndexOf < 0 || c5633g.m13152a(iLastIndexOf)) {
                    c5633g.f25694a.add(c5637k);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m13166n() {
        RootLayoutBindingImpl rootLayoutBindingImpl = this.f25710M;
        if (rootLayoutBindingImpl != null) {
            rootLayoutBindingImpl.m13166n();
            return;
        }
        LifecycleOwner lifecycleOwner = this.f25711Q;
        if (lifecycleOwner == null || ((C0573y) lifecycleOwner.getLifecycle()).f2218d.m1509a(EnumC0555p.STARTED)) {
            synchronized (this) {
                try {
                    if (this.f25714c) {
                        return;
                    }
                    this.f25714c = true;
                    if (f25705Y) {
                        this.f25718s.postFrameCallback(this.f25708H);
                    } else {
                        this.f25709L.post(this.f25713b);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m13167o(LifecycleOwner lifecycleOwner) {
        if (lifecycleOwner instanceof Fragment) {
            Log.w("DataBinding", "Setting the fragment as the LifecycleOwner might cause memory leaks because views lives shorter than the Fragment. Consider using Fragment's view lifecycle");
        }
        LifecycleOwner lifecycleOwner2 = this.f25711Q;
        if (lifecycleOwner2 == lifecycleOwner) {
            return;
        }
        if (lifecycleOwner2 != null) {
            lifecycleOwner2.getLifecycle().mo1513b(this.f25712X);
        }
        this.f25711Q = lifecycleOwner;
        if (lifecycleOwner != null) {
            if (this.f25712X == null) {
                this.f25712X = new C5636j(this);
            }
            lifecycleOwner.getLifecycle().mo1512a(this.f25712X);
        }
        for (C5639m c5639m : this.f25715d) {
            if (c5639m != null) {
                c5639m.f25719a.getClass();
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m13168p(C5632f c5632f) {
        C5639m[] c5639mArr = this.f25715d;
        if (c5632f == null) {
            C5639m c5639m = c5639mArr[0];
            if (c5639m != null) {
                c5639m.m13169a();
                return;
            }
            return;
        }
        C5639m c5639m2 = c5639mArr[0];
        C10806c c10806c = f25706Z;
        if (c5639m2 == null) {
            m13165l(c5632f, c10806c);
        } else {
            if (c5639m2.f25720b == c5632f) {
                return;
            }
            if (c5639m2 != null) {
                c5639m2.m13169a();
            }
            m13165l(c5632f, c10806c);
        }
    }
}
