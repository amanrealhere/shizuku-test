package p474u9;

import com.google.protobuf.ByteString;
import com.google.protobuf.C2001u7;

/* JADX INFO: renamed from: u9.i5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10149i5 {
    /* JADX INFO: renamed from: a */
    public static String m19392a(ByteString byteString) {
        return m19393b(new C2001u7(7, byteString));
    }

    /* JADX INFO: renamed from: b */
    public static String m19393b(C2001u7 c2001u7) {
        byte bMo3840h;
        StringBuilder sb2 = new StringBuilder(c2001u7.m4670l());
        for (int i11 = 0; i11 < c2001u7.m4670l(); i11++) {
            switch (c2001u7.f8138a) {
                case 7:
                    bMo3840h = ((ByteString) c2001u7.f8139b).mo3840h(i11);
                    break;
                default:
                    bMo3840h = ((byte[]) c2001u7.f8139b)[i11];
                    break;
            }
            if (bMo3840h == 34) {
                sb2.append("\\\"");
            } else if (bMo3840h == 39) {
                sb2.append("\\'");
            } else if (bMo3840h != 92) {
                switch (bMo3840h) {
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
                        if (bMo3840h < 32 || bMo3840h > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((bMo3840h >>> 6) & 3) + 48));
                            sb2.append((char) (((bMo3840h >>> 3) & 7) + 48));
                            sb2.append((char) ((bMo3840h & 7) + 48));
                        } else {
                            sb2.append((char) bMo3840h);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }
}
