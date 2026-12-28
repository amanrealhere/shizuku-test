package p186h6;

import android.database.Cursor;
import androidx.sqlite.p018db.SupportSQLiteDatabase;
import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10184l7;
import tm.C9809a;

/* JADX INFO: renamed from: h6.e */
/* JADX INFO: loaded from: classes.dex */
public final class C5329e extends AbstractC5331g {

    /* JADX INFO: renamed from: H */
    public byte[][] f24708H;

    /* JADX INFO: renamed from: L */
    public Cursor f24709L;

    /* JADX INFO: renamed from: d */
    public int[] f24710d;

    /* JADX INFO: renamed from: e */
    public long[] f24711e;

    /* JADX INFO: renamed from: f */
    public double[] f24712f;

    /* JADX INFO: renamed from: s */
    public String[] f24713s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5329e(SupportSQLiteDatabase db2, String sql) {
        super(db2, sql);
        AbstractC6405j.m14278f(db2, "db");
        AbstractC6405j.m14278f(sql, "sql");
        this.f24710d = new int[0];
        this.f24711e = new long[0];
        this.f24712f = new double[0];
        this.f24713s = new String[0];
        this.f24708H = new byte[0][];
    }

    /* JADX INFO: renamed from: h */
    public static void m12809h(Cursor cursor, int i11) {
        if (i11 < 0 || i11 >= cursor.getColumnCount()) {
            AbstractC10184l7.m19464b(25, "column index out of range");
            throw null;
        }
    }

    @Override // p113e6.InterfaceC4197a
    /* JADX INFO: renamed from: H */
    public final String mo2055H(int i11) {
        m12813a();
        Cursor cursorM12812j = m12812j();
        m12809h(cursorM12812j, i11);
        String string = cursorM12812j.getString(i11);
        AbstractC6405j.m14277e(string, "getString(...)");
        return string;
    }

    @Override // p113e6.InterfaceC4197a
    public final void bindBlob(int i11, byte[] value) {
        AbstractC6405j.m14278f(value, "value");
        m12813a();
        m12810d(4, i11);
        this.f24710d[i11] = 4;
        this.f24708H[i11] = value;
    }

    @Override // p113e6.InterfaceC4197a
    public final void bindDouble(int i11, double d11) {
        m12813a();
        m12810d(2, i11);
        this.f24710d[i11] = 2;
        this.f24712f[i11] = d11;
    }

    @Override // p113e6.InterfaceC4197a
    public final void bindLong(int i11, long j11) {
        m12813a();
        m12810d(1, i11);
        this.f24710d[i11] = 1;
        this.f24711e[i11] = j11;
    }

    @Override // p113e6.InterfaceC4197a
    public final void bindNull(int i11) {
        m12813a();
        m12810d(5, i11);
        this.f24710d[i11] = 5;
    }

    @Override // p186h6.AbstractC5331g, p113e6.InterfaceC4197a
    public final void clearBindings() {
        m12813a();
        this.f24710d = new int[0];
        this.f24711e = new long[0];
        this.f24712f = new double[0];
        this.f24713s = new String[0];
        this.f24708H = new byte[0][];
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (!this.f24717c) {
            clearBindings();
            reset();
        }
        this.f24717c = true;
    }

