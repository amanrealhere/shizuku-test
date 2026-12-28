package p192hc;

import androidx.datastore.preferences.protobuf.C0356f;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* JADX INFO: renamed from: hc.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5394a {
    /* JADX INFO: renamed from: a */
    public static String m12912a(C0356f c0356f) {
        StringBuilder sb2 = new StringBuilder(c0356f.size());
        for (int i11 = 0; i11 < c0356f.size(); i11++) {
            byte bMo914e = c0356f.mo914e(i11);
            if (bMo914e == 34) {
                sb2.append("\\\"");
            } else if (bMo914e == 39) {
                sb2.append("\\'");
            } else if (bMo914e != 92) {
                switch (bMo914e) {
                    case 7:
                        sb2.append("\\a");
                        break;
                    case 8:
                        sb2.append("\\b");
                        break;
                    case 9:
                        sb2.append("\\t");
                        break;
                    case 10:
                        sb2.append("\\n");
                        break;
                    case 11:
                        sb2.append("\\v");
                        break;
                    case 12:
                        sb2.append("\\f");
                        break;
                    case 13:
                        sb2.append("\\r");
                        break;
                    default:
                        if (bMo914e < 32 || bMo914e > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((bMo914e >>> 6) & 3) + 48));
                            sb2.append((char) (((bMo914e >>> 3) & 7) + 48));
                            sb2.append((char) ((bMo914e & 7) + 48));
                        } else {
                            sb2.append((char) bMo914e);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static String m12913b(ClassLoader classLoader, Class cls) {
        try {
            Field declaredField = cls.getDeclaredField("path");
            declaredField.setAccessible(true);
            return (String) declaredField.get(classLoader);
        } catch (ClassCastException | IllegalAccessException | NoSuchFieldException unused) {
            String string = classLoader.toString();
            int iLastIndexOf = string.lastIndexOf(91);
            if (iLastIndexOf != -1) {
                string = string.substring(iLastIndexOf + 1);
            }
            int iIndexOf = string.indexOf(93);
            return iIndexOf == -1 ? string : string.substring(0, iIndexOf);
        }
    }

    /* JADX INFO: renamed from: c */
    public static File[] m12914c(String str) {
        int iLastIndexOf;
        ArrayList arrayList = new ArrayList();
        if (str.startsWith("dexPath=")) {
            int iIndexOf = str.indexOf(44);
            str = iIndexOf == -1 ? str.substring(8) : str.substring(8, iIndexOf);
        }
        for (String str2 : str.split(":")) {
            if (str2.startsWith("/data/app/") && (iLastIndexOf = str2.lastIndexOf(".apk")) == str2.length() - 4) {
                int iIndexOf2 = str2.indexOf("-");
                if (iIndexOf2 != -1) {
                    iLastIndexOf = iIndexOf2;
                }
                File file = new File(AbstractC2834b.m8492i("/data/data/", str2.substring(10, iLastIndexOf)));
                if (file.isDirectory() && file.canWrite()) {
                    File file2 = new File(file, "cache");
                    if ((file2.exists() || file2.mkdir()) && file2.isDirectory() && file2.canWrite()) {
                        arrayList.add(file2);
                    }
                }
            }
        }
        return (File[]) arrayList.toArray(new File[arrayList.size()]);
    }
}
