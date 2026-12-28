package com.samsung.android.lvmmanager.p065ai.direct;

import android.content.Context;
import android.content.SharedPreferences;
import bo.C1156g;
import com.google.protobuf.AbstractC1752a;
import com.samsung.android.lvmmanager.p065ai.type.ClientInfo;
import com.samsung.android.lvmmanager.utils.DeviceUtils;
import com.samsung.android.lvmmanager.utils.GrpcUtils;
import com.samsung.android.lvmmanager.utils.LogFilter;
import com.samsung.android.lvmmanager.utils.StringUtil;
import io.grpc.ManagedChannel;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import p243jn.C6156e;
import p243jn.C6157f;
import p243jn.C6160i;
import p403qr.AbstractC8618d;
import p403qr.AbstractC8667t0;
import p403qr.C8610b;
import p403qr.C8660r;
import p430rr.AbstractC9023h1;
import p560xr.AbstractC12084g;
import p560xr.EnumC12082e;
import sr.C9492j;

/* JADX INFO: loaded from: classes.dex */
public class SCSConfiguration implements SCSCommonInterface {
    public static final String CONFIG_SERVER_ENDPOINT_PRD = "scs-config-use2.bixbyllm.com";
    public static final int ENDPOINT_REQUEST_LIMIT_SEC = 10;
    private static final String LVM_PREFERENCE_FILE = "lvm_pref";
    private static final int LVM_SCS_CONSECUTIVE_FAIL_CNT_THR = 1;
    private static final String LVM_SCS_ENDPOINT_NEXT_CALLABLE_TIME_OFFSET_KEY = "LVM_SCS_ENDPOINT_NEXT_CALLABLE_TIME_OFFSET_KEY";
    private static final String LVM_SCS_ENDPOINT_READ_DATA_KEY = "LVM_SCS_ENDPOINT_READ_DATA_KEY";
    private static final String LVM_SCS_ENDPOINT_READ_DATE_KEY = "LVM_SCS_ENDPOINT_READ_DATE_KEY";
    public static final long LVM_SCS_ENDPOINT_READ_EXPIRED_TIME_MS = 86400000;
    private static final int LVM_SCS_ENDPOINT_READ_RETRY_CNT = 5;
    private static final int LVM_SCS_ENDPOINT_READ_RETRY_SLEEP_MS = 1000;
    private static final String SERVER_TARGET_GETTER_ADDRESS_DEFAULT = "scs-config-use2.bixbyllm.com";
    private static final int SERVER_TARGET_GETTER_PORT = 443;
    private static final String TAG = "SCSConfiguration";
    public static Map<String, String> mMetaDataHeader;
    private int mConsecutiveFailCnt;
    private int mConsecutiveFailCntThr;
    private String mDevConfigEndpoint;
    private long mEndPointExpiredTimeOffsetMs;
    private String mServerTarget;
    private String mServerTargetDEV;
    private String mServerTargetGetterAddress;
    private int mServerTargetGetterPort;
    private String mServerTargetSTG;
    private String mStgConfigEndpoint;

    public static class ConfigResponse {
        public String endpoint;
        public long nextCallableTimeOffsetMs;

        public ConfigResponse(String endpoint, long nextCallableTimeOffsetMs) {
            this.endpoint = endpoint;
            this.nextCallableTimeOffsetMs = nextCallableTimeOffsetMs;
        }
    }

    public static class Holder {
        private static final SCSConfiguration INSTANCE = new SCSConfiguration();

        private Holder() {
        }
    }

    public static SCSConfiguration getInstance() {
        return Holder.INSTANCE;
    }

    private String getLastSavedEndpoint(Context context) {
        LogFilter.m8460i(TAG, "@getLastSavedEndpoint");
        String string = context.getSharedPreferences(LVM_PREFERENCE_FILE, 0).getString(LVM_SCS_ENDPOINT_READ_DATA_KEY, null);
        LogFilter.m8460i(TAG, "@getLastSavedEndpoint, last saved edp " + string);
        return string;
    }

    private boolean isOverExpirationTime(long lastTimeMs, long expiredOffsetMs) {
        return lastTimeMs < Calendar.getInstance().getTimeInMillis() - expiredOffsetMs;
    }

