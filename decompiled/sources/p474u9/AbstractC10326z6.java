package p474u9;

import com.google.protobuf.EnumC1814f0;
import kotlinx.coroutines.channels.Channel;
import p106dy.C4061j;
import p106dy.C4064m;
import p106dy.C4072u;
import p106dy.EnumC4052c;

/* JADX INFO: renamed from: u9.z6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10326z6 {
    /* JADX INFO: renamed from: a */
    public static C4061j m19579a(int i11, int i12, EnumC4052c enumC4052c) {
        if ((i12 & 1) != 0) {
            i11 = 0;
        }
        if ((i12 & 2) != 0) {
            enumC4052c = EnumC4052c.SUSPEND;
        }
        if (i11 == -2) {
            if (enumC4052c != EnumC4052c.SUSPEND) {
                return new C4072u(1, enumC4052c);
            }
            Channel.f28166D0.getClass();
            return new C4061j(C4064m.f20953b);
        }
        if (i11 == -1) {
            if (enumC4052c == EnumC4052c.SUSPEND) {
                return new C4072u(1, EnumC4052c.DROP_OLDEST);
            }
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i11 == 0) {
            return enumC4052c == EnumC4052c.SUSPEND ? new C4061j(0) : new C4072u(1, enumC4052c);
        }
        if (i11 != Integer.MAX_VALUE) {
            return enumC4052c == EnumC4052c.SUSPEND ? new C4061j(i11) : new C4072u(i11, enumC4052c);
        }
        return new C4061j(EnumC1814f0.EDITION_MAX_VALUE);
    }
}
