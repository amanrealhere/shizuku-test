package p186h6;

import androidx.sqlite.p018db.SupportSQLiteDatabase;
import p113e6.InterfaceC4197a;
import p474u9.AbstractC10184l7;

/* JADX INFO: renamed from: h6.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5331g implements InterfaceC4197a {

    /* JADX INFO: renamed from: a */
    public final SupportSQLiteDatabase f24715a;

    /* JADX INFO: renamed from: b */
    public final String f24716b;

    /* JADX INFO: renamed from: c */
    public boolean f24717c;

    public AbstractC5331g(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
        this.f24715a = supportSQLiteDatabase;
        this.f24716b = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m12813a() {
        if (this.f24717c) {
            AbstractC10184l7.m19464b(21, "statement is closed");
            throw null;
        }
    }

    @Override // p113e6.InterfaceC4197a
    public void clearBindings() {
        m12813a();
    }

    @Override // p113e6.InterfaceC4197a
    public void reset() {
        m12813a();
    }
}
