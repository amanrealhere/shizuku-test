package com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.samsung.android.app.sdk.deepsky.textextraction.R$color;
import com.samsung.android.app.sdk.deepsky.textextraction.R$drawable;
import com.samsung.android.app.sdk.deepsky.textextraction.R$layout;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import lu.InterfaceC6854c;
import mu.AbstractC7313b0;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import p200hv.C5478g;
import p200hv.C5479h;
import p522w9.AbstractC11346v1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 V2\u00020\u0001:\u0002VWB9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u0017\u001a\u00020\u00072\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00112\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00112\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0014¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0007¢\u0006\u0004\b!\u0010\u001aJ\u001d\u0010$\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u0014¢\u0006\u0004\b$\u0010%J\u001d\u0010&\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u0014¢\u0006\u0004\b&\u0010%J\r\u0010'\u001a\u00020\u0007¢\u0006\u0004\b'\u0010\u001aJ\r\u0010(\u001a\u00020\u0007¢\u0006\u0004\b(\u0010\u001aJ\r\u0010)\u001a\u00020\u0007¢\u0006\u0004\b)\u0010\u001aJ\u000f\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u0004\u0018\u00010*¢\u0006\u0004\b-\u0010,J\u0017\u00101\u001a\u0004\u0018\u0001002\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b1\u00102R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00103R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00104R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00105R\u0014\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0017\u00109\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0014\u0010=\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010:R\u0017\u0010?\u001a\u00020>8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR \u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020D0C0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0017\u0010H\u001a\u00020G8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR$\u0010L\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR&\u0010O\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00110N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010Q\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010T\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010U¨\u0006X"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableGridView;", "", "Landroid/content/Context;", "context", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$TableInfo;", "table", "Lkotlin/Function0;", "", "onSelectionStarted", "Lkotlin/Function1;", "", "onSelectionChanged", "<init>", "(Landroid/content/Context;Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$TableInfo;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "Lhv/h;", "rows", "cols", "Lkotlin/Pair;", "expandToWholeCells", "(Lhv/h;Lhv/h;)Lkotlin/Pair;", "", "start", "end", "selectRange", "(Lkotlin/Pair;Lkotlin/Pair;)V", "updateCellStates", "()V", "getSelectionRanges", "()Lkotlin/Pair;", "localX", "localY", "findCellAt", "(II)Lkotlin/Pair;", "selectAll", "row", "col", "beginSelection", "(II)V", "extendSelection", "finishSelection", "clearSelection", "deselectIfNeeded", "", "getSelectionMarkdown", "()Ljava/lang/String;", "getSelectionHtml", "Landroid/view/ViewGroup;", "hostView", "Landroid/graphics/Rect;", "getSelectionRect", "(Landroid/view/ViewGroup;)Landroid/graphics/Rect;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$TableInfo;", "Lkotlin/jvm/functions/Function0;", "Lkotlin/jvm/functions/Function1;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableGrid;", "grid", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableGrid;", "columnCount", "I", "getColumnCount", "()I", "rowCount", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableGridLayout;", "rowsContainer", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableGridLayout;", "getRowsContainer", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableGridLayout;", "", "Landroid/widget/TextView;", "cells", "[[Landroid/widget/TextView;", "Landroid/view/View;", "rootView", "Landroid/view/View;", "getRootView", "()Landroid/view/View;", "startCell", "Lkotlin/Pair;", "", "selectedCells", "Ljava/util/Set;", "isWholeTableSelected", "Z", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableGridView$SelectAllBorderDrawable;", "selectAllBorderDrawable", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableGridView$SelectAllBorderDrawable;", "Companion", "SelectAllBorderDrawable", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class TableGridView {
    private final TextView[][] cells;
    private final int columnCount;
    private final TableGrid grid;
    private boolean isWholeTableSelected;
    private final Function1 onSelectionChanged;
    private final Function0 onSelectionStarted;
    private final View rootView;
    private final int rowCount;
    private final TableGridLayout rowsContainer;
    private final SelectAllBorderDrawable selectAllBorderDrawable;
    private final Set<Pair> selectedCells;
    private Pair startCell;
    private final OcrData.TableInfo table;

    @Metadata(m14255d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0014J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0005H\u0016J\u0012\u0010\u0014\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0005H\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableGridView$SelectAllBorderDrawable;", "Landroid/graphics/drawable/Drawable;", "strokeWidth", "", "startColor", "", "endColor", "<init>", "(FII)V", "paint", "Landroid/graphics/Paint;", "onBoundsChange", "", "bounds", "Landroid/graphics/Rect;", "draw", "canvas", "Landroid/graphics/Canvas;", "setAlpha", "alpha", "setColorFilter", "colorFilter", "Landroid/graphics/ColorFilter;", "getOpacity", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class SelectAllBorderDrawable extends Drawable {
        private final int endColor;
        private final Paint paint;
        private final int startColor;
        private final float strokeWidth;

        public SelectAllBorderDrawable(float f11, int i11, int i12) {
            this.strokeWidth = f11;
            this.startColor = i11;
            this.endColor = i12;
            Paint paint = new Paint(1);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(f11);
            this.paint = paint;
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            AbstractC6405j.m14278f(canvas, "canvas");
            float f11 = this.strokeWidth / 2.0f;
            canvas.drawRect(getBounds().left + f11, getBounds().top + f11, getBounds().right - f11, getBounds().bottom - f11, this.paint);
        }

        @Override // android.graphics.drawable.Drawable
        @InterfaceC6854c
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public void onBoundsChange(Rect bounds) {
            AbstractC6405j.m14278f(bounds, "bounds");
            super.onBoundsChange(bounds);
            this.paint.setShader(new LinearGradient(bounds.left, 0.0f, bounds.right, 0.0f, this.startColor, this.endColor, Shader.TileMode.CLAMP));
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int alpha) {
            this.paint.setAlpha(alpha);
            invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            this.paint.setColorFilter(colorFilter);
            invalidateSelf();
        }
    }

    public TableGridView(final Context context, OcrData.TableInfo table, Function0 onSelectionStarted, Function1 onSelectionChanged) {
        TextView textView;
        OcrData.TableCellInfo cell;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(table, "table");
        AbstractC6405j.m14278f(onSelectionStarted, "onSelectionStarted");
        AbstractC6405j.m14278f(onSelectionChanged, "onSelectionChanged");
        this.table = table;
        this.onSelectionStarted = onSelectionStarted;
        this.onSelectionChanged = onSelectionChanged;
        TableGrid tableGridFrom = TableGrid.INSTANCE.from(table);
        this.grid = tableGridFrom;
        this.columnCount = tableGridFrom.getColumnCount();
        int rowCount = tableGridFrom.getRowCount();
        this.rowCount = rowCount;
        TableGridLayout tableGridLayout = new TableGridLayout(context, TableColumnWidthCalculator.INSTANCE.measureColumns(tableGridFrom, context), rowCount);
        this.rowsContainer = tableGridLayout;
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context) { // from class: com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable.TableGridView$rootView$1
            @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
            public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                this.getRowsContainer().setAvailableWidthPx((View.MeasureSpec.getSize(widthMeasureSpec) - getPaddingLeft()) - getPaddingRight());
                super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            }
        };
        horizontalScrollView.setFillViewport(false);
        horizontalScrollView.addView(tableGridLayout);
        float f11 = context.getResources().getDisplayMetrics().density;
        horizontalScrollView.setHorizontalScrollBarEnabled(true);
        horizontalScrollView.setScrollbarFadingEnabled(false);
        horizontalScrollView.setScrollBarStyle(50331648);
        horizontalScrollView.setScrollBarSize((int) (3.0f * f11));
        horizontalScrollView.setHorizontalScrollbarThumbDrawable(context.getDrawable(R$drawable.view_table_scrollbar_thumb));
        int i11 = (int) (f11 * 5.0f);
        horizontalScrollView.setPadding(0, 0, 0, i11);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = i11;
        horizontalScrollView.setLayoutParams(layoutParams);
        this.rootView = horizontalScrollView;
        this.selectedCells = new LinkedHashSet();
        this.selectAllBorderDrawable = new SelectAllBorderDrawable(context.getResources().getDisplayMetrics().density * 1.3f, context.getColor(R$color.capsule_view_table_select_all_border_start_color), context.getColor(R$color.capsule_view_table_select_all_border_end_color));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TextView[][] textViewArr = new TextView[rowCount][];
        for (int i12 = 0; i12 < rowCount; i12++) {
            int i13 = this.columnCount;
            TextView[] textViewArr2 = new TextView[i13];
            for (int i14 = 0; i14 < i13; i14++) {
                TableGrid.Slot slotSlotAt = this.grid.slotAt(i12, i14);
                if (slotSlotAt == null || this.grid.isAnchor(i12, i14)) {
                    TableGrid tableGrid = this.grid;
                    Pair pairSpanWithin = tableGrid.spanWithin(i12, i14, tableGrid.getRowIndices(), this.grid.getColumnIndices());
                    int iIntValue = ((Number) pairSpanWithin.f28131a).intValue();
                    int iIntValue2 = ((Number) pairSpanWithin.f28132b).intValue();
                    View viewInflate = layoutInflaterFrom.inflate(R$layout.view_table_cell, (ViewGroup) this.rowsContainer, false);
                    AbstractC6405j.m14276d(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
                    TextView textView2 = (TextView) viewInflate;
                    String text = (slotSlotAt == null || (cell = slotSlotAt.getCell()) == null) ? null : cell.getText();
                    textView2.setText(text == null ? "" : text);
                    if (iIntValue > 1 || iIntValue2 > 1) {
                        textView2.setGravity(17);
                    }
                    this.rowsContainer.addCell(textView2, i12, i14, iIntValue, iIntValue2);
                    linkedHashMap.put(new Pair(Integer.valueOf(i12), Integer.valueOf(i14)), textView2);
                    textView = textView2;
                } else {
                    textView = (TextView) AbstractC7313b0.m15637d(new Pair(Integer.valueOf(slotSlotAt.getAnchorRow()), Integer.valueOf(slotSlotAt.getAnchorCol())), linkedHashMap);
                }
                textViewArr2[i14] = textView;
            }
            textViewArr[i12] = textViewArr2;
        }
        this.cells = textViewArr;
    }

    private final Pair expandToWholeCells(C5479h rows, C5479h cols) {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        ArrayList arrayList = new ArrayList();
        C5478g it = rows.iterator();
        int i11 = rows.f25222a;
        while (it.f25227c) {
            int iNextInt = it.nextInt();
            ArrayList arrayList2 = new ArrayList();
            C5478g it2 = cols.iterator();
            while (it2.f25227c) {
                Pair pairCellBounds = this.grid.cellBounds(iNextInt, it2.nextInt());
                if (pairCellBounds != null) {
                    arrayList2.add(pairCellBounds);
                }
            }
            AbstractC7337t.m15788r(arrayList, arrayList2);
        }
        int i12 = rows.f25223b;
        Iterator it3 = arrayList.iterator();
        Integer numValueOf4 = null;
        if (it3.hasNext()) {
            numValueOf = Integer.valueOf(((C5479h) ((Pair) it3.next()).f28131a).f25222a);
            while (it3.hasNext()) {
                Integer numValueOf5 = Integer.valueOf(((C5479h) ((Pair) it3.next()).f28131a).f25222a);
                if (numValueOf.compareTo(numValueOf5) > 0) {
                    numValueOf = numValueOf5;
                }
            }
        } else {
            numValueOf = null;
        }
        int iMin = Math.min(i11, numValueOf != null ? numValueOf.intValue() : i11);
        Iterator it4 = arrayList.iterator();
        if (it4.hasNext()) {
            numValueOf2 = Integer.valueOf(((C5479h) ((Pair) it4.next()).f28131a).f25223b);
            while (it4.hasNext()) {
                Integer numValueOf6 = Integer.valueOf(((C5479h) ((Pair) it4.next()).f28131a).f25223b);
                if (numValueOf2.compareTo(numValueOf6) < 0) {
                    numValueOf2 = numValueOf6;
                }
            }
        } else {
            numValueOf2 = null;
        }
        C5479h c5479h = new C5479h(iMin, Math.max(i12, numValueOf2 != null ? numValueOf2.intValue() : i12), 1);
        int i13 = cols.f25222a;
        int i14 = cols.f25223b;
        Iterator it5 = arrayList.iterator();
        if (it5.hasNext()) {
            numValueOf3 = Integer.valueOf(((C5479h) ((Pair) it5.next()).f28132b).f25222a);
            while (it5.hasNext()) {
                Integer numValueOf7 = Integer.valueOf(((C5479h) ((Pair) it5.next()).f28132b).f25222a);
                if (numValueOf3.compareTo(numValueOf7) > 0) {
                    numValueOf3 = numValueOf7;
                }
            }
        } else {
            numValueOf3 = null;
        }
        int iMin2 = Math.min(i13, numValueOf3 != null ? numValueOf3.intValue() : cols.f25222a);
        Iterator it6 = arrayList.iterator();
        if (it6.hasNext()) {
            numValueOf4 = Integer.valueOf(((C5479h) ((Pair) it6.next()).f28132b).f25223b);
            while (it6.hasNext()) {
                Integer numValueOf8 = Integer.valueOf(((C5479h) ((Pair) it6.next()).f28132b).f25223b);
                if (numValueOf4.compareTo(numValueOf8) < 0) {
                    numValueOf4 = numValueOf8;
                }
            }
        }
        C5479h c5479h2 = new C5479h(iMin2, Math.max(i14, numValueOf4 != null ? numValueOf4.intValue() : i14), 1);
        return (c5479h.equals(rows) && c5479h2.equals(cols)) ? new Pair(rows, cols) : expandToWholeCells(c5479h, c5479h2);
    }

    private final Pair getSelectionRanges() {
        if (this.selectedCells.isEmpty()) {
            return null;
        }
        Set<Pair> set = this.selectedCells;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((Number) ((Pair) it.next()).f28131a).intValue()));
        }
        Set<Pair> set2 = this.selectedCells;
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(set2, 10));
        Iterator<T> it2 = set2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Integer.valueOf(((Number) ((Pair) it2.next()).f28132b).intValue()));
        }
        return new Pair(new C5479h(((Number) AbstractC7332o.m15738Z(arrayList)).intValue(), ((Number) AbstractC7332o.m15734V(arrayList)).intValue(), 1), new C5479h(((Number) AbstractC7332o.m15738Z(arrayList2)).intValue(), ((Number) AbstractC7332o.m15734V(arrayList2)).intValue(), 1));
    }

    private final void selectRange(Pair start, Pair end) {
        C5479h c5479h = new C5479h(Math.min(((Number) start.f28131a).intValue(), ((Number) end.f28131a).intValue()), Math.max(((Number) start.f28131a).intValue(), ((Number) end.f28131a).intValue()), 1);
        Number number = (Number) start.f28132b;
        int iIntValue = number.intValue();
        Number number2 = (Number) end.f28132b;
        Pair pairExpandToWholeCells = expandToWholeCells(c5479h, new C5479h(Math.min(iIntValue, number2.intValue()), Math.max(number.intValue(), number2.intValue()), 1));
        C5479h c5479h2 = (C5479h) pairExpandToWholeCells.f28131a;
        C5479h c5479h3 = (C5479h) pairExpandToWholeCells.f28132b;
        ArrayList arrayList = new ArrayList();
        C5478g it = c5479h2.iterator();
        while (it.f25227c) {
            int iNextInt = it.nextInt();
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(c5479h3, 10));
            C5478g it2 = c5479h3.iterator();
            while (it2.f25227c) {
                arrayList2.add(new Pair(Integer.valueOf(iNextInt), Integer.valueOf(it2.nextInt())));
            }
            AbstractC7337t.m15788r(arrayList, arrayList2);
        }
        if (AbstractC7332o.m15711A0(arrayList).equals(this.selectedCells)) {
            return;
        }
        this.selectedCells.clear();
        this.selectedCells.addAll(arrayList);
        updateCellStates();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0099  */
    private final void updateCellStates() {
        TextView textView;
        TextView[][] textViewArr = this.cells;
        ArrayList arrayList = new ArrayList();
        for (TextView[] textViewArr2 : textViewArr) {
            AbstractC7337t.m15788r(arrayList, AbstractC7329l.m15686c(textViewArr2));
        }
        Set<TextView> setM15711A0 = AbstractC7332o.m15711A0(arrayList);
        if (this.isWholeTableSelected) {
            for (TextView textView2 : setM15711A0) {
                textView2.setActivated(false);
                textView2.setSelected(false);
            }
        } else {
            Set<Pair> set = this.selectedCells;
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(set, 10));
            for (Pair pair : set) {
                arrayList2.add(this.cells[((Number) pair.f28131a).intValue()][((Number) pair.f28132b).intValue()]);
            }
            Set setM15711A1 = AbstractC7332o.m15711A0(arrayList2);
            Pair pair2 = this.startCell;
            if (pair2 != null) {
                textView = this.cells[((Number) pair2.f28131a).intValue()][((Number) pair2.f28132b).intValue()];
                if (textView == null || setM15711A1.size() > 1) {
                    textView = null;
                }
            } else {
                textView = null;
            }
            for (TextView textView3 : setM15711A0) {
                textView3.setSelected(setM15711A1.contains(textView3));
                textView3.setActivated(textView3 == textView);
            }
        }
        this.rowsContainer.setForeground(this.isWholeTableSelected ? this.selectAllBorderDrawable : null);
    }

    public final void beginSelection(int row, int col) {
        this.onSelectionStarted.invoke();
        this.startCell = new Pair(Integer.valueOf(row), Integer.valueOf(col));
        this.selectedCells.clear();
        Pair pairExpandToWholeCells = expandToWholeCells(new C5479h(row, row, 1), new C5479h(col, col, 1));
        C5479h c5479h = (C5479h) pairExpandToWholeCells.f28131a;
        C5479h c5479h2 = (C5479h) pairExpandToWholeCells.f28132b;
        Set<Pair> set = this.selectedCells;
        ArrayList arrayList = new ArrayList();
        C5478g it = c5479h.iterator();
        while (it.f25227c) {
            int iNextInt = it.nextInt();
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(c5479h2, 10));
            C5478g it2 = c5479h2.iterator();
            while (it2.f25227c) {
                arrayList2.add(new Pair(Integer.valueOf(iNextInt), Integer.valueOf(it2.nextInt())));
            }
            AbstractC7337t.m15788r(arrayList, arrayList2);
        }
        set.addAll(arrayList);
        this.isWholeTableSelected = false;
        updateCellStates();
    }

    public final void clearSelection() {
        this.startCell = null;
        this.selectedCells.clear();
        this.isWholeTableSelected = false;
        updateCellStates();
    }

    public final void deselectIfNeeded() {
        if (this.selectedCells.isEmpty()) {
            return;
        }
        clearSelection();
        this.onSelectionChanged.invoke(Boolean.FALSE);
    }

    public final void extendSelection(int row, int col) {
        Pair pair = this.startCell;
        if (pair == null) {
            return;
        }
        selectRange(pair, new Pair(Integer.valueOf(row), Integer.valueOf(col)));
    }

    public final Pair findCellAt(int localX, int localY) {
        Object next;
        Object next2;
        int[] columnOffsetsPx = this.rowsContainer.getColumnOffsetsPx();
        Iterator it = AbstractC11346v1.m20600g(0, this.columnCount).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            int iIntValue = ((Number) next).intValue();
            int i11 = columnOffsetsPx[iIntValue];
            if (localX < columnOffsetsPx[iIntValue + 1] && i11 <= localX) {
                break;
            }
        }
        Integer num = (Integer) next;
        if (num != null) {
            Iterator it2 = AbstractC11346v1.m20600g(0, this.rowCount).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
                int iIntValue2 = ((Number) next2).intValue();
                int i12 = this.rowsContainer.getRowOffsetsPx()[iIntValue2];
                if (localY < this.rowsContainer.getRowOffsetsPx()[iIntValue2 + 1] && i12 <= localY) {
                    break;
                }
            }
            Integer num2 = (Integer) next2;
            if (num2 != null) {
                return new Pair(num2, num);
            }
        }
        return null;
    }

    public final void finishSelection() {
        this.onSelectionChanged.invoke(Boolean.valueOf(!this.selectedCells.isEmpty()));
    }

    public final View getRootView() {
        return this.rootView;
    }

    public final TableGridLayout getRowsContainer() {
        return this.rowsContainer;
    }

    public final String getSelectionHtml() {
        Pair selectionRanges = getSelectionRanges();
        if (selectionRanges == null) {
            return null;
        }
        return TableHtmlConverter.INSTANCE.selectionToHtml(this.table, (C5479h) selectionRanges.f28131a, (C5479h) selectionRanges.f28132b);
    }

    public final String getSelectionMarkdown() {
        Pair selectionRanges = getSelectionRanges();
        if (selectionRanges == null) {
            return null;
        }
        return TableMarkdownConverter.INSTANCE.selectionToMarkdown(this.table, (C5479h) selectionRanges.f28131a, (C5479h) selectionRanges.f28132b);
    }

    public final Rect getSelectionRect(ViewGroup hostView) {
        TextView textView;
        AbstractC6405j.m14278f(hostView, "hostView");
        Set<Pair> set = this.selectedCells;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = set.iterator();
        while (true) {
            Rect rect = null;
            if (!it.hasNext()) {
                break;
            }
            Pair pair = (Pair) it.next();
            int iIntValue = ((Number) pair.f28131a).intValue();
            int iIntValue2 = ((Number) pair.f28132b).intValue();
            TextView[] textViewArr = (TextView[]) AbstractC7329l.m15709z(iIntValue, this.cells);
            if (textViewArr != null && (textView = (TextView) AbstractC7329l.m15709z(iIntValue2, textViewArr)) != null) {
                rect = new Rect(0, 0, textView.getWidth(), textView.getHeight());
                hostView.offsetDescendantRectToMyCoords(textView, rect);
            }
            if (rect != null) {
                arrayList.add(rect);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        Iterator it2 = arrayList.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = ((Rect) it2.next()).left;
        while (it2.hasNext()) {
            int i12 = ((Rect) it2.next()).left;
            if (i11 > i12) {
                i11 = i12;
            }
        }
        Iterator it3 = arrayList.iterator();
        if (!it3.hasNext()) {
            throw new NoSuchElementException();
        }
        int i13 = ((Rect) it3.next()).top;
        while (it3.hasNext()) {
            int i14 = ((Rect) it3.next()).top;
            if (i13 > i14) {
                i13 = i14;
            }
        }
        Iterator it4 = arrayList.iterator();
        if (!it4.hasNext()) {
            throw new NoSuchElementException();
        }
        int i15 = ((Rect) it4.next()).right;
        while (it4.hasNext()) {
            int i16 = ((Rect) it4.next()).right;
            if (i15 < i16) {
                i15 = i16;
            }
        }
        Iterator it5 = arrayList.iterator();
        if (!it5.hasNext()) {
            throw new NoSuchElementException();
        }
        int i17 = ((Rect) it5.next()).bottom;
        while (it5.hasNext()) {
            int i18 = ((Rect) it5.next()).bottom;
            if (i17 < i18) {
                i17 = i18;
            }
        }
        return new Rect(i11, i13, i15, i17);
    }

    public final void selectAll() {
        this.onSelectionStarted.invoke();
        this.startCell = new Pair(0, 0);
        this.selectedCells.clear();
        int i11 = this.rowCount;
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = this.columnCount;
            for (int i14 = 0; i14 < i13; i14++) {
                this.selectedCells.add(new Pair(Integer.valueOf(i12), Integer.valueOf(i14)));
            }
        }
        this.isWholeTableSelected = true;
        updateCellStates();
        finishSelection();
    }
}
