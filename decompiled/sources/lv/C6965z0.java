package lv;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.lang.reflect.Type;
import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;

/* JADX INFO: renamed from: lv.z0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6965z0 implements Type {

    /* JADX INFO: renamed from: a */
    public final Type[] f30041a;

    /* JADX INFO: renamed from: b */
    public final int f30042b;

    public C6965z0(Type[] types) {
        AbstractC6405j.m14278f(types, "types");
        this.f30041a = types;
        this.f30042b = Arrays.hashCode(types);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6965z0) {
            return Arrays.equals(this.f30041a, ((C6965z0) obj).f30041a);
        }
        return false;
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        return AbstractC7329l.m15671E(this.f30041a, ArcCommonLog.TAG_COMMA, "[", "]", null, 56);
    }

    public final int hashCode() {
        return this.f30042b;
    }

    public final String toString() {
        return getTypeName();
    }
}
