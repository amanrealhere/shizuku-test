package p318n7;

import android.app.Notification;
import android.net.Network;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC6405j;
import na.C7518b;
import p008a7.C0126d0;
import p367p5.C8157r;
import p367p5.C8160s0;
import p367p5.C8162t0;
import p491v.C10514d3;
import p491v.C10545j3;
import p491v.C10552l0;
import p491v.C10574p2;
import p498v7.C10697f;
import p499v8.C10725d;
import p606z6.C13050n;
import p606z6.EnumC13048m;

/* JADX INFO: renamed from: n7.a */
/* JADX INFO: loaded from: classes.dex */
public final class C7495a implements Parcelable.Creator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f31348a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel inParcel) {
        ArrayList arrayList;
        switch (this.f31348a) {
            case 0:
                return new C7496b(inParcel);
            case 1:
                AbstractC6405j.m14278f(inParcel, "inParcel");
                return new C7497c(inParcel);
            case 2:
                AbstractC6405j.m14278f(inParcel, "parcel");
                return new C7498d(new C13050n(inParcel.readInt(), (Notification) ((Parcelable) inParcel.readParcelable(Notification.class.getClassLoader(), Notification.class)), inParcel.readInt()));
            case 3:
                return new C7499e(inParcel);
            case 4:
                AbstractC6405j.m14278f(inParcel, "parcel");
                String string = inParcel.readString();
                AbstractC6405j.m14275c(string);
                return new C7500f(string, inParcel.readInt());
            case 5:
                return new C7501g(inParcel);
            case 6:
                return new C7502h(inParcel);
            case 7:
                C7503i c7503i = new C7503i();
                ClassLoader classLoader = C7503i.class.getClassLoader();
                Network network = inParcel.readInt() == 1 ? (Network) inParcel.readParcelable(classLoader) : null;
                if (inParcel.readInt() == 1) {
                    Parcelable[] parcelableArray = inParcel.readParcelableArray(classLoader);
                    arrayList = new ArrayList(parcelableArray.length);
                    for (Parcelable parcelable : parcelableArray) {
                        arrayList.add((Uri) parcelable);
                    }
                } else {
                    arrayList = null;
                }
                ArrayList<String> arrayListCreateStringArrayList = inParcel.readInt() == 1 ? inParcel.createStringArrayList() : null;
                C10725d c10725d = new C10725d(14);
                c7503i.f31359a = c10725d;
                c10725d.f42841d = network;
                if (arrayList != null) {
                    c10725d.f42840c = arrayList;
                }
                if (arrayListCreateStringArrayList != null) {
                    c10725d.f42839b = arrayListCreateStringArrayList;
                }
                return c7503i;
            case 8:
                return new C7504j(inParcel);
            case 9:
                C7506l c7506l = new C7506l();
                ArrayList arrayList2 = null;
                String string2 = inParcel.readInt() == 1 ? inParcel.readString() : null;
                EnumC13048m enumC13048m = C7506l.f31366b[inParcel.readInt()];
                int i11 = inParcel.readInt();
                ArrayList arrayList3 = new ArrayList(i11);
                ClassLoader classLoader2 = C7506l.class.getClassLoader();
                for (int i12 = 0; i12 < i11; i12++) {
                    arrayList3.add((C0126d0) ((C7510p) inParcel.readParcelable(classLoader2)).f31372a);
                }
                if (inParcel.readInt() == 1) {
                    int i13 = inParcel.readInt();
                    arrayList2 = new ArrayList(i13);
                    for (int i14 = 0; i14 < i13; i14++) {
                        arrayList2.add(((C7506l) inParcel.readParcelable(classLoader2)).f31367a);
                    }
                }
                c7506l.f31367a = new C7505k(string2, enumC13048m, arrayList3, arrayList2);
                return c7506l;
            case 10:
                return new C7507m(inParcel);
            case 11:
                return new C7508n(inParcel);
            case 12:
                return new C7509o(inParcel);
            case 13:
                return new C7510p(inParcel);
            case 14:
                return new C7511q(inParcel);
            case 15:
                return new C7512r(inParcel);
            case 16:
                C7518b c7518b = new C7518b(inParcel);
                c7518b.f31385a = ((Integer) inParcel.readValue(C7518b.class.getClassLoader())).intValue();
                return c7518b;
            case 17:
                C8157r c8157r = new C8157r();
                c8157r.f34491a = inParcel.readInt();
                c8157r.f34492b = inParcel.readInt();
                c8157r.f34493c = inParcel.readInt() == 1;
                return c8157r;
            case 18:
                C8160s0 c8160s0 = new C8160s0();
                c8160s0.f34512a = inParcel.readInt();
                c8160s0.f34513b = inParcel.readInt();
                c8160s0.f34515d = inParcel.readInt() == 1;
                int i15 = inParcel.readInt();
                if (i15 > 0) {
                    int[] iArr = new int[i15];
                    c8160s0.f34514c = iArr;
                    inParcel.readIntArray(iArr);
                }
                return c8160s0;
            case 19:
                C8162t0 c8162t0 = new C8162t0();
                c8162t0.f34520a = inParcel.readInt();
                c8162t0.f34521b = inParcel.readInt();
                int i16 = inParcel.readInt();
                c8162t0.f34522c = i16;
                if (i16 > 0) {
                    int[] iArr2 = new int[i16];
                    c8162t0.f34523d = iArr2;
                    inParcel.readIntArray(iArr2);
                }
                int i17 = inParcel.readInt();
                c8162t0.f34524e = i17;
                if (i17 > 0) {
                    int[] iArr3 = new int[i17];
                    c8162t0.f34525f = iArr3;
                    inParcel.readIntArray(iArr3);
                }
                c8162t0.f34517H = inParcel.readInt() == 1;
                c8162t0.f34518L = inParcel.readInt() == 1;
                c8162t0.f34519M = inParcel.readInt() == 1;
                c8162t0.f34526s = inParcel.readArrayList(C8160s0.class.getClassLoader());
                return c8162t0;
            case 20:
                C10552l0 c10552l0 = new C10552l0(inParcel);
                c10552l0.f42141a = inParcel.readByte() != 0;
                return c10552l0;
            case 21:
                C10574p2 c10574p2 = new C10574p2(inParcel);
                c10574p2.f42261a = ((Boolean) inParcel.readValue(null)).booleanValue();
                return c10574p2;
            case 22:
                C10514d3 c10514d3 = new C10514d3(inParcel);
                c10514d3.f42041a = inParcel.readInt();
                c10514d3.f42042b = inParcel.readInt();
                return c10514d3;
            case 23:
                C10545j3 c10545j3 = new C10545j3(inParcel);
                c10545j3.f42090a = ((Boolean) inParcel.readValue(null)).booleanValue();
                c10545j3.f42091b = ((Boolean) inParcel.readValue(null)).booleanValue();
                return c10545j3;
            default:
                C10697f c10697f = new C10697f(inParcel);
                c10697f.f42687a = inParcel.readString();
                c10697f.f42689c = inParcel.readFloat();
                c10697f.f42690d = inParcel.readInt() == 1;
                c10697f.f42691e = inParcel.readString();
                c10697f.f42692f = inParcel.readInt();
                c10697f.f42693s = inParcel.readInt();
                return c10697f;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i11) {
        switch (this.f31348a) {
            case 0:
                return new C7496b[i11];
            case 1:
                return new C7497c[i11];
            case 2:
                return new C7498d[i11];
            case 3:
                return new C7499e[i11];
            case 4:
                return new C7500f[i11];
            case 5:
                return new C7501g[i11];
            case 6:
                return new C7502h[i11];
            case 7:
                return new C7503i[i11];
            case 8:
                return new C7504j[i11];
            case 9:
                return new C7506l[i11];
            case 10:
                return new C7507m[i11];
            case 11:
                return new C7508n[i11];
            case 12:
                return new C7509o[i11];
            case 13:
                return new C7510p[i11];
            case 14:
                return new C7511q[i11];
            case 15:
                return new C7512r[i11];
            case 16:
                return new C7518b[i11];
            case 17:
                return new C8157r[i11];
            case 18:
                return new C8160s0[i11];
            case 19:
                return new C8162t0[i11];
            case 20:
                return new C10552l0[i11];
            case 21:
                return new C10574p2[i11];
            case 22:
                return new C10514d3[i11];
            case 23:
                return new C10545j3[i11];
            default:
                return new C10697f[i11];
        }
    }
}
