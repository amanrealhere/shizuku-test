package com.sec.spac.core.data.local.p075db.dao;

import androidx.sqlite.SQLiteConnection;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.db.dao.s */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3358s implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18911a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PolicyDao_Impl f18912b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ List f18913c;

    public /* synthetic */ C3358s(PolicyDao_Impl policyDao_Impl, List list, int i11) {
        this.f18911a = i11;
        this.f18912b = policyDao_Impl;
        this.f18913c = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f18911a) {
            case 0:
                return this.f18912b.lambda$updateAll$4(this.f18913c, (SQLiteConnection) obj);
            default:
                return this.f18912b.lambda$insertAll$1(this.f18913c, (SQLiteConnection) obj);
        }
    }
}
