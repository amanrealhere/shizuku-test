package com.sec.spac.core.data.local.p075db.dao;

import androidx.sqlite.SQLiteConnection;
import com.sec.spac.core.data.local.p075db.model.LTTModel;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.db.dao.m */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3352m implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18894a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LTTDao_Impl f18895b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ LTTModel f18896c;

    public /* synthetic */ C3352m(LTTDao_Impl lTTDao_Impl, LTTModel lTTModel, int i11) {
        this.f18894a = i11;
        this.f18895b = lTTDao_Impl;
        this.f18896c = lTTModel;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f18894a) {
            case 0:
                return this.f18895b.lambda$update$3(this.f18896c, (SQLiteConnection) obj);
            case 1:
                return this.f18895b.lambda$delete$2(this.f18896c, (SQLiteConnection) obj);
            default:
                return this.f18895b.lambda$insert$0(this.f18896c, (SQLiteConnection) obj);
        }
    }
}
