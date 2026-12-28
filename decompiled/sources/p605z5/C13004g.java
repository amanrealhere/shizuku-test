package p605z5;

import androidx.room.C0629c;
import androidx.sqlite.SQLiteConnection;
import java.util.Iterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.sync.Mutex;
import mu.AbstractC7332o;
import my.C7414b;
import p088d9.C3977g;
import p113e6.InterfaceC4197a;
import p522w9.AbstractC11229oe;
import p566xx.AbstractC12165o;

/* JADX INFO: renamed from: z5.g */
/* JADX INFO: loaded from: classes.dex */
public final class C13004g implements SQLiteConnection, Mutex {

    /* JADX INFO: renamed from: a */
    public final SQLiteConnection f48082a;

    /* JADX INFO: renamed from: b */
    public final Mutex f48083b;

    /* JADX INFO: renamed from: c */
    public CoroutineContext f48084c;

    /* JADX INFO: renamed from: d */
    public Throwable f48085d;

    /* JADX INFO: renamed from: e */
    public final C13003f f48086e;

    public C13004g(SQLiteConnection delegate) {
        C7414b c7414b = new C7414b();
        AbstractC6405j.m14278f(delegate, "delegate");
        this.f48082a = delegate;
        this.f48083b = c7414b;
        this.f48086e = new C13003f(this);
    }

    @Override // kotlinx.coroutines.sync.Mutex
    /* JADX INFO: renamed from: a */
    public final Object mo14314a(Continuation continuation) {
        return this.f48083b.mo14314a(continuation);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        C13003f c13003f = this.f48086e;
        if (c13003f != null) {
            c13003f.m17295m(-1);
        }
        this.f48082a.close();
    }

    @Override // kotlinx.coroutines.sync.Mutex
    /* JADX INFO: renamed from: d */
    public final void mo14315d(Object obj) {
        this.f48083b.mo14315d(null);
    }

    @Override // androidx.sqlite.SQLiteConnection
    /* JADX INFO: renamed from: d0 */
    public final InterfaceC4197a mo2099d0(String sql) {
        AbstractC6405j.m14278f(sql, "sql");
        C13003f c13003f = this.f48086e;
        if (c13003f == null) {
            return this.f48082a.mo2099d0(sql);
        }
        Object objM17290h = c13003f.m17290h(sql);
        AbstractC6405j.m14275c(objM17290h);
        return new C0629c((InterfaceC4197a) objM17290h, 1);
    }

    /* JADX INFO: renamed from: e */
    public final void m22523e(StringBuilder sb2) {
        int i11;
        if (this.f48084c == null && this.f48085d == null) {
            sb2.append("\t\tStatus: Free connection");
            sb2.append('\n');
        } else {
            sb2.append("\t\tStatus: Acquired connection");
            sb2.append('\n');
            CoroutineContext coroutineContext = this.f48084c;
            if (coroutineContext != null) {
                sb2.append("\t\tCoroutine: " + coroutineContext);
                sb2.append('\n');
            }
            Throwable th2 = this.f48085d;
            if (th2 != null) {
                sb2.append("\t\tAcquired:");
                sb2.append('\n');
                Iterator it = AbstractC7332o.m15714C(AbstractC12165o.m21652G(AbstractC11229oe.m20519b(th2)), 1).iterator();
                while (it.hasNext()) {
                    sb2.append("\t\t" + ((String) it.next()));
                    sb2.append('\n');
                }
            }
        }
        if (this.f48086e != null) {
            StringBuilder sb3 = new StringBuilder("\t\tPrepared Statement Cache Size: ");
            C13003f c13003f = this.f48086e;
            synchronized (((C3977g) c13003f.f34533g)) {
                i11 = c13003f.f34529c;
            }
            sb3.append(i11);
            sb2.append(sb3.toString());
            sb2.append('\n');
        }
    }

    @Override // androidx.sqlite.SQLiteConnection
    public final boolean inTransaction() {
        return this.f48082a.inTransaction();
    }

    public final String toString() {
        return this.f48082a.toString();
    }
}
