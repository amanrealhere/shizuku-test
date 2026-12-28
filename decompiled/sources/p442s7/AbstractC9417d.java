package p442s7;

/* JADX INFO: renamed from: s7.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9417d {

    /* JADX INFO: renamed from: b */
    public static final boolean[] f38782b = new boolean[256];

    /* JADX INFO: renamed from: a */
    public static final boolean[] f38781a = new boolean[256];

    static {
        char c11 = 0;
        while (true) {
            boolean[] zArr = f38782b;
            if (c11 >= zArr.length) {
                C9416c c9416c = new C9416c();
                c9416c.add("xmpDM:album");
                c9416c.add("xmpDM:altTapeName");
                c9416c.add("xmpDM:altTimecode");
                c9416c.add("xmpDM:artist");
                c9416c.add("xmpDM:cameraAngle");
                c9416c.add("xmpDM:cameraLabel");
                c9416c.add("xmpDM:cameraModel");
                c9416c.add("xmpDM:cameraMove");
                c9416c.add("xmpDM:client");
                c9416c.add("xmpDM:comment");
                c9416c.add("xmpDM:composer");
                c9416c.add("xmpDM:director");
                c9416c.add("xmpDM:directorPhotography");
                c9416c.add("xmpDM:engineer");
                c9416c.add("xmpDM:genre");
                c9416c.add("xmpDM:good");
                c9416c.add("xmpDM:instrument");
                c9416c.add("xmpDM:logComment");
                c9416c.add("xmpDM:projectName");
                c9416c.add("xmpDM:releaseDate");
                c9416c.add("xmpDM:scene");
                c9416c.add("xmpDM:shotDate");
                c9416c.add("xmpDM:shotDay");
                c9416c.add("xmpDM:shotLocation");
                c9416c.add("xmpDM:shotName");
                c9416c.add("xmpDM:shotNumber");
                c9416c.add("xmpDM:shotSize");
                c9416c.add("xmpDM:speakerPlacement");
                c9416c.add("xmpDM:takeNumber");
                c9416c.add("xmpDM:tapeName");
                c9416c.add("xmpDM:trackNumber");
                c9416c.add("xmpDM:videoAlphaMode");
                c9416c.add("xmpDM:videoAlphaPremultipleColor");
                return;
            }
            boolean[] zArr2 = f38781a;
            boolean z9 = true;
            boolean z11 = c11 == ':' || ('A' <= c11 && c11 <= 'Z') || c11 == '_' || (('a' <= c11 && c11 <= 'z') || ((192 <= c11 && c11 <= 214) || ((216 <= c11 && c11 <= 246) || (248 <= c11 && c11 <= 255))));
            zArr2[c11] = z11;
            if (!z11 && c11 != '-' && c11 != '.' && (('0' > c11 || c11 > '9') && c11 != 183)) {
                z9 = false;
            }
            zArr[c11] = z9;
            c11 = (char) (c11 + 1);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m18534a(char c11) {
        return ((c11 > 31 && c11 != 127) || c11 == '\t' || c11 == '\n' || c11 == '\r') ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m18535b(char c11) {
        if ((c11 <= 255 && f38782b[c11]) || m18536c(c11)) {
            return true;
        }
        if (c11 < 768 || c11 > 879) {
            return c11 >= 8255 && c11 <= 8256;
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m18536c(char c11) {
        if (c11 <= 255 && f38781a[c11]) {
            return true;
        }
        if (c11 >= 256 && c11 <= 767) {
            return true;
        }
        if (c11 >= 880 && c11 <= 893) {
            return true;
        }
        if (c11 >= 895 && c11 <= 8191) {
            return true;
        }
        if (c11 >= 8204 && c11 <= 8205) {
            return true;
        }
        if (c11 >= 8304 && c11 <= 8591) {
            return true;
        }
        if (c11 >= 11264 && c11 <= 12271) {
            return true;
        }
        if (c11 >= 12289 && c11 <= 55295) {
            return true;
        }
        if (c11 >= 63744 && c11 <= 64975) {
            return true;
        }
        if (c11 < 65008 || c11 > 65533) {
            return c11 >= 0 && c11 <= 65535;
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m18537d(String str) {
        if (str.length() > 0 && (!m18536c(str.charAt(0)) || str.charAt(0) == ':')) {
            return false;
        }
        for (int i11 = 1; i11 < str.length(); i11++) {
            if (!m18535b(str.charAt(i11)) || str.charAt(i11) == ':') {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static String m18538e(String str) {
        if ("x-default".equals(str)) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer();
        int i11 = 1;
        for (int i12 = 0; i12 < str.length(); i12++) {
            char cCharAt = str.charAt(i12);
            if (cCharAt != ' ') {
                if (cCharAt == '-' || cCharAt == '_') {
                    stringBuffer.append('-');
                    i11++;
                } else if (i11 != 2) {
                    stringBuffer.append(Character.toLowerCase(str.charAt(i12)));
                } else {
                    stringBuffer.append(Character.toUpperCase(str.charAt(i12)));
                }
            }
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: f */
    public static String[] m18539f(String str) {
        int iIndexOf = str.indexOf(61);
        String strSubstring = str.substring(str.charAt(1) == '?' ? 2 : 1, iIndexOf);
        char cCharAt = str.charAt(iIndexOf + 1);
        int i11 = iIndexOf + 2;
        int length = str.length() - 2;
        StringBuffer stringBuffer = new StringBuffer(length - iIndexOf);
        while (i11 < length) {
            stringBuffer.append(str.charAt(i11));
            int i12 = i11 + 1;
            i11 = str.charAt(i12) == cCharAt ? i11 + 2 : i12;
        }
        return new String[]{strSubstring, stringBuffer.toString()};
    }
}
