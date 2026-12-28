package androidx.lifecycle;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p039c.AbstractActivityC1250l;
import p039c.C1248j;
import p041c1.C1326k;
import p085d6.InterfaceC3938d;

/* JADX INFO: renamed from: androidx.lifecycle.s0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0562s0 implements InterfaceC3938d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2199a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2200b;

    public /* synthetic */ C0562s0(int i11, Object obj) {
        this.f2199a = i11;
        this.f2200b = obj;
    }

    @Override // p085d6.InterfaceC3938d
    /* JADX INFO: renamed from: a */
    public final Bundle mo1335a() {
        int i11 = this.f2199a;
        Object obj = this.f2200b;
        switch (i11) {
            case 0:
                return SavedStateHandle.m1483a((SavedStateHandle) obj);
            case 1:
                Bundle bundle = new Bundle();
                C1248j c1248j = ((AbstractActivityC1250l) obj).f5206L;
                c1248j.getClass();
                LinkedHashMap linkedHashMap = c1248j.f5195b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(c1248j.f5197d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(c1248j.f5200g));
                return bundle;
            default:
                Map mapM3042d = ((C1326k) obj).m3042d();
                Bundle bundle2 = new Bundle();
                for (Map.Entry entry : ((LinkedHashMap) mapM3042d).entrySet()) {
                    String str = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    bundle2.putParcelableArrayList(str, list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
                }
                return bundle2;
        }
    }
}
