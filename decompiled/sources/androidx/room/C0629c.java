package androidx.room;

import kotlin.jvm.internal.AbstractC6405j;
import p113e6.InterfaceC4197a;

/* JADX INFO: renamed from: androidx.room.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0629c implements InterfaceC4197a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3133a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4197a f3134b;

    public C0629c(InterfaceC4197a delegate, int i11) {
        this.f3133a = i11;
        switch (i11) {
            case 1:
                this.f3134b = delegate;
                break;
            default:
                AbstractC6405j.m14278f(delegate, "delegate");
                this.f3134b = delegate;
                break;
        }
    }

    @Override // p113e6.InterfaceC4197a
    /* JADX INFO: renamed from: H */
    public final String mo2055H(int i11) {
        switch (this.f3133a) {
            case 0:
                throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
            default:
                return this.f3134b.mo2055H(i11);
        }
    }

    @Override // p113e6.InterfaceC4197a
    public final void bindBlob(int i11, byte[] value) {
        switch (this.f3133a) {
            case 0:
                AbstractC6405j.m14278f(value, "value");
                this.f3134b.bindBlob(i11, value);
                break;
            default:
                AbstractC6405j.m14278f(value, "value");
                this.f3134b.bindBlob(i11, value);
                break;
        }
    }

    @Override // p113e6.InterfaceC4197a
    public final void bindDouble(int i11, double d11) {
        switch (this.f3133a) {
            case 0:
                this.f3134b.bindDouble(i11, d11);
                break;
            default:
                this.f3134b.bindDouble(i11, d11);
                break;
        }
    }

    @Override // p113e6.InterfaceC4197a
    public final void bindLong(int i11, long j11) {
        switch (this.f3133a) {
            case 0:
                this.f3134b.bindLong(i11, j11);
                break;
            default:
                this.f3134b.bindLong(i11, j11);
                break;
        }
    }

    @Override // p113e6.InterfaceC4197a
    public final void bindNull(int i11) {
        switch (this.f3133a) {
            case 0:
                this.f3134b.bindNull(i11);
                break;
            default:
                this.f3134b.bindNull(i11);
                break;
        }
    }

    @Override // p113e6.InterfaceC4197a
    public final void clearBindings() {
        switch (this.f3133a) {
            case 0:
                this.f3134b.clearBindings();
                break;
            default:
                this.f3134b.clearBindings();
                break;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        switch (this.f3133a) {
            case 0:
                throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
            default:
                InterfaceC4197a interfaceC4197a = this.f3134b;
                interfaceC4197a.reset();
                interfaceC4197a.clearBindings();
                return;
        }
    }

    @Override // p113e6.InterfaceC4197a
    public final byte[] getBlob(int i11) {
        switch (this.f3133a) {
            case 0:
                throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
            default:
                return this.f3134b.getBlob(i11);
        }
    }

    @Override // p113e6.InterfaceC4197a
    public final int getColumnCount() {
        switch (this.f3133a) {
            case 0:
                throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
            default:
                return this.f3134b.getColumnCount();
        }
    }

    @Override // p113e6.InterfaceC4197a
    public final String getColumnName(int i11) {
        switch (this.f3133a) {
            case 0:
                throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
            default:
                return this.f3134b.getColumnName(i11);
        }
    }

    @Override // p113e6.InterfaceC4197a
    public final long getLong(int i11) {
        switch (this.f3133a) {
            case 0:
                throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
            default:
                return this.f3134b.getLong(i11);
        }
    }

    @Override // p113e6.InterfaceC4197a
    public final boolean isNull(int i11) {
        switch (this.f3133a) {
            case 0:
                throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
            default:
                return this.f3134b.isNull(i11);
        }
    }

    @Override // p113e6.InterfaceC4197a
    public final void reset() {
        switch (this.f3133a) {
            case 0:
                throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
            default:
                this.f3134b.reset();
                return;
        }
    }

    @Override // p113e6.InterfaceC4197a
    public final boolean step() {
        switch (this.f3133a) {
            case 0:
                throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
            default:
                return this.f3134b.step();
        }
    }

    @Override // p113e6.InterfaceC4197a
    /* JADX INFO: renamed from: u */
    public final void mo2056u(int i11, String value) {
        switch (this.f3133a) {
            case 0:
                AbstractC6405j.m14278f(value, "value");
                this.f3134b.mo2056u(i11, value);
                break;
            default:
                AbstractC6405j.m14278f(value, "value");
                this.f3134b.mo2056u(i11, value);
                break;
        }
    }

    @Override // p113e6.InterfaceC4197a
    /* JADX INFO: renamed from: w */
    public final boolean mo2057w() {
        switch (this.f3133a) {
            case 0:
                break;
        }
        return this.f3134b.mo2057w();
    }
}
