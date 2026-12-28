package p513vy;

import bv.InterfaceC1205a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7337t;
import mu.C7339v;
import p031b8.C1080c;
import p535wy.AbstractC11571b;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12602r1;

/* JADX INFO: renamed from: vy.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C10880s implements Iterable, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public final String[] f43320a;

    public C10880s(String[] strArr) {
        this.f43320a = strArr;
    }

    /* JADX INFO: renamed from: e */
    public final String m20260e(String name) {
        AbstractC6405j.m14278f(name, "name");
        String[] strArr = this.f43320a;
        int length = strArr.length - 2;
        int iM22135a = AbstractC12602r1.m22135a(length, 0, -2);
        if (iM22135a > length) {
            return null;
        }
        while (!AbstractC12172v.m21687h(name, strArr[length], true)) {
            if (length == iM22135a) {
                return null;
            }
            length -= 2;
        }
        return strArr[length + 1];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C10880s) {
            return Arrays.equals(this.f43320a, ((C10880s) obj).f43320a);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final String m20261f(int i11) {
        return this.f43320a[i11 * 2];
    }

    /* JADX INFO: renamed from: h */
    public final Set m20262h() {
        Comparator CASE_INSENSITIVE_ORDER = String.CASE_INSENSITIVE_ORDER;
        AbstractC6405j.m14277e(CASE_INSENSITIVE_ORDER, "CASE_INSENSITIVE_ORDER");
        TreeSet treeSet = new TreeSet(CASE_INSENSITIVE_ORDER);
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            treeSet.add(m20261f(i11));
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(treeSet);
        AbstractC6405j.m14277e(setUnmodifiableSet, "unmodifiableSet(result)");
        return setUnmodifiableSet;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f43320a);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int size = size();
        Pair[] pairArr = new Pair[size];
        for (int i11 = 0; i11 < size; i11++) {
            pairArr[i11] = new Pair(m20261f(i11), m20264k(i11));
        }
        return AbstractC6405j.m14280h(pairArr);
    }

    /* JADX INFO: renamed from: j */
    public final C1080c m20263j() {
        C1080c c1080c = new C1080c(2);
        AbstractC7337t.m15789s(c1080c.f4837a, this.f43320a);
        return c1080c;
    }

    /* JADX INFO: renamed from: k */
    public final String m20264k(int i11) {
        return this.f43320a[(i11 * 2) + 1];
    }

    /* JADX INFO: renamed from: l */
    public final List m20265l(String name) {
        AbstractC6405j.m14278f(name, "name");
        int size = size();
        ArrayList arrayList = null;
        for (int i11 = 0; i11 < size; i11++) {
            if (name.equalsIgnoreCase(m20261f(i11))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(m20264k(i11));
            }
        }
        if (arrayList == null) {
            return C7339v.f30921a;
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        AbstractC6405j.m14277e(listUnmodifiableList, "{\n      Collections.unmodifiableList(result)\n    }");
        return listUnmodifiableList;
    }

    public final int size() {
        return this.f43320a.length / 2;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            String strM20261f = m20261f(i11);
            String strM20264k = m20264k(i11);
            sb2.append(strM20261f);
            sb2.append(": ");
            if (AbstractC11571b.m20837q(strM20261f)) {
                strM20264k = "██";
            }
            sb2.append(strM20264k);
            sb2.append("\n");
        }
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
