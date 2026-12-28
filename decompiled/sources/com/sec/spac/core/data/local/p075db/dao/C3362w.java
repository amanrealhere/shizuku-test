package com.sec.spac.core.data.local.p075db.dao;

import androidx.sqlite.SQLiteConnection;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.db.dao.w */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3362w implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18925a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f18926b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ List f18927c;

    public /* synthetic */ C3362w(int i11, String str, List list) {
        this.f18925a = i11;
        this.f18926b = str;
        this.f18927c = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f18925a) {
            case 0:
                return SpacTransparencyReportDao_Impl.lambda$deleteExcessRecordsExcept$12(this.f18926b, this.f18927c, (SQLiteConnection) obj);
            default:
                return TiledLogTileCacheDao_Impl.lambda$deleteByUrls$7(this.f18926b, this.f18927c, (SQLiteConnection) obj);
        }
    }
}
