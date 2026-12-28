package com.samsung.android.app.smartcapture.aiassist.music.spotify;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p004a3.AbstractC0073a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/music/spotify/QueryParameters;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class QueryParameters {

    /* JADX INFO: renamed from: a */
    public final String f12096a;

    /* JADX INFO: renamed from: b */
    public final boolean f12097b;

    /* JADX INFO: renamed from: c */
    public final List f12098c;

    /* JADX INFO: renamed from: d */
    public final String f12099d;

    public QueryParameters(String str) {
        List listM15780j = AbstractC7333p.m15780j("working", "focusing");
        this.f12096a = str;
        this.f12097b = true;
        this.f12098c = listM15780j;
        this.f12099d = "living room";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QueryParameters)) {
            return false;
        }
        QueryParameters queryParameters = (QueryParameters) obj;
        return AbstractC6405j.m14274b(this.f12096a, queryParameters.f12096a) && this.f12097b == queryParameters.f12097b && AbstractC6405j.m14274b(this.f12098c, queryParameters.f12098c) && AbstractC6405j.m14274b(this.f12099d, queryParameters.f12099d);
    }

    public final int hashCode() {
        int iM17541b = AbstractC8471a.m17541b(AbstractC0073a.m151c(AbstractC0073a.m151c(this.f12096a.hashCode() * 31, 31, this.f12097b), 31, false), 31, this.f12098c);
        String str = this.f12099d;
        return iM17541b + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "QueryParameters(query=" + this.f12096a + ", isExplicitIntent=" + this.f12097b + ", filterExplicitContent=false, activity=" + this.f12098c + ", location=" + this.f12099d + ")";
    }
}
