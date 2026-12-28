package tw;

import androidx.fragment.app.C0436e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7315c0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7311a0;
import mu.C7331n;
import mu.C7341x;
import mu.C7343z;
import p448sw.C9557h;
import p448sw.C9558i;
import p448sw.EnumC9556g;
import p474u9.AbstractC10177l0;
import p511vw.AbstractC10817d;
import p566xx.AbstractC12172v;
import rw.InterfaceC9244f;

/* JADX INFO: renamed from: tw.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C9898f implements InterfaceC9244f {

    /* JADX INFO: renamed from: d */
    public static final List f40563d;

    /* JADX INFO: renamed from: a */
    public final String[] f40564a;

    /* JADX INFO: renamed from: b */
    public final Set f40565b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f40566c;

    static {
        String strM15727O = AbstractC7332o.m15727O(AbstractC7333p.m15780j('k', 'o', 't', 'l', 'i', 'n'), "", null, null, null, 62);
        List listM15780j = AbstractC7333p.m15780j(AbstractC10177l0.m19441g(strM15727O, "/Any"), AbstractC10177l0.m19441g(strM15727O, "/Nothing"), AbstractC10177l0.m19441g(strM15727O, "/Unit"), AbstractC10177l0.m19441g(strM15727O, "/Throwable"), AbstractC10177l0.m19441g(strM15727O, "/Number"), AbstractC10177l0.m19441g(strM15727O, "/Byte"), AbstractC10177l0.m19441g(strM15727O, "/Double"), AbstractC10177l0.m19441g(strM15727O, "/Float"), AbstractC10177l0.m19441g(strM15727O, "/Int"), AbstractC10177l0.m19441g(strM15727O, "/Long"), AbstractC10177l0.m19441g(strM15727O, "/Short"), AbstractC10177l0.m19441g(strM15727O, "/Boolean"), AbstractC10177l0.m19441g(strM15727O, "/Char"), AbstractC10177l0.m19441g(strM15727O, "/CharSequence"), AbstractC10177l0.m19441g(strM15727O, "/String"), AbstractC10177l0.m19441g(strM15727O, "/Comparable"), AbstractC10177l0.m19441g(strM15727O, "/Enum"), AbstractC10177l0.m19441g(strM15727O, "/Array"), AbstractC10177l0.m19441g(strM15727O, "/ByteArray"), AbstractC10177l0.m19441g(strM15727O, "/DoubleArray"), AbstractC10177l0.m19441g(strM15727O, "/FloatArray"), AbstractC10177l0.m19441g(strM15727O, "/IntArray"), AbstractC10177l0.m19441g(strM15727O, "/LongArray"), AbstractC10177l0.m19441g(strM15727O, "/ShortArray"), AbstractC10177l0.m19441g(strM15727O, "/BooleanArray"), AbstractC10177l0.m19441g(strM15727O, "/CharArray"), AbstractC10177l0.m19441g(strM15727O, "/Cloneable"), AbstractC10177l0.m19441g(strM15727O, "/Annotation"), AbstractC10177l0.m19441g(strM15727O, "/collections/Iterable"), AbstractC10177l0.m19441g(strM15727O, "/collections/MutableIterable"), AbstractC10177l0.m19441g(strM15727O, "/collections/Collection"), AbstractC10177l0.m19441g(strM15727O, "/collections/MutableCollection"), AbstractC10177l0.m19441g(strM15727O, "/collections/List"), AbstractC10177l0.m19441g(strM15727O, "/collections/MutableList"), AbstractC10177l0.m19441g(strM15727O, "/collections/Set"), AbstractC10177l0.m19441g(strM15727O, "/collections/MutableSet"), AbstractC10177l0.m19441g(strM15727O, "/collections/Map"), AbstractC10177l0.m19441g(strM15727O, "/collections/MutableMap"), AbstractC10177l0.m19441g(strM15727O, "/collections/Map.Entry"), AbstractC10177l0.m19441g(strM15727O, "/collections/MutableMap.MutableEntry"), AbstractC10177l0.m19441g(strM15727O, "/collections/Iterator"), AbstractC10177l0.m19441g(strM15727O, "/collections/MutableIterator"), AbstractC10177l0.m19441g(strM15727O, "/collections/ListIterator"), AbstractC10177l0.m19441g(strM15727O, "/collections/MutableListIterator"));
        f40563d = listM15780j;
        C7331n c7331nM15713B0 = AbstractC7332o.m15713B0(listM15780j);
        int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(c7331nM15713B0, 10));
        if (iM15647a < 16) {
            iM15647a = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a);
        Iterator it = c7331nM15713B0.iterator();
        while (true) {
            C7311a0 c7311a0 = (C7311a0) it;
            if (!c7311a0.f30896b.hasNext()) {
                return;
            }
            C7343z c7343z = (C7343z) c7311a0.next();
            linkedHashMap.put((String) c7343z.f30925b, Integer.valueOf(c7343z.f30924a));
        }
    }

    public C9898f(C9558i c9558i, String[] strings) {
        AbstractC6405j.m14278f(strings, "strings");
        List list = c9558i.f39245c;
        Set setM15711A0 = list.isEmpty() ? C7341x.f30923a : AbstractC7332o.m15711A0(list);
        List<C9557h> list2 = c9558i.f39244b;
        AbstractC6405j.m14277e(list2, "getRecordList(...)");
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(list2.size());
        for (C9557h c9557h : list2) {
            int i11 = c9557h.f39236c;
            for (int i12 = 0; i12 < i11; i12++) {
                arrayList.add(c9557h);
            }
        }
        arrayList.trimToSize();
        this.f40564a = strings;
        this.f40565b = setM15711A0;
        this.f40566c = arrayList;
    }

    @Override // rw.InterfaceC9244f
    /* JADX INFO: renamed from: a */
    public final String mo18489a(int i11) {
        return getString(i11);
    }

    @Override // rw.InterfaceC9244f
    /* JADX INFO: renamed from: b */
    public final boolean mo18490b(int i11) {
        return this.f40565b.contains(Integer.valueOf(i11));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003f  */
    @Override // rw.InterfaceC9244f
    public final String getString(int i11) {
        String strM21692m;
        C9557h c9557h = (C9557h) this.f40566c.get(i11);
        int i12 = c9557h.f39235b;
        if ((i12 & 4) == 4) {
            Object obj = c9557h.f39238e;
            if (obj instanceof String) {
                strM21692m = (String) obj;
            } else {
                AbstractC10817d abstractC10817d = (AbstractC10817d) obj;
                String strM20167w = abstractC10817d.m20167w();
                if (abstractC10817d.mo20162m()) {
                    c9557h.f39238e = strM20167w;
                }
                strM21692m = strM20167w;
            }
        } else if ((i12 & 2) == 2) {
            List list = f40563d;
            int size = list.size();
            int i13 = c9557h.f39237d;
            if (i13 < 0 || i13 >= size) {
                strM21692m = this.f40564a[i11];
            } else {
                strM21692m = (String) list.get(i13);
            }
        } else {
            strM21692m = this.f40564a[i11];
        }
        if (c9557h.f39240s.size() >= 2) {
            List list2 = c9557h.f39240s;
            AbstractC6405j.m14275c(list2);
            Integer num = (Integer) list2.get(0);
            Integer num2 = (Integer) list2.get(1);
            if (num.intValue() >= 0 && num.intValue() <= num2.intValue() && num2.intValue() <= strM21692m.length()) {
                strM21692m = strM21692m.substring(num.intValue(), num2.intValue());
                AbstractC6405j.m14277e(strM21692m, "substring(...)");
            }
        }
        if (c9557h.f39230L.size() >= 2) {
            List list3 = c9557h.f39230L;
            AbstractC6405j.m14275c(list3);
            Integer num3 = (Integer) list3.get(0);
            Integer num4 = (Integer) list3.get(1);
            AbstractC6405j.m14275c(strM21692m);
            strM21692m = AbstractC12172v.m21692m(strM21692m, (char) num3.intValue(), (char) num4.intValue());
        }
        EnumC9556g enumC9556g = c9557h.f39239f;
        if (enumC9556g == null) {
            enumC9556g = EnumC9556g.NONE;
        }
        int i14 = AbstractC9899g.f40567a[enumC9556g.ordinal()];
        if (i14 != 1) {
            if (i14 == 2) {
                AbstractC6405j.m14275c(strM21692m);
                strM21692m = AbstractC12172v.m21692m(strM21692m, '$', '.');
            } else {
                if (i14 != 3) {
                    throw new C0436e0(7);
                }
                if (strM21692m.length() >= 2) {
                    strM21692m = strM21692m.substring(1, strM21692m.length() - 1);
                    AbstractC6405j.m14277e(strM21692m, "substring(...)");
                }
                strM21692m = AbstractC12172v.m21692m(strM21692m, '$', '.');
            }
        }
        AbstractC6405j.m14275c(strM21692m);
        return strM21692m;
    }
}