    /* JADX INFO: renamed from: d */
    public final void m12810d(int i11, int i12) {
        int i13 = i12 + 1;
        int[] iArr = this.f24710d;
        if (iArr.length < i13) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, i13);
            AbstractC6405j.m14277e(iArrCopyOf, "copyOf(...)");
            this.f24710d = iArrCopyOf;
        }
        if (i11 == 1) {
            long[] jArr = this.f24711e;
            if (jArr.length < i13) {
                long[] jArrCopyOf = Arrays.copyOf(jArr, i13);
                AbstractC6405j.m14277e(jArrCopyOf, "copyOf(...)");
                this.f24711e = jArrCopyOf;
                return;
            }
            return;
        }
        if (i11 == 2) {
            double[] dArr = this.f24712f;
            if (dArr.length < i13) {
                double[] dArrCopyOf = Arrays.copyOf(dArr, i13);
                AbstractC6405j.m14277e(dArrCopyOf, "copyOf(...)");
                this.f24712f = dArrCopyOf;
                return;
            }
            return;
        }
        if (i11 == 3) {
            String[] strArr = this.f24713s;
            if (strArr.length < i13) {
                Object[] objArrCopyOf = Arrays.copyOf(strArr, i13);
                AbstractC6405j.m14277e(objArrCopyOf, "copyOf(...)");
                this.f24713s = (String[]) objArrCopyOf;
                return;
            }
            return;
        }
        if (i11 != 4) {
            return;
        }
        byte[][] bArr = this.f24708H;
        if (bArr.length < i13) {
            Object[] objArrCopyOf2 = Arrays.copyOf(bArr, i13);
            AbstractC6405j.m14277e(objArrCopyOf2, "copyOf(...)");
            this.f24708H = (byte[][]) objArrCopyOf2;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m12811e() {
        if (this.f24709L == null) {
            this.f24709L = this.f24715a.query(new C9809a(14, this));
        }
    }

    @Override // p113e6.InterfaceC4197a
    public final byte[] getBlob(int i11) {
        m12813a();
        Cursor cursorM12812j = m12812j();
        m12809h(cursorM12812j, i11);
        byte[] blob = cursorM12812j.getBlob(i11);
        AbstractC6405j.m14277e(blob, "getBlob(...)");
        return blob;
    }

    @Override // p113e6.InterfaceC4197a
    public final int getColumnCount() {
        m12813a();
        m12811e();
        Cursor cursor = this.f24709L;
        if (cursor != null) {
            return cursor.getColumnCount();
        }
        return 0;
    }

    @Override // p113e6.InterfaceC4197a
    public final String getColumnName(int i11) {
        m12813a();
        m12811e();
        Cursor cursor = this.f24709L;
        if (cursor == null) {
            throw new IllegalStateException("Required value was null.");
        }
        m12809h(cursor, i11);
        String columnName = cursor.getColumnName(i11);
        AbstractC6405j.m14277e(columnName, "getColumnName(...)");
        return columnName;
    }

    @Override // p113e6.InterfaceC4197a
    public final long getLong(int i11) {
        m12813a();
        Cursor cursorM12812j = m12812j();
        m12809h(cursorM12812j, i11);
        return cursorM12812j.getLong(i11);
    }

    @Override // p113e6.InterfaceC4197a
    public final boolean isNull(int i11) {
        m12813a();
        Cursor cursorM12812j = m12812j();
        m12809h(cursorM12812j, i11);
        return cursorM12812j.isNull(i11);
    }

    /* JADX INFO: renamed from: j */
    public final Cursor m12812j() {
        Cursor cursor = this.f24709L;
        if (cursor != null) {
            return cursor;
        }
        AbstractC10184l7.m19464b(21, "no row");
        throw null;
    }

    @Override // p186h6.AbstractC5331g, p113e6.InterfaceC4197a
    public final void reset() {
        m12813a();
        Cursor cursor = this.f24709L;
        if (cursor != null) {
            cursor.close();
        }
        this.f24709L = null;
    }

    @Override // p113e6.InterfaceC4197a
    public final boolean step() {
        m12813a();
        m12811e();
        Cursor cursor = this.f24709L;
        if (cursor != null) {
            return cursor.moveToNext();
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // p113e6.InterfaceC4197a
    /* JADX INFO: renamed from: u */
    public final void mo2056u(int i11, String value) {
        AbstractC6405j.m14278f(value, "value");
        m12813a();
        m12810d(3, i11);
        this.f24710d[i11] = 3;
        this.f24713s[i11] = value;
    }
}
