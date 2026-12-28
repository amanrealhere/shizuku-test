package com.sec.spac.core.data.local.p075db.dao;

import androidx.sqlite.SQLiteConnection;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.db.dao.j */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3349j implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18886a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ KeyDao_Impl f18887b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ List f18888c;

    public /* synthetic */ C3349j(KeyDao_Impl keyDao_Impl, List list, int i11) {
        this.f18886a = i11;
        this.f18887b = keyDao_Impl;
        this.f18888c = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f18886a) {
            case 0:
                return this.f18887b.lambda$updateAll$4(this.f18888c, (SQLiteConnection) obj);
            default:
                return this.f18887b.lambda$insertAll$1(this.f18888c, (SQLiteConnection) obj);
        }
    }
}
