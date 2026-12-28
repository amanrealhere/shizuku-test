package com.samsung.android.app.smartcapture.solution.model;

import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6417v;
import kotlin.reflect.KClass;
import mu.AbstractC7329l;
import p330ny.C7701f;
import p330ny.InterfaceC7696a;
import p330ny.InterfaceC7702g;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002\u0082\u0001\u0004\u0003\u0004\u0005\u0006¨\u0006\u0007À\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/StructuredData;", "", "Companion", "Lcom/samsung/android/app/smartcapture/solution/model/Event;", "Lcom/samsung/android/app/smartcapture/solution/model/OpenGraphCommunication;", "Lcom/samsung/android/app/smartcapture/solution/model/OpenGraphSocialMedia;", "Lcom/samsung/android/app/smartcapture/solution/model/Reservation;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC7702g
public interface StructuredData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f16730a;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/StructuredData$Companion;", "", "<init>", "()V", "Lny/a;", "Lcom/samsung/android/app/smartcapture/solution/model/StructuredData;", "serializer", "()Lny/a;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Companion f16730a = new Companion();

        private Companion() {
        }

        public final InterfaceC7696a serializer() {
            C6417v c6417v = AbstractC6416u.f28156a;
            C7701f c7701f = new C7701f("com.samsung.android.app.smartcapture.solution.model.StructuredData", c6417v.mo14287b(StructuredData.class), new KClass[]{c6417v.mo14287b(Event.class), c6417v.mo14287b(OpenGraphCommunication.class), c6417v.mo14287b(OpenGraphSocialMedia.class), c6417v.mo14287b(Reservation.class)}, new InterfaceC7696a[]{Event$$serializer.f16676a, OpenGraphCommunication$$serializer.f16706a, OpenGraphSocialMedia$$serializer.f16711a, Reservation$$serializer.f16724a});
            c7701f.f32182b = AbstractC7329l.m15686c(new Annotation[0]);
            return c7701f;
        }
    }
}
