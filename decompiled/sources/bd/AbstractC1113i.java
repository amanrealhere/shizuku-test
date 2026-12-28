package bd;

/* JADX INFO: renamed from: bd.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1113i {

    /* JADX INFO: renamed from: a */
    public static final int f4954a;

    static {
        int i11;
        String property = System.getProperty("java.version");
        try {
            String[] strArrSplit = property.split("[._]", 3);
            i11 = Integer.parseInt(strArrSplit[0]);
            if (i11 == 1 && strArrSplit.length > 1) {
                i11 = Integer.parseInt(strArrSplit[1]);
            }
        } catch (NumberFormatException unused) {
            i11 = -1;
        }
        if (i11 == -1) {
            try {
                StringBuilder sb2 = new StringBuilder();
                for (int i12 = 0; i12 < property.length(); i12++) {
                    char cCharAt = property.charAt(i12);
                    if (!Character.isDigit(cCharAt)) {
                        break;
                    }
                    sb2.append(cCharAt);
                }
                i11 = Integer.parseInt(sb2.toString());
            } catch (NumberFormatException unused2) {
                i11 = -1;
            }
        }
        if (i11 == -1) {
            i11 = 6;
        }
        f4954a = i11;
    }
}
