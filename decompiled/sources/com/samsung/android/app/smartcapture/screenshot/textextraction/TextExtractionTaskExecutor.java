package com.samsung.android.app.smartcapture.screenshot.textextraction;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p203hy.C5518c;
import p553xj.C12031a;
import su.AbstractC9534h;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/textextraction/TextExtractionTaskExecutor;", "", "<init>", "()V", "TextExtractionTask", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TextExtractionTaskExecutor {

    /* JADX INFO: renamed from: a */
    public static final TextExtractionTaskExecutor f15175a = new TextExtractionTaskExecutor();

    /* JADX INFO: renamed from: b */
    public static final AtomicReference f15176b = new AtomicReference(null);

    /* JADX INFO: renamed from: c */
    public static final AtomicReference f15177c = new AtomicReference(null);

    /* JADX INFO: renamed from: d */
    public static final C5518c f15178d = AbstractC0878d0.m2361c(AbstractC0899k0.f3948a);

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/textextraction/TextExtractionTaskExecutor$TextExtractionTask;", "", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class TextExtractionTask {

        /* JADX INFO: renamed from: a */
        public final AbstractC9534h f15179a;

        /* JADX INFO: renamed from: b */
        public final Function0 f15180b;

        /* JADX INFO: renamed from: c */
        public final String f15181c;

        /* JADX WARN: Multi-variable type inference failed */
        public TextExtractionTask(Function1 function1, C12031a onRelease) {
            String string = UUID.randomUUID().toString();
            AbstractC6405j.m14277e(string, "toString(...)");
            AbstractC6405j.m14278f(onRelease, "onRelease");
            this.f15179a = (AbstractC9534h) function1;
            this.f15180b = onRelease;
            this.f15181c = string;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TextExtractionTask)) {
                return false;
            }
            TextExtractionTask textExtractionTask = (TextExtractionTask) obj;
            return AbstractC6405j.m14274b(this.f15179a, textExtractionTask.f15179a) && AbstractC6405j.m14274b(this.f15180b, textExtractionTask.f15180b) && AbstractC6405j.m14274b(this.f15181c, textExtractionTask.f15181c);
        }

        public final int hashCode() {
            return this.f15181c.hashCode() + ((this.f15180b.hashCode() + (this.f15179a.hashCode() * 31)) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("TextExtractionTask(execute=");
            sb2.append(this.f15179a);
            sb2.append(", onRelease=");
            sb2.append(this.f15180b);
            sb2.append(", id=");
            return AbstractC0073a.m167s(sb2, this.f15181c, ")");
        }
    }

    private TextExtractionTaskExecutor() {
    }

    /* JADX INFO: renamed from: a */
    public static boolean m7443a(TextExtractionTask textExtractionTask) {
        AtomicReference atomicReference = f15177c;
        if (atomicReference.get() == null) {
            return true;
        }
        String str = textExtractionTask.f15181c;
        TextExtractionTask textExtractionTask2 = (TextExtractionTask) atomicReference.get();
        return AbstractC6405j.m14274b(str, textExtractionTask2 != null ? textExtractionTask2.f15181c : null);
    }
}
