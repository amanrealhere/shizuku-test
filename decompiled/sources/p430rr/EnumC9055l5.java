package p430rr;

import com.samsung.android.sdk.scs.p071ai.downloader.ModelDownloader;

/* JADX INFO: renamed from: rr.l5 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC9055l5 implements InterfaceC9099s0 {
    SUBCHANNEL_SHUTDOWN("subchannel shutdown"),
    CONNECTION_RESET("connection reset"),
    CONNECTION_TIMED_OUT("connection timed out"),
    CONNECTION_ABORTED("connection aborted"),
    SOCKET_ERROR("socket error"),
    UNKNOWN(ModelDownloader.MODEL_FEATURE_UNKNOWN);

    private final String errorTag;

    EnumC9055l5(String str) {
        this.errorTag = str;
    }

    @Override // p430rr.InterfaceC9099s0
    /* JADX INFO: renamed from: a */
    public final String mo18306a() {
        return this.errorTag;
    }
}
