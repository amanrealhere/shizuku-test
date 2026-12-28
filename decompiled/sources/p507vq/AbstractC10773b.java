package p507vq;

import com.sec.spac.core.domain.model.tuf.TufMetadataRole;

/* JADX INFO: renamed from: vq.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC10773b {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f42962a;

    static {
        int[] iArr = new int[TufMetadataRole.values().length];
        try {
            iArr[TufMetadataRole.SNAPSHOT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[TufMetadataRole.TARGETS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f42962a = iArr;
    }
}
