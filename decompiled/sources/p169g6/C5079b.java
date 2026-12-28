package p169g6;

import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteQuery;
import androidx.room.C0681v0;
import androidx.sqlite.p018db.SupportSQLiteQuery;
import kotlin.jvm.internal.AbstractC6405j;
import p020av.InterfaceC0796l;

/* JADX INFO: renamed from: g6.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5079b implements InterfaceC0796l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SupportSQLiteQuery f23899a;

    @Override // p020av.InterfaceC0796l
    /* JADX INFO: renamed from: f */
    public final Object mo373f(Object obj, Object obj2, Object obj3, Object obj4) {
        SQLiteQuery sQLiteQuery = (SQLiteQuery) obj4;
        AbstractC6405j.m14275c(sQLiteQuery);
        this.f23899a.mo274h(new C0681v0(sQLiteQuery));
        return new SQLiteCursor((SQLiteCursorDriver) obj2, (String) obj3, sQLiteQuery);
    }
}
