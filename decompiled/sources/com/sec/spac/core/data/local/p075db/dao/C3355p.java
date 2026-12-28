package com.sec.spac.core.data.local.p075db.dao;

import androidx.sqlite.SQLiteConnection;
import com.sec.spac.core.data.local.p075db.model.OTTModel;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.db.dao.p */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3355p implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18902a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ OTTDao_Impl f18903b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ OTTModel f18904c;

    public /* synthetic */ C3355p(OTTDao_Impl oTTDao_Impl, OTTModel oTTModel, int i11) {
        this.f18902a = i11;
        this.f18903b = oTTDao_Impl;
        this.f18904c = oTTModel;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f18902a) {
            case 0:
                return this.f18903b.lambda$update$3(this.f18904c, (SQLiteConnection) obj);
            case 1:
                return this.f18903b.lambda$insert$0(this.f18904c, (SQLiteConnection) obj);
            default:
                return this.f18903b.lambda$delete$2(this.f18904c, (SQLiteConnection) obj);
        }
    }
}
