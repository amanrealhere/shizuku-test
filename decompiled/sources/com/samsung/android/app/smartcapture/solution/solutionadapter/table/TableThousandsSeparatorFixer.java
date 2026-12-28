package com.samsung.android.app.smartcapture.solution.solutionadapter.table;

import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;
import p566xx.C12163m;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/table/TableThousandsSeparatorFixer;", "", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TableThousandsSeparatorFixer {

    /* JADX INFO: renamed from: a */
    public static final TableThousandsSeparatorFixer f17539a = new TableThousandsSeparatorFixer();

    /* JADX INFO: renamed from: b */
    public static final C12163m f17540b = new C12163m("\\d{1,3}(?:[.,]\\d{3})+");

    /* JADX INFO: renamed from: c */
    public static final C12163m f17541c = new C12163m("\\d{1,3}(?:,\\d{3})+");

    /* JADX INFO: renamed from: d */
    public static final C12163m f17542d = new C12163m("[\\d.,]*\\d[\\d.,]*");

    /* JADX INFO: renamed from: e */
    public static final LoggerBase f17543e;

    static {
        Logger.f13199a.getClass();
        f17543e = Logger.Companion.m6513b("TableThousandsSeparatorFixer");
    }

    private TableThousandsSeparatorFixer() {
    }
}
