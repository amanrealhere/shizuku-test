package com.samsung.android.app.smartcapture.solution.solutionadapter.table;

import android.graphics.Rect;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.model.TableCell;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/table/TableIconColumnFilter;", "", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TableIconColumnFilter {

    /* JADX INFO: renamed from: a */
    public static final TableIconColumnFilter f17535a = new TableIconColumnFilter();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f17536b;

    static {
        Logger.f13199a.getClass();
        f17536b = Logger.Companion.m6513b("TableIconColumnFilter");
    }

    private TableIconColumnFilter() {
    }

    /* JADX INFO: renamed from: a */
    public static Rect m8247a(TableCell tableCell, Rect rect) {
        int iHeight = (int) (tableCell.f16731a.height() * 0.15f);
        Rect rect2 = new Rect(tableCell.f16731a);
        int i11 = rect2.top;
        if (i11 <= rect.top + 2) {
            rect2.top = i11 - iHeight;
        }
        int i12 = rect2.bottom;
        if (i12 >= rect.bottom - 2) {
            rect2.bottom = i12 + iHeight;
        }
        int i13 = rect2.left;
        if (i13 <= rect.left + 2) {
            rect2.left = i13 - iHeight;
        }
        int i14 = rect2.right;
        if (i14 >= rect.right - 2) {
            rect2.right = i14 + iHeight;
        }
        return rect2;
    }
}
