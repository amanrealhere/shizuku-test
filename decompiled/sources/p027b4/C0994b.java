package p027b4;

/* JADX INFO: renamed from: b4.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0994b {

    /* JADX INFO: renamed from: b */
    public static final String f4137b;

    /* JADX INFO: renamed from: c */
    public static final String f4138c;

    /* JADX INFO: renamed from: d */
    public static final C0994b f4139d;

    /* JADX INFO: renamed from: e */
    public static final C0994b f4140e;

    /* JADX INFO: renamed from: a */
    public final boolean f4141a;

    static {
        C0998f c0998f = AbstractC0999g.f4152c;
        f4137b = Character.toString((char) 8206);
        f4138c = Character.toString((char) 8207);
        f4139d = new C0994b(false);
        f4140e = new C0994b(true);
    }

    public C0994b(boolean z9) {
        C0998f c0998f = AbstractC0999g.f4150a;
        this.f4141a = z9;
    }

    /* JADX INFO: renamed from: a */
    public static int m2540a(String str) {
        byte directionality;
        C0993a c0993a = new C0993a(str);
        c0993a.f4135c = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int i14 = c0993a.f4135c;
            if (i14 < c0993a.f4134b && i11 == 0) {
                String str2 = c0993a.f4133a;
                char cCharAt = str2.charAt(i14);
                c0993a.f4136d = cCharAt;
                if (Character.isHighSurrogate(cCharAt)) {
                    int iCodePointAt = Character.codePointAt(str2, c0993a.f4135c);
                    c0993a.f4135c = Character.charCount(iCodePointAt) + c0993a.f4135c;
                    directionality = Character.getDirectionality(iCodePointAt);
                } else {
                    c0993a.f4135c++;
                    char c11 = c0993a.f4136d;
                    directionality = c11 < 1792 ? C0993a.f4132e[c11] : Character.getDirectionality(c11);
                }
                if (directionality != 0) {
                    if (directionality == 1 || directionality == 2) {
                        if (i13 == 0) {
                            return 1;
                        }
                    } else if (directionality != 9) {
                        switch (directionality) {
                            case 14:
                            case 15:
                                i13++;
                                i12 = -1;
                                continue;
                            case 16:
                            case 17:
                                i13++;
                                i12 = 1;
                                continue;
                            case 18:
                                i13--;
                                i12 = 0;
                                continue;
                        }
                    }
                } else if (i13 == 0) {
                    return -1;
                }
                i11 = i13;
            }
        }
        if (i11 != 0) {
            if (i12 == 0) {
                while (c0993a.f4135c > 0) {
                    switch (c0993a.m2539a()) {
                        case 14:
                        case 15:
                            if (i11 == i13) {
                                return -1;
                            }
                            i13--;
                            break;
                        case 16:
                        case 17:
                            if (i11 == i13) {
                                return 1;
                            }
                            i13--;
                            break;
                        case 18:
                            i13++;
                            break;
                        default:
                            break;
                    }
                }
            } else {
                return i12;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static int m2541b(String str) {
        C0993a c0993a = new C0993a(str);
        c0993a.f4135c = c0993a.f4134b;
        int i11 = 0;
        while (true) {
            int i12 = i11;
            while (c0993a.f4135c > 0) {
                byte bM2539a = c0993a.m2539a();
                if (bM2539a == 0) {
                    if (i11 == 0) {
                        return -1;
                    }
                    if (i12 == 0) {
                    }
                } else if (bM2539a == 1 || bM2539a == 2) {
                    if (i11 == 0) {
                        return 1;
                    }
                    if (i12 == 0) {
                    }
                } else if (bM2539a != 9) {
                    switch (bM2539a) {
                        case 14:
                        case 15:
                            if (i12 == i11) {
                                return -1;
                            }
                            i11--;
                            break;
                        case 16:
                        case 17:
                            if (i12 == i11) {
                                return 1;
                            }
                            i11--;
                            break;
                        case 18:
                            i11++;
                            break;
                        default:
                            if (i12 != 0) {
                            }
                            break;
                    }
                } else {
                    continue;
                }
            }
            return 0;
        }
    }
}
