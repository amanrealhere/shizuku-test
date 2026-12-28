package p580yb;

import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.ParameterTypeConst;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: yb.q */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC12789q {
    private static final /* synthetic */ EnumC12789q[] $VALUES;
    public static final EnumC12789q FILE;
    public static final EnumC12789q URL;

    static {
        EnumC12789q enumC12789q = new EnumC12789q(ParameterTypeConst.TYPE_FILE, 0);
        FILE = enumC12789q;
        EnumC12789q enumC12789q2 = new EnumC12789q(TextConst.ENTITY_TYPE_URL, 1);
        URL = enumC12789q2;
        $VALUES = new EnumC12789q[]{enumC12789q, enumC12789q2};
    }

    public static EnumC12789q valueOf(String str) {
        return (EnumC12789q) Enum.valueOf(EnumC12789q.class, str);
    }

    public static EnumC12789q[] values() {
        return (EnumC12789q[]) $VALUES.clone();
    }
}
