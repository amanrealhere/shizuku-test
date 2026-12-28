package p275l2;

import java.text.CharacterIterator;

/* JADX INFO: renamed from: l2.g */
/* JADX INFO: loaded from: classes.dex */
public final class C6530g implements CharacterIterator {

    /* JADX INFO: renamed from: a */
    public final CharSequence f28620a;

    /* JADX INFO: renamed from: b */
    public final int f28621b;

    /* JADX INFO: renamed from: c */
    public int f28622c = 0;

    public C6530g(CharSequence charSequence, int i11) {
        this.f28620a = charSequence;
        this.f28621b = i11;
    }

    @Override // java.text.CharacterIterator
    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public final char current() {
        int i11 = this.f28622c;
        if (i11 == this.f28621b) {
            return (char) 65535;
        }
        return this.f28620a.charAt(i11);
    }

    @Override // java.text.CharacterIterator
    public final char first() {
        this.f28622c = 0;
        return current();
    }

    @Override // java.text.CharacterIterator
    public final int getBeginIndex() {
        return 0;
    }

    @Override // java.text.CharacterIterator
    public final int getEndIndex() {
        return this.f28621b;
    }

    @Override // java.text.CharacterIterator
    public final int getIndex() {
        return this.f28622c;
    }

    @Override // java.text.CharacterIterator
    public final char last() {
        int i11 = this.f28621b;
        if (i11 == 0) {
            this.f28622c = i11;
            return (char) 65535;
        }
        int i12 = i11 - 1;
        this.f28622c = i12;
        return this.f28620a.charAt(i12);
    }

    @Override // java.text.CharacterIterator
    public final char next() {
        int i11 = this.f28622c + 1;
        this.f28622c = i11;
        int i12 = this.f28621b;
        if (i11 < i12) {
            return this.f28620a.charAt(i11);
        }
        this.f28622c = i12;
        return (char) 65535;
    }

    @Override // java.text.CharacterIterator
    public final char previous() {
        int i11 = this.f28622c;
        if (i11 <= 0) {
            return (char) 65535;
        }
        int i12 = i11 - 1;
        this.f28622c = i12;
        return this.f28620a.charAt(i12);
    }

    @Override // java.text.CharacterIterator
    public final char setIndex(int i11) {
        if (i11 > this.f28621b || i11 < 0) {
            throw new IllegalArgumentException("invalid position");
        }
        this.f28622c = i11;
        return current();
    }
}
