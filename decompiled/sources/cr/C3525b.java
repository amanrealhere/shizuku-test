package cr;

import bv.InterfaceC1205a;
import java.io.BufferedReader;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.internal.AbstractC6405j;
import p083d4.C3903p0;

/* JADX INFO: renamed from: cr.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C3525b implements Iterator, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19294a;

    /* JADX INFO: renamed from: b */
    public boolean f19295b;

    /* JADX INFO: renamed from: c */
    public Object f19296c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f19297d;

    public /* synthetic */ C3525b(int i11, Object obj) {
        this.f19294a = i11;
        this.f19297d = obj;
    }

    /* JADX INFO: renamed from: a */
    public void m10765a() {
        while (true) {
            try {
                C3524a c3524a = (C3524a) ((C3526c) this.f19297d).f19300a.poll(5000L, TimeUnit.MILLISECONDS);
                this.f19296c = c3524a;
                if (c3524a == null && !((C3526c) this.f19297d).f19301b.get()) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C3526c c3526c = (C3526c) this.f19297d;
                    if (jCurrentTimeMillis - c3526c.f19298H >= 300000) {
                        this.f19296c = new C3524a(null, new TimeoutException("Stream timeout exceeded after 300000ms"), 1);
                        return;
                    }
                    long j11 = jCurrentTimeMillis - c3526c.f19299L;
                    if (j11 >= 60000 && ((C3526c) this.f19297d).f19300a.isEmpty()) {
                        this.f19296c = new C3524a(null, new IllegalStateException("Producer failure detected - no activity for " + j11 + " ms"), 1);
                        return;
                    }
                    if (j11 >= 30000) {
                        ((C3526c) this.f19297d).f19300a.isEmpty();
                    }
                }
                return;
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                this.f19296c = new C3524a(null, null, 3);
                return;
            }
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() throws Throwable {
        switch (this.f19294a) {
            case 0:
                if (!this.f19295b) {
                    m10765a();
                    this.f19295b = true;
                }
                C3524a c3524a = (C3524a) this.f19296c;
                if (c3524a == null) {
                    return false;
                }
                Throwable th2 = c3524a.f19292b;
                if (th2 == null) {
                    return !c3524a.f19293c;
                }
                throw th2;
            default:
                if (((String) this.f19296c) == null && !this.f19295b) {
                    String line = ((BufferedReader) ((C3903p0) this.f19297d).f20477b).readLine();
                    this.f19296c = line;
                    if (line == null) {
                        this.f19295b = true;
                    }
                }
                return ((String) this.f19296c) != null;
        }
    }

    @Override // java.util.Iterator
    public final Object next() throws Throwable {
        switch (this.f19294a) {
            case 0:
                if (!this.f19295b) {
                    m10765a();
                    this.f19295b = true;
                }
                C3524a c3524a = (C3524a) this.f19296c;
                if (c3524a == null) {
                    throw new NoSuchElementException();
                }
                Object obj = c3524a.f19291a;
                Throwable th2 = c3524a.f19292b;
                if (th2 != null) {
                    throw th2;
                }
                if (c3524a.f19293c || obj == null) {
                    throw new NoSuchElementException();
                }
                m10765a();
                return obj;
            default:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                String str = (String) this.f19296c;
                this.f19296c = null;
                AbstractC6405j.m14275c(str);
                return str;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f19294a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
