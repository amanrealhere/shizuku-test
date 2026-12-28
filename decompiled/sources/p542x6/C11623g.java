package p542x6;

import android.graphics.Rect;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarDisplayFeature;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p455t6.C9748a;
import p455t6.C9749b;
import p455t6.C9756i;
import p455t6.EnumC9757j;
import p471u6.C10037b;
import p471u6.C10038c;
import p471u6.C10044i;

/* JADX INFO: renamed from: x6.g */
/* JADX INFO: loaded from: classes.dex */
public final class C11623g {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f45000b = 0;

    /* JADX INFO: renamed from: a */
    public final EnumC9757j f45001a;

    public C11623g() {
        EnumC9757j verificationMode = EnumC9757j.QUIET;
        AbstractC6405j.m14278f(verificationMode, "verificationMode");
        this.f45001a = verificationMode;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m20920a(SidecarDisplayFeature sidecarDisplayFeature, SidecarDisplayFeature sidecarDisplayFeature2) {
        if (AbstractC6405j.m14274b(sidecarDisplayFeature, sidecarDisplayFeature2)) {
            return true;
        }
        if (sidecarDisplayFeature == null || sidecarDisplayFeature2 == null || sidecarDisplayFeature.getType() != sidecarDisplayFeature2.getType()) {
            return false;
        }
        return AbstractC6405j.m14274b(sidecarDisplayFeature.getRect(), sidecarDisplayFeature2.getRect());
    }

    /* JADX INFO: renamed from: b */
    public static boolean m20921b(List list, List list2) {
        if (list == list2) {
            return true;
        }
        if (list.size() == list2.size()) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (m20920a((SidecarDisplayFeature) list.get(i11), (SidecarDisplayFeature) list2.get(i11))) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList m20922c(List list, SidecarDeviceState sidecarDeviceState) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C10038c c10038cM20924e = m20924e((SidecarDisplayFeature) it.next(), sidecarDeviceState);
            if (c10038cM20924e != null) {
                arrayList.add(c10038cM20924e);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public final C10044i m20923d(SidecarWindowLayoutInfo sidecarWindowLayoutInfo, SidecarDeviceState sidecarDeviceState) {
        if (sidecarWindowLayoutInfo == null) {
            return new C10044i(C7339v.f30921a);
        }
        SidecarDeviceState sidecarDeviceState2 = new SidecarDeviceState();
        AbstractC11618b.m20915d(sidecarDeviceState2, AbstractC11618b.m20913b(sidecarDeviceState));
        return new C10044i(m20922c(AbstractC11618b.m20914c(sidecarWindowLayoutInfo), sidecarDeviceState2));
    }

    /* JADX INFO: renamed from: e */
    public final C10038c m20924e(SidecarDisplayFeature feature, SidecarDeviceState sidecarDeviceState) {
        C10037b c10037b;
        C10037b c10037b2 = C10037b.f41065f;
        AbstractC6405j.m14278f(feature, "feature");
        SidecarDisplayFeature sidecarDisplayFeature = (SidecarDisplayFeature) new C9756i(feature, this.f45001a, C9748a.f40106a).mo19004c("Type must be either TYPE_FOLD or TYPE_HINGE", C11619c.f44996b).mo19004c("Feature bounds must not be 0", C11620d.f44997b).mo19004c("TYPE_FOLD must have 0 area", C11621e.f44998b).mo19004c("Feature be pinned to either left or top", C11622f.f44999b).mo19003a();
        if (sidecarDisplayFeature == null) {
            return null;
        }
        int type = sidecarDisplayFeature.getType();
        if (type == 1) {
            c10037b = C10037b.f41067h;
        } else {
            if (type != 2) {
                return null;
            }
            c10037b = C10037b.f41068i;
        }
        int iM20913b = AbstractC11618b.m20913b(sidecarDeviceState);
        if (iM20913b == 0 || iM20913b == 1) {
            return null;
        }
        if (iM20913b == 2) {
            c10037b2 = C10037b.f41066g;
        } else if (iM20913b != 3 && iM20913b == 4) {
            return null;
        }
        Rect rect = feature.getRect();
        AbstractC6405j.m14277e(rect, "feature.rect");
        return new C10038c(new C9749b(rect), c10037b, c10037b2);
    }
}
