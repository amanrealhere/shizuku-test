package p388q7;

/* JADX INFO: renamed from: q7.l */
/* JADX INFO: loaded from: classes.dex */
public final class C8534l extends C8536n {

    /* JADX INFO: renamed from: g */
    public static final C8534l f36112g = new C8534l(EnumC8535m.FALSE);

    /* JADX INFO: renamed from: h */
    public static final C8534l f36113h = new C8534l(EnumC8535m.TRUE);

    /* JADX INFO: renamed from: i */
    public static final C8534l f36114i = new C8534l(EnumC8535m.NULL);

    /* JADX INFO: renamed from: j */
    public static final C8534l f36115j = new C8534l(EnumC8535m.UNDEFINED);

    /* JADX INFO: renamed from: e */
    public final EnumC8535m f36116e;

    /* JADX INFO: renamed from: f */
    public final int f36117f;

    public C8534l(EnumC8535m enumC8535m) {
        super(EnumC8537o.SIMPLE_VALUE);
        this.f36117f = enumC8535m.m17632a();
        this.f36116e = enumC8535m;
    }

    @Override // p388q7.C8536n, p388q7.AbstractC8527e
    public final boolean equals(Object obj) {
        if (obj instanceof C8534l) {
            C8534l c8534l = (C8534l) obj;
            if (super.equals(obj) && this.f36117f == c8534l.f36117f) {
                return true;
            }
        }
        return false;
    }

    @Override // p388q7.C8536n, p388q7.AbstractC8527e
    public final int hashCode() {
        return Integer.valueOf(this.f36117f).hashCode() ^ super.hashCode();
    }

    @Override // p388q7.C8536n
    public final String toString() {
        return this.f36116e.toString();
    }

    public C8534l(int i11) {
        EnumC8535m enumC8535m;
        super(i11 <= 23 ? EnumC8537o.SIMPLE_VALUE : EnumC8537o.SIMPLE_VALUE_NEXT_BYTE);
        this.f36117f = i11;
        switch (i11 & 31) {
            case 20:
                enumC8535m = EnumC8535m.FALSE;
                break;
            case 21:
                enumC8535m = EnumC8535m.TRUE;
                break;
            case 22:
                enumC8535m = EnumC8535m.NULL;
                break;
            case 23:
                enumC8535m = EnumC8535m.UNDEFINED;
                break;
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
                enumC8535m = EnumC8535m.RESERVED;
                break;
            default:
                enumC8535m = EnumC8535m.UNALLOCATED;
                break;
        }
        this.f36116e = enumC8535m;
    }
}
