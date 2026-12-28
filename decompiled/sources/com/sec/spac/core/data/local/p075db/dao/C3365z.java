package com.sec.spac.core.data.local.p075db.dao;

import androidx.sqlite.SQLiteConnection;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.db.dao.z */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3365z implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18935a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TokenValidationPolicyDao_Impl f18936b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ List f18937c;

    public /* synthetic */ C3365z(TokenValidationPolicyDao_Impl tokenValidationPolicyDao_Impl, List list, int i11) {
        this.f18935a = i11;
        this.f18936b = tokenValidationPolicyDao_Impl;
        this.f18937c = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f18935a) {
            case 0:
                return this.f18936b.lambda$insertAll$1(this.f18937c, (SQLiteConnection) obj);
            default:
                return this.f18936b.lambda$updateAll$4(this.f18937c, (SQLiteConnection) obj);
        }
    }
}
