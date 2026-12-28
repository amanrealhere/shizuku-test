package com.sec.spac.core.data.local.p075db.dao;

import androidx.sqlite.SQLiteConnection;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.db.dao.d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3343d implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18860a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f18861b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f18862c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f18863d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f18864e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ long f18865f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ long f18866s;

    public /* synthetic */ C3343d(long j11, String str, String str2, int i11, long j12, long j13) {
        this.f18861b = j11;
        this.f18862c = str;
        this.f18863d = str2;
        this.f18864e = i11;
        this.f18865f = j12;
        this.f18866s = j13;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f18860a) {
            case 0:
                long j11 = this.f18861b;
                return AttestationDao_Impl.lambda$reserveReuse$18(this.f18862c, this.f18863d, j11, this.f18864e, this.f18865f, this.f18866s, (SQLiteConnection) obj);
            default:
                return AttestationDao_Impl.lambda$incrementReuse$21(this.f18861b, this.f18862c, this.f18863d, this.f18864e, this.f18865f, this.f18866s, (SQLiteConnection) obj);
        }
    }

    public /* synthetic */ C3343d(String str, String str2, long j11, int i11, long j12, long j13) {
        this.f18862c = str;
        this.f18863d = str2;
        this.f18861b = j11;
        this.f18864e = i11;
        this.f18865f = j12;
        this.f18866s = j13;
    }
}
