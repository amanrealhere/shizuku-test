package p169g6;

import androidx.sqlite.p018db.InterfaceC0690a;
import androidx.sqlite.p018db.SupportSQLiteOpenHelper;

/* JADX INFO: renamed from: g6.j */
/* JADX INFO: loaded from: classes.dex */
public final class C5087j implements InterfaceC0690a {
    @Override // androidx.sqlite.p018db.InterfaceC0690a
    public final SupportSQLiteOpenHelper create(SupportSQLiteOpenHelper.Configuration configuration) {
        return new C5086i(configuration.f3327a, configuration.f3328b, configuration.f3329c, configuration.f3330d, configuration.f3331e);
    }
}
