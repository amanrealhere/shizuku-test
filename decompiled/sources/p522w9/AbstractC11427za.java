package p522w9;

import android.graphics.PointF;
import ir.C5826a;
import java.util.ArrayList;
import java.util.List;
import mu.AbstractC7332o;
import mu.AbstractC7336s;
import p004a3.C0079g;

/* JADX INFO: renamed from: w9.za */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11427za {
    /* JADX INFO: renamed from: a */
    public static C5826a m20687a(List list) {
        if (list.size() != 4) {
            throw new RuntimeException();
        }
        ArrayList arrayListM15766x0 = AbstractC7332o.m15766x0(list);
        if (arrayListM15766x0.size() > 1) {
            AbstractC7336s.m15787q(arrayListM15766x0, new C0079g(13));
        }
        List listSubList = arrayListM15766x0.subList(0, 2);
        if (listSubList.size() > 1) {
            AbstractC7336s.m15787q(listSubList, new C0079g(14));
        }
        List listSubList2 = arrayListM15766x0.subList(2, 4);
        if (listSubList2.size() > 1) {
            AbstractC7336s.m15787q(listSubList2, new C0079g(15));
        }
        return new C5826a((PointF) listSubList.get(0), (PointF) listSubList2.get(0), (PointF) listSubList.get(1), (PointF) listSubList2.get(1));
    }
}
