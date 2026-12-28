package p081d2;

import java.text.BreakIterator;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: d2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C3730c extends AbstractC3726b {

    /* JADX INFO: renamed from: f */
    public static C3730c f19926f;

    /* JADX INFO: renamed from: g */
    public static C3730c f19927g;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f19928d;

    /* JADX INFO: renamed from: e */
    public BreakIterator f19929e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3730c(int i11) {
        super(0);
        this.f19928d = i11;
    }

    /* JADX INFO: renamed from: A */
    public boolean m11036A(int i11) {
        if (i11 <= 0 || !m11037B(i11 - 1)) {
            return false;
        }
        return i11 == m11025p().length() || !m11037B(i11);
    }

    /* JADX INFO: renamed from: B */
    public boolean m11037B(int i11) {
        if (i11 < 0 || i11 >= m11025p().length()) {
            return false;
        }
        return Character.isLetterOrDigit(m11025p().codePointAt(i11));
    }

    @Override // p081d2.AbstractC3726b
    /* JADX INFO: renamed from: j */
    public final int[] mo11019j(int i11) {
        switch (this.f19928d) {
            case 0:
                int length = m11025p().length();
                if (length <= 0 || i11 >= length) {
                    return null;
                }
                if (i11 < 0) {
                    i11 = 0;
                }
                do {
                    BreakIterator breakIterator = this.f19929e;
                    if (breakIterator == null) {
                        AbstractC6405j.m14283k("impl");
                        throw null;
                    }
                    if (breakIterator.isBoundary(i11)) {
                        BreakIterator breakIterator2 = this.f19929e;
                        if (breakIterator2 == null) {
                            AbstractC6405j.m14283k("impl");
                            throw null;
                        }
                        int iFollowing = breakIterator2.following(i11);
                        if (iFollowing == -1) {
                            return null;
                        }
                        return m11024o(i11, iFollowing);
                    }
                    BreakIterator breakIterator3 = this.f19929e;
                    if (breakIterator3 == null) {
                        AbstractC6405j.m14283k("impl");
                        throw null;
                    }
                    i11 = breakIterator3.following(i11);
                } while (i11 != -1);
                return null;
            default:
                if (m11025p().length() <= 0 || i11 >= m11025p().length()) {
                    return null;
                }
                if (i11 < 0) {
                    i11 = 0;
                }
                while (!m11037B(i11) && (!m11037B(i11) || (i11 != 0 && m11037B(i11 - 1)))) {
                    BreakIterator breakIterator4 = this.f19929e;
                    if (breakIterator4 == null) {
                        AbstractC6405j.m14283k("impl");
                        throw null;
                    }
                    i11 = breakIterator4.following(i11);
                    if (i11 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator5 = this.f19929e;
                if (breakIterator5 == null) {
                    AbstractC6405j.m14283k("impl");
                    throw null;
                }
                int iFollowing2 = breakIterator5.following(i11);
                if (iFollowing2 == -1 || !m11036A(iFollowing2)) {
                    return null;
                }
                return m11024o(i11, iFollowing2);
        }
    }

    @Override // p081d2.AbstractC3726b
    /* JADX INFO: renamed from: x */
    public final int[] mo11033x(int i11) {
        switch (this.f19928d) {
            case 0:
                int length = m11025p().length();
                if (length <= 0 || i11 <= 0) {
                    return null;
                }
                if (i11 > length) {
                    i11 = length;
                }
                do {
                    BreakIterator breakIterator = this.f19929e;
                    if (breakIterator == null) {
                        AbstractC6405j.m14283k("impl");
                        throw null;
                    }
                    if (breakIterator.isBoundary(i11)) {
                        BreakIterator breakIterator2 = this.f19929e;
                        if (breakIterator2 == null) {
                            AbstractC6405j.m14283k("impl");
                            throw null;
                        }
                        int iPreceding = breakIterator2.preceding(i11);
                        if (iPreceding == -1) {
                            return null;
                        }
                        return m11024o(iPreceding, i11);
                    }
                    BreakIterator breakIterator3 = this.f19929e;
                    if (breakIterator3 == null) {
                        AbstractC6405j.m14283k("impl");
                        throw null;
                    }
                    i11 = breakIterator3.preceding(i11);
                } while (i11 != -1);
                return null;
            default:
                int length2 = m11025p().length();
                if (length2 <= 0 || i11 <= 0) {
                    return null;
                }
                if (i11 > length2) {
                    i11 = length2;
                }
                while (i11 > 0 && !m11037B(i11 - 1) && !m11036A(i11)) {
                    BreakIterator breakIterator4 = this.f19929e;
                    if (breakIterator4 == null) {
                        AbstractC6405j.m14283k("impl");
                        throw null;
                    }
                    i11 = breakIterator4.preceding(i11);
                    if (i11 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator5 = this.f19929e;
                if (breakIterator5 == null) {
                    AbstractC6405j.m14283k("impl");
                    throw null;
                }
                int iPreceding2 = breakIterator5.preceding(i11);
                if (iPreceding2 == -1 || !m11037B(iPreceding2)) {
                    return null;
                }
                if (iPreceding2 == 0 || !m11037B(iPreceding2 - 1)) {
                    return m11024o(iPreceding2, i11);
                }
                return null;
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m11038z(String str) {
        switch (this.f19928d) {
            case 0:
                this.f19914b = str;
                BreakIterator breakIterator = this.f19929e;
                if (breakIterator != null) {
                    breakIterator.setText(str);
                    return;
                } else {
                    AbstractC6405j.m14283k("impl");
                    throw null;
                }
            default:
                this.f19914b = str;
                BreakIterator breakIterator2 = this.f19929e;
                if (breakIterator2 != null) {
                    breakIterator2.setText(str);
                    return;
                } else {
                    AbstractC6405j.m14283k("impl");
                    throw null;
                }
        }
    }
}
