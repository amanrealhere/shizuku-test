package p186h6;

import androidx.fragment.app.C0436e0;
import androidx.sqlite.p018db.SupportSQLiteDatabase;
import androidx.sqlite.p018db.SupportSQLiteStatement;
import java.io.IOException;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10184l7;

/* JADX INFO: renamed from: h6.d */
/* JADX INFO: loaded from: classes.dex */
public final class C5328d extends AbstractC5331g {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f24706d = 1;

    /* JADX INFO: renamed from: e */
    public final Object f24707e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5328d(SupportSQLiteDatabase db2, String sql, EnumC5327c enumC5327c) {
        super(db2, sql);
        AbstractC6405j.m14278f(db2, "db");
        AbstractC6405j.m14278f(sql, "sql");
        this.f24707e = enumC5327c;
    }

    @Override // p113e6.InterfaceC4197a
    /* JADX INFO: renamed from: H */
    public final String mo2055H(int i11) {
        switch (this.f24706d) {
            case 0:
                return ((C5329e) this.f24707e).mo2055H(i11);
            case 1:
                m12813a();
                AbstractC10184l7.m19464b(21, "no row");
                throw null;
            default:
                m12813a();
                AbstractC10184l7.m19464b(21, "no row");
                throw null;
        }
    }

    @Override // p113e6.InterfaceC4197a
    public final void bindBlob(int i11, byte[] value) {
        switch (this.f24706d) {
            case 0:
                AbstractC6405j.m14278f(value, "value");
                ((C5329e) this.f24707e).bindBlob(i11, value);
                return;
            case 1:
                AbstractC6405j.m14278f(value, "value");
                m12813a();
                ((SupportSQLiteStatement) this.f24707e).bindBlob(i11, value);
                return;
            default:
                AbstractC6405j.m14278f(value, "value");
                m12813a();
                AbstractC10184l7.m19464b(25, "column index out of range");
                throw null;
        }
    }

    @Override // p113e6.InterfaceC4197a
    public final void bindDouble(int i11, double d11) {
        switch (this.f24706d) {
            case 0:
                ((C5329e) this.f24707e).bindDouble(i11, d11);
                return;
            case 1:
                m12813a();
                ((SupportSQLiteStatement) this.f24707e).bindDouble(i11, d11);
                return;
            default:
                m12813a();
                AbstractC10184l7.m19464b(25, "column index out of range");
                throw null;
        }
    }

    @Override // p113e6.InterfaceC4197a
    public final void bindLong(int i11, long j11) {
        switch (this.f24706d) {
            case 0:
                ((C5329e) this.f24707e).bindLong(i11, j11);
                return;
            case 1:
                m12813a();
                ((SupportSQLiteStatement) this.f24707e).bindLong(i11, j11);
                return;
            default:
                m12813a();
                AbstractC10184l7.m19464b(25, "column index out of range");
                throw null;
        }
    }

    @Override // p113e6.InterfaceC4197a
    public final void bindNull(int i11) {
        switch (this.f24706d) {
            case 0:
                ((C5329e) this.f24707e).bindNull(i11);
                return;
            case 1:
                m12813a();
                ((SupportSQLiteStatement) this.f24707e).bindNull(i11);
                return;
            default:
                m12813a();
                AbstractC10184l7.m19464b(25, "column index out of range");
                throw null;
        }
    }

