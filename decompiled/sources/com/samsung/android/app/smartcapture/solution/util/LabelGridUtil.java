package com.samsung.android.app.smartcapture.solution.util;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p545x9.AbstractC11726g0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/util/LabelGridUtil;", "", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class LabelGridUtil {

    /* JADX INFO: renamed from: a */
    public static final LabelGridUtil f17638a = new LabelGridUtil();

    private LabelGridUtil() {
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList m8300a(ArrayList arrayList, final Function1 function1, Function1 function2) {
        ArrayList arrayList2 = new ArrayList();
        for (Rect rect : AbstractC7332o.m15754p0(arrayList, new Comparator() { // from class: com.samsung.android.app.smartcapture.solution.util.LabelGridUtil$group$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                Function1 function3 = function1;
                return AbstractC11726g0.m21021b((Comparable) function3.invoke(obj), (Comparable) function3.invoke(obj2));
            }
        })) {
            List list = (List) AbstractC7332o.m15730R(arrayList2);
            if (list == null || ((Number) function1.invoke(rect)).intValue() - ((Number) function1.invoke(AbstractC7332o.m15720H(list))).intValue() > ((Number) function2.invoke(rect)).intValue()) {
                arrayList2.add(AbstractC7333p.m15782l(rect));
            } else {
                list.add(rect);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: b */
    public static Rect m8301b(Rect text, ArrayList arrayList, int i11) {
        Integer numValueOf;
        AbstractC6405j.m14278f(text, "text");
        int iHeight = text.height();
        if (iHeight > 0) {
            float f11 = iHeight;
            int i12 = (int) (6.0f * f11);
            int iCenterX = text.centerX() - (i12 / 2);
            int i13 = iCenterX + i12;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                Rect rect = (Rect) obj;
                int iCenterY = rect.centerY();
                int i14 = text.top;
                if (iCenterY < i14 && rect.bottom > i14 - i12 && rect.right > iCenterX && rect.left < i13) {
                    arrayList2.add(obj);
                }
            }
            Iterator it = arrayList2.iterator();
            if (it.hasNext()) {
                numValueOf = Integer.valueOf(Math.min(((Rect) it.next()).bottom, text.top));
                while (it.hasNext()) {
                    Integer numValueOf2 = Integer.valueOf(Math.min(((Rect) it.next()).bottom, text.top));
                    if (numValueOf.compareTo(numValueOf2) < 0) {
                        numValueOf = numValueOf2;
                    }
                }
            } else {
                numValueOf = null;
            }
            int iMin = Math.min(i12, text.top - Math.max(numValueOf != null ? numValueOf.intValue() : text.top - i12, i11));
            if (iMin >= f11 * 3.0f) {
                int iCenterX2 = text.centerX() - (iMin / 2);
                int i15 = text.top;
                return new Rect(iCenterX2, i15 - iMin, iMin + iCenterX2, i15);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m8302c(List list) {
        Collection collection;
        Iterator it = list.iterator();
        if (it.hasNext()) {
            ArrayList arrayList = new ArrayList();
            Object next = it.next();
            while (it.hasNext()) {
                Object next2 = it.next();
                arrayList.add(Integer.valueOf(((Number) next2).intValue() - ((Number) next).intValue()));
                next = next2;
            }
            collection = arrayList;
        } else {
            collection = C7339v.f30921a;
        }
        Integer num = (Integer) AbstractC7332o.m15735W(collection);
        if (num == null) {
            return false;
        }
        if (num.intValue() <= 0) {
            num = null;
        }
        if (num == null) {
            return false;
        }
        int iIntValue = num.intValue();
        if (collection.isEmpty()) {
            return true;
        }
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            double dIntValue = ((double) ((Number) it2.next()).intValue()) / ((double) iIntValue);
            if (Math.abs(dIntValue - Math.rint(dIntValue)) > 0.2d) {
                return false;
            }
        }
        return true;
    }
}
