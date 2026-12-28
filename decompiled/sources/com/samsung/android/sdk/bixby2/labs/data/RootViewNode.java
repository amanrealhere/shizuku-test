package com.samsung.android.sdk.bixby2.labs.data;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J<\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, m14256d2 = {"Lcom/samsung/android/sdk/bixby2/labs/data/RootViewNode;", "", "rootViewName", "", "viewNodeInfo", "Lcom/samsung/android/sdk/bixby2/labs/data/ViewNodeInfo;", "windowType", "", "error", "Lcom/samsung/android/sdk/bixby2/labs/data/ErrorInfo;", "(Ljava/lang/String;Lcom/samsung/android/sdk/bixby2/labs/data/ViewNodeInfo;Ljava/lang/Integer;Lcom/samsung/android/sdk/bixby2/labs/data/ErrorInfo;)V", "getError", "()Lcom/samsung/android/sdk/bixby2/labs/data/ErrorInfo;", "getRootViewName", "()Ljava/lang/String;", "getViewNodeInfo", "()Lcom/samsung/android/sdk/bixby2/labs/data/ViewNodeInfo;", "getWindowType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Lcom/samsung/android/sdk/bixby2/labs/data/ViewNodeInfo;Ljava/lang/Integer;Lcom/samsung/android/sdk/bixby2/labs/data/ErrorInfo;)Lcom/samsung/android/sdk/bixby2/labs/data/RootViewNode;", "equals", "", "other", "hashCode", "toString", "bixbyappsdk_release"}, m14257k = 1, m14258mv = {1, 9, 0}, m14260xi = 48)
public final /* data */ class RootViewNode {
    private final ErrorInfo error;
    private final String rootViewName;
    private final ViewNodeInfo viewNodeInfo;
    private final Integer windowType;

    public RootViewNode(String rootViewName, ViewNodeInfo viewNodeInfo, Integer num, ErrorInfo errorInfo) {
        AbstractC6405j.m14278f(rootViewName, "rootViewName");
        this.rootViewName = rootViewName;
        this.viewNodeInfo = viewNodeInfo;
        this.windowType = num;
        this.error = errorInfo;
    }

    public static /* synthetic */ RootViewNode copy$default(RootViewNode rootViewNode, String str, ViewNodeInfo viewNodeInfo, Integer num, ErrorInfo errorInfo, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = rootViewNode.rootViewName;
        }
        if ((i11 & 2) != 0) {
            viewNodeInfo = rootViewNode.viewNodeInfo;
        }
        if ((i11 & 4) != 0) {
            num = rootViewNode.windowType;
        }
        if ((i11 & 8) != 0) {
            errorInfo = rootViewNode.error;
        }
        return rootViewNode.copy(str, viewNodeInfo, num, errorInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRootViewName() {
        return this.rootViewName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ViewNodeInfo getViewNodeInfo() {
        return this.viewNodeInfo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getWindowType() {
        return this.windowType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ErrorInfo getError() {
        return this.error;
    }

    public final RootViewNode copy(String rootViewName, ViewNodeInfo viewNodeInfo, Integer windowType, ErrorInfo error) {
        AbstractC6405j.m14278f(rootViewName, "rootViewName");
        return new RootViewNode(rootViewName, viewNodeInfo, windowType, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RootViewNode)) {
            return false;
        }
        RootViewNode rootViewNode = (RootViewNode) other;
        return AbstractC6405j.m14274b(this.rootViewName, rootViewNode.rootViewName) && AbstractC6405j.m14274b(this.viewNodeInfo, rootViewNode.viewNodeInfo) && AbstractC6405j.m14274b(this.windowType, rootViewNode.windowType) && AbstractC6405j.m14274b(this.error, rootViewNode.error);
    }

    public final ErrorInfo getError() {
        return this.error;
    }

    public final String getRootViewName() {
        return this.rootViewName;
    }

    public final ViewNodeInfo getViewNodeInfo() {
        return this.viewNodeInfo;
    }

    public final Integer getWindowType() {
        return this.windowType;
    }

    public int hashCode() {
        int iHashCode = this.rootViewName.hashCode() * 31;
        ViewNodeInfo viewNodeInfo = this.viewNodeInfo;
        int iHashCode2 = (iHashCode + (viewNodeInfo == null ? 0 : viewNodeInfo.hashCode())) * 31;
        Integer num = this.windowType;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        ErrorInfo errorInfo = this.error;
        return iHashCode3 + (errorInfo != null ? errorInfo.hashCode() : 0);
    }

    public String toString() {
        return "RootViewNode(rootViewName=" + this.rootViewName + ", viewNodeInfo=" + this.viewNodeInfo + ", windowType=" + this.windowType + ", error=" + this.error + ')';
    }

    public /* synthetic */ RootViewNode(String str, ViewNodeInfo viewNodeInfo, Integer num, ErrorInfo errorInfo, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? null : viewNodeInfo, (i11 & 4) != 0 ? null : num, (i11 & 8) != 0 ? null : errorInfo);
    }
}