    @Override // p186h6.AbstractC5331g, p113e6.InterfaceC4197a
    public void clearBindings() {
        switch (this.f24706d) {
            case 0:
                ((C5329e) this.f24707e).clearBindings();
                break;
            case 1:
                m12813a();
                ((SupportSQLiteStatement) this.f24707e).clearBindings();
                break;
            default:
                super.clearBindings();
                break;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        switch (this.f24706d) {
            case 0:
                ((C5329e) this.f24707e).close();
                break;
            case 1:
                ((SupportSQLiteStatement) this.f24707e).close();
                this.f24717c = true;
                break;
            default:
                this.f24717c = true;
                break;
        }
    }

    @Override // p113e6.InterfaceC4197a
    public final byte[] getBlob(int i11) {
        switch (this.f24706d) {
            case 0:
                return ((C5329e) this.f24707e).getBlob(i11);
            case 1:
                m12813a();
                AbstractC10184l7.m19464b(21, "no row");
                throw null;
            default:
                m12813a();
                AbstractC10184l7.m19464b(21, "no row");
                throw null;
        }
    }

    @Override // p113e6.InterfaceC4197a
    public final int getColumnCount() {
        switch (this.f24706d) {
            case 0:
                return ((C5329e) this.f24707e).getColumnCount();
            case 1:
                m12813a();
                return 0;
            default:
                m12813a();
                return 0;
        }
    }

    @Override // p113e6.InterfaceC4197a
    public final String getColumnName(int i11) {
        switch (this.f24706d) {
            case 0:
                return ((C5329e) this.f24707e).getColumnName(i11);
            case 1:
                m12813a();
                AbstractC10184l7.m19464b(21, "no row");
                throw null;
            default:
                m12813a();
                AbstractC10184l7.m19464b(21, "no row");
                throw null;
        }
    }

    @Override // p113e6.InterfaceC4197a
    public final long getLong(int i11) {
        switch (this.f24706d) {
            case 0:
                return ((C5329e) this.f24707e).getLong(i11);
            case 1:
                m12813a();
                AbstractC10184l7.m19464b(21, "no row");
                throw null;
            default:
                m12813a();
                AbstractC10184l7.m19464b(21, "no row");
                throw null;
        }
    }

    @Override // p113e6.InterfaceC4197a
    public final boolean isNull(int i11) {
        switch (this.f24706d) {
            case 0:
                return ((C5329e) this.f24707e).isNull(i11);
            case 1:
                m12813a();
                AbstractC10184l7.m19464b(21, "no row");
                throw null;
            default:
                m12813a();
                AbstractC10184l7.m19464b(21, "no row");
                throw null;
        }
    }

    @Override // p186h6.AbstractC5331g, p113e6.InterfaceC4197a
    public void reset() {
        switch (this.f24706d) {
            case 0:
                ((C5329e) this.f24707e).reset();
                break;
            default:
                super.reset();
                break;
        }
    }

    @Override // p113e6.InterfaceC4197a
    public final boolean step() {
        switch (this.f24706d) {
            case 0:
                C5329e c5329e = (C5329e) this.f24707e;
                boolean zStep = c5329e.step();
                boolean zEqualsIgnoreCase = c5329e.mo2055H(0).equalsIgnoreCase("wal");
                SupportSQLiteDatabase supportSQLiteDatabase = this.f24715a;
                if (zEqualsIgnoreCase) {
                    supportSQLiteDatabase.enableWriteAheadLogging();
                } else {
                    supportSQLiteDatabase.disableWriteAheadLogging();
                }
                return zStep;
            case 1:
                m12813a();
                ((SupportSQLiteStatement) this.f24707e).execute();
                return false;
            default:
                int i11 = AbstractC5330f.f24714a[((EnumC5327c) this.f24707e).ordinal()];
                SupportSQLiteDatabase supportSQLiteDatabase2 = this.f24715a;
                if (i11 == 1) {
                    supportSQLiteDatabase2.setTransactionSuccessful();
                    supportSQLiteDatabase2.endTransaction();
                    return false;
                }
                if (i11 == 2) {
                    supportSQLiteDatabase2.endTransaction();
                    return false;
                }
                if (i11 == 3) {
                    supportSQLiteDatabase2.beginTransaction();
                    return false;
                }
                if (i11 == 4) {
                    supportSQLiteDatabase2.beginTransactionNonExclusive();
                    return false;
                }
                if (i11 != 5) {
                    throw new C0436e0(7);
                }
                supportSQLiteDatabase2.beginTransactionReadOnly();
                return false;
        }
    }

    @Override // p113e6.InterfaceC4197a
    /* JADX INFO: renamed from: u */
    public final void mo2056u(int i11, String value) {
        switch (this.f24706d) {
            case 0:
                AbstractC6405j.m14278f(value, "value");
                ((C5329e) this.f24707e).mo2056u(i11, value);
                return;
            case 1:
                AbstractC6405j.m14278f(value, "value");
                m12813a();
                ((SupportSQLiteStatement) this.f24707e).bindString(i11, value);
                return;
            default:
                AbstractC6405j.m14278f(value, "value");
                m12813a();
                AbstractC10184l7.m19464b(25, "column index out of range");
                throw null;
        }
    }

    @Override // p113e6.InterfaceC4197a
    /* JADX INFO: renamed from: w */
    public boolean mo2057w() {
        switch (this.f24706d) {
            case 0:
                return ((C5329e) this.f24707e).mo2057w();
            default:
                return super.mo2057w();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5328d(SupportSQLiteDatabase db2, String sql, C5329e c5329e) {
        super(db2, sql);
        AbstractC6405j.m14278f(db2, "db");
        AbstractC6405j.m14278f(sql, "sql");
        this.f24707e = c5329e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5328d(SupportSQLiteDatabase db2, String sql) {
        super(db2, sql);
        AbstractC6405j.m14278f(db2, "db");
        AbstractC6405j.m14278f(sql, "sql");
        this.f24707e = db2.compileStatement(sql);
    }
}
