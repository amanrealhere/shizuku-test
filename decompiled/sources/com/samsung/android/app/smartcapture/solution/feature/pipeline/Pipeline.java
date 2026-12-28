package com.samsung.android.app.smartcapture.solution.feature.pipeline;

import kotlin.Metadata;
import my.AbstractC7421i;
import my.C7420h;
import p004a3.AbstractC0073a;
import p106dy.EnumC4052c;
import p131ey.AbstractC4374e1;
import p131ey.C4371d1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/pipeline/Pipeline;", "", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class Pipeline {

    /* JADX INFO: renamed from: d */
    public static final Companion f16509d = new Companion(0);

    /* JADX INFO: renamed from: a */
    public final C4371d1 f16510a;

    /* JADX INFO: renamed from: b */
    public final C7420h f16511b;

    /* JADX INFO: renamed from: c */
    public long f16512c = 0;

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/pipeline/Pipeline$Companion;", "", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static Pipeline m7849a() {
            C4371d1 c4371d1M11835b = AbstractC4374e1.m11835b(1, 0, EnumC4052c.DROP_OLDEST, 2);
            int i11 = AbstractC7421i.f31053a;
            return new Pipeline(c4371d1M11835b, new C7420h(1));
        }

        private Companion() {
        }
    }

    public Pipeline(C4371d1 c4371d1, C7420h c7420h) {
        this.f16510a = c4371d1;
        this.f16511b = c7420h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Pipeline)) {
            return false;
        }
        Pipeline pipeline = (Pipeline) obj;
        return this.f16510a.equals(pipeline.f16510a) && this.f16511b.equals(pipeline.f16511b) && this.f16512c == pipeline.f16512c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f16512c) + ((this.f16511b.hashCode() + (this.f16510a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        long j11 = this.f16512c;
        StringBuilder sb2 = new StringBuilder("Pipeline(flow=");
        sb2.append(this.f16510a);
        sb2.append(", semaphore=");
        sb2.append(this.f16511b);
        sb2.append(", startAt=");
        return AbstractC0073a.m157i(j11, ")", sb2);
    }
}
