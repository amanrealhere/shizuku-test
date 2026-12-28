package com.samsung.android.app.smartcapture.solution.model;

import android.graphics.Rect;
import androidx.fragment.app.C0436e0;
import com.samsung.android.ocr.AbstractC2834b;
import dj.C3999c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7315c0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7311a0;
import mu.C7331n;
import mu.C7343z;
import mu.InterfaceC7342y;
import p004a3.AbstractC0073a;
import p200hv.C5478g;
import p200hv.C5479h;
import p257k3.AbstractC6317a;
import p426rm.C8956d;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11324tf;
import p522w9.AbstractC11346v1;
import p545x9.AbstractC11726g0;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/TableEntity;", "Lcom/samsung/android/app/smartcapture/solution/model/OnScreenEntity;", "Slot", "TableView", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class TableEntity implements OnScreenEntity {

    /* JADX INFO: renamed from: a */
    public final Rect f16738a;

    /* JADX INFO: renamed from: b */
    public final float f16739b;

    /* JADX INFO: renamed from: c */
    public final int f16740c;

    /* JADX INFO: renamed from: d */
    public final int f16741d;

    /* JADX INFO: renamed from: e */
    public final List f16742e;

    /* JADX INFO: renamed from: f */
    public final String f16743f;

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/TableEntity$Slot;", "", "Empty", "Covered", "Anchor", "Lcom/samsung/android/app/smartcapture/solution/model/TableEntity$Slot$Anchor;", "Lcom/samsung/android/app/smartcapture/solution/model/TableEntity$Slot$Covered;", "Lcom/samsung/android/app/smartcapture/solution/model/TableEntity$Slot$Empty;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public interface Slot {

        @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/TableEntity$Slot$Anchor;", "Lcom/samsung/android/app/smartcapture/solution/model/TableEntity$Slot;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
        public static final /* data */ class Anchor implements Slot {

            /* JADX INFO: renamed from: a */
            public final TableCell f16744a;

            /* JADX INFO: renamed from: b */
            public final int f16745b;

            /* JADX INFO: renamed from: c */
            public final int f16746c;

            public Anchor(TableCell tableCell, int i11, int i12) {
                this.f16744a = tableCell;
                this.f16745b = i11;
                this.f16746c = i12;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Anchor)) {
                    return false;
                }
                Anchor anchor = (Anchor) obj;
                return AbstractC6405j.m14274b(this.f16744a, anchor.f16744a) && this.f16745b == anchor.f16745b && this.f16746c == anchor.f16746c;
            }

            public final int hashCode() {
                return Integer.hashCode(this.f16746c) + AbstractC2834b.m8485b(this.f16745b, this.f16744a.hashCode() * 31, 31);
            }

            public final String toString() {
                StringBuilder sb2 = new StringBuilder("Anchor(cell=");
                sb2.append(this.f16744a);
                sb2.append(", rowSpan=");
                sb2.append(this.f16745b);
                sb2.append(", columnSpan=");
                return AbstractC6317a.m14169m(sb2, this.f16746c, ")");
            }
        }

        @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/TableEntity$Slot$Covered;", "Lcom/samsung/android/app/smartcapture/solution/model/TableEntity$Slot;", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
        public static final class Covered implements Slot {

            /* JADX INFO: renamed from: a */
            public static final Covered f16747a = new Covered();

            private Covered() {
            }
        }

        @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/TableEntity$Slot$Empty;", "Lcom/samsung/android/app/smartcapture/solution/model/TableEntity$Slot;", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
        public static final class Empty implements Slot {

            /* JADX INFO: renamed from: a */
            public static final Empty f16748a = new Empty();

            private Empty() {
            }
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/TableEntity$TableView;", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class TableView {

        /* JADX INFO: renamed from: a */
        public final List f16749a;

        /* JADX INFO: renamed from: b */
        public final List f16750b;

        /* JADX INFO: renamed from: c */
        public final List f16751c;

        public TableView(List rows, List cols, List cells) {
            AbstractC6405j.m14278f(rows, "rows");
            AbstractC6405j.m14278f(cols, "cols");
            AbstractC6405j.m14278f(cells, "cells");
            this.f16749a = rows;
            this.f16750b = cols;
            this.f16751c = cells;
        }

        /* JADX INFO: renamed from: a */
        public final ArrayList m7911a() {
            Object obj;
            Alignment alignment;
            List list = this.f16750b;
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                final ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : this.f16751c) {
                    TableCell tableCell = (TableCell) obj2;
                    if (tableCell.f16733c == iIntValue && !tableCell.f16734d.isEmpty()) {
                        arrayList2.add(obj2);
                    }
                }
                Iterator it2 = AbstractC11324tf.m20571a(new InterfaceC7342y() { // from class: com.samsung.android.app.smartcapture.solution.model.TableEntity$TableView$columnAlignments$lambda$0$$inlined$groupingBy$1
                    @Override // mu.InterfaceC7342y
                    public final Object keyOf(Object obj3) {
                        return ((TableCell) obj3).m7902b();
                    }

                    @Override // mu.InterfaceC7342y
                    public final Iterator sourceIterator() {
                        return arrayList2.iterator();
                    }
                }).entrySet().iterator();
                if (it2.hasNext()) {
                    Object next = it2.next();
                    if (it2.hasNext()) {
                        int iIntValue2 = ((Number) ((Map.Entry) next).getValue()).intValue();
                        do {
                            Object next2 = it2.next();
                            int iIntValue3 = ((Number) ((Map.Entry) next2).getValue()).intValue();
                            if (iIntValue2 < iIntValue3) {
                                next = next2;
                                iIntValue2 = iIntValue3;
                            }
                        } while (it2.hasNext());
                    }
                    obj = next;
                } else {
                    obj = null;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (entry == null || (alignment = (Alignment) entry.getKey()) == null) {
                    alignment = Alignment.LEFT;
                }
                arrayList.add(alignment);
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: b */
        public final Slot[][] m7912b() {
            List list;
            List list2 = this.f16749a;
            int size = list2.size();
            Slot[][] slotArr = new Slot[size][];
            int i11 = 0;
            while (true) {
                list = this.f16750b;
                if (i11 >= size) {
                    break;
                }
                int size2 = list.size();
                Slot[] slotArr2 = new Slot[size2];
                for (int i12 = 0; i12 < size2; i12++) {
                    slotArr2[i12] = Slot.Empty.f16748a;
                }
                slotArr[i11] = slotArr2;
                i11++;
            }
            C7331n c7331nM15713B0 = AbstractC7332o.m15713B0(list2);
            int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(c7331nM15713B0, 10));
            if (iM15647a < 16) {
                iM15647a = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a);
            Iterator it = c7331nM15713B0.iterator();
            while (true) {
                C7311a0 c7311a0 = (C7311a0) it;
                if (!c7311a0.f30896b.hasNext()) {
                    break;
                }
                C7343z c7343z = (C7343z) c7311a0.next();
                linkedHashMap.put(c7343z.f30925b, Integer.valueOf(c7343z.f30924a));
            }
            C7331n c7331nM15713B1 = AbstractC7332o.m15713B0(list);
            int iM15647a2 = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(c7331nM15713B1, 10));
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(iM15647a2 >= 16 ? iM15647a2 : 16);
            Iterator it2 = c7331nM15713B1.iterator();
            while (true) {
                C7311a0 c7311a1 = (C7311a0) it2;
                if (!c7311a1.f30896b.hasNext()) {
                    break;
                }
                C7343z c7343z2 = (C7343z) c7311a1.next();
                linkedHashMap2.put(c7343z2.f30925b, Integer.valueOf(c7343z2.f30924a));
            }
            for (TableCell tableCell : AbstractC7332o.m15754p0(this.f16751c, AbstractC11726g0.m21020a(new C8956d(4), new C8956d(5)))) {
                int i13 = tableCell.f16732b;
                int i14 = tableCell.f16733c;
                Integer num = (Integer) linkedHashMap.get(Integer.valueOf(i13));
                if (num != null) {
                    int iIntValue = num.intValue();
                    Integer num2 = (Integer) linkedHashMap2.get(Integer.valueOf(i14));
                    if (num2 != null) {
                        int iIntValue2 = num2.intValue();
                        if (slotArr[iIntValue][iIntValue2] instanceof Slot.Empty) {
                            int i15 = 1;
                            int i16 = (tableCell.f16732b + tableCell.f16736f) - 1;
                            int i17 = (i14 + tableCell.f16737g) - 1;
                            int i18 = 1;
                            while (true) {
                                int i19 = iIntValue2 + i18;
                                if (i19 >= list.size() || ((Number) list.get(i19)).intValue() > i17 || !(slotArr[iIntValue][i19] instanceof Slot.Empty)) {
                                    break;
                                }
                                i18++;
                            }
                            while (true) {
                                int i21 = iIntValue + i15;
                                if (i21 >= list2.size() || ((Number) list2.get(i21)).intValue() > i16) {
                                    break;
                                }
                                Iterable iterableM20600g = AbstractC11346v1.m20600g(0, i18);
                                if (!(iterableM20600g instanceof Collection) || !((Collection) iterableM20600g).isEmpty()) {
                                    C5478g it3 = iterableM20600g.iterator();
                                    while (it3.f25227c) {
                                        if (!(slotArr[i21][it3.nextInt() + iIntValue2] instanceof Slot.Empty)) {
                                            break;
                                        }
                                    }
                                }
                                i15++;
                            }
                            for (int i22 = 0; i22 < i15; i22++) {
                                for (int i23 = 0; i23 < i18; i23++) {
                                    slotArr[iIntValue + i22][iIntValue2 + i23] = Slot.Covered.f16747a;
                                }
                            }
                            slotArr[iIntValue][iIntValue2] = new Slot.Anchor(tableCell, i15, i18);
                        }
                    }
                }
            }
            return slotArr;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TableView)) {
                return false;
            }
            TableView tableView = (TableView) obj;
            return AbstractC6405j.m14274b(this.f16749a, tableView.f16749a) && AbstractC6405j.m14274b(this.f16750b, tableView.f16750b) && AbstractC6405j.m14274b(this.f16751c, tableView.f16751c);
        }

        public final int hashCode() {
            return this.f16751c.hashCode() + AbstractC8471a.m17541b(this.f16749a.hashCode() * 31, 31, this.f16750b);
        }

        public final String toString() {
            return "TableView(rows=" + this.f16749a + ", cols=" + this.f16750b + ", cells=" + this.f16751c + ")";
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f16753a;

        static {
            int[] iArr = new int[Alignment.values().length];
            try {
                iArr[Alignment.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Alignment.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Alignment.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f16753a = iArr;
        }
    }

    public TableEntity(Rect rect, float f11, int i11, int i12, List list, String str) {
        AbstractC6405j.m14278f(rect, "rect");
        this.f16738a = rect;
        this.f16739b = f11;
        this.f16740c = i11;
        this.f16741d = i12;
        this.f16742e = list;
        this.f16743f = str;
    }

    /* JADX INFO: renamed from: e */
    public static TableEntity m7904e(TableEntity tableEntity, ArrayList arrayList) {
        Rect rect = tableEntity.f16738a;
        float f11 = tableEntity.f16739b;
        int i11 = tableEntity.f16740c;
        int i12 = tableEntity.f16741d;
        String str = tableEntity.f16743f;
        AbstractC6405j.m14278f(rect, "rect");
        return new TableEntity(rect, f11, i11, i12, arrayList, str);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00ab  */
    /* JADX INFO: renamed from: h */
    public static final void m7905h(StringBuilder sb2, TableView tableView, Slot[][] slotArr, ArrayList arrayList, int i11, String str) {
        String strM21691l;
        Alignment alignmentM7902b;
        String str2;
        String strM168t;
        sb2.append("    <tr>");
        int size = tableView.f16750b.size();
        for (int i12 = 0; i12 < size; i12++) {
            Slot slot = slotArr[i11][i12];
            if (slot instanceof Slot.Covered) {
                strM168t = null;
            } else {
                StringBuilder sb3 = new StringBuilder();
                boolean z9 = slot instanceof Slot.Anchor;
                if (z9) {
                    Slot.Anchor anchor = (Slot.Anchor) slot;
                    int i13 = anchor.f16745b;
                    if (i13 > 1) {
                        sb3.append(" rowspan=\"" + i13 + "\"");
                    }
                    int i14 = anchor.f16746c;
                    if (i14 > 1) {
                        sb3.append(" colspan=\"" + i14 + "\"");
                    }
                    strM21691l = AbstractC12172v.m21691l(AbstractC12172v.m21691l(AbstractC12172v.m21691l(AbstractC12172v.m21691l(AbstractC12172v.m21691l(AbstractC12172v.m21691l(anchor.f16744a.m7903c(), "&", "&amp;", false), "<", "&lt;", false), ">", "&gt;", false), "\"", "&quot;", false), "'", "&#39;", false), "\n", "<br>", false);
                } else {
                    strM21691l = "";
                }
                if (z9) {
                    Slot.Anchor anchor2 = (Slot.Anchor) slot;
                    if (anchor2.f16746c > 1) {
                        alignmentM7902b = anchor2.f16744a.m7902b();
                    } else {
                        alignmentM7902b = (Alignment) arrayList.get(i12);
                    }
                } else {
                    alignmentM7902b = (Alignment) arrayList.get(i12);
                }
                int i15 = WhenMappings.f16753a[alignmentM7902b.ordinal()];
                if (i15 == 1) {
                    str2 = "left";
                } else if (i15 == 2) {
                    str2 = "right";
                } else {
                    if (i15 != 3) {
                        throw new C0436e0(7);
                    }
                    str2 = "center";
                }
                String strM8493j = AbstractC2834b.m8493j(" style=\"border:1px solid #808080;padding:4px 8px;text-align:", str2, "\"");
                StringBuilder sb4 = new StringBuilder("<");
                sb4.append(str);
                sb4.append((Object) sb3);
                sb4.append(strM8493j);
                sb4.append(">");
                strM168t = AbstractC0073a.m168t(sb4, strM21691l, "</", str, ">");
            }
            if (strM168t != null) {
                sb2.append(strM168t);
            }
        }
        sb2.append("</tr>\n");
    }

    /* JADX INFO: renamed from: j */
    public static List m7906j(List list, Function1 function1) {
        int iNextIndex;
        Iterator it = list.iterator();
        int i11 = 0;
        while (true) {
            iNextIndex = -1;
            if (!it.hasNext()) {
                i11 = -1;
                break;
            }
            if (((Boolean) function1.invoke(it.next())).booleanValue()) {
                break;
            }
            i11++;
        }
        if (i11 < 0) {
            return list;
        }
        ListIterator listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (((Boolean) function1.invoke(listIterator.previous())).booleanValue()) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        return list.subList(i11, iNextIndex + 1);
    }

    @Override // com.samsung.android.app.smartcapture.solution.model.OnScreenEntity
    /* JADX INFO: renamed from: a */
    public final boolean mo7867a() {
        List list = this.f16742e;
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!AbstractC12165o.m21648C(((TableCell) it.next()).m7903c())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final TableView m7907d(Rect rect) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.f16742e) {
            TableCell tableCell = (TableCell) obj;
            if (rect.contains(tableCell.f16731a.centerX(), tableCell.f16731a.centerY())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (!AbstractC12165o.m21648C(((TableCell) obj2).m7903c())) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList3.add(Integer.valueOf(((TableCell) it.next()).f16732b));
        }
        List listM7906j = m7906j(AbstractC7332o.m15753o0(AbstractC7332o.m15712B(arrayList3)), new C3999c(5, arrayList2));
        ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList4.add(Integer.valueOf(((TableCell) it2.next()).f16733c));
        }
        return new TableView(listM7906j, m7906j(AbstractC7332o.m15753o0(AbstractC7332o.m15712B(arrayList4)), new C3999c(6, arrayList2)), arrayList);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TableEntity)) {
            return false;
        }
        TableEntity tableEntity = (TableEntity) obj;
        return AbstractC6405j.m14274b(this.f16738a, tableEntity.f16738a) && Float.compare(this.f16739b, tableEntity.f16739b) == 0 && this.f16740c == tableEntity.f16740c && this.f16741d == tableEntity.f16741d && AbstractC6405j.m14274b(this.f16742e, tableEntity.f16742e) && AbstractC6405j.m14274b(this.f16743f, tableEntity.f16743f);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m7908f(Rect rect) {
        return !m7907d(rect).f16751c.isEmpty();
    }

    /* JADX INFO: renamed from: g */
    public final String m7909g(Rect rect) {
        TableView tableViewM7907d = m7907d(rect);
        List list = tableViewM7907d.f16749a;
        if (list.isEmpty() || tableViewM7907d.f16750b.isEmpty()) {
            return "";
        }
        ArrayList arrayListM7911a = tableViewM7907d.m7911a();
        Slot[][] slotArrM7912b = tableViewM7907d.m7912b();
        boolean z9 = false;
        for (Slot slot : slotArrM7912b[0]) {
            if ((slot instanceof Slot.Anchor) && ((Slot.Anchor) slot).f16745b > 1) {
                z9 = true;
                break;
            }
        }
        StringBuilder sbM170v = AbstractC0073a.m170v("<table border=\"1\" cellspacing=\"0\" style=\"border-collapse:collapse\">\n");
        if (z9) {
            sbM170v.append("  <tbody>\n");
            m7905h(sbM170v, tableViewM7907d, slotArrM7912b, arrayListM7911a, 0, "th");
            int size = list.size();
            for (int i11 = 1; i11 < size; i11++) {
                m7905h(sbM170v, tableViewM7907d, slotArrM7912b, arrayListM7911a, i11, "td");
            }
            sbM170v.append("  </tbody>\n");
        } else {
            sbM170v.append("  <thead>\n");
            m7905h(sbM170v, tableViewM7907d, slotArrM7912b, arrayListM7911a, 0, "th");
            sbM170v.append("  </thead>\n");
            if (list.size() > 1) {
                sbM170v.append("  <tbody>\n");
                int size2 = list.size();
                for (int i12 = 1; i12 < size2; i12++) {
                    m7905h(sbM170v, tableViewM7907d, slotArrM7912b, arrayListM7911a, i12, "td");
                }
                sbM170v.append("  </tbody>\n");
            }
        }
        sbM170v.append("</table>");
        String string = sbM170v.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        return string;
    }

    @Override // com.samsung.android.app.smartcapture.solution.model.OnScreenEntity
    /* JADX INFO: renamed from: getRect, reason: from getter */
    public final Rect getF16754a() {
        return this.f16738a;
    }

    public final int hashCode() {
        return this.f16743f.hashCode() + AbstractC8471a.m17541b(AbstractC2834b.m8485b(this.f16741d, AbstractC2834b.m8485b(this.f16740c, AbstractC0073a.m149a(this.f16739b, this.f16738a.hashCode() * 31, 31), 31), 31), 31, this.f16742e);
    }

    /* JADX INFO: renamed from: i */
    public final String m7910i(Rect rect) {
        char c11;
        String strM8492i;
        CharSequence charSequenceSubSequence;
        String strM8493j;
        String strM7903c;
        TableView tableViewM7907d = m7907d(rect);
        List list = tableViewM7907d.f16750b;
        List list2 = tableViewM7907d.f16749a;
        if (list2.isEmpty() || list.isEmpty()) {
            return "";
        }
        ArrayList arrayListM7911a = tableViewM7907d.m7911a();
        Slot[][] slotArrM7912b = tableViewM7907d.m7912b();
        int size = list2.size();
        String[][] strArr = new String[size][];
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            int size2 = list.size();
            String[] strArr2 = new String[size2];
            int i13 = 0;
            while (i13 < size2) {
                Slot slot = slotArrM7912b[i12][i13];
                Slot.Anchor anchor = slot instanceof Slot.Anchor ? (Slot.Anchor) slot : null;
                strArr2[i13] = (anchor == null || (strM7903c = anchor.f16744a.m7903c()) == null) ? "" : AbstractC12172v.m21691l(AbstractC12172v.m21691l(AbstractC12172v.m21691l(strM7903c, "\\", "\\\\", false), "|", "\\|", false), "\n", "<br>", false);
                i13++;
                slotArrM7912b = slotArrM7912b;
            }
            strArr[i12] = strArr2;
        }
        C5479h c5479hM15777g = AbstractC7333p.m15777g(list);
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(c5479hM15777g, 10));
        C5478g it = c5479hM15777g.iterator();
        while (it.f25227c) {
            int iNextInt = it.nextInt();
            C5478g it2 = AbstractC7333p.m15777g(list2).iterator();
            if (!it2.f25227c) {
                throw new NoSuchElementException();
            }
            int length = strArr[it2.nextInt()][iNextInt].length();
            while (it2.f25227c) {
                int length2 = strArr[it2.nextInt()][iNextInt].length();
                if (length < length2) {
                    length = length2;
                }
            }
            arrayList.add(Integer.valueOf(Math.max(3, length)));
        }
        StringBuilder sb2 = new StringBuilder();
        int size3 = list2.size();
        int i14 = 0;
        while (i14 < size3) {
            sb2.append("|");
            int size4 = list.size();
            for (int i15 = i11; i15 < size4; i15++) {
                String str = strArr[i14][i15];
                int iIntValue = ((Number) arrayList.get(i15)).intValue();
                int i16 = WhenMappings.f16753a[((Alignment) arrayListM7911a.get(i15)).ordinal()];
                if (i16 == 1) {
                    AbstractC6405j.m14278f(str, "<this>");
                    if (iIntValue < 0) {
                        throw new IllegalArgumentException(AbstractC8471a.m17546g(iIntValue, "Desired length ", " is less than zero."));
                    }
                    if (iIntValue <= str.length()) {
                        charSequenceSubSequence = str.subSequence(0, str.length());
                    } else {
                        StringBuilder sb3 = new StringBuilder(iIntValue);
                        sb3.append((CharSequence) str);
                        int length3 = iIntValue - str.length();
                        if (1 <= length3) {
                            int i17 = 1;
                            while (true) {
                                sb3.append(' ');
                                if (i17 == length3) {
                                    break;
                                }
                                i17++;
                            }
                        }
                        charSequenceSubSequence = sb3;
                    }
                    strM8493j = AbstractC2834b.m8493j(" ", charSequenceSubSequence.toString(), " ");
                } else if (i16 == 2) {
                    strM8493j = AbstractC2834b.m8493j(" ", AbstractC12165o.m21653H(str, iIntValue, ' '), " ");
                } else {
                    if (i16 != 3) {
                        throw new C0436e0(7);
                    }
                    int length4 = iIntValue - str.length();
                    int i18 = length4 / 2;
                    strM8493j = AbstractC2834b.m8494k(" ", AbstractC12172v.m21690k(i18, " "), str, AbstractC12172v.m21690k(length4 - i18, " "), " ");
                }
                sb2.append(strM8493j);
                sb2.append("|");
            }
            sb2.append("\n");
            if (i14 == 0) {
                sb2.append("|");
                int size5 = list.size();
                for (int i19 = 0; i19 < size5; i19++) {
                    int iIntValue2 = ((Number) arrayList.get(i19)).intValue();
                    int i21 = WhenMappings.f16753a[((Alignment) arrayListM7911a.get(i19)).ordinal()];
                    if (i21 == 1) {
                        strM8492i = AbstractC2834b.m8492i(":", AbstractC12172v.m21690k(iIntValue2 + 1, "-"));
                    } else if (i21 == 2) {
                        strM8492i = AbstractC10177l0.m19441g(AbstractC12172v.m21690k(iIntValue2 + 1, "-"), ":");
                    } else {
                        if (i21 != 3) {
                            throw new C0436e0(7);
                        }
                        strM8492i = AbstractC2834b.m8493j(":", AbstractC12172v.m21690k(iIntValue2, "-"), ":");
                    }
                    sb2.append(strM8492i);
                    sb2.append("|");
                }
                c11 = 3;
                sb2.append("\n");
            } else {
                c11 = 3;
            }
            i14++;
            i11 = 0;
        }
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        return string;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TableEntity(rect=");
        sb2.append(this.f16738a);
        sb2.append(", confidence=");
        sb2.append(this.f16739b);
        sb2.append(", rowCount=");
        AbstractC6317a.m14178v(sb2, this.f16740c, ", columnCount=", this.f16741d, ", solution=");
        return AbstractC0073a.m167s(sb2, this.f16743f, ")");
    }
}
