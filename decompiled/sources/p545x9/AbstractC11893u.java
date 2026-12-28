package p545x9;

import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import org.tensorflow.lite.AbstractC7963b;
import org.tensorflow.lite.EnumC7962a;

/* JADX INFO: renamed from: x9.u */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11893u {
    /* JADX INFO: renamed from: a */
    public static String m21290a(EnumC7962a enumC7962a) {
        switch (AbstractC7963b.f33824a[enumC7962a.ordinal()]) {
            case 1:
                return "float";
            case 2:
                return "int";
            case 3:
                return "short";
            case 4:
            case 5:
                return "byte";
            case 6:
                return "long";
            case 7:
                return "bool";
            case 8:
                return TextConst.KEY_PARAM_STRING;
            default:
                throw new IllegalArgumentException("DataType error: DataType " + enumC7962a + " is not supported yet");
        }
    }
}
