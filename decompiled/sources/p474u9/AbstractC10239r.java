package p474u9;

import aw.EnumC0825h1;
import aw.EnumC0828i1;
import aw.EnumC0831j1;
import bw.C1213c;
import bw.C1214d;
import bw.C1217g;
import bw.C1218h;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6407l;
import mu.AbstractC7333p;
import p004a3.AbstractC0073a;
import rw.AbstractC9242d;
import rw.C9241c;

/* JADX INFO: renamed from: u9.r */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10239r {
    /* JADX INFO: renamed from: a */
    public static final void m19509a(C1218h c1218h) {
        int i11 = C1213c.f5109b;
        if (c1218h.f5115b != 1 || c1218h.f5116c != 1) {
            throw new IllegalArgumentException(AbstractC0073a.m160l("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c1218h, " was passed").toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m19510b(C6407l c6407l) {
        C9241c MEMBER_KIND = AbstractC9242d.f38149p;
        AbstractC6405j.m14277e(MEMBER_KIND, "MEMBER_KIND");
        EnumEntries entries = EnumC0825h1.m2317a();
        EnumEntries enumEntriesM2317a = EnumC0825h1.m2317a();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(enumEntriesM2317a, 10));
        Iterator<E> it = enumEntriesM2317a.iterator();
        while (it.hasNext()) {
            arrayList.add(((EnumC0825h1) it.next()).m2318b());
        }
        AbstractC6405j.m14278f(entries, "entries");
    }

    /* JADX INFO: renamed from: c */
    public static final void m19511c(C6407l c6407l) {
        C9241c MODALITY = AbstractC9242d.f38138e;
        AbstractC6405j.m14277e(MODALITY, "MODALITY");
        EnumEntries entries = EnumC0828i1.m2319a();
        EnumEntries enumEntriesM2319a = EnumC0828i1.m2319a();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(enumEntriesM2319a, 10));
        Iterator<E> it = enumEntriesM2319a.iterator();
        while (it.hasNext()) {
            arrayList.add(((EnumC0828i1) it.next()).m2320b());
        }
        AbstractC6405j.m14278f(entries, "entries");
    }

    /* JADX INFO: renamed from: d */
    public static final void m19512d(C1218h c1218h) {
        int i11 = C1214d.f5110b;
        if (c1218h.f5115b != 1 || c1218h.f5116c != 1) {
            throw new IllegalArgumentException(AbstractC0073a.m160l("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c1218h, " was passed").toString());
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m19513e(C1218h c1218h) {
        int i11 = C1217g.f5113b;
        if (c1218h.f5115b != 1 || c1218h.f5116c != 1) {
            throw new IllegalArgumentException(AbstractC0073a.m160l("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c1218h, " was passed").toString());
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m19514f(C6407l c6407l) {
        C9241c VISIBILITY = AbstractC9242d.f38137d;
        AbstractC6405j.m14277e(VISIBILITY, "VISIBILITY");
        EnumEntries entries = EnumC0831j1.m2321a();
        EnumEntries enumEntriesM2321a = EnumC0831j1.m2321a();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(enumEntriesM2321a, 10));
        Iterator<E> it = enumEntriesM2321a.iterator();
        while (it.hasNext()) {
            arrayList.add(((EnumC0831j1) it.next()).m2322b());
        }
        AbstractC6405j.m14278f(entries, "entries");
    }
}
