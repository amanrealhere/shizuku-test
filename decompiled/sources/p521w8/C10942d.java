package p521w8;

import android.database.Cursor;
import android.util.Base64;
import java.util.ArrayList;
import p306m8.C7238b;
import p319n8.C7514b;
import p389q8.C8541b;
import p608z8.AbstractC13069a;

/* JADX INFO: renamed from: w8.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C10942d implements InterfaceC10943e {

    /* JADX INFO: renamed from: a */
    public static final C10942d f43585a = new C10942d();

    @Override // p521w8.InterfaceC10943e
    public final Object apply(Object obj) {
        Cursor cursor = (Cursor) obj;
        C7514b c7514b = C10945g.f43588e;
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            C7238b c7238bM17636a = C8541b.m17636a();
            String string = cursor.getString(1);
            if (string == null) {
                throw new NullPointerException("Null backendName");
            }
            c7238bM17636a.f30697b = string;
            c7238bM17636a.f30699d = AbstractC13069a.m22556b(cursor.getInt(2));
            String string2 = cursor.getString(3);
            c7238bM17636a.f30698c = string2 == null ? null : Base64.decode(string2, 0);
            arrayList.add(c7238bM17636a.m15557i());
        }
        return arrayList;
    }
}
