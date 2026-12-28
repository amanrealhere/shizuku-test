package p389q8;

import ca.ExecutorC1614l;
import com.samsung.android.lvmmanager.p065ai.direct.SCSConfiguration;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executors;
import p263kd.C6359a;
import p319n8.EnumC7515c;
import p443s8.InterfaceC9427b;
import p499v8.C10723b;
import p499v8.C10724c;
import p499v8.EnumC10726e;

/* JADX INFO: renamed from: q8.g */
/* JADX INFO: loaded from: classes.dex */
public final class C8546g implements InterfaceC9427b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36139a;

    public /* synthetic */ C8546g(int i11) {
        this.f36139a = i11;
    }

    @Override // p269ku.InterfaceC6439a
    public final Object get() {
        switch (this.f36139a) {
            case 0:
                return new ExecutorC1614l(3, Executors.newSingleThreadExecutor());
            default:
                C6359a c6359a = new C6359a(21);
                HashMap map = new HashMap();
                EnumC7515c enumC7515c = EnumC7515c.DEFAULT;
                Set set = Collections.EMPTY_SET;
                if (set == null) {
                    throw new NullPointerException("Null flags");
                }
                map.put(enumC7515c, new C10724c(30000L, SCSConfiguration.LVM_SCS_ENDPOINT_READ_EXPIRED_TIME_MS, set));
                EnumC7515c enumC7515c2 = EnumC7515c.HIGHEST;
                if (set == null) {
                    throw new NullPointerException("Null flags");
                }
                map.put(enumC7515c2, new C10724c(1000L, SCSConfiguration.LVM_SCS_ENDPOINT_READ_EXPIRED_TIME_MS, set));
                EnumC7515c enumC7515c3 = EnumC7515c.VERY_LOW;
                if (set == null) {
                    throw new NullPointerException("Null flags");
                }
                Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(EnumC10726e.NETWORK_UNMETERED, EnumC10726e.DEVICE_IDLE)));
                if (setUnmodifiableSet == null) {
                    throw new NullPointerException("Null flags");
                }
                map.put(enumC7515c3, new C10724c(SCSConfiguration.LVM_SCS_ENDPOINT_READ_EXPIRED_TIME_MS, SCSConfiguration.LVM_SCS_ENDPOINT_READ_EXPIRED_TIME_MS, setUnmodifiableSet));
                if (map.keySet().size() < EnumC7515c.values().length) {
                    throw new IllegalStateException("Not all priorities have been configured");
                }
                new HashMap();
                return new C10723b(c6359a, map);
        }
    }
}
