package com.samsung.android.lvmmanager.p065ai.rdu;

import bo.C1156g;
import com.google.protobuf.AbstractC1752a;
import com.samsung.android.lvmmanager.p065ai.direct.LvmClientInterceptor;
import com.samsung.android.lvmmanager.p065ai.type.ClientInfo;
import com.samsung.android.lvmmanager.utils.DeviceUtils;
import com.samsung.android.lvmmanager.utils.GrpcUtils;
import com.samsung.android.lvmmanager.utils.LogFilter;
import io.grpc.ManagedChannel;
import java.util.Arrays;
import java.util.Map;
import kn.C6376b;
import kn.C6377c;
import kn.C6380f;
import p403qr.AbstractC8618d;
import p403qr.AbstractC8667t0;
import p403qr.C8610b;
import p560xr.AbstractC12084g;
import p560xr.EnumC12082e;
import sr.C9492j;

/* JADX INFO: loaded from: classes.dex */
public class RduTokenRequester {
    private static final String M_DUID = "M_DUID:";
    private static final String TAG = "RduTokenRequester";
    private static Map<String, String> mMetaDataHeader;

    public static RduToken request(String endPoint, ClientInfo clientInfo) {
        try {
            String str = M_DUID + DeviceUtils.getDeviceId();
            LogFilter.m8460i(TAG, str);
            AbstractC8667t0.m17833a();
            ManagedChannel managedChannelM18445O = new C9492j(endPoint).f38986j.m18445O();
            C1156g c1156g = new C1156g(AbstractC8618d.m17696s(managedChannelM18445O, Arrays.asList(LvmClientInterceptor.getRduInterceptor(mMetaDataHeader, clientInfo))), C8610b.f36304h.m17687e(AbstractC12084g.f45995c, EnumC12082e.BLOCKING), 3);
            C6376b c6376bMo3883d = C6377c.f28106f.mo3883d();
            str.getClass();
            c6376bMo3883d.f28104H = str;
            c6376bMo3883d.f28105s |= 1;
            c6376bMo3883d.m4634Z();
            C6377c c6377cMo3894t = c6376bMo3883d.mo3894t();
            if (!c6377cMo3894t.mo3882b()) {
                throw AbstractC1752a.m3854N(c6377cMo3894t);
            }
            C6380f c6380fM2821B = c1156g.m2821B(c6377cMo3894t);
            LogFilter.m8460i(TAG, "RDU Token response create time is ".concat(c6380fM2821B.m14237S()));
            LogFilter.m8460i(TAG, "RDU Token response expired time is ".concat(c6380fM2821B.m14238T()));
            RduToken rduToken = new RduToken(clientInfo.getClientId(), c6380fM2821B.m14236R(), c6380fM2821B.m14239U(), (Long.parseLong(c6380fM2821B.m14237S()) + Long.parseLong(c6380fM2821B.m14238T())) * 1000);
            GrpcUtils.shutDown(managedChannelM18445O);
            return rduToken;
        } catch (Exception e2) {
            LogFilter.m8460i(TAG, e2.getMessage());
            return null;
        }
    }
}
