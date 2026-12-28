package p448sw;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p036bq.C1192c;
import p511vw.AbstractC10817d;
import p511vw.AbstractC10831k;
import p511vw.AbstractC10839p;
import p511vw.C10815c;
import p511vw.C10819e;
import p511vw.C10843t;
import p511vw.C10846w;
import pw.C8287a;

/* JADX INFO: renamed from: sw.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C9557h extends AbstractC10839p {

    /* JADX INFO: renamed from: Y */
    public static final C9557h f39227Y;

    /* JADX INFO: renamed from: Z */
    public static final C8287a f39228Z = new C8287a(29);

    /* JADX INFO: renamed from: H */
    public int f39229H;

    /* JADX INFO: renamed from: L */
    public List f39230L;

    /* JADX INFO: renamed from: M */
    public int f39231M;

    /* JADX INFO: renamed from: Q */
    public byte f39232Q;

    /* JADX INFO: renamed from: X */
    public int f39233X;

    /* JADX INFO: renamed from: a */
    public final AbstractC10817d f39234a;

    /* JADX INFO: renamed from: b */
    public int f39235b;

    /* JADX INFO: renamed from: c */
    public int f39236c;

    /* JADX INFO: renamed from: d */
    public int f39237d;

    /* JADX INFO: renamed from: e */
    public Object f39238e;

    /* JADX INFO: renamed from: f */
    public EnumC9556g f39239f;

    /* JADX INFO: renamed from: s */
    public List f39240s;

    static {
        C9557h c9557h = new C9557h();
        f39227Y = c9557h;
        c9557h.f39236c = 1;
        c9557h.f39237d = 0;
        c9557h.f39238e = "";
        c9557h.f39239f = EnumC9556g.NONE;
        List list = Collections.EMPTY_LIST;
        c9557h.f39240s = list;
        c9557h.f39230L = list;
    }

    public C9557h() {
        this.f39229H = -1;
        this.f39231M = -1;
        this.f39232Q = (byte) -1;
        this.f39233X = -1;
        this.f39234a = AbstractC10817d.f43128a;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: b */
    public final boolean mo17391b() {
        if (this.f39232Q == 1) {
            return true;
        }
        this.f39232Q = (byte) 1;
        return true;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: c */
    public final int mo17392c() {
        AbstractC10817d c10846w;
        int i11 = this.f39233X;
        if (i11 != -1) {
            return i11;
        }
        int iM2864c = (this.f39235b & 1) == 1 ? C1192c.m2864c(1, this.f39236c) : 0;
        if ((this.f39235b & 2) == 2) {
            iM2864c += C1192c.m2864c(2, this.f39237d);
        }
        if ((this.f39235b & 8) == 8) {
            iM2864c += C1192c.m2863b(3, this.f39239f.mo17401a());
        }
        int iM2865d = 0;
        for (int i12 = 0; i12 < this.f39240s.size(); i12++) {
            iM2865d += C1192c.m2865d(((Integer) this.f39240s.get(i12)).intValue());
        }
        int iM2865d2 = iM2864c + iM2865d;
        if (!this.f39240s.isEmpty()) {
            iM2865d2 = iM2865d2 + 1 + C1192c.m2865d(iM2865d);
        }
        this.f39229H = iM2865d;
        int iM2865d3 = 0;
        for (int i13 = 0; i13 < this.f39230L.size(); i13++) {
            iM2865d3 += C1192c.m2865d(((Integer) this.f39230L.get(i13)).intValue());
        }
        int size = iM2865d2 + iM2865d3;
        if (!this.f39230L.isEmpty()) {
            size = size + 1 + C1192c.m2865d(iM2865d3);
        }
        this.f39231M = iM2865d3;
        if ((this.f39235b & 4) == 4) {
            Object obj = this.f39238e;
            if (obj instanceof String) {
                try {
                    c10846w = new C10846w(((String) obj).getBytes("UTF-8"));
                    this.f39238e = c10846w;
                } catch (UnsupportedEncodingException e2) {
                    throw new RuntimeException("UTF-8 not supported?", e2);
                }
            } else {
                c10846w = (AbstractC10817d) obj;
            }
            size += c10846w.size() + C1192c.m2868h(c10846w.size()) + C1192c.m2870k(6);
        }
        int size2 = this.f39234a.size() + size;
        this.f39233X = size2;
        return size2;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17393d() {
        return C9555f.m18707g();
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: e */
    public final AbstractC10831k mo17394e() {
        C9555f c9555fM18707g = C9555f.m18707g();
        c9555fM18707g.m18709i(this);
        return c9555fM18707g;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: f */
    public final void mo17395f(C1192c c1192c) throws IOException {
        AbstractC10817d c10846w;
        mo17392c();
        if ((this.f39235b & 1) == 1) {
            c1192c.m2887t(1, this.f39236c);
        }
        if ((this.f39235b & 2) == 2) {
            c1192c.m2887t(2, this.f39237d);
        }
        if ((this.f39235b & 8) == 8) {
            c1192c.m2886s(3, this.f39239f.mo17401a());
        }
        if (this.f39240s.size() > 0) {
            c1192c.m2874C(34);
            c1192c.m2874C(this.f39229H);
        }
        for (int i11 = 0; i11 < this.f39240s.size(); i11++) {
            c1192c.m2888u(((Integer) this.f39240s.get(i11)).intValue());
        }
        if (this.f39230L.size() > 0) {
            c1192c.m2874C(42);
            c1192c.m2874C(this.f39231M);
        }
        for (int i12 = 0; i12 < this.f39230L.size(); i12++) {
            c1192c.m2888u(((Integer) this.f39230L.get(i12)).intValue());
        }
        if ((this.f39235b & 4) == 4) {
            Object obj = this.f39238e;
            if (obj instanceof String) {
                try {
                    c10846w = new C10846w(((String) obj).getBytes("UTF-8"));
                    this.f39238e = c10846w;
                } catch (UnsupportedEncodingException e2) {
                    throw new RuntimeException("UTF-8 not supported?", e2);
                }
            } else {
                c10846w = (AbstractC10817d) obj;
            }
            c1192c.m2876E(6, 2);
            c1192c.m2874C(c10846w.size());
            c1192c.m2892y(c10846w);
        }
        c1192c.m2892y(this.f39234a);
    }

    public C9557h(C9555f c9555f) {
        this.f39229H = -1;
        this.f39231M = -1;
        this.f39232Q = (byte) -1;
        this.f39233X = -1;
        this.f39234a = c9555f.f43155a;
    }

    public C9557h(C10819e c10819e) {
        EnumC9556g enumC9556g;
        this.f39229H = -1;
        this.f39231M = -1;
        this.f39232Q = (byte) -1;
        this.f39233X = -1;
        this.f39236c = 1;
        boolean z9 = false;
        this.f39237d = 0;
        this.f39238e = "";
        this.f39239f = EnumC9556g.NONE;
        List list = Collections.EMPTY_LIST;
        this.f39240s = list;
        this.f39230L = list;
        C10815c c10815c = new C10815c();
        C1192c c1192cM2871p = C1192c.m2871p(c10815c, 1);
        int i11 = 0;
        while (!z9) {
            try {
                try {
                    int iM20185n = c10819e.m20185n();
                    if (iM20185n != 0) {
                        if (iM20185n == 8) {
                            this.f39235b |= 1;
                            this.f39236c = c10819e.m20182k();
                        } else if (iM20185n == 16) {
                            this.f39235b |= 2;
                            this.f39237d = c10819e.m20182k();
                        } else if (iM20185n == 24) {
                            int iM20182k = c10819e.m20182k();
                            if (iM20182k == 0) {
                                enumC9556g = EnumC9556g.NONE;
                            } else if (iM20182k != 1) {
                                enumC9556g = iM20182k != 2 ? null : EnumC9556g.DESC_TO_CLASS_ID;
                            } else {
                                enumC9556g = EnumC9556g.INTERNAL_TO_CLASS_ID;
                            }
                            if (enumC9556g == null) {
                                c1192cM2871p.m2874C(iM20185n);
                                c1192cM2871p.m2874C(iM20182k);
                            } else {
                                this.f39235b |= 8;
                                this.f39239f = enumC9556g;
                            }
                        } else if (iM20185n == 32) {
                            if ((i11 & 16) != 16) {
                                this.f39240s = new ArrayList();
                                i11 |= 16;
                            }
                            this.f39240s.add(Integer.valueOf(c10819e.m20182k()));
                        } else if (iM20185n == 34) {
                            int iM20175d = c10819e.m20175d(c10819e.m20182k());
                            if ((i11 & 16) != 16 && c10819e.m20173b() > 0) {
                                this.f39240s = new ArrayList();
                                i11 |= 16;
                            }
                            while (c10819e.m20173b() > 0) {
                                this.f39240s.add(Integer.valueOf(c10819e.m20182k()));
                            }
                            c10819e.m20174c(iM20175d);
                        } else if (iM20185n == 40) {
                            if ((i11 & 32) != 32) {
                                this.f39230L = new ArrayList();
                                i11 |= 32;
                            }
                            this.f39230L.add(Integer.valueOf(c10819e.m20182k()));
                        } else if (iM20185n == 42) {
                            int iM20175d2 = c10819e.m20175d(c10819e.m20182k());
                            if ((i11 & 32) != 32 && c10819e.m20173b() > 0) {
                                this.f39230L = new ArrayList();
                                i11 |= 32;
                            }
                            while (c10819e.m20173b() > 0) {
                                this.f39230L.add(Integer.valueOf(c10819e.m20182k()));
                            }
                            c10819e.m20174c(iM20175d2);
                        } else if (iM20185n != 50) {
                            if (!c10819e.m20188q(iM20185n, c1192cM2871p)) {
                            }
                        } else {
                            C10846w c10846wM20176e = c10819e.m20176e();
                            this.f39235b |= 4;
                            this.f39238e = c10846wM20176e;
                        }
                    }
                    z9 = true;
                } catch (Throwable th2) {
                    if ((i11 & 16) == 16) {
                        this.f39240s = Collections.unmodifiableList(this.f39240s);
                    }
                    if ((i11 & 32) == 32) {
                        this.f39230L = Collections.unmodifiableList(this.f39230L);
                    }
                    try {
                        c1192cM2871p.m2880l();
                    } catch (IOException unused) {
                    } finally {
                        this.f39234a = c10815c.m20154e();
                    }
                    throw th2;
                }
            } catch (C10843t e2) {
                e2.f43168a = this;
                throw e2;
            } catch (IOException e11) {
                C10843t c10843t = new C10843t(e11.getMessage());
                c10843t.f43168a = this;
                throw c10843t;
            }
        }
        if ((i11 & 16) == 16) {
            this.f39240s = Collections.unmodifiableList(this.f39240s);
        }
        if ((i11 & 32) == 32) {
            this.f39230L = Collections.unmodifiableList(this.f39230L);
        }
        try {
            c1192cM2871p.m2880l();
        } catch (IOException unused2) {
        } finally {
            this.f39234a = c10815c.m20154e();
        }
    }
}
