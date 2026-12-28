package p578y9;

import p474u9.C10205n6;

/* JADX INFO: renamed from: y9.kd */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12488kd {

    /* JADX INFO: renamed from: a */
    public static C10205n6 f46793a;

    /* JADX INFO: renamed from: a */
    public static C10205n6 m21998a() {
        C10205n6 c10205n6;
        C10205n6 c10205n7 = f46793a;
        if (c10205n7 != null) {
            return c10205n7;
        }
        try {
            c10205n6 = new C10205n6(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null));
        } catch (NoSuchMethodException unused) {
            c10205n6 = new C10205n6((Object) null, (Object) null, (Object) null, (Object) null);
        }
        f46793a = c10205n6;
        return c10205n6;
    }
}
