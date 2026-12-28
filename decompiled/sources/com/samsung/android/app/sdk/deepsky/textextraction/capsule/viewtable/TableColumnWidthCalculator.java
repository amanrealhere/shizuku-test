package com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable;

import android.content.Context;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.samsung.android.app.sdk.deepsky.textextraction.R$layout;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7333p;
import p200hv.C5479h;
import p522w9.AbstractC11346v1;
import p566xx.AbstractC12165o;
import p566xx.C12163m;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ5\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableColumnWidthCalculator;", "", "<init>", "()V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableGrid;", "grid", "Landroid/content/Context;", "context", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableColumnWidthCalculator$ColumnMetrics;", "measureColumns", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableGrid;Landroid/content/Context;)Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableColumnWidthCalculator$ColumnMetrics;", "", "tokenMinPx", "desiredPx", "", "availablePx", "", "minWidthRatio", "maxFitColumns", "", "distributeWidthsPx", "([F[FIFI)[I", "Lxx/m;", "WHITESPACE", "Lxx/m;", "ColumnMetrics", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class TableColumnWidthCalculator {
    public static final TableColumnWidthCalculator INSTANCE = new TableColumnWidthCalculator();
    private static final C12163m WHITESPACE = new C12163m("\\s+");

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableColumnWidthCalculator$ColumnMetrics;", "", "tokenMinPx", "", "desiredPx", "<init>", "([F[F)V", "getTokenMinPx", "()[F", "getDesiredPx", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class ColumnMetrics {
        private final float[] desiredPx;
        private final float[] tokenMinPx;

        public ColumnMetrics(float[] tokenMinPx, float[] desiredPx) {
            AbstractC6405j.m14278f(tokenMinPx, "tokenMinPx");
            AbstractC6405j.m14278f(desiredPx, "desiredPx");
            this.tokenMinPx = tokenMinPx;
            this.desiredPx = desiredPx;
        }

        public final float[] getDesiredPx() {
            return this.desiredPx;
        }

        public final float[] getTokenMinPx() {
            return this.tokenMinPx;
        }
    }

    private TableColumnWidthCalculator() {
    }

    public final int[] distributeWidthsPx(float[] tokenMinPx, float[] desiredPx, int availablePx, float minWidthRatio, int maxFitColumns) {
        AbstractC6405j.m14278f(tokenMinPx, "tokenMinPx");
        AbstractC6405j.m14278f(desiredPx, "desiredPx");
        int length = desiredPx.length;
        int i11 = 0;
        if (length == 0) {
            return new int[0];
        }
        float f11 = availablePx > 0 ? availablePx * minWidthRatio : 0.0f;
        float[] fArr = new float[length];
        for (int i12 = 0; i12 < length; i12++) {
            fArr[i12] = Math.max(f11, tokenMinPx[i12]);
        }
        float[] fArr2 = new float[length];
        for (int i13 = 0; i13 < length; i13++) {
            fArr2[i13] = Math.max(desiredPx[i13], fArr[i13]);
        }
        if (availablePx <= 0) {
            int[] iArr = new int[length];
            while (i11 < length) {
                iArr[i11] = (int) (fArr2[i11] + 0.001f);
                i11++;
            }
            return iArr;
        }
        float f12 = availablePx;
        if (length > maxFitColumns) {
            int[] iArr2 = new int[length];
            while (i11 < length) {
                iArr2[i11] = (int) (AbstractC11346v1.m20595b(fArr2[i11], Math.min(fArr[i11], f12), f12) + 0.001f);
                i11++;
            }
            return iArr2;
        }
        float fM15678L = AbstractC7329l.m15678L(fArr);
        float fM15678L2 = AbstractC7329l.m15678L(fArr2);
        if (fM15678L > f12) {
            float[] fArr3 = new float[length];
            for (int i14 = 0; i14 < length; i14++) {
                fArr3[i14] = fArr[i14] - f11;
            }
            float fM15678L3 = (f12 - (length * f11)) / AbstractC7329l.m15678L(fArr3);
            fArr = new float[length];
            for (int i15 = 0; i15 < length; i15++) {
                fArr[i15] = (fArr3[i15] * fM15678L3) + f11;
            }
        } else if (fM15678L2 > fM15678L && fM15678L2 >= f12) {
            float f13 = (f12 - fM15678L) / (fM15678L2 - fM15678L);
            float[] fArr4 = new float[length];
            for (int i16 = 0; i16 < length; i16++) {
                float f14 = fArr[i16];
                fArr4[i16] = AbstractC2834b.m8484a(fArr2[i16], f14, f13, f14);
            }
            fArr = fArr4;
        } else if (fM15678L2 < f12) {
            fArr = new float[length];
            for (int i17 = 0; i17 < length; i17++) {
                fArr[i17] = (fArr2[i17] * f12) / fM15678L2;
            }
        }
        int[] iArr3 = new int[length];
        for (int i18 = 0; i18 < length; i18++) {
            iArr3[i18] = (int) (fArr[i18] + 0.001f);
        }
        int i19 = length - 1;
        int i21 = iArr3[i19];
        int i22 = 0;
        while (i11 < length) {
            i22 += iArr3[i11];
            i11++;
        }
        iArr3[i19] = (availablePx - i22) + i21;
        return iArr3;
    }

    public final ColumnMetrics measureColumns(TableGrid grid, Context context) {
        OcrData.TableCellInfo cell;
        List listM15779i;
        AbstractC6405j.m14278f(grid, "grid");
        AbstractC6405j.m14278f(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.view_table_cell, (ViewGroup) null, false);
        AbstractC6405j.m14276d(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewInflate;
        TextPaint paint = textView.getPaint();
        float paddingRight = textView.getPaddingRight() + textView.getPaddingLeft();
        float[] fArr = new float[grid.getColumnCount()];
        float[] fArr2 = new float[grid.getColumnCount()];
        C5479h columnIndices = grid.getColumnIndices();
        int i11 = columnIndices.f25222a;
        int i12 = columnIndices.f25223b;
        if (i11 <= i12) {
            while (true) {
                C5479h rowIndices = grid.getRowIndices();
                int i13 = rowIndices.f25222a;
                int i14 = rowIndices.f25223b;
                if (i13 <= i14) {
                    while (true) {
                        TableGrid.Slot slotSlotAt = grid.slotAt(i13, i11);
                        if (slotSlotAt != null) {
                            if (!grid.isAnchor(i13, i11) || slotSlotAt.getCell().getColSpan() != 1) {
                                slotSlotAt = null;
                            }
                            if (slotSlotAt != null && (cell = slotSlotAt.getCell()) != null) {
                                Iterator it = AbstractC12165o.m21652G(cell.getText()).iterator();
                                while (it.hasNext()) {
                                    fArr2[i11] = Math.max(fArr2[i11], ((float) Math.ceil(paint.measureText((String) it.next()))) + paddingRight);
                                }
                                String input = cell.getText();
                                C12163m c12163m = WHITESPACE;
                                c12163m.getClass();
                                AbstractC6405j.m14278f(input, "input");
                                int iEnd = 0;
                                AbstractC12165o.m21658M(0);
                                Matcher matcher = c12163m.f46120a.matcher(input);
                                if (matcher.find()) {
                                    ArrayList arrayList = new ArrayList(10);
                                    do {
                                        arrayList.add(input.subSequence(iEnd, matcher.start()).toString());
                                        iEnd = matcher.end();
                                    } while (matcher.find());
                                    arrayList.add(input.subSequence(iEnd, input.length()).toString());
                                    listM15779i = arrayList;
                                } else {
                                    listM15779i = AbstractC7333p.m15779i(input.toString());
                                }
                                Iterator it2 = listM15779i.iterator();
                                while (it2.hasNext()) {
                                    fArr[i11] = Math.max(fArr[i11], ((float) Math.ceil(paint.measureText((String) it2.next()))) + paddingRight);
                                }
                            }
                        }
                        if (i13 == i14) {
                            break;
                        }
                        i13++;
                    }
                }
                if (i11 == i12) {
                    break;
                }
                i11++;
            }
        }
        return new ColumnMetrics(fArr, fArr2);
    }
}
