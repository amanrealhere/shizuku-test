package androidx.room;

import androidx.sqlite.p018db.SupportSQLiteDatabase;
import kotlin.jvm.internal.AbstractC6405j;
import p083d4.AbstractC3915v0;
import p186h6.C5325a;

/* JADX INFO: renamed from: androidx.room.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0630c0 extends AbstractC3915v0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RoomConnectionManager f3135b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0630c0(RoomConnectionManager roomConnectionManager, int i11) {
        super(i11);
        this.f3135b = roomConnectionManager;
    }

    @Override // p083d4.AbstractC3915v0
    /* JADX INFO: renamed from: h */
    public final void mo2058h(SupportSQLiteDatabase db2) {
        AbstractC6405j.m14278f(db2, "db");
        this.f3135b.m2051c(new C5325a(db2));
    }

    @Override // p083d4.AbstractC3915v0
    /* JADX INFO: renamed from: i */
    public final void mo2059i(SupportSQLiteDatabase db2, int i11, int i12) {
        AbstractC6405j.m14278f(db2, "db");
        mo2061o(db2, i11, i12);
    }

    @Override // p083d4.AbstractC3915v0
    /* JADX INFO: renamed from: k */
    public final void mo2060k(SupportSQLiteDatabase db2) throws Throwable {
        AbstractC6405j.m14278f(db2, "db");
        C5325a c5325a = new C5325a(db2);
        RoomConnectionManager roomConnectionManager = this.f3135b;
        roomConnectionManager.m2053e(c5325a);
        roomConnectionManager.f3120h = db2;
    }

    @Override // p083d4.AbstractC3915v0
    /* JADX INFO: renamed from: o */
    public final void mo2061o(SupportSQLiteDatabase db2, int i11, int i12) {
        AbstractC6405j.m14278f(db2, "db");
        this.f3135b.m2052d(new C5325a(db2), i11, i12);
    }
}