    private boolean runFailOver(Context context) {
        LogFilter.m8460i(TAG, "@runFailOver");
        String lastSavedEndpoint = getLastSavedEndpoint(context);
        if (StringUtil.isNullOrEmpty(lastSavedEndpoint)) {
            LogFilter.m8459e(TAG, "@request, endpoint fail-over is failed");
            return false;
        }
        this.mServerTarget = lastSavedEndpoint;
        LogFilter.m8460i(TAG, "@request, endpoint fail-over is successful " + getServerTarget());
        return true;
    }

    private void saveSCSEndpoint(Context context, String endpoint, long nextCallableTimeOffsetMs) {
        LogFilter.m8460i(TAG, "@saveSCSEndpoint, save " + endpoint);
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(LVM_PREFERENCE_FILE, 0).edit();
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        editorEdit.putString(LVM_SCS_ENDPOINT_READ_DATA_KEY, endpoint);
        editorEdit.putLong(LVM_SCS_ENDPOINT_READ_DATE_KEY, timeInMillis);
        editorEdit.putLong(LVM_SCS_ENDPOINT_NEXT_CALLABLE_TIME_OFFSET_KEY, nextCallableTimeOffsetMs);
        editorEdit.apply();
    }

    private void updateDEVEndpoint(final Context context, final ClientInfo clientInfo) {
        LogFilter.m8460i(TAG, "@updateDEVEndpoint");
        if (StringUtil.isNullOrEmpty(this.mDevConfigEndpoint)) {
            LogFilter.m8459e(TAG, "@updateDEVEndpoint, dev endpoint is null or empty");
        } else {
            new Thread(new Runnable() { // from class: com.samsung.android.lvmmanager.ai.direct.SCSConfiguration.2
                @Override // java.lang.Runnable
                public void run() {
                    ConfigResponse configResponseUpdateServerTarget;
                    try {
                        SCSConfiguration sCSConfiguration = SCSConfiguration.this;
                        configResponseUpdateServerTarget = sCSConfiguration.updateServerTarget(context, clientInfo, sCSConfiguration.mDevConfigEndpoint, SCSConfiguration.this.mServerTargetGetterPort);
                    } catch (Exception e2) {
                        LogFilter.m8459e(SCSConfiguration.TAG, "@updateEndpoint.thread : " + e2.getMessage());
                        configResponseUpdateServerTarget = null;
                    }
                    if (configResponseUpdateServerTarget != null) {
                        SCSConfiguration.this.mServerTargetDEV = configResponseUpdateServerTarget.endpoint;
                        LogFilter.m8460i(SCSConfiguration.TAG, "@updateEndpoint.thread, update server target DEV is successful " + SCSConfiguration.this.mServerTargetDEV);
                    }
                }
            }).start();
        }
    }

    private void updateSTGEndpoint(final Context context, final ClientInfo clientInfo) {
        LogFilter.m8460i(TAG, "@updateSTGEndpoint");
        if (StringUtil.isNullOrEmpty(this.mStgConfigEndpoint)) {
            LogFilter.m8459e(TAG, "@updateSTGEndpoint, stg endpoint is null or empty");
        } else {
            new Thread(new Runnable() { // from class: com.samsung.android.lvmmanager.ai.direct.SCSConfiguration.1
                @Override // java.lang.Runnable
                public void run() {
                    ConfigResponse configResponseUpdateServerTarget;
                    try {
                        SCSConfiguration sCSConfiguration = SCSConfiguration.this;
                        configResponseUpdateServerTarget = sCSConfiguration.updateServerTarget(context, clientInfo, sCSConfiguration.mStgConfigEndpoint, SCSConfiguration.this.mServerTargetGetterPort);
                    } catch (Exception e2) {
                        LogFilter.m8459e(SCSConfiguration.TAG, "@updateEndpoint.thread : " + e2.getMessage());
                        configResponseUpdateServerTarget = null;
                    }
                    if (configResponseUpdateServerTarget != null) {
                        SCSConfiguration.this.mServerTargetSTG = configResponseUpdateServerTarget.endpoint;
                        LogFilter.m8460i(SCSConfiguration.TAG, "@updateEndpoint.thread, update server target STG is successful " + SCSConfiguration.this.mServerTargetSTG);
                    }
                }
            }).start();
        }
    }

