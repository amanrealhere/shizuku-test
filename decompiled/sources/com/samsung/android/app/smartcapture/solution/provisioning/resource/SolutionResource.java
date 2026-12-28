package com.samsung.android.app.smartcapture.solution.provisioning.resource;

import androidx.fragment.app.C0436e0;
import com.samsung.android.app.smartcapture.solution.provisioning.resource.data.ResourceItem;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.samsung.android.app.smartcapture.solution.provisioning.resource.SolutionResource[], still in use, count: 1, list:
  (r0v1 com.samsung.android.app.smartcapture.solution.provisioning.resource.SolutionResource[]) from 0x0020: INVOKE (r0v1 com.samsung.android.app.smartcapture.solution.provisioning.resource.SolutionResource[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010\u0007\u001a\u0004\b\t\u0010\nj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/provisioning/resource/SolutionResource;", "", "Lcom/samsung/android/app/smartcapture/solution/provisioning/resource/SolutionResource$RequestType;", "dataSource", "Lcom/samsung/android/app/smartcapture/solution/provisioning/resource/SolutionResource$RequestType;", "", "modelType", "Ljava/lang/String;", "fileName", "c", "()Ljava/lang/String;", "RequestType", "MULTIMODAL_EMBEDDING_TEXT_RESOURCE", "FAST_SCREEN_CLASSIFICATION_RESOURCE", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SolutionResource {
    MULTIMODAL_EMBEDDING_TEXT_RESOURCE(RequestType.MULTIMODAL_EMBEDDING, 4),
    FAST_SCREEN_CLASSIFICATION_RESOURCE(RequestType.FAST_SCREEN_CLASSIFICATION, 6);

    private static final /* synthetic */ EnumEntries $ENTRIES;
    private final RequestType dataSource;
    private final String fileName;
    private final String modelType;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/provisioning/resource/SolutionResource$RequestType;", "", "SFM", "MULTIMODAL_EMBEDDING", "FAST_SCREEN_CLASSIFICATION", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class RequestType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ RequestType[] $VALUES;
        public static final RequestType FAST_SCREEN_CLASSIFICATION;
        public static final RequestType MULTIMODAL_EMBEDDING;
        public static final RequestType SFM;

        static {
            RequestType requestType = new RequestType("SFM", 0);
            SFM = requestType;
            RequestType requestType2 = new RequestType("MULTIMODAL_EMBEDDING", 1);
            MULTIMODAL_EMBEDDING = requestType2;
            RequestType requestType3 = new RequestType("FAST_SCREEN_CLASSIFICATION", 2);
            FAST_SCREEN_CLASSIFICATION = requestType3;
            RequestType[] requestTypeArr = {requestType, requestType2, requestType3};
            $VALUES = requestTypeArr;
            $ENTRIES = AbstractC11664aa.m20951a(requestTypeArr);
        }

        public static RequestType valueOf(String str) {
            return (RequestType) Enum.valueOf(RequestType.class, str);
        }

        public static RequestType[] values() {
            return (RequestType[]) $VALUES.clone();
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f16925a;

        static {
            int[] iArr = new int[RequestType.values().length];
            try {
                iArr[RequestType.SFM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RequestType.MULTIMODAL_EMBEDDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RequestType.FAST_SCREEN_CLASSIFICATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f16925a = iArr;
        }
    }

    static {
        $ENTRIES = AbstractC11664aa.m20951a(solutionResourceArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SolutionResource(RequestType requestType, int i11) {
        super(str, i);
        String str = (i11 & 2) != 0 ? "" : "text";
        this.dataSource = requestType;
        this.modelType = str;
        this.fileName = "";
    }

    /* JADX INFO: renamed from: b */
    public static EnumEntries m8015b() {
        return $ENTRIES;
    }

    public static SolutionResource valueOf(String str) {
        return (SolutionResource) Enum.valueOf(SolutionResource.class, str);
    }

    public static SolutionResource[] values() {
        return (SolutionResource[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.Map] */
    /* JADX INFO: renamed from: a */
    public final String m8016a() {
        String str;
        int i11 = WhenMappings.f16925a[this.dataSource.ordinal()];
        if (i11 == 1) {
            resourceInfo.f16931a.getClass();
            str = resourceInfo.f16932b.f16928c;
        } else if (i11 == 2) {
            resourceInfo.f16931a.getClass();
            ResourceItem resourceItem = (ResourceItem) resourceInfo.f16933c.get(this.modelType);
            str = resourceItem != null ? resourceItem.f16928c : null;
        } else {
            if (i11 != 3) {
                throw new C0436e0(7);
            }
            resourceInfo.f16931a.getClass();
            str = resourceInfo.f16934d.f16928c;
        }
        return String.valueOf(str);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.Map] */
    /* JADX INFO: renamed from: d */
    public final String m8018d() {
        String str;
        int i11 = WhenMappings.f16925a[this.dataSource.ordinal()];
        if (i11 == 1) {
            resourceInfo.f16931a.getClass();
            str = resourceInfo.f16932b.f16927b;
        } else if (i11 == 2) {
            resourceInfo.f16931a.getClass();
            ResourceItem resourceItem = (ResourceItem) resourceInfo.f16933c.get(this.modelType);
            str = resourceItem != null ? resourceItem.f16927b : null;
        } else {
            if (i11 != 3) {
                throw new C0436e0(7);
            }
            resourceInfo.f16931a.getClass();
            str = resourceInfo.f16934d.f16927b;
        }
        return String.valueOf(str);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.Map] */
    /* JADX INFO: renamed from: e */
    public final String m8019e() {
        String str;
        int i11 = WhenMappings.f16925a[this.dataSource.ordinal()];
        if (i11 == 1) {
            resourceInfo.f16931a.getClass();
            str = resourceInfo.f16932b.f16930e;
        } else if (i11 == 2) {
            resourceInfo.f16931a.getClass();
            ResourceItem resourceItem = (ResourceItem) resourceInfo.f16933c.get(this.modelType);
            str = resourceItem != null ? resourceItem.f16930e : null;
        } else {
            if (i11 != 3) {
                throw new C0436e0(7);
            }
            resourceInfo.f16931a.getClass();
            str = resourceInfo.f16934d.f16930e;
        }
        return String.valueOf(str);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.Map] */
    /* JADX INFO: renamed from: f */
    public final String m8020f() {
        String str;
        int i11 = WhenMappings.f16925a[this.dataSource.ordinal()];
        if (i11 == 1) {
            resourceInfo.f16931a.getClass();
            str = resourceInfo.f16932b.f16929d;
        } else if (i11 == 2) {
            resourceInfo.f16931a.getClass();
            ResourceItem resourceItem = (ResourceItem) resourceInfo.f16933c.get(this.modelType);
            str = resourceItem != null ? resourceItem.f16929d : null;
        } else {
            if (i11 != 3) {
                throw new C0436e0(7);
            }
            resourceInfo.f16931a.getClass();
            str = resourceInfo.f16934d.f16929d;
        }
        return String.valueOf(str);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.Map] */
    /* JADX INFO: renamed from: g */
    public final String m8021g() {
        String str;
        int i11 = WhenMappings.f16925a[this.dataSource.ordinal()];
        if (i11 == 1) {
            resourceInfo.f16931a.getClass();
            str = resourceInfo.f16932b.f16926a;
        } else if (i11 == 2) {
            resourceInfo.f16931a.getClass();
            ResourceItem resourceItem = (ResourceItem) resourceInfo.f16933c.get(this.modelType);
            str = resourceItem != null ? resourceItem.f16926a : null;
        } else {
            if (i11 != 3) {
                throw new C0436e0(7);
            }
            resourceInfo.f16931a.getClass();
            str = resourceInfo.f16934d.f16926a;
        }
        return String.valueOf(str);
    }
}
