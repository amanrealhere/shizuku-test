package com.samsung.android.spen.pdf;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/spen/pdf/SpenPdfCoreLoadResult;", "", "<init>", "()V", "Success", "NotInstalled", "UpdateRequired", "LoadFailed", "Lcom/samsung/android/spen/pdf/SpenPdfCoreLoadResult$LoadFailed;", "Lcom/samsung/android/spen/pdf/SpenPdfCoreLoadResult$NotInstalled;", "Lcom/samsung/android/spen/pdf/SpenPdfCoreLoadResult$Success;", "Lcom/samsung/android/spen/pdf/SpenPdfCoreLoadResult$UpdateRequired;", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public abstract class SpenPdfCoreLoadResult {

    @Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/spen/pdf/SpenPdfCoreLoadResult$LoadFailed;", "Lcom/samsung/android/spen/pdf/SpenPdfCoreLoadResult;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "getCause", "()Ljava/lang/Throwable;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class LoadFailed extends SpenPdfCoreLoadResult {
        private final Throwable cause;

        public LoadFailed(Throwable th2) {
            super(null);
            this.cause = th2;
        }

        public static /* synthetic */ LoadFailed copy$default(LoadFailed loadFailed, Throwable th2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                th2 = loadFailed.cause;
            }
            return loadFailed.copy(th2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Throwable getCause() {
            return this.cause;
        }

        public final LoadFailed copy(Throwable cause) {
            return new LoadFailed(cause);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LoadFailed) && AbstractC6405j.m14274b(this.cause, ((LoadFailed) other).cause);
        }

        public final Throwable getCause() {
            return this.cause;
        }

        public int hashCode() {
            Throwable th2 = this.cause;
            if (th2 == null) {
                return 0;
            }
            return th2.hashCode();
        }

        public String toString() {
            return "LoadFailed(cause=" + this.cause + ')';
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/spen/pdf/SpenPdfCoreLoadResult$NotInstalled;", "Lcom/samsung/android/spen/pdf/SpenPdfCoreLoadResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class NotInstalled extends SpenPdfCoreLoadResult {
        public static final NotInstalled INSTANCE = new NotInstalled();

        private NotInstalled() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NotInstalled);
        }

        public int hashCode() {
            return -807347765;
        }

        public String toString() {
            return "NotInstalled";
        }
    }

    @Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m14256d2 = {"Lcom/samsung/android/spen/pdf/SpenPdfCoreLoadResult$Success;", "Lcom/samsung/android/spen/pdf/SpenPdfCoreLoadResult;", "spenPdfView", "Lcom/samsung/android/spen/pdf/ISpenPdfView;", "installedVersionCode", "", "installedVersionName", "", "<init>", "(Lcom/samsung/android/spen/pdf/ISpenPdfView;ILjava/lang/String;)V", "getSpenPdfView", "()Lcom/samsung/android/spen/pdf/ISpenPdfView;", "getInstalledVersionCode", "()I", "getInstalledVersionName", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class Success extends SpenPdfCoreLoadResult {
        private final int installedVersionCode;
        private final String installedVersionName;
        private final ISpenPdfView spenPdfView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(ISpenPdfView spenPdfView, int i11, String str) {
            super(null);
            AbstractC6405j.m14278f(spenPdfView, "spenPdfView");
            this.spenPdfView = spenPdfView;
            this.installedVersionCode = i11;
            this.installedVersionName = str;
        }

        public static /* synthetic */ Success copy$default(Success success, ISpenPdfView iSpenPdfView, int i11, String str, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                iSpenPdfView = success.spenPdfView;
            }
            if ((i12 & 2) != 0) {
                i11 = success.installedVersionCode;
            }
            if ((i12 & 4) != 0) {
                str = success.installedVersionName;
            }
            return success.copy(iSpenPdfView, i11, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ISpenPdfView getSpenPdfView() {
            return this.spenPdfView;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getInstalledVersionCode() {
            return this.installedVersionCode;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getInstalledVersionName() {
            return this.installedVersionName;
        }

        public final Success copy(ISpenPdfView spenPdfView, int installedVersionCode, String installedVersionName) {
            AbstractC6405j.m14278f(spenPdfView, "spenPdfView");
            return new Success(spenPdfView, installedVersionCode, installedVersionName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return AbstractC6405j.m14274b(this.spenPdfView, success.spenPdfView) && this.installedVersionCode == success.installedVersionCode && AbstractC6405j.m14274b(this.installedVersionName, success.installedVersionName);
        }

        public final int getInstalledVersionCode() {
            return this.installedVersionCode;
        }

        public final String getInstalledVersionName() {
            return this.installedVersionName;
        }

        public final ISpenPdfView getSpenPdfView() {
            return this.spenPdfView;
        }

        public int hashCode() {
            int iM8485b = AbstractC2834b.m8485b(this.installedVersionCode, this.spenPdfView.hashCode() * 31, 31);
            String str = this.installedVersionName;
            return iM8485b + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("Success(spenPdfView=");
            sb2.append(this.spenPdfView);
            sb2.append(", installedVersionCode=");
            sb2.append(this.installedVersionCode);
            sb2.append(", installedVersionName=");
            return AbstractC8471a.m17550k(sb2, this.installedVersionName, ')');
        }
    }

    @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, m14256d2 = {"Lcom/samsung/android/spen/pdf/SpenPdfCoreLoadResult$UpdateRequired;", "Lcom/samsung/android/spen/pdf/SpenPdfCoreLoadResult;", "installedVersionCode", "", "installedVersionName", "", "requiredVersionCode", "requiredVersionName", "<init>", "(ILjava/lang/String;ILjava/lang/String;)V", "getInstalledVersionCode", "()I", "getInstalledVersionName", "()Ljava/lang/String;", "getRequiredVersionCode", "getRequiredVersionName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class UpdateRequired extends SpenPdfCoreLoadResult {
        private final int installedVersionCode;
        private final String installedVersionName;
        private final int requiredVersionCode;
        private final String requiredVersionName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateRequired(int i11, String str, int i12, String requiredVersionName) {
            super(null);
            AbstractC6405j.m14278f(requiredVersionName, "requiredVersionName");
            this.installedVersionCode = i11;
            this.installedVersionName = str;
            this.requiredVersionCode = i12;
            this.requiredVersionName = requiredVersionName;
        }

        public static /* synthetic */ UpdateRequired copy$default(UpdateRequired updateRequired, int i11, String str, int i12, String str2, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                i11 = updateRequired.installedVersionCode;
            }
            if ((i13 & 2) != 0) {
                str = updateRequired.installedVersionName;
            }
            if ((i13 & 4) != 0) {
                i12 = updateRequired.requiredVersionCode;
            }
            if ((i13 & 8) != 0) {
                str2 = updateRequired.requiredVersionName;
            }
            return updateRequired.copy(i11, str, i12, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getInstalledVersionCode() {
            return this.installedVersionCode;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getInstalledVersionName() {
            return this.installedVersionName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getRequiredVersionCode() {
            return this.requiredVersionCode;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getRequiredVersionName() {
            return this.requiredVersionName;
        }

        public final UpdateRequired copy(int installedVersionCode, String installedVersionName, int requiredVersionCode, String requiredVersionName) {
            AbstractC6405j.m14278f(requiredVersionName, "requiredVersionName");
            return new UpdateRequired(installedVersionCode, installedVersionName, requiredVersionCode, requiredVersionName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateRequired)) {
                return false;
            }
            UpdateRequired updateRequired = (UpdateRequired) other;
            return this.installedVersionCode == updateRequired.installedVersionCode && AbstractC6405j.m14274b(this.installedVersionName, updateRequired.installedVersionName) && this.requiredVersionCode == updateRequired.requiredVersionCode && AbstractC6405j.m14274b(this.requiredVersionName, updateRequired.requiredVersionName);
        }

        public final int getInstalledVersionCode() {
            return this.installedVersionCode;
        }

        public final String getInstalledVersionName() {
            return this.installedVersionName;
        }

        public final int getRequiredVersionCode() {
            return this.requiredVersionCode;
        }

        public final String getRequiredVersionName() {
            return this.requiredVersionName;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.installedVersionCode) * 31;
            String str = this.installedVersionName;
            return this.requiredVersionName.hashCode() + AbstractC2834b.m8485b(this.requiredVersionCode, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("UpdateRequired(installedVersionCode=");
            sb2.append(this.installedVersionCode);
            sb2.append(", installedVersionName=");
            sb2.append(this.installedVersionName);
            sb2.append(", requiredVersionCode=");
            sb2.append(this.requiredVersionCode);
            sb2.append(", requiredVersionName=");
            return AbstractC8471a.m17550k(sb2, this.requiredVersionName, ')');
        }
    }

    public /* synthetic */ SpenPdfCoreLoadResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private SpenPdfCoreLoadResult() {
    }
}
