package com.google.protobuf;

import androidx.fragment.app.C0436e0;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.protobuf.f9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1823f9 {

    /* JADX INFO: renamed from: a */
    public static final EnumC1811e9 f7584a = EnumC1811e9.PUBLIC;

    static {
        String.format("%d.%d.%d%s", 4, 28, 2, "");
        Logger.getLogger(AbstractC1823f9.class.getName());
    }

    /* JADX INFO: renamed from: a */
    public static void m4037a(EnumC1811e9 enumC1811e9, String str) {
        String str2 = System.getenv("TEMORARILY_DISABLE_PROTOBUF_VERSION_CHECK");
        if (str2 == null || !str2.equals("true")) {
            String str3 = System.getenv("TEMORARILY_DISABLE_PROTOBUF_VERSION_CHECK");
            if (str3 == null || !str3.equals("true")) {
                String.format("%d.%d.%d%s", 4, 28, 2, "");
                EnumC1811e9 enumC1811e10 = f7584a;
                if (enumC1811e9 == enumC1811e10) {
                    return;
                }
                throw new C0436e0("Detected mismatched Protobuf Gencode/Runtime domains when loading " + str + ": gencode " + enumC1811e9 + ", runtime " + enumC1811e10 + ". Cross-domain usage of Protobuf is not supported.", 2);
            }
        }
    }
}
