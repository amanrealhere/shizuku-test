package androidx.fragment.app;

import android.util.Log;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p454t4.AbstractC9718d;

/* JADX INFO: renamed from: androidx.fragment.app.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0419a implements InterfaceC0429c1 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f1777a;

    /* JADX INFO: renamed from: b */
    public int f1778b;

    /* JADX INFO: renamed from: c */
    public int f1779c;

    /* JADX INFO: renamed from: d */
    public int f1780d;

    /* JADX INFO: renamed from: e */
    public int f1781e;

    /* JADX INFO: renamed from: f */
    public int f1782f;

    /* JADX INFO: renamed from: g */
    public boolean f1783g;

    /* JADX INFO: renamed from: h */
    public boolean f1784h;

    /* JADX INFO: renamed from: i */
    public String f1785i;

    /* JADX INFO: renamed from: j */
    public int f1786j;

    /* JADX INFO: renamed from: k */
    public CharSequence f1787k;

    /* JADX INFO: renamed from: l */
    public int f1788l;

    /* JADX INFO: renamed from: m */
    public CharSequence f1789m;

    /* JADX INFO: renamed from: n */
    public ArrayList f1790n;

    /* JADX INFO: renamed from: o */
    public ArrayList f1791o;

    /* JADX INFO: renamed from: p */
    public boolean f1792p;

    /* JADX INFO: renamed from: q */
    public ArrayList f1793q;

    /* JADX INFO: renamed from: r */
    public final AbstractC0441f1 f1794r;

    /* JADX INFO: renamed from: s */
    public boolean f1795s;

    /* JADX INFO: renamed from: t */
    public int f1796t;

    public C0419a(AbstractC0441f1 abstractC0441f1) {
        abstractC0441f1.m1285G();
        AbstractC0484q0 abstractC0484q0 = abstractC0441f1.f1892w;
        if (abstractC0484q0 != null) {
            abstractC0484q0.f2046b.getClassLoader();
        }
        this.f1777a = new ArrayList();
        this.f1784h = true;
        this.f1792p = false;
        this.f1796t = -1;
        this.f1794r = abstractC0441f1;
    }

    @Override // androidx.fragment.app.InterfaceC0429c1
    /* JADX INFO: renamed from: a */
    public final boolean mo1249a(ArrayList arrayList, ArrayList arrayList2) {
        if (AbstractC0441f1.m1276J(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f1783g) {
            return true;
        }
        this.f1794r.f1873d.add(this);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final void m1250b(C0485q1 c0485q1) {
        this.f1777a.add(c0485q1);
        c0485q1.f2052d = this.f1778b;
        c0485q1.f2053e = this.f1779c;
        c0485q1.f2054f = this.f1780d;
        c0485q1.f2055g = this.f1781e;
    }

    /* JADX INFO: renamed from: c */
    public final void m1251c(int i11) {
        if (this.f1783g) {
            if (AbstractC0441f1.m1276J(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i11);
            }
            ArrayList arrayList = this.f1777a;
            int size = arrayList.size();
            for (int i12 = 0; i12 < size; i12++) {
                C0485q1 c0485q1 = (C0485q1) arrayList.get(i12);
                Fragment fragment = c0485q1.f2050b;
                if (fragment != null) {
                    fragment.mBackStackNesting += i11;
                    if (AbstractC0441f1.m1276J(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + c0485q1.f2050b + " to " + c0485q1.f2050b.mBackStackNesting);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m1252d() {
        Fragment fragment;
        ArrayList arrayList = this.f1777a;
        int size = arrayList.size() - 1;
        while (size >= 0) {
            C0485q1 c0485q1 = (C0485q1) arrayList.get(size);
            if (c0485q1.f2051c) {
                if (c0485q1.f2049a == 8) {
                    c0485q1.f2051c = false;
                    arrayList.remove(size - 1);
                    size--;
                } else {
                    int i11 = c0485q1.f2050b.mContainerId;
                    c0485q1.f2049a = 2;
                    c0485q1.f2051c = false;
                    for (int i12 = size - 1; i12 >= 0; i12--) {
                        C0485q1 c0485q2 = (C0485q1) arrayList.get(i12);
                        if (c0485q2.f2051c && (fragment = c0485q2.f2050b) != null && fragment.mContainerId == i11) {
                            arrayList.remove(i12);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m1253e() {
        m1254f(false, true);
    }

    /* JADX INFO: renamed from: f */
    public final int m1254f(boolean z9, boolean z11) {
        if (this.f1795s) {
            throw new IllegalStateException("commit already called");
        }
        if (AbstractC0441f1.m1276J(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new C0422a2(1));
            m1256h("  ", printWriter, true);
            printWriter.close();
        }
        this.f1795s = true;
        boolean z12 = this.f1783g;
        AbstractC0441f1 abstractC0441f1 = this.f1794r;
        if (z12) {
            this.f1796t = abstractC0441f1.f1880k.getAndIncrement();
        } else {
            this.f1796t = -1;
        }
        if (z11) {
            abstractC0441f1.m1329x(this, z9);
        }
        return this.f1796t;
    }

    /* JADX INFO: renamed from: g */
    public final void m1255g(int i11, Fragment fragment, String str, int i12) {
        String str2 = fragment.mPreviousWho;
        if (str2 != null) {
            AbstractC9718d.m18998c(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = fragment.mTag;
            if (str3 != null && !str.equals(str3)) {
                StringBuilder sb2 = new StringBuilder("Can't change tag of fragment ");
                sb2.append(fragment);
                sb2.append(": was ");
                throw new IllegalStateException(AbstractC6317a.m14170n(sb2, fragment.mTag, " now ", str));
            }
            fragment.mTag = str;
        }
        if (i11 != 0) {
            if (i11 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i13 = fragment.mFragmentId;
            if (i13 != 0 && i13 != i11) {
                StringBuilder sb3 = new StringBuilder("Can't change container ID of fragment ");
                sb3.append(fragment);
                sb3.append(": was ");
                throw new IllegalStateException(AbstractC0073a.m156h(fragment.mFragmentId, i11, " now ", sb3));
            }
            fragment.mFragmentId = i11;
            fragment.mContainerId = i11;
        }
        m1250b(new C0485q1(fragment, i12));
        fragment.mFragmentManager = this.f1794r;
    }

    /* JADX INFO: renamed from: h */
    public final void m1256h(String str, PrintWriter printWriter, boolean z9) {
        String str2;
        if (z9) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f1785i);
            printWriter.print(" mIndex=");
            printWriter.print(this.f1796t);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f1795s);
            if (this.f1782f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f1782f));
            }
            if (this.f1778b != 0 || this.f1779c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f1778b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f1779c));
            }
            if (this.f1780d != 0 || this.f1781e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f1780d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f1781e));
            }
            if (this.f1786j != 0 || this.f1787k != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f1786j));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f1787k);
            }
            if (this.f1788l != 0 || this.f1789m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f1788l));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f1789m);
            }
        }
        ArrayList arrayList = this.f1777a;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            C0485q1 c0485q1 = (C0485q1) arrayList.get(i11);
            switch (c0485q1.f2049a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + c0485q1.f2049a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i11);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(c0485q1.f2050b);
            if (z9) {
                if (c0485q1.f2052d != 0 || c0485q1.f2053e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(c0485q1.f2052d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(c0485q1.f2053e));
                }
                if (c0485q1.f2054f != 0 || c0485q1.f2055g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(c0485q1.f2054f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(c0485q1.f2055g));
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m1257i(int i11, Fragment fragment, String str) {
        if (i11 == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        m1255g(i11, fragment, str, 2);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("BackStackEntry{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f1796t >= 0) {
            sb2.append(" #");
            sb2.append(this.f1796t);
        }
        if (this.f1785i != null) {
            sb2.append(" ");
            sb2.append(this.f1785i);
        }
        sb2.append(ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
        return sb2.toString();
    }
}
