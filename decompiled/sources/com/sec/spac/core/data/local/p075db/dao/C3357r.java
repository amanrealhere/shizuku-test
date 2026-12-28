package com.sec.spac.core.data.local.p075db.dao;

import androidx.sqlite.SQLiteConnection;
import com.sec.spac.core.data.local.p075db.model.PolicyModel;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.db.dao.r */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3357r implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18908a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PolicyDao_Impl f18909b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ PolicyModel f18910c;

    public /* synthetic */ C3357r(PolicyDao_Impl policyDao_Impl, PolicyModel policyModel, int i11) {
        this.f18908a = i11;
        this.f18909b = policyDao_Impl;
        this.f18910c = policyModel;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f18908a) {
            case 0:
                return this.f18909b.lambda$update$3(this.f18910c, (SQLiteConnection) obj);
            case 1:
                return this.f18909b.lambda$delete$2(this.f18910c, (SQLiteConnection) obj);
            default:
                return this.f18909b.lambda$insert$0(this.f18910c, (SQLiteConnection) obj);
        }
    }
}
