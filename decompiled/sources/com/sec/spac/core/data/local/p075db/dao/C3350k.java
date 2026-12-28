package com.sec.spac.core.data.local.p075db.dao;

import androidx.sqlite.SQLiteConnection;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.db.dao.k */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3350k implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18889a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LTTDao_Impl f18890b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ List f18891c;

    public /* synthetic */ C3350k(LTTDao_Impl lTTDao_Impl, List list, int i11) {
        this.f18889a = i11;
        this.f18890b = lTTDao_Impl;
        this.f18891c = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f18889a) {
            case 0:
                return this.f18890b.lambda$insertAll$1(this.f18891c, (SQLiteConnection) obj);
            default:
                return this.f18890b.lambda$updateAll$4(this.f18891c, (SQLiteConnection) obj);
        }
    }
}
