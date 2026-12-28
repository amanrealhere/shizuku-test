package com.samsung.android.app.sdk.deepsky.barcode.result;

import com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action;
import com.samsung.android.settings.external.DynamicActionBar.DynamicActionBarProvider;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0018\u0010\rR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u001c\u0010\r¨\u0006\u001d"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/result/ActionUIResource;", "", "", "title", "body", "bodyTts", "", "Lcom/samsung/android/app/sdk/deepsky/barcode/action/abstraction/Action;", "actions", "snackBarTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", DynamicActionBarProvider.METHOD_GET_DATA, "getBody", "getBodyTts", "Ljava/util/List;", "getActions", "()Ljava/util/List;", "getSnackBarTitle", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class ActionUIResource {
    private final List<Action> actions;
    private final String body;
    private final String bodyTts;
    private final String snackBarTitle;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public ActionUIResource(String title, String body, String bodyTts, List<? extends Action> actions, String snackBarTitle) {
        AbstractC6405j.m14278f(title, "title");
        AbstractC6405j.m14278f(body, "body");
        AbstractC6405j.m14278f(bodyTts, "bodyTts");
        AbstractC6405j.m14278f(actions, "actions");
        AbstractC6405j.m14278f(snackBarTitle, "snackBarTitle");
        this.title = title;
        this.body = body;
        this.bodyTts = bodyTts;
        this.actions = actions;
        this.snackBarTitle = snackBarTitle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionUIResource)) {
            return false;
        }
        ActionUIResource actionUIResource = (ActionUIResource) other;
        return AbstractC6405j.m14274b(this.title, actionUIResource.title) && AbstractC6405j.m14274b(this.body, actionUIResource.body) && AbstractC6405j.m14274b(this.bodyTts, actionUIResource.bodyTts) && AbstractC6405j.m14274b(this.actions, actionUIResource.actions) && AbstractC6405j.m14274b(this.snackBarTitle, actionUIResource.snackBarTitle);
    }

    public final List<Action> getActions() {
        return this.actions;
    }

    public final String getBody() {
        return this.body;
    }

    public final String getBodyTts() {
        return this.bodyTts;
    }

    public final String getSnackBarTitle() {
        return this.snackBarTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.snackBarTitle.hashCode() + AbstractC8471a.m17541b(AbstractC6317a.m14159c(AbstractC6317a.m14159c(this.title.hashCode() * 31, 31, this.body), 31, this.bodyTts), 31, this.actions);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.body;
        String str3 = this.bodyTts;
        List<Action> list = this.actions;
        String str4 = this.snackBarTitle;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("ActionUIResource(title=", str, ", body=", str2, ", bodyTts=");
        sbM17555p.append(str3);
        sbM17555p.append(", actions=");
        sbM17555p.append(list);
        sbM17555p.append(", snackBarTitle=");
        return AbstractC0073a.m167s(sbM17555p, str4, ")");
    }

    public /* synthetic */ ActionUIResource(String str, String str2, String str3, List list, String str4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? "" : str2, (i11 & 4) != 0 ? "" : str3, (i11 & 8) != 0 ? C7339v.f30921a : list, (i11 & 16) != 0 ? "" : str4);
    }
}
