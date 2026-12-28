package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p010a9.C0181f;
import p172g9.AbstractC5116s;
import p189h9.AbstractC5365a;
import p522w9.AbstractC11178m1;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class GoogleSignInAccount extends AbstractC5365a implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new C0181f(17);

    /* JADX INFO: renamed from: H */
    public final long f6805H;

    /* JADX INFO: renamed from: L */
    public final String f6806L;

    /* JADX INFO: renamed from: M */
    public final List f6807M;

    /* JADX INFO: renamed from: Q */
    public final String f6808Q;

    /* JADX INFO: renamed from: X */
    public final String f6809X;

    /* JADX INFO: renamed from: Y */
    public final HashSet f6810Y = new HashSet();

    /* JADX INFO: renamed from: a */
    public final int f6811a;

    /* JADX INFO: renamed from: b */
    public final String f6812b;

    /* JADX INFO: renamed from: c */
    public final String f6813c;

    /* JADX INFO: renamed from: d */
    public final String f6814d;

    /* JADX INFO: renamed from: e */
    public final String f6815e;

    /* JADX INFO: renamed from: f */
    public final Uri f6816f;

    /* JADX INFO: renamed from: s */
    public String f6817s;

    public GoogleSignInAccount(int i11, String str, String str2, String str3, String str4, Uri uri, String str5, long j11, String str6, ArrayList arrayList, String str7, String str8) {
        this.f6811a = i11;
        this.f6812b = str;
        this.f6813c = str2;
        this.f6814d = str3;
        this.f6815e = str4;
        this.f6816f = uri;
        this.f6817s = str5;
        this.f6805H = j11;
        this.f6806L = str6;
        this.f6807M = arrayList;
        this.f6808Q = str7;
        this.f6809X = str8;
    }

    /* JADX INFO: renamed from: a */
    public static GoogleSignInAccount m3591a(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("photoUrl");
        Uri uri = !TextUtils.isEmpty(strOptString) ? Uri.parse(strOptString) : null;
        long j11 = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i11 = 0; i11 < length; i11++) {
            hashSet.add(new Scope(1, jSONArray.getString(i11)));
        }
        String strOptString2 = jSONObject.optString("id");
        String strOptString3 = jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null;
        String strOptString4 = jSONObject.has("email") ? jSONObject.optString("email") : null;
        String strOptString5 = jSONObject.has("displayName") ? jSONObject.optString("displayName") : null;
        String strOptString6 = jSONObject.has("givenName") ? jSONObject.optString("givenName") : null;
        String strOptString7 = jSONObject.has("familyName") ? jSONObject.optString("familyName") : null;
        String string = jSONObject.getString("obfuscatedIdentifier");
        AbstractC5116s.m12593c(string);
        GoogleSignInAccount googleSignInAccount = new GoogleSignInAccount(3, strOptString2, strOptString3, strOptString4, strOptString5, uri, null, j11, string, new ArrayList(hashSet), strOptString6, strOptString7);
        googleSignInAccount.f6817s = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return googleSignInAccount;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        if (!googleSignInAccount.f6806L.equals(this.f6806L)) {
            return false;
        }
        HashSet hashSet = new HashSet(googleSignInAccount.f6807M);
        hashSet.addAll(googleSignInAccount.f6810Y);
        HashSet hashSet2 = new HashSet(this.f6807M);
        hashSet2.addAll(this.f6810Y);
        return hashSet.equals(hashSet2);
    }

    public final int hashCode() {
        int iHashCode = this.f6806L.hashCode() + 527;
        HashSet hashSet = new HashSet(this.f6807M);
        hashSet.addAll(this.f6810Y);
        return (iHashCode * 31) + hashSet.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20484h(parcel, 1, 4);
        parcel.writeInt(this.f6811a);
        AbstractC11178m1.m20478b(parcel, this.f6812b, 2);
        AbstractC11178m1.m20478b(parcel, this.f6813c, 3);
        AbstractC11178m1.m20478b(parcel, this.f6814d, 4);
        AbstractC11178m1.m20478b(parcel, this.f6815e, 5);
        AbstractC11178m1.m20477a(parcel, 6, this.f6816f, i11);
        AbstractC11178m1.m20478b(parcel, this.f6817s, 7);
        AbstractC11178m1.m20484h(parcel, 8, 8);
        parcel.writeLong(this.f6805H);
        AbstractC11178m1.m20478b(parcel, this.f6806L, 9);
        AbstractC11178m1.m20481e(parcel, this.f6807M, 10);
        AbstractC11178m1.m20478b(parcel, this.f6808Q, 11);
        AbstractC11178m1.m20478b(parcel, this.f6809X, 12);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
