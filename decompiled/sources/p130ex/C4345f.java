package p130ex;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.ocr.AbstractC2834b;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.C7339v;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: ex.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C4345f {

    /* JADX INFO: renamed from: c */
    public static final C4352m f21685c = new C4352m();

    /* JADX INFO: renamed from: d */
    public static final int f21686d;

    /* JADX INFO: renamed from: e */
    public static final int f21687e;

    /* JADX INFO: renamed from: f */
    public static final int f21688f;

    /* JADX INFO: renamed from: g */
    public static final int f21689g;

    /* JADX INFO: renamed from: h */
    public static final int f21690h;

    /* JADX INFO: renamed from: i */
    public static final int f21691i;

    /* JADX INFO: renamed from: j */
    public static final int f21692j;

    /* JADX INFO: renamed from: k */
    public static final int f21693k;

    /* JADX INFO: renamed from: l */
    public static final int f21694l;

    /* JADX INFO: renamed from: m */
    public static final C4345f f21695m;

    /* JADX INFO: renamed from: n */
    public static final C4345f f21696n;

    /* JADX INFO: renamed from: o */
    public static final C4345f f21697o;

    /* JADX INFO: renamed from: p */
    public static final C4345f f21698p;

    /* JADX INFO: renamed from: q */
    public static final C4345f f21699q;

    /* JADX INFO: renamed from: r */
    public static final ArrayList f21700r;

    /* JADX INFO: renamed from: s */
    public static final ArrayList f21701s;

    /* JADX INFO: renamed from: a */
    public final List f21702a;

    /* JADX INFO: renamed from: b */
    public final int f21703b;

    static {
        C4344e c4344e;
        int i11 = f21686d;
        int i12 = i11 << 1;
        f21687e = i11;
        int i13 = i11 << 2;
        f21688f = i12;
        int i14 = i11 << 3;
        f21689g = i13;
        int i15 = i11 << 4;
        f21690h = i14;
        int i16 = i11 << 5;
        f21691i = i15;
        f21692j = i16;
        f21686d = i11 << 7;
        int i17 = (i11 << 6) - 1;
        f21693k = i17;
        int i18 = i11 | i12 | i13;
        f21694l = i18;
        f21695m = new C4345f(i17);
        f21696n = new C4345f(i15 | i16);
        new C4345f(i11);
        new C4345f(i12);
        new C4345f(i13);
        f21697o = new C4345f(i18);
        new C4345f(i14);
        f21698p = new C4345f(i15);
        f21699q = new C4345f(i16);
        new C4345f(i12 | i15 | i16);
        Field[] fields = C4345f.class.getFields();
        AbstractC6405j.m14277e(fields, "getFields(...)");
        ArrayList arrayList = new ArrayList();
        for (Field field : fields) {
            if (Modifier.isStatic(field.getModifiers())) {
                arrayList.add(field);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            C4344e c4344e2 = null;
            if (!it.hasNext()) {
                break;
            }
            Field field2 = (Field) it.next();
            Object obj = field2.get(null);
            C4345f c4345f = obj instanceof C4345f ? (C4345f) obj : null;
            if (c4345f != null) {
                int i19 = c4345f.f21703b;
                String name = field2.getName();
                AbstractC6405j.m14277e(name, "getName(...)");
                c4344e2 = new C4344e(i19, name);
            }
            if (c4344e2 != null) {
                arrayList2.add(c4344e2);
            }
        }
        f21700r = arrayList2;
        Field[] fields2 = C4345f.class.getFields();
        AbstractC6405j.m14277e(fields2, "getFields(...)");
        ArrayList arrayList3 = new ArrayList();
        for (Field field3 : fields2) {
            if (Modifier.isStatic(field3.getModifiers())) {
                arrayList3.add(field3);
            }
        }
        ArrayList<Field> arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (AbstractC6405j.m14274b(((Field) obj2).getType(), Integer.TYPE)) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Field field4 : arrayList4) {
            Object obj3 = field4.get(null);
            AbstractC6405j.m14276d(obj3, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj3).intValue();
            if (iIntValue == ((-iIntValue) & iIntValue)) {
                String name2 = field4.getName();
                AbstractC6405j.m14277e(name2, "getName(...)");
                c4344e = new C4344e(iIntValue, name2);
            } else {
                c4344e = null;
            }
            if (c4344e != null) {
                arrayList5.add(c4344e);
            }
        }
        f21701s = arrayList5;
    }

    public C4345f(int i11, List excludes) {
        AbstractC6405j.m14278f(excludes, "excludes");
        this.f21702a = excludes;
        Iterator it = excludes.iterator();
        while (it.hasNext()) {
            i11 &= ~((AbstractC4343d) it.next()).mo11801a();
        }
        this.f21703b = i11;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m11802a(int i11) {
        return (this.f21703b & i11) != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C4345f.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.DescriptorKindFilter");
        C4345f c4345f = (C4345f) obj;
        return AbstractC6405j.m14274b(this.f21702a, c4345f.f21702a) && this.f21703b == c4345f.f21703b;
    }

    public final int hashCode() {
        return (this.f21702a.hashCode() * 31) + this.f21703b;
    }

    public final String toString() {
        Object next;
        Iterator it = f21700r.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((C4344e) next).f21683a != this.f21703b);
        C4344e c4344e = (C4344e) next;
        String strM15727O = c4344e != null ? c4344e.f21684b : null;
        if (strM15727O == null) {
            ArrayList arrayList = new ArrayList();
            for (C4344e c4344e2 : f21701s) {
                String str = m11802a(c4344e2.f21683a) ? c4344e2.f21684b : null;
                if (str != null) {
                    arrayList.add(str);
                }
            }
            strM15727O = AbstractC7332o.m15727O(arrayList, " | ", null, null, null, 62);
        }
        return AbstractC8471a.m17551l(AbstractC2834b.m8501r("DescriptorKindFilter(", strM15727O, ArcCommonLog.TAG_COMMA), this.f21702a, ')');
    }

    public /* synthetic */ C4345f(int i11) {
        this(i11, C7339v.f30921a);
    }
}
