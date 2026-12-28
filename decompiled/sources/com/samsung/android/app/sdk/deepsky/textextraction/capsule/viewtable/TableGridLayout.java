package com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p083d4.C3905q0;
import p200hv.C5478g;
import p200hv.C5479h;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u00010B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ.\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0014J\b\u0010\u0016\u001a\u00020\u0015H\u0014J\u0018\u0010%\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u0007H\u0014J\f\u0010(\u001a\u00020\u0007*\u00020)H\u0002J0\u0010*\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u00132\u0006\u0010,\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u00072\u0006\u0010/\u001a\u00020\u0007H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001b\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u00061"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableGridLayout;", "Landroid/view/ViewGroup;", "context", "Landroid/content/Context;", "columnMetrics", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableColumnWidthCalculator$ColumnMetrics;", "rowCount", "", "<init>", "(Landroid/content/Context;Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableColumnWidthCalculator$ColumnMetrics;I)V", "addCell", "", "view", "Landroid/view/View;", "row", "col", "rowSpan", "colSpan", "checkLayoutParams", "", "p", "Landroid/view/ViewGroup$LayoutParams;", "generateDefaultLayoutParams", "rowOffsetsPx", "", "getRowOffsetsPx", "()[I", "columnOffsetsPx", "getColumnOffsetsPx", "areaSpec", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableAreaSpec;", "value", "availableWidthPx", "getAvailableWidthPx", "()I", "setAvailableWidthPx", "(I)V", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "spannedWidth", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableGridLayout$LayoutParams;", "onLayout", "changed", "l", "t", "r", "b", "LayoutParams", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class TableGridLayout extends ViewGroup {
    private final TableAreaSpec areaSpec;
    private int availableWidthPx;
    private final TableColumnWidthCalculator.ColumnMetrics columnMetrics;
    private final int[] columnOffsetsPx;
    private final int rowCount;
    private final int[] rowOffsetsPx;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableGridLayout$LayoutParams;", "Landroid/view/ViewGroup$LayoutParams;", "row", "", "col", "rowSpan", "colSpan", "<init>", "(IIII)V", "getRow", "()I", "getCol", "getRowSpan", "getColSpan", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class LayoutParams extends ViewGroup.LayoutParams {
        private final int col;
        private final int colSpan;
        private final int row;
        private final int rowSpan;

        public LayoutParams(int i11, int i12, int i13, int i14) {
            super(-1, -1);
            this.row = i11;
            this.col = i12;
            this.rowSpan = i13;
            this.colSpan = i14;
        }

        public final int getCol() {
            return this.col;
        }

        public final int getColSpan() {
            return this.colSpan;
        }

        public final int getRow() {
            return this.row;
        }

        public final int getRowSpan() {
            return this.rowSpan;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TableGridLayout(Context context, TableColumnWidthCalculator.ColumnMetrics columnMetrics, int i11) {
        super(context);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(columnMetrics, "columnMetrics");
        this.columnMetrics = columnMetrics;
        this.rowCount = i11;
        this.rowOffsetsPx = new int[i11 + 1];
        this.columnOffsetsPx = new int[columnMetrics.getDesiredPx().length + 1];
        Resources resources = context.getResources();
        AbstractC6405j.m14277e(resources, "getResources(...)");
        this.areaSpec = new TableAreaSpec(resources);
    }

    private final int spannedWidth(LayoutParams layoutParams) {
        return this.columnOffsetsPx[layoutParams.getColSpan() + layoutParams.getCol()] - this.columnOffsetsPx[layoutParams.getCol()];
    }

    public final void addCell(View view, int row, int col, int rowSpan, int colSpan) {
        AbstractC6405j.m14278f(view, "view");
        addView(view, new LayoutParams(row, col, rowSpan, colSpan));
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams p3) {
        return p3 instanceof LayoutParams;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(0, 0, 1, 1);
    }

    public final int getAvailableWidthPx() {
        return this.availableWidthPx;
    }

    public final int[] getColumnOffsetsPx() {
        return this.columnOffsetsPx;
    }

    public final int[] getRowOffsetsPx() {
        return this.rowOffsetsPx;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l11, int t5, int r5, int b9) {
        C3905q0 c3905q0 = new C3905q0(0, this);
        while (c3905q0.hasNext()) {
            View view = (View) c3905q0.next();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable.TableGridLayout.LayoutParams");
            LayoutParams layoutParams2 = (LayoutParams) layoutParams;
            view.layout(this.columnOffsetsPx[layoutParams2.getCol()], this.rowOffsetsPx[layoutParams2.getRow()], this.columnOffsetsPx[layoutParams2.getColSpan() + layoutParams2.getCol()], this.rowOffsetsPx[layoutParams2.getRowSpan() + layoutParams2.getRow()]);
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int i11 = 0;
        int[] iArrDistributeWidthsPx = TableColumnWidthCalculator.INSTANCE.distributeWidthsPx(this.columnMetrics.getTokenMinPx(), this.columnMetrics.getDesiredPx(), this.availableWidthPx, this.areaSpec.minWidthRatio(getResources().getConfiguration().orientation == 1), this.areaSpec.getMaxFitColumns());
        int length = iArrDistributeWidthsPx.length;
        int i12 = 0;
        while (i12 < length) {
            int[] iArr = this.columnOffsetsPx;
            int i13 = i12 + 1;
            iArr[i13] = iArr[i12] + iArrDistributeWidthsPx[i12];
            i12 = i13;
        }
        int[] iArr2 = new int[this.rowCount];
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        C3905q0 c3905q0 = new C3905q0(0, this);
        while (c3905q0.hasNext()) {
            View view = (View) c3905q0.next();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable.TableGridLayout.LayoutParams");
            LayoutParams layoutParams2 = (LayoutParams) layoutParams;
            view.measure(View.MeasureSpec.makeMeasureSpec(spannedWidth(layoutParams2), 1073741824), iMakeMeasureSpec);
            if (layoutParams2.getRowSpan() == 1) {
                iArr2[layoutParams2.getRow()] = Math.max(iArr2[layoutParams2.getRow()], view.getMeasuredHeight());
            }
        }
        C3905q0 c3905q1 = new C3905q0(0, this);
        while (c3905q1.hasNext()) {
            View view2 = (View) c3905q1.next();
            ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
            AbstractC6405j.m14276d(layoutParams3, "null cannot be cast to non-null type com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable.TableGridLayout.LayoutParams");
            LayoutParams layoutParams4 = (LayoutParams) layoutParams3;
            if (layoutParams4.getRowSpan() != 1) {
                int rowSpan = (layoutParams4.getRowSpan() + layoutParams4.getRow()) - 1;
                int measuredHeight = view2.getMeasuredHeight();
                Iterator it = new C5479h(layoutParams4.getRow(), rowSpan, 1).iterator();
                int i14 = 0;
                while (it.hasNext()) {
                    i14 += iArr2[((C5478g) it).nextInt()];
                }
                int i15 = measuredHeight - i14;
                if (i15 > 0) {
                    iArr2[rowSpan] = iArr2[rowSpan] + i15;
                }
            }
        }
        int i16 = this.rowCount;
        while (i11 < i16) {
            int[] iArr3 = this.rowOffsetsPx;
            int i17 = i11 + 1;
            iArr3[i17] = iArr3[i11] + iArr2[i11];
            i11 = i17;
        }
        C3905q0 c3905q2 = new C3905q0(0, this);
        while (c3905q2.hasNext()) {
            View view3 = (View) c3905q2.next();
            ViewGroup.LayoutParams layoutParams5 = view3.getLayoutParams();
            AbstractC6405j.m14276d(layoutParams5, "null cannot be cast to non-null type com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable.TableGridLayout.LayoutParams");
            LayoutParams layoutParams6 = (LayoutParams) layoutParams5;
            view3.measure(View.MeasureSpec.makeMeasureSpec(spannedWidth(layoutParams6), 1073741824), View.MeasureSpec.makeMeasureSpec(this.rowOffsetsPx[layoutParams6.getRowSpan() + layoutParams6.getRow()] - this.rowOffsetsPx[layoutParams6.getRow()], 1073741824));
        }
        int[] iArr4 = this.columnOffsetsPx;
        AbstractC6405j.m14278f(iArr4, "<this>");
        if (iArr4.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        setMeasuredDimension(iArr4[iArr4.length - 1], this.rowOffsetsPx[this.rowCount]);
    }

    public final void setAvailableWidthPx(int i11) {
        if (this.availableWidthPx == i11) {
            return;
        }
        this.availableWidthPx = i11;
        forceLayout();
    }
}
