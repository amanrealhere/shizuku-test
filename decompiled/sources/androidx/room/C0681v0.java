package androidx.room;

import android.database.sqlite.SQLiteProgram;
import java.io.Closeable;
import kotlin.jvm.internal.AbstractC6405j;
import p140f6.InterfaceC4622a;

/* JADX INFO: renamed from: androidx.room.v0 */
/* JADX INFO: loaded from: classes.dex */
public class C0681v0 implements InterfaceC4622a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3301a = 1;

    /* JADX INFO: renamed from: b */
    public final Closeable f3302b;

    public C0681v0(SQLiteProgram delegate) {
        AbstractC6405j.m14278f(delegate, "delegate");
        this.f3302b = delegate;
    }

    @Override // p140f6.InterfaceC4622a
    public final void bindBlob(int i11, byte[] value) {
        switch (this.f3301a) {
            case 0:
                ((C0683w0) this.f3302b).bindBlob(i11, value);
                break;
            default:
                AbstractC6405j.m14278f(value, "value");
                ((SQLiteProgram) this.f3302b).bindBlob(i11, value);
                break;
        }
    }

    @Override // p140f6.InterfaceC4622a
    public final void bindDouble(int i11, double d11) {
        switch (this.f3301a) {
            case 0:
                ((C0683w0) this.f3302b).bindDouble(i11, d11);
                break;
            default:
                ((SQLiteProgram) this.f3302b).bindDouble(i11, d11);
                break;
        }
    }

    @Override // p140f6.InterfaceC4622a
    public final void bindLong(int i11, long j11) {
        switch (this.f3301a) {
            case 0:
                ((C0683w0) this.f3302b).bindLong(i11, j11);
                break;
            default:
                ((SQLiteProgram) this.f3302b).bindLong(i11, j11);
                break;
        }
    }

    @Override // p140f6.InterfaceC4622a
    public final void bindNull(int i11) {
        switch (this.f3301a) {
            case 0:
                ((C0683w0) this.f3302b).bindNull(i11);
                break;
            default:
                ((SQLiteProgram) this.f3302b).bindNull(i11);
                break;
        }
    }

    @Override // p140f6.InterfaceC4622a
    public final void bindString(int i11, String value) {
        switch (this.f3301a) {
            case 0:
                ((C0683w0) this.f3302b).bindString(i11, value);
                break;
            default:
                AbstractC6405j.m14278f(value, "value");
                ((SQLiteProgram) this.f3302b).bindString(i11, value);
                break;
        }
    }

    @Override // p140f6.InterfaceC4622a
    public void clearBindings() {
        ((SQLiteProgram) this.f3302b).clearBindings();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f3301a) {
            case 0:
                ((C0683w0) this.f3302b).getClass();
                break;
            default:
                ((SQLiteProgram) this.f3302b).close();
                break;
        }
    }

    public C0681v0(C0683w0 c0683w0) {
        this.f3302b = c0683w0;
    }
}
