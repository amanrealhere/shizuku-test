package com.sec.spac.core.data.local.p075db.dao;

import androidx.sqlite.SQLiteConnection;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.db.dao.f */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3345f implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18870a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f18871b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f18872c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f18873d;

    public /* synthetic */ C3345f(int i11, long j11, String str, String str2) {
        this.f18870a = i11;
        this.f18871b = j11;
        this.f18872c = str;
        this.f18873d = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f18870a) {
            case 0:
                return AttestationDao_Impl.lambda$touchLastUsed$19(this.f18871b, this.f18872c, this.f18873d, (SQLiteConnection) obj);
            case 1:
                return AttestationDao_Impl.lambda$markFirstUse$20(this.f18871b, this.f18872c, this.f18873d, (SQLiteConnection) obj);
            default:
                return SpacTransparencyReportDao_Impl.lambda$markSucceeded$7(this.f18871b, this.f18872c, this.f18873d, (SQLiteConnection) obj);
        }
    }
}