    public String getDevConfigEndpoint() {
        LogFilter.m8460i(TAG, "@getDevConfigEndpoint, " + this.mDevConfigEndpoint);
        return this.mDevConfigEndpoint;
    }

    public String getDevEndpoint() {
        LogFilter.m8460i(TAG, "@getDevEndpoint, " + this.mServerTargetDEV);
        return this.mServerTargetDEV;
    }

    public String getServerTarget() {
        return this.mServerTarget;
    }

    public String getStgConfigEndpoint() {
        LogFilter.m8460i(TAG, "@getStgConfigEndpoint, " + this.mStgConfigEndpoint);
        return this.mStgConfigEndpoint;
    }

    public String getStgEndpoint() {
        LogFilter.m8460i(TAG, "@getStgEndpoint, " + this.mServerTargetSTG);
        return this.mServerTargetSTG;
    }

    public void increaseFailureCounter() {
        this.mConsecutiveFailCnt++;
        LogFilter.m8460i(TAG, "@increaseFailureCounter, cnt " + this.mConsecutiveFailCnt);
    }

    public boolean isOverFailureCountLimit() {
        StringBuilder sb2 = new StringBuilder("@isOverFailureCountLimit, ");
        sb2.append(this.mConsecutiveFailCnt > this.mConsecutiveFailCntThr);
        LogFilter.m8460i(TAG, sb2.toString());
        return this.mConsecutiveFailCnt > this.mConsecutiveFailCntThr;
    }

    public void resetEndPointSharedPrefs(Context context) {
        LogFilter.m8460i(TAG, "@resetEndPointSharedPrefs, delete endpoint in prefs");
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(LVM_PREFERENCE_FILE, 0).edit();
        editorEdit.remove(LVM_SCS_ENDPOINT_READ_DATA_KEY);
        editorEdit.remove(LVM_SCS_ENDPOINT_READ_DATE_KEY);
        editorEdit.remove(LVM_SCS_ENDPOINT_NEXT_CALLABLE_TIME_OFFSET_KEY);
        editorEdit.apply();
    }

    public void resetFailureCounter() {
        this.mConsecutiveFailCnt = 0;
        LogFilter.m8460i(TAG, "@resetFailureCounter, reset cnt " + this.mConsecutiveFailCnt);
    }

    @Override // com.samsung.android.lvmmanager.p065ai.direct.SCSCommonInterface
    public void setAdditionalMetaDataHeader(Map<String, String> metaDataHeader) {
        mMetaDataHeader = metaDataHeader;
    }

    public void setConfigServer(String address, int port) {
        this.mServerTargetGetterAddress = address;
        this.mServerTargetGetterPort = port;
        LogFilter.m8460i(TAG, "@setConfigServer, " + this.mServerTargetGetterAddress + " " + this.mServerTargetGetterPort);
    }

    public void setConsecutiveFailCntThreshold(int count) {
        this.mConsecutiveFailCntThr = count;
        LogFilter.m8460i(TAG, "@setConsecutiveFailCntThreshold, set to " + count);
    }

    public void setDevConfigEndpoint(String endpoint) {
        LogFilter.m8460i(TAG, "@setDevConfigEndpoint, " + endpoint);
        this.mDevConfigEndpoint = endpoint;
    }

    public void setDevEndpoint(String endpoint) {
        this.mServerTargetDEV = endpoint;
    }

    public void setEndPointExpirationTimeMs(long timeMs) {
        LogFilter.m8460i(TAG, "@setEndPointExpiredTimeMs, set to " + timeMs);
        this.mEndPointExpiredTimeOffsetMs = timeMs;
    }

    public void setNextCallableTimeOffsetMs(Context context, long timeMs) {
        LogFilter.m8460i(TAG, "@setNextCallableTimeOffsetMs, set to " + timeMs);
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(LVM_PREFERENCE_FILE, 0).edit();
        editorEdit.putLong(LVM_SCS_ENDPOINT_NEXT_CALLABLE_TIME_OFFSET_KEY, timeMs);
        editorEdit.apply();
    }

    public void setServerTarget(String serverTarget) {
        this.mServerTarget = serverTarget;
    }

