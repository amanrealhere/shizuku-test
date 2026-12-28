package androidx.room;

import androidx.sqlite.p018db.SupportSQLiteQuery;
import java.util.Iterator;
import java.util.TreeMap;
import kotlin.jvm.internal.AbstractC6405j;
import p140f6.InterfaceC4622a;

/* JADX INFO: renamed from: androidx.room.w0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0683w0 implements SupportSQLiteQuery, InterfaceC4622a {

    /* JADX INFO: renamed from: L */
    public static final TreeMap f3309L = new TreeMap();

    /* JADX INFO: renamed from: H */
    public int f3310H;

    /* JADX INFO: renamed from: a */
    public final int f3311a;

    /* JADX INFO: renamed from: b */
    public volatile String f3312b;

    /* JADX INFO: renamed from: c */
    public final long[] f3313c;

    /* JADX INFO: renamed from: d */
    public final double[] f3314d;

    /* JADX INFO: renamed from: e */
    public final String[] f3315e;

    /* JADX INFO: renamed from: f */
    public final byte[][] f3316f;

    /* JADX INFO: renamed from: s */
    public final int[] f3317s;

    public C0683w0(int i11) {
        this.f3311a = i11;
        int i12 = i11 + 1;
        this.f3317s = new int[i12];
        this.f3313c = new long[i12];
        this.f3314d = new double[i12];
        this.f3315e = new String[i12];
        this.f3316f = new byte[i12][];
    }

    /* JADX INFO: renamed from: a */
    public final void m2096a() {
        TreeMap treeMap = f3309L;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f3311a), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator it = treeMap.descendingKeySet().iterator();
                AbstractC6405j.m14277e(it, "iterator(...)");
                while (true) {
                    int i11 = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i11;
                }
            }
        }
    }

    @Override // p140f6.InterfaceC4622a
    public final void bindBlob(int i11, byte[] bArr) {
        this.f3317s[i11] = 5;
        this.f3316f[i11] = bArr;
    }

    @Override // p140f6.InterfaceC4622a
    public final void bindDouble(int i11, double d11) {
        this.f3317s[i11] = 3;
        this.f3314d[i11] = d11;
    }

    @Override // p140f6.InterfaceC4622a
    public final void bindLong(int i11, long j11) {
        this.f3317s[i11] = 2;
        this.f3313c[i11] = j11;
    }

    @Override // p140f6.InterfaceC4622a
    public final void bindNull(int i11) {
        this.f3317s[i11] = 1;
    }

    @Override // p140f6.InterfaceC4622a
    public final void bindString(int i11, String str) {
        this.f3317s[i11] = 4;
        this.f3315e[i11] = str;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // androidx.sqlite.p018db.SupportSQLiteQuery
    /* JADX INFO: renamed from: h */
    public final void mo274h(InterfaceC4622a interfaceC4622a) {
        int i11 = this.f3310H;
        if (1 > i11) {
            return;
        }
        int i12 = 1;
        while (true) {
            int i13 = this.f3317s[i12];
            if (i13 == 1) {
                interfaceC4622a.bindNull(i12);
            } else if (i13 == 2) {
                interfaceC4622a.bindLong(i12, this.f3313c[i12]);
            } else if (i13 == 3) {
                interfaceC4622a.bindDouble(i12, this.f3314d[i12]);
            } else if (i13 == 4) {
                String str = this.f3315e[i12];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                interfaceC4622a.bindString(i12, str);
            } else if (i13 == 5) {
                byte[] bArr = this.f3316f[i12];
                if (bArr == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                interfaceC4622a.bindBlob(i12, bArr);
            }
            if (i12 == i11) {
                return;
            } else {
                i12++;
            }
        }
    }

    @Override // androidx.sqlite.p018db.SupportSQLiteQuery
    /* JADX INFO: renamed from: l */
    public final String mo278l() {
        String str = this.f3312b;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.");
    }
}
