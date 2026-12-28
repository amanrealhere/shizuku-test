package com.samsung.android.app.smartcapture.solution.model;

import android.graphics.Point;
import android.graphics.Rect;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.smartcapture.baseutil.textextraction.OcrDataUtils;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p257k3.AbstractC6317a;
import p426rm.C8956d;
import p545x9.AbstractC11726g0;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/TableCell;", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class TableCell {

    /* JADX INFO: renamed from: a */
    public final Rect f16731a;

    /* JADX INFO: renamed from: b */
    public final int f16732b;

    /* JADX INFO: renamed from: c */
    public final int f16733c;

    /* JADX INFO: renamed from: d */
    public final List f16734d;

    /* JADX INFO: renamed from: e */
    public final String f16735e;

    /* JADX INFO: renamed from: f */
    public final int f16736f;

    /* JADX INFO: renamed from: g */
    public final int f16737g;

    public TableCell(Rect rect, int i11, int i12, List words, String str, int i13, int i14) {
        AbstractC6405j.m14278f(rect, "rect");
        AbstractC6405j.m14278f(words, "words");
        this.f16731a = rect;
        this.f16732b = i11;
        this.f16733c = i12;
        this.f16734d = words;
        this.f16735e = str;
        this.f16736f = i13;
        this.f16737g = i14;
    }

    /* JADX INFO: renamed from: a */
    public static TableCell m7901a(TableCell tableCell, String str) {
        Rect rect = tableCell.f16731a;
        int i11 = tableCell.f16732b;
        int i12 = tableCell.f16733c;
        List words = tableCell.f16734d;
        int i13 = tableCell.f16736f;
        int i14 = tableCell.f16737g;
        tableCell.getClass();
        AbstractC6405j.m14278f(rect, "rect");
        AbstractC6405j.m14278f(words, "words");
        return new TableCell(rect, i11, i12, words, str, i13, i14);
    }

    /* JADX INFO: renamed from: b */
    public final Alignment m7902b() {
        List list = this.f16734d;
        if (list.isEmpty()) {
            return Alignment.LEFT;
        }
        Rect rect = this.f16731a;
        float fWidth = rect.width();
        if (fWidth == 0.0f) {
            return Alignment.LEFT;
        }
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = ((OcrData.WordInfo) it.next()).getRect().left;
        while (it.hasNext()) {
            int i12 = ((OcrData.WordInfo) it.next()).getRect().left;
            if (i11 > i12) {
                i11 = i12;
            }
        }
        Iterator it2 = list.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        int i13 = ((OcrData.WordInfo) it2.next()).getRect().right;
        while (it2.hasNext()) {
            int i14 = ((OcrData.WordInfo) it2.next()).getRect().right;
            if (i13 < i14) {
                i13 = i14;
            }
        }
        float fCenterX = (((i11 + i13) / 2.0f) - rect.centerX()) / fWidth;
        if (fCenterX < -0.15f) {
            return Alignment.LEFT;
        }
        return fCenterX > 0.15f ? Alignment.RIGHT : Alignment.CENTER;
    }

    /* JADX INFO: renamed from: c */
    public final String m7903c() {
        Point[] poly;
        Rect rect;
        Point[] poly2;
        String str = this.f16735e;
        if (str != null) {
            return str;
        }
        List list = this.f16734d;
        if (list.isEmpty()) {
            return "";
        }
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((OcrData.WordInfo) it.next()).getRect().height()));
        }
        float fM15769z = ((float) AbstractC7332o.m15769z(arrayList)) * 0.5f;
        List<OcrData.WordInfo> listM15754p0 = AbstractC7332o.m15754p0(list, new Comparator() { // from class: com.samsung.android.app.smartcapture.solution.model.TableEntityKt$groupWordsIntoVisualLines$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AbstractC11726g0.m21021b(Integer.valueOf(((OcrData.WordInfo) obj).getRect().centerY()), Integer.valueOf(((OcrData.WordInfo) obj2).getRect().centerY()));
            }
        });
        ArrayList arrayList2 = new ArrayList();
        for (OcrData.WordInfo wordInfo : listM15754p0) {
            List list2 = (List) AbstractC7332o.m15730R(arrayList2);
            if (list2 == null || wordInfo.getRect().centerY() - ((OcrData.WordInfo) AbstractC7332o.m15720H(list2)).getRect().centerY() > fM15769z) {
                arrayList2.add(AbstractC7333p.m15782l(wordInfo));
            } else {
                list2.add(wordInfo);
            }
        }
        ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            List listM15754p1 = AbstractC7332o.m15754p0((List) it2.next(), new Comparator() { // from class: com.samsung.android.app.smartcapture.solution.model.TableEntityKt$formatCellWordsToText$lambda$0$$inlined$sortedBy$1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return AbstractC11726g0.m21021b(Integer.valueOf(((OcrData.WordInfo) obj).getRect().left), Integer.valueOf(((OcrData.WordInfo) obj2).getRect().left));
                }
            });
            ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(listM15754p1, 10));
            Iterator it3 = listM15754p1.iterator();
            while (it3.hasNext()) {
                arrayList4.add(((OcrData.WordInfo) it3.next()).getRect());
            }
            Iterator it4 = arrayList4.iterator();
            if (it4.hasNext()) {
                Rect rect2 = new Rect((Rect) it4.next());
                while (it4.hasNext()) {
                    rect2.union((Rect) it4.next());
                }
                rect = rect2;
            } else {
                rect = new Rect();
            }
            OcrData.WordInfo wordInfo2 = (OcrData.WordInfo) AbstractC7332o.m15722J(listM15754p1);
            if (wordInfo2 == null || (poly2 = wordInfo2.getPoly()) == null) {
                poly2 = new Point[0];
            }
            arrayList3.add(new OcrData.LineInfo(listM15754p1, rect, poly2, false, 8, null));
        }
        OcrData.WordInfo wordInfo3 = (OcrData.WordInfo) AbstractC7332o.m15722J(list);
        if (wordInfo3 == null || (poly = wordInfo3.getPoly()) == null) {
            poly = new Point[0];
        }
        TextData textData = new TextData(new OcrData(null, AbstractC7333p.m15779i(new OcrData.BlockInfo(arrayList3, this.f16731a, poly, 0, 8, null)), null, null, 13, null), null);
        String strM15727O = AbstractC7332o.m15727O(arrayList2, "\n", null, null, new C8956d(6), 30);
        OcrDataUtils.f13439a.getClass();
        return OcrDataUtils.m6710d(textData, strM15727O);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TableCell)) {
            return false;
        }
        TableCell tableCell = (TableCell) obj;
        return AbstractC6405j.m14274b(this.f16731a, tableCell.f16731a) && this.f16732b == tableCell.f16732b && this.f16733c == tableCell.f16733c && AbstractC6405j.m14274b(this.f16734d, tableCell.f16734d) && AbstractC6405j.m14274b(this.f16735e, tableCell.f16735e) && this.f16736f == tableCell.f16736f && this.f16737g == tableCell.f16737g;
    }

    public final int hashCode() {
        int iM17541b = AbstractC8471a.m17541b(AbstractC2834b.m8485b(this.f16733c, AbstractC2834b.m8485b(this.f16732b, this.f16731a.hashCode() * 31, 31), 31), 31, this.f16734d);
        String str = this.f16735e;
        return Integer.hashCode(this.f16737g) + AbstractC2834b.m8485b(this.f16736f, (iM17541b + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TableCell(rect=");
        sb2.append(this.f16731a);
        sb2.append(", rowIndex=");
        sb2.append(this.f16732b);
        sb2.append(", columnIndex=");
        AbstractC6317a.m14178v(sb2, this.f16733c, ", rowSpan=", this.f16736f, ", columnSpan=");
        return AbstractC6317a.m14169m(sb2, this.f16737g, ")");
    }

    public /* synthetic */ TableCell(Rect rect, int i11, int i12, List list, String str, int i13, int i14, int i15) {
        this(rect, i11, i12, (i15 & 8) != 0 ? C7339v.f30921a : list, (i15 & 16) != 0 ? null : str, (i15 & 32) != 0 ? 1 : i13, (i15 & 64) != 0 ? 1 : i14);
    }
}
