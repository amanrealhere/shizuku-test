package androidx.work.impl;

import androidx.room.InvalidationTracker;
import androidx.room.RoomOpenDelegateMarker;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6417v;
import kotlin.reflect.KClass;
import lu.C6866o;
import mu.C7339v;
import p008a7.C0123c;
import p008a7.C0162w;
import p008a7.C0164y;
import p187h7.C5334c;
import p187h7.C5336e;
import p187h7.C5338g;
import p187h7.C5341j;
import p187h7.C5344m;
import p187h7.C5346o;
import p187h7.C5354w;
import p187h7.C5356y;
import p522w9.AbstractC11248pe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Landroidx/work/impl/WorkDatabase_Impl;", "Landroidx/work/impl/WorkDatabase;", "<init>", "()V", "work-runtime_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class WorkDatabase_Impl extends WorkDatabase {

    /* JADX INFO: renamed from: a */
    public final C6866o f3452a;

    /* JADX INFO: renamed from: b */
    public final C6866o f3453b;

    /* JADX INFO: renamed from: c */
    public final C6866o f3454c;

    /* JADX INFO: renamed from: d */
    public final C6866o f3455d;

    /* JADX INFO: renamed from: e */
    public final C6866o f3456e;

    /* JADX INFO: renamed from: f */
    public final C6866o f3457f;

    /* JADX INFO: renamed from: g */
    public final C6866o f3458g;

    /* JADX INFO: renamed from: h */
    public final C6866o f3459h;

    public WorkDatabase_Impl() {
        final int i11 = 0;
        this.f3452a = AbstractC11248pe.m20529b(new Function0(this) { // from class: a7.x

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ WorkDatabase_Impl f466b;

            {
                this.f466b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        return new C5354w(this.f466b);
                    case 1:
                        return new C5334c(this.f466b);
                    case 2:
                        return new C5356y(this.f466b);
                    case 3:
                        return new C5341j(this.f466b);
                    case 4:
                        return new C5344m(this.f466b);
                    case 5:
                        return new C5346o(this.f466b);
                    case 6:
                        return new C5336e(this.f466b);
                    default:
                        return new C5338g(this.f466b);
                }
            }
        });
        final int i12 = 1;
        this.f3453b = AbstractC11248pe.m20529b(new Function0(this) { // from class: a7.x

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ WorkDatabase_Impl f466b;

            {
                this.f466b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i12) {
                    case 0:
                        return new C5354w(this.f466b);
                    case 1:
                        return new C5334c(this.f466b);
                    case 2:
                        return new C5356y(this.f466b);
                    case 3:
                        return new C5341j(this.f466b);
                    case 4:
                        return new C5344m(this.f466b);
                    case 5:
                        return new C5346o(this.f466b);
                    case 6:
                        return new C5336e(this.f466b);
                    default:
                        return new C5338g(this.f466b);
                }
            }
        });
        final int i13 = 2;
        this.f3454c = AbstractC11248pe.m20529b(new Function0(this) { // from class: a7.x

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ WorkDatabase_Impl f466b;

            {
                this.f466b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i13) {
                    case 0:
                        return new C5354w(this.f466b);
                    case 1:
                        return new C5334c(this.f466b);
                    case 2:
                        return new C5356y(this.f466b);
                    case 3:
                        return new C5341j(this.f466b);
                    case 4:
                        return new C5344m(this.f466b);
                    case 5:
                        return new C5346o(this.f466b);
                    case 6:
                        return new C5336e(this.f466b);
                    default:
                        return new C5338g(this.f466b);
                }
            }
        });
        final int i14 = 3;
        this.f3455d = AbstractC11248pe.m20529b(new Function0(this) { // from class: a7.x

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ WorkDatabase_Impl f466b;

            {
                this.f466b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i14) {
                    case 0:
                        return new C5354w(this.f466b);
                    case 1:
                        return new C5334c(this.f466b);
                    case 2:
                        return new C5356y(this.f466b);
                    case 3:
                        return new C5341j(this.f466b);
                    case 4:
                        return new C5344m(this.f466b);
                    case 5:
                        return new C5346o(this.f466b);
                    case 6:
                        return new C5336e(this.f466b);
                    default:
                        return new C5338g(this.f466b);
                }
            }
        });
        final int i15 = 4;
        this.f3456e = AbstractC11248pe.m20529b(new Function0(this) { // from class: a7.x

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ WorkDatabase_Impl f466b;

            {
                this.f466b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i15) {
                    case 0:
                        return new C5354w(this.f466b);
                    case 1:
                        return new C5334c(this.f466b);
                    case 2:
                        return new C5356y(this.f466b);
                    case 3:
                        return new C5341j(this.f466b);
                    case 4:
                        return new C5344m(this.f466b);
                    case 5:
                        return new C5346o(this.f466b);
                    case 6:
                        return new C5336e(this.f466b);
                    default:
                        return new C5338g(this.f466b);
                }
            }
        });
        final int i16 = 5;
        this.f3457f = AbstractC11248pe.m20529b(new Function0(this) { // from class: a7.x

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ WorkDatabase_Impl f466b;

            {
                this.f466b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i16) {
                    case 0:
                        return new C5354w(this.f466b);
                    case 1:
                        return new C5334c(this.f466b);
                    case 2:
                        return new C5356y(this.f466b);
                    case 3:
                        return new C5341j(this.f466b);
                    case 4:
                        return new C5344m(this.f466b);
                    case 5:
                        return new C5346o(this.f466b);
                    case 6:
                        return new C5336e(this.f466b);
                    default:
                        return new C5338g(this.f466b);
                }
            }
        });
        final int i17 = 6;
        this.f3458g = AbstractC11248pe.m20529b(new Function0(this) { // from class: a7.x

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ WorkDatabase_Impl f466b;

            {
                this.f466b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i17) {
                    case 0:
                        return new C5354w(this.f466b);
                    case 1:
                        return new C5334c(this.f466b);
                    case 2:
                        return new C5356y(this.f466b);
                    case 3:
                        return new C5341j(this.f466b);
                    case 4:
                        return new C5344m(this.f466b);
                    case 5:
                        return new C5346o(this.f466b);
                    case 6:
                        return new C5336e(this.f466b);
                    default:
                        return new C5338g(this.f466b);
                }
            }
        });
        final int i18 = 7;
        this.f3459h = AbstractC11248pe.m20529b(new Function0(this) { // from class: a7.x

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ WorkDatabase_Impl f466b;

            {
                this.f466b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i18) {
                    case 0:
                        return new C5354w(this.f466b);
                    case 1:
                        return new C5334c(this.f466b);
                    case 2:
                        return new C5356y(this.f466b);
                    case 3:
                        return new C5341j(this.f466b);
                    case 4:
                        return new C5344m(this.f466b);
                    case 5:
                        return new C5346o(this.f466b);
                    case 6:
                        return new C5336e(this.f466b);
                    default:
                        return new C5338g(this.f466b);
                }
            }
        });
    }

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: b */
    public final C5334c mo2137b() {
        return (C5334c) this.f3453b.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: c */
    public final C5336e mo2138c() {
        return (C5336e) this.f3458g.getValue();
    }

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        performClear(true, "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // androidx.room.RoomDatabase
    public final List createAutoMigrations(Map autoMigrationSpecs) {
        AbstractC6405j.m14278f(autoMigrationSpecs, "autoMigrationSpecs");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C0123c(13, 14, 10));
        arrayList.add(new C0162w(0));
        arrayList.add(new C0123c(16, 17, 11));
        arrayList.add(new C0123c(17, 18, 12));
        arrayList.add(new C0123c(18, 19, 13));
        arrayList.add(new C0162w(1));
        arrayList.add(new C0123c(20, 21, 14));
        arrayList.add(new C0123c(22, 23, 15));
        arrayList.add(new C0123c(23, 24, 16));
        return arrayList;
    }

    @Override // androidx.room.RoomDatabase
    public final InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new LinkedHashMap(), new LinkedHashMap(), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // androidx.room.RoomDatabase
    public final RoomOpenDelegateMarker createOpenDelegate() {
        return new C0164y(this);
    }

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: d */
    public final C5338g mo2139d() {
        return (C5338g) this.f3459h.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: e */
    public final C5341j mo2140e() {
        return (C5341j) this.f3455d.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: f */
    public final C5344m mo2141f() {
        return (C5344m) this.f3456e.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: g */
    public final C5346o mo2142g() {
        return (C5346o) this.f3457f.getValue();
    }

    @Override // androidx.room.RoomDatabase
    public final Set getRequiredAutoMigrationSpecClasses() {
        return new LinkedHashSet();
    }

    @Override // androidx.room.RoomDatabase
    public final Map getRequiredTypeConverterClasses() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C6417v c6417v = AbstractC6416u.f28156a;
        KClass kClassMo14287b = c6417v.mo14287b(C5354w.class);
        C7339v c7339v = C7339v.f30921a;
        linkedHashMap.put(kClassMo14287b, c7339v);
        linkedHashMap.put(c6417v.mo14287b(C5334c.class), c7339v);
        linkedHashMap.put(c6417v.mo14287b(C5356y.class), c7339v);
        linkedHashMap.put(c6417v.mo14287b(C5341j.class), c7339v);
        linkedHashMap.put(c6417v.mo14287b(C5344m.class), c7339v);
        linkedHashMap.put(c6417v.mo14287b(C5346o.class), c7339v);
        linkedHashMap.put(c6417v.mo14287b(C5336e.class), c7339v);
        linkedHashMap.put(c6417v.mo14287b(C5338g.class), c7339v);
        return linkedHashMap;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: h */
    public final C5354w mo2143h() {
        return (C5354w) this.f3452a.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: i */
    public final C5356y mo2144i() {
        return (C5356y) this.f3454c.getValue();
    }
}