    public void setStgConfigEndpoint(String endpoint) {
        LogFilter.m8460i(TAG, "@setStgConfigEndpoint, " + endpoint);
        this.mStgConfigEndpoint = endpoint;
    }

    public void setStgEndpoint(String endpoint) {
        this.mServerTargetSTG = endpoint;
    }

    public boolean updateEndpoint(Context context, ClientInfo clientInfo) {
        return updateEndpoint(context, clientInfo, false, false);
    }

    public ConfigResponse updateServerTarget(Context context, ClientInfo clientInfo, String serverTargetGetterAddress, int serverTargetGetterPort) throws Exception {
        String str;
        LogFilter.m8460i(TAG, "@updateServerTarget");
        if (StringUtil.isNullOrEmpty(serverTargetGetterAddress)) {
            LogFilter.m8459e(TAG, "@updateServerTarget, edp is null or empty");
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        AbstractC8667t0.m17833a();
        Logger logger = AbstractC9023h1.f37425a;
        try {
            str = serverTargetGetterAddress;
            try {
                ManagedChannel managedChannelM18445O = new C9492j(new URI(null, null, str, serverTargetGetterPort, null, null, null).getAuthority()).f38986j.m18445O();
                LogFilter.m8460i(TAG, "@updateServerTarget, getter address " + str);
                try {
                    Map<String, String> mcc = DeviceUtils.setMcc(context, mMetaDataHeader);
                    mMetaDataHeader = mcc;
                    mMetaDataHeader = DeviceUtils.setNetworkCountryCode(context, mcc);
                    C8610b c8610bM17687e = C8610b.f36304h.m17687e(AbstractC12084g.f45995c, EnumC12082e.BLOCKING);
                    AbstractC8618d abstractC8618dM17696s = AbstractC8618d.m17696s(managedChannelM18445O, Arrays.asList(LvmClientInterceptor.getInterceptor(mMetaDataHeader, clientInfo)));
                    C6156e c6156eMo3883d = C6157f.f27464f.mo3883d();
                    c6156eMo3883d.f27462H = 1;
                    c6156eMo3883d.f27463s = 1 | c6156eMo3883d.f27463s;
                    c6156eMo3883d.m4634Z();
                    C6157f c6157fMo3894t = c6156eMo3883d.mo3894t();
                    if (!c6157fMo3894t.mo3882b()) {
                        throw AbstractC1752a.m3854N(c6157fMo3894t);
                    }
                    C6160i c6160iM2823z = new C1156g(abstractC8618dM17696s, c8610bM17687e.m17686d(C8660r.m17824a(10L, TimeUnit.SECONDS)), 2).m2823z(c6157fMo3894t);
                    LogFilter.m8460i(TAG, "@updateServerTarget, set server target time : " + (System.currentTimeMillis() - jCurrentTimeMillis));
                    if (c6160iM2823z == null) {
                        LogFilter.m8459e(TAG, "@updateServerTarget, endPointResponse is Null");
                        GrpcUtils.shutDown(managedChannelM18445O);
                        return null;
                    }
                    if (c6160iM2823z.m13949R() == null) {
                        LogFilter.m8459e(TAG, "@updateServerTarget, endPointResponse.getResult is Null");
                        GrpcUtils.shutDown(managedChannelM18445O);
                        return null;
                    }
                    c6160iM2823z.m13949R().m13938R();
                    String strM13938R = c6160iM2823z.m13949R().m13938R();
                    LogFilter.m8460i(TAG, "@updateServerTarget, server target is ".concat(strM13938R));
                    long j11 = ((long) c6160iM2823z.f27480f) * 1000;
                    LogFilter.m8460i(TAG, "@updateServerTarget, next callable time(ms) is " + j11);
                    ConfigResponse configResponse = new ConfigResponse(strM13938R, j11);
                    GrpcUtils.shutDown(managedChannelM18445O);
                    return configResponse;
                } catch (Exception e2) {
                    GrpcUtils.shutDown(managedChannelM18445O);
                    throw e2;
                }
            } catch (URISyntaxException e11) {
                e = e11;
                throw new IllegalArgumentException("Invalid host or port: " + str + " " + serverTargetGetterPort, e);
            }
        } catch (URISyntaxException e12) {
            e = e12;
            str = serverTargetGetterAddress;
        }
    }

    private SCSConfiguration() {
        this.mEndPointExpiredTimeOffsetMs = LVM_SCS_ENDPOINT_READ_EXPIRED_TIME_MS;
        this.mConsecutiveFailCntThr = 1;
        this.mConsecutiveFailCnt = 0;
        this.mServerTargetGetterAddress = "scs-config-use2.bixbyllm.com";
        this.mServerTargetGetterPort = SERVER_TARGET_GETTER_PORT;
        this.mServerTarget = "";
        this.mStgConfigEndpoint = "";
        this.mServerTargetSTG = "";
        this.mDevConfigEndpoint = "";
        this.mServerTargetDEV = "";
    }

    public boolean updateEndpoint(Context context, ClientInfo clientInfo, boolean getSTG, boolean getDEV) {
        if (getSTG) {
            updateSTGEndpoint(context, clientInfo);
        }
        if (getDEV) {
            updateDEVEndpoint(context, clientInfo);
        }
        boolean z9 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences(LVM_PREFERENCE_FILE, 0);
        String string = sharedPreferences.getString(LVM_SCS_ENDPOINT_READ_DATA_KEY, null);
        long j11 = sharedPreferences.getLong(LVM_SCS_ENDPOINT_READ_DATE_KEY, 0L);
        long j12 = sharedPreferences.getLong(LVM_SCS_ENDPOINT_NEXT_CALLABLE_TIME_OFFSET_KEY, 0L);
        LogFilter.m8460i(TAG, "@updateEndpoint, edp " + string);
        LogFilter.m8460i(TAG, "@updateEndpoint, last saved time " + j11 + "\n\tcurrent time " + Calendar.getInstance().getTimeInMillis() + "\n\ttime thr " + this.mEndPointExpiredTimeOffsetMs + "\n\tnext callable time " + (j11 + j12) + "\n\tcallable time offset " + j12);
        if (StringUtil.isNullOrEmpty(this.mServerTarget) && !StringUtil.isNullOrEmpty(string)) {
            this.mServerTarget = string;
            LogFilter.m8460i(TAG, "@updateEndpoint, init server target from prefs to " + this.mServerTarget);
        }
        LogFilter.m8460i(TAG, "@updateEndpoint, old v " + isOverExpirationTime(j11, this.mEndPointExpiredTimeOffsetMs));
        LogFilter.m8460i(TAG, "@updateEndpoint, endpoint is null or empty " + StringUtil.isNullOrEmpty(string));
        LogFilter.m8460i(TAG, "@isOverNextCallableTimeMs, is over? " + isOverExpirationTime(j11, j12));
        boolean zRunFailOver = true;
        if (isOverExpirationTime(j11, this.mEndPointExpiredTimeOffsetMs) || StringUtil.isNullOrEmpty(string) || isOverExpirationTime(j11, j12)) {
            for (int i11 = 0; i11 < 5; i11++) {
                try {
                    LogFilter.m8460i(TAG, "@updateEndpoint, try to read from server " + i11 + "/5");
                    ConfigResponse configResponseUpdateServerTarget = updateServerTarget(context, clientInfo, this.mServerTargetGetterAddress, this.mServerTargetGetterPort);
                    if (configResponseUpdateServerTarget != null) {
                        this.mServerTarget = configResponseUpdateServerTarget.endpoint;
                        saveSCSEndpoint(context, getServerTarget(), configResponseUpdateServerTarget.nextCallableTimeOffsetMs);
                        LogFilter.m8460i(TAG, "@updateEndpoint, update server target is successful");
                        z9 = true;
                        break;
                    }
                    LogFilter.m8461w(TAG, "@updateEndpoint, retry " + i11);
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException e2) {
                        LogFilter.m8461w(TAG, e2.getMessage());
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException e12) {
                        throw new RuntimeException(e12);
                    }
                }
            }
            LogFilter.m8460i(TAG, "@updateEndpoint, success? " + z9);
            zRunFailOver = z9;
        } else {
            LogFilter.m8460i(TAG, "@updateEndpoint, not update server target");
        }
        if (!zRunFailOver) {
            zRunFailOver = runFailOver(context);
        }
        LogFilter.m8460i(TAG, "@updateEndpoint, server target is " + getServerTarget());
        return zRunFailOver;
    }
}
