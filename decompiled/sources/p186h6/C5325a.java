package p186h6;

import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.p018db.SupportSQLiteDatabase;
import java.io.IOException;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC6405j;
import p113e6.InterfaceC4197a;
import p474u9.AbstractC10184l7;
import p566xx.AbstractC12165o;

/* JADX INFO: renamed from: h6.a */
/* JADX INFO: loaded from: classes.dex */
public final class C5325a implements SQLiteConnection {

    /* JADX INFO: renamed from: a */
    public final SupportSQLiteDatabase f24704a;

    public C5325a(SupportSQLiteDatabase db2) {
        AbstractC6405j.m14278f(db2, "db");
        this.f24704a = db2;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f24704a.close();
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00d3  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.sqlite.SQLiteConnection
    /* JADX INFO: renamed from: d0 */
    public final InterfaceC4197a mo2099d0(String sql) {
        String strSubstring;
        EnumC5327c enumC5327c;
        int i11;
        AbstractC6405j.m14278f(sql, "sql");
        SupportSQLiteDatabase supportSQLiteDatabase = this.f24704a;
        C5326b c5326b = null;
        if (!supportSQLiteDatabase.isOpen()) {
            AbstractC10184l7.m19464b(21, "connection is closed");
            throw null;
        }
        String upperCase = AbstractC12165o.m21669X(sql).toString().toUpperCase(Locale.ROOT);
        AbstractC6405j.m14277e(upperCase, "toUpperCase(...)");
        int length = upperCase.length() - 2;
        int i12 = -1;
        if (length >= 0) {
            int iM21679z = 0;
            loop0: while (iM21679z < length) {
                char cCharAt = upperCase.charAt(iM21679z);
                if (AbstractC6405j.m14279g(cCharAt, 32) > 0) {
                    if (cCharAt != '-') {
                        if (cCharAt == '/') {
                            int iM21679z2 = iM21679z + 1;
                            if (upperCase.charAt(iM21679z2) == '*') {
                                do {
                                    iM21679z2 = AbstractC12165o.m21679z(upperCase, '*', iM21679z2 + 1, 4);
                                    if (iM21679z2 < 0) {
                                        break loop0;
                                    }
                                    i11 = iM21679z2 + 1;
                                    if (i11 >= length) {
                                        break;
                                    }
                                } while (upperCase.charAt(i11) != '/');
                                iM21679z = iM21679z2 + 2;
                            }
                        }
                        i12 = iM21679z;
                        break;
                    }
                    if (upperCase.charAt(iM21679z + 1) != '-') {
                        i12 = iM21679z;
                        break;
                    }
                    iM21679z = AbstractC12165o.m21679z(upperCase, '\n', iM21679z + 2, 4);
                    if (iM21679z < 0) {
                        break;
                    }
                }
                iM21679z++;
            }
        }
        if (i12 < 0 || i12 > upperCase.length()) {
            strSubstring = null;
        } else {
            strSubstring = upperCase.substring(i12, Math.min(i12 + 3, upperCase.length()));
            AbstractC6405j.m14277e(strSubstring, "substring(...)");
        }
        if (strSubstring == null) {
            return new C5328d(supportSQLiteDatabase, sql);
        }
        switch (strSubstring.hashCode()) {
            case 65636:
                if (!strSubstring.equals("BEG")) {
                    enumC5327c = null;
                } else if (!AbstractC12165o.m21672s(upperCase, "EXCLUSIVE", false)) {
                    enumC5327c = !AbstractC12165o.m21672s(upperCase, "IMMEDIATE", false) ? EnumC5327c.BEGIN_DEFERRED : EnumC5327c.BEGIN_IMMEDIATE;
                } else {
                    enumC5327c = EnumC5327c.BEGIN_EXCLUSIVE;
                }
                break;
            case 66913:
                if (!strSubstring.equals("COM")) {
                    enumC5327c = null;
                } else {
                    enumC5327c = EnumC5327c.END;
                }
                break;
            case 68795:
                if (!strSubstring.equals("END")) {
                    enumC5327c = null;
                } else {
                    enumC5327c = EnumC5327c.END;
                }
                break;
            case 81327:
                enumC5327c = (!strSubstring.equals("ROL") || AbstractC12165o.m21672s(upperCase, " TO ", false)) ? null : EnumC5327c.ROLLBACK;
                break;
            default:
                enumC5327c = null;
                break;
        }
        if (enumC5327c != null) {
            return new C5328d(supportSQLiteDatabase, sql, enumC5327c);
        }
        if (strSubstring.equals("PRA")) {
            String lowerCase = upperCase.toLowerCase(Locale.ROOT);
            AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
            if (AbstractC12165o.m21672s(AbstractC12165o.m21664S(lowerCase, "journal_mode", ""), "=", false)) {
                c5326b = C5326b.f24705a;
            }
        }
        if (c5326b != null) {
            return new C5328d(supportSQLiteDatabase, sql, new C5329e(supportSQLiteDatabase, sql));
        }
        int iHashCode = strSubstring.hashCode();
        return (iHashCode == 79487 ? !strSubstring.equals("PRA") : iHashCode == 81978 ? !strSubstring.equals("SEL") : !(iHashCode == 85954 && strSubstring.equals("WIT"))) ? new C5328d(supportSQLiteDatabase, sql) : new C5329e(supportSQLiteDatabase, sql);
    }

    @Override // androidx.sqlite.SQLiteConnection
    public final boolean inTransaction() {
        return this.f24704a.inTransaction();
    }
}
