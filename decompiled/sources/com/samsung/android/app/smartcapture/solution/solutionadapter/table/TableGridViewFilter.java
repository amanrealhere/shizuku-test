package com.samsung.android.app.smartcapture.solution.solutionadapter.table;

import android.graphics.Rect;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import com.samsung.android.app.smartcapture.solution.model.TableEntity;
import com.samsung.android.app.smartcapture.solution.util.LabelGridUtil;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import ne.C7540a;
import p257k3.AbstractC6317a;
import p545x9.AbstractC11726g0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/table/TableGridViewFilter;", "", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TableGridViewFilter {

    /* JADX INFO: renamed from: a */
    public static final TableGridViewFilter f17533a = new TableGridViewFilter();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f17534b;

    static {
        Logger.f13199a.getClass();
        f17534b = Logger.Companion.m6513b("TableGridViewFilter");
    }

    private TableGridViewFilter() {
    }

    /* JADX WARN: Code duplicated, block: B:123:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:200:0x0441  */
    /* JADX WARN: Code duplicated, block: B:211:0x0465  */
    /* JADX WARN: Code duplicated, block: B:212:0x0468  */
    /* JADX WARN: Code duplicated, block: B:215:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:219:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:228:0x04c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:251:0x02c4 A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static ArrayList m8245a(List list, ArrayList arrayList, ArrayList arrayList2) {
        Iterator it;
        boolean z9;
        boolean z11;
        int i11;
        boolean z12;
        ArrayList arrayList3;
        boolean z13;
        int i12;
        Iterator it2;
        boolean z14;
        ArrayList arrayList4;
        Iterator it3;
        boolean z15;
        boolean z16;
        boolean z17;
        String str;
        ArrayList arrayList5 = new ArrayList();
        Iterator it4 = list.iterator();
        while (it4.hasNext()) {
            Object next = it4.next();
            OnScreenEntity onScreenEntity = (OnScreenEntity) next;
            int i13 = 0;
            if (onScreenEntity instanceof TableEntity) {
                TableEntity tableEntity = (TableEntity) onScreenEntity;
                Rect rect = tableEntity.f16738a;
                f17533a.getClass();
                ArrayList arrayList6 = new ArrayList();
                for (Object obj : arrayList2) {
                    Rect rect2 = (Rect) obj;
                    if (rect.contains(rect2.centerX(), rect2.centerY())) {
                        arrayList6.add(obj);
                    }
                }
                List<List> listM8246b = m8246b(arrayList6);
                Iterator it5 = listM8246b.iterator();
                int size = 0;
                while (it5.hasNext()) {
                    size += ((List) it5.next()).size();
                }
                ArrayList arrayList7 = new ArrayList(AbstractC7333p.m15774d(listM8246b, 10));
                for (List<Rect> list2 : listM8246b) {
                    ArrayList arrayList8 = new ArrayList();
                    for (Rect rect3 : list2) {
                        LabelGridUtil labelGridUtil = LabelGridUtil.f17638a;
                        int i14 = rect.top;
                        labelGridUtil.getClass();
                        Rect rectM8301b = LabelGridUtil.m8301b(rect3, arrayList2, i14);
                        Pair pair = rectM8301b != null ? new Pair(rect3, rectM8301b) : null;
                        if (pair != null) {
                            arrayList8.add(pair);
                        }
                    }
                    arrayList7.add(arrayList8);
                }
                Rect rect4 = null;
                ArrayList arrayListM15776f = AbstractC7333p.m15776f(arrayList7);
                if (arrayList7.isEmpty()) {
                    i11 = 0;
                } else {
                    Iterator it6 = arrayList7.iterator();
                    i11 = 0;
                    while (it6.hasNext()) {
                        if (((List) it6.next()).size() >= 2 && (i11 = i11 + 1) < 0) {
                            AbstractC7333p.m15784n();
                            throw null;
                        }
                    }
                }
                if (arrayListM15776f.isEmpty()) {
                    z12 = false;
                    break;
                }
                Iterator it7 = arrayListM15776f.iterator();
                while (true) {
                    if (!it7.hasNext()) {
                        z12 = false;
                        break;
                    }
                    Pair pair2 = (Pair) it7.next();
                    Rect rect5 = (Rect) pair2.f28131a;
                    Rect rect6 = (Rect) pair2.f28132b;
                    if (!arrayList.isEmpty()) {
                        Iterator it8 = arrayList.iterator();
                        while (it8.hasNext()) {
                            Rect rect7 = (Rect) it8.next();
                            if (rect6.contains(rect7.centerX(), rect7.centerY()) && rect7.height() >= rect5.height() * 2.0f) {
                                z12 = true;
                                break;
                            }
                        }
                    }
                }
                LabelGridUtil labelGridUtil2 = LabelGridUtil.f17638a;
                ArrayList arrayListM15776f2 = AbstractC7333p.m15776f(m8246b(arrayList2));
                labelGridUtil2.getClass();
                ArrayList arrayList9 = new ArrayList();
                for (Object obj2 : arrayListM15776f2) {
                    if (LabelGridUtil.m8301b((Rect) obj2, arrayListM15776f2, 0) != null) {
                        arrayList9.add(obj2);
                    }
                }
                ArrayList arrayListM8300a = LabelGridUtil.m8300a(arrayList9, new C7540a(13), new C7540a(14));
                ArrayList<List> arrayList10 = new ArrayList();
                for (Object obj3 : arrayListM8300a) {
                    if (((List) obj3).size() >= 2) {
                        arrayList10.add(obj3);
                    }
                }
                if (arrayList10.size() < 2) {
                    it = it4;
                    arrayList3 = arrayListM15776f;
                } else {
                    ArrayList arrayListM8300a2 = LabelGridUtil.m8300a(AbstractC7333p.m15776f(arrayList10), new C7540a(15), new C7540a(16));
                    ArrayList<List> arrayList11 = new ArrayList();
                    Iterator it9 = arrayListM8300a2.iterator();
                    while (it9.hasNext()) {
                        Object next2 = it9.next();
                        List list3 = (List) next2;
                        if (!arrayList10.isEmpty()) {
                            int i15 = i13;
                            for (List list4 : arrayList10) {
                                if (list4 == null || !list4.isEmpty()) {
                                    Iterator it10 = list4.iterator();
                                    while (it10.hasNext()) {
                                        if (list3.contains((Rect) it10.next())) {
                                            i15++;
                                            if (i15 >= 0) {
                                                break;
                                            }
                                            AbstractC7333p.m15784n();
                                            throw null;
                                        }
                                    }
                                }
                            }
                            i13 = i15;
                        }
                        Iterator it11 = it4;
                        if (i13 >= 2) {
                            arrayList4 = arrayListM15776f;
                            ArrayList arrayList12 = new ArrayList(AbstractC7333p.m15774d(list3, 10));
                            Iterator it12 = list3.iterator();
                            while (it12.hasNext()) {
                                arrayList12.add(Integer.valueOf(((Rect) it12.next()).centerX()));
                            }
                            int iIntValue = ((Number) AbstractC7332o.m15734V(arrayList12)).intValue() - ((Number) AbstractC7332o.m15738Z(arrayList12)).intValue();
                            it3 = it9;
                            ArrayList arrayList13 = new ArrayList(AbstractC7333p.m15774d(list3, 10));
                            Iterator it13 = list3.iterator();
                            while (it13.hasNext()) {
                                arrayList13.add(Integer.valueOf(((Rect) it13.next()).left));
                            }
                            z15 = iIntValue < ((Number) AbstractC7332o.m15734V(arrayList13)).intValue() - ((Number) AbstractC7332o.m15738Z(arrayList13)).intValue();
                            if (z15) {
                                arrayList11.add(next2);
                            }
                            it4 = it11;
                            arrayListM15776f = arrayList4;
                            it9 = it3;
                            i13 = 0;
                        } else {
                            arrayList4 = arrayListM15776f;
                            it3 = it9;
                        }
                        if (z15) {
                            arrayList11.add(next2);
                        }
                        it4 = it11;
                        arrayListM15776f = arrayList4;
                        it9 = it3;
                        i13 = 0;
                    }
                    it = it4;
                    arrayList3 = arrayListM15776f;
                    if (arrayList11.size() >= 2) {
                        ArrayList arrayList14 = new ArrayList();
                        Iterator it14 = arrayList10.iterator();
                        while (it14.hasNext()) {
                            Object next3 = it14.next();
                            List<Rect> list5 = (List) next3;
                            if (list5 == null || !list5.isEmpty()) {
                                i12 = 0;
                                for (Rect rect8 : list5) {
                                    if (arrayList11.isEmpty()) {
                                        it2 = it14;
                                        z14 = false;
                                        break;
                                    }
                                    Iterator it15 = arrayList11.iterator();
                                    while (true) {
                                        if (!it15.hasNext()) {
                                            it2 = it14;
                                            z14 = false;
                                            break;
                                        }
                                        it2 = it14;
                                        if (((List) it15.next()).contains(rect8)) {
                                            z14 = true;
                                            break;
                                        }
                                        it14 = it2;
                                    }
                                    if (z14 && (i12 = i12 + 1) < 0) {
                                        AbstractC7333p.m15784n();
                                        throw null;
                                    }
                                    it14 = it2;
                                }
                            } else {
                                i12 = 0;
                            }
                            Iterator it16 = it14;
                            if (i12 >= 2) {
                                arrayList14.add(next3);
                            }
                            it14 = it16;
                        }
                        ArrayList arrayList15 = new ArrayList(AbstractC7333p.m15774d(arrayList14, 10));
                        Iterator it17 = arrayList14.iterator();
                        while (it17.hasNext()) {
                            Iterator it18 = ((List) it17.next()).iterator();
                            if (!it18.hasNext()) {
                                throw new NoSuchElementException();
                            }
                            int i16 = ((Rect) it18.next()).top;
                            while (it18.hasNext()) {
                                int i17 = ((Rect) it18.next()).top;
                                if (i16 > i17) {
                                    i16 = i17;
                                }
                            }
                            arrayList15.add(Integer.valueOf(i16));
                        }
                        int i18 = 10;
                        ArrayList arrayList16 = new ArrayList(AbstractC7333p.m15774d(arrayList11, 10));
                        for (List list6 : arrayList11) {
                            ArrayList arrayList17 = new ArrayList(AbstractC7333p.m15774d(list6, i18));
                            Iterator it19 = list6.iterator();
                            while (it19.hasNext()) {
                                arrayList17.add(Integer.valueOf(((Rect) it19.next()).centerX()));
                            }
                            arrayList16.add(Integer.valueOf((int) AbstractC7332o.m15769z(arrayList17)));
                            z12 = z12;
                            i18 = 10;
                        }
                        z13 = z12;
                        if (arrayList15.size() >= 2 && LabelGridUtil.m8302c(AbstractC7332o.m15753o0(arrayList15)) && LabelGridUtil.m8302c(AbstractC7332o.m15753o0(arrayList16))) {
                            rect4 = new Rect((Rect) AbstractC7332o.m15720H(AbstractC7333p.m15776f(arrayList11)));
                            Iterator it20 = AbstractC7333p.m15776f(arrayList11).iterator();
                            while (it20.hasNext()) {
                                rect4.union((Rect) it20.next());
                            }
                        } else {
                            rect4 = null;
                        }
                    }
                    if (rect4 == null && Rect.intersects(rect4, rect)) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    z17 = (!z13 || z16) && ((float) arrayList3.size()) >= ((float) size) * 0.5f && i11 >= 2;
                    String str2 = tableEntity.f16743f;
                    int i19 = tableEntity.f16740c;
                    int i21 = tableEntity.f16741d;
                    int size2 = arrayList3.size();
                    if (z17) {
                        str = "it is an icon grid; dropping the table";
                    } else {
                        str = "keeping the table";
                    }
                    StringBuilder sb2 = new StringBuilder("table ");
                    sb2.append(rect);
                    sb2.append(" (");
                    sb2.append(str2);
                    sb2.append("): shape=");
                    AbstractC6317a.m14178v(sb2, i19, "x", i21, ", texts=");
                    AbstractC6317a.m14178v(sb2, size, ", labels under empty space=", size2, " in ");
                    sb2.append(i11);
                    sb2.append(" lines, SER icon over a label=");
                    sb2.append(z13);
                    sb2.append(", label grid=");
                    sb2.append(z16);
                    sb2.append(" -> ");
                    sb2.append(str);
                    z9 = false;
                    f17534b.mo6511c(sb2.toString(), new Object[0]);
                    if (z17) {
                        z11 = true;
                    }
                    if (!z11) {
                        arrayList5.add(next);
                    }
                    it4 = it;
                }
                z13 = z12;
                if (rect4 == null) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                if (z13) {
                }
                String str3 = tableEntity.f16743f;
                int i110 = tableEntity.f16740c;
                int i22 = tableEntity.f16741d;
                int size3 = arrayList3.size();
                if (z17) {
                    str = "it is an icon grid; dropping the table";
                } else {
                    str = "keeping the table";
                }
                StringBuilder sb3 = new StringBuilder("table ");
                sb3.append(rect);
                sb3.append(" (");
                sb3.append(str3);
                sb3.append("): shape=");
                AbstractC6317a.m14178v(sb3, i110, "x", i22, ", texts=");
                AbstractC6317a.m14178v(sb3, size, ", labels under empty space=", size3, " in ");
                sb3.append(i11);
                sb3.append(" lines, SER icon over a label=");
                sb3.append(z13);
                sb3.append(", label grid=");
                sb3.append(z16);
                sb3.append(" -> ");
                sb3.append(str);
                z9 = false;
                f17534b.mo6511c(sb3.toString(), new Object[0]);
                if (z17) {
                    z11 = true;
                }
                if (!z11) {
                    arrayList5.add(next);
                }
                it4 = it;
            } else {
                it = it4;
                z9 = false;
            }
            z11 = z9;
            if (!z11) {
                arrayList5.add(next);
            }
            it4 = it;
        }
        return arrayList5;
    }

    /* JADX INFO: renamed from: b */
    public static List m8246b(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return C7339v.f30921a;
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((Rect) it.next()).height()));
        }
        double dM15769z = AbstractC7332o.m15769z(arrayList2) / ((double) 2);
        ArrayList<List> arrayList3 = new ArrayList();
        for (Rect rect : AbstractC7332o.m15754p0(arrayList, new Comparator() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.table.TableGridViewFilter$textLines$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AbstractC11726g0.m21021b(Integer.valueOf(((Rect) obj).centerY()), Integer.valueOf(((Rect) obj2).centerY()));
            }
        })) {
            List list = (List) AbstractC7332o.m15730R(arrayList3);
            if (list == null || rect.centerY() - ((Rect) AbstractC7332o.m15720H(list)).centerY() > dM15769z) {
                arrayList3.add(AbstractC7333p.m15782l(rect));
            } else {
                list.add(rect);
            }
        }
        ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(arrayList3, 10));
        for (List list2 : arrayList3) {
            Iterator it2 = list2.iterator();
            if (!it2.hasNext()) {
                throw new NoSuchElementException();
            }
            int iHeight = ((Rect) it2.next()).height();
            while (it2.hasNext()) {
                int iHeight2 = ((Rect) it2.next()).height();
                if (iHeight < iHeight2) {
                    iHeight = iHeight2;
                }
            }
            ArrayList arrayList5 = new ArrayList();
            for (Rect rect2 : AbstractC7332o.m15754p0(list2, new Comparator() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.table.TableGridViewFilter$textLines$lambda$2$$inlined$sortedBy$1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return AbstractC11726g0.m21021b(Integer.valueOf(((Rect) obj).left), Integer.valueOf(((Rect) obj2).left));
                }
            })) {
                Rect rect3 = (Rect) AbstractC7332o.m15730R(arrayList5);
                if (rect3 == null || rect2.left - rect3.right > iHeight) {
                    arrayList5.add(new Rect(rect2));
                } else {
                    rect3.union(rect2);
                }
            }
            arrayList4.add(arrayList5);
        }
        return arrayList4;
    }
}
