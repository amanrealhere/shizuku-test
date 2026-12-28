package p609zb;

import ac.C0222h;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p578y9.AbstractC12526mf;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: zb.h */
/* JADX INFO: loaded from: classes.dex */
public final class C13081h implements Iterator {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ Object f48253H;

    /* JADX INFO: renamed from: b */
    public String f48255b;

    /* JADX INFO: renamed from: c */
    public final CharSequence f48256c;

    /* JADX INFO: renamed from: d */
    public final AbstractC12526mf f48257d;

    /* JADX INFO: renamed from: f */
    public int f48259f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ int f48260s;

    /* JADX INFO: renamed from: a */
    public EnumC13074a f48254a = EnumC13074a.NOT_READY;

    /* JADX INFO: renamed from: e */
    public int f48258e = 0;

    public C13081h(C0222h c0222h, CharSequence charSequence, Object obj, int i11) {
        this.f48260s = i11;
        this.f48253H = obj;
        this.f48257d = (AbstractC12526mf) c0222h.f677c;
        this.f48259f = c0222h.f676b;
        this.f48256c = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        String string;
        int length;
        AbstractC12526mf abstractC12526mf;
        EnumC13074a enumC13074a = this.f48254a;
        EnumC13074a enumC13074a2 = EnumC13074a.FAILED;
        AbstractC12580pf.m22118o(enumC13074a != enumC13074a2);
        int iOrdinal = this.f48254a.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 2) {
            this.f48254a = enumC13074a2;
            int i11 = this.f48258e;
            while (true) {
                int length2 = this.f48258e;
                if (length2 != -1) {
                    switch (this.f48260s) {
                        case 0:
                            C13075b c13075b = (C13075b) this.f48253H;
                            CharSequence charSequence = this.f48256c;
                            int length3 = charSequence.length();
                            AbstractC12580pf.m22113j(length2, length3);
                            while (true) {
                                if (length2 >= length3) {
                                    length2 = -1;
                                } else if (!c13075b.mo22046b(charSequence.charAt(length2))) {
                                    length2++;
                                }
                                break;
                            }
                            break;
                        default:
                            String str = (String) this.f48253H;
                            int length4 = str.length();
                            CharSequence charSequence2 = this.f48256c;
                            int length5 = charSequence2.length() - length4;
                            while (true) {
                                if (length2 > length5) {
                                    length2 = -1;
                                    break;
                                } else {
                                    int i12 = 0;
                                    while (true) {
                                        if (i12 >= length4) {
                                            break;
                                        } else if (charSequence2.charAt(i12 + length2) != str.charAt(i12)) {
                                            length2++;
                                        } else {
                                            i12++;
                                        }
                                    }
                                }
                            }
                            break;
                    }
                    CharSequence charSequence3 = this.f48256c;
                    if (length2 == -1) {
                        length2 = charSequence3.length();
                        this.f48258e = -1;
                    } else {
                        switch (this.f48260s) {
                            case 0:
                                length = length2 + 1;
                                break;
                            default:
                                length = ((String) this.f48253H).length() + length2;
                                break;
                        }
                        this.f48258e = length;
                    }
                    int i13 = this.f48258e;
                    if (i13 == i11) {
                        int i14 = i13 + 1;
                        this.f48258e = i14;
                        if (i14 > charSequence3.length()) {
                            this.f48258e = -1;
                        }
                    } else {
                        while (true) {
                            abstractC12526mf = this.f48257d;
                            if (i11 < length2 && abstractC12526mf.mo22046b(charSequence3.charAt(i11))) {
                                i11++;
                            }
                        }
                        while (length2 > i11 && abstractC12526mf.mo22046b(charSequence3.charAt(length2 - 1))) {
                            length2--;
                        }
                        int i15 = this.f48259f;
                        if (i15 == 1) {
                            length2 = charSequence3.length();
                            this.f48258e = -1;
                            while (length2 > i11 && abstractC12526mf.mo22046b(charSequence3.charAt(length2 - 1))) {
                                length2--;
                            }
                        } else {
                            this.f48259f = i15 - 1;
                        }
                        string = charSequence3.subSequence(i11, length2).toString();
                    }
                } else {
                    this.f48254a = EnumC13074a.DONE;
                    string = null;
                }
            }
            this.f48255b = string;
            if (this.f48254a != EnumC13074a.DONE) {
                this.f48254a = EnumC13074a.READY;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f48254a = EnumC13074a.NOT_READY;
        String str = this.f48255b;
        this.f48255b = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
