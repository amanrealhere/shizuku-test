package org.bouncycastle.jcajce.provider.config;

import b50.AbstractC1071k;
import java.security.BasicPermission;
import java.security.Permission;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes2.dex */
public class ProviderConfigurationPermission extends BasicPermission {

    /* JADX INFO: renamed from: a */
    public final String f33378a;

    /* JADX INFO: renamed from: b */
    public final int f33379b;

    public ProviderConfigurationPermission(String str) {
        super("BC", str);
        this.f33378a = str;
        StringTokenizer stringTokenizer = new StringTokenizer(AbstractC1071k.m2677e(str), " ,");
        int i11 = 0;
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            if (strNextToken.equals("threadlocalecimplicitlyca")) {
                i11 |= 1;
            } else if (strNextToken.equals("ecimplicitlyca")) {
                i11 |= 2;
            } else if (strNextToken.equals("threadlocaldhdefaultparams")) {
                i11 |= 4;
            } else if (strNextToken.equals("dhdefaultparams")) {
                i11 |= 8;
            } else if (strNextToken.equals("acceptableeccurves")) {
                i11 |= 16;
            } else if (strNextToken.equals("additionalecparameters")) {
                i11 |= 32;
            } else if (strNextToken.equals("all")) {
                i11 = 63;
            }
        }
        if (i11 == 0) {
            throw new IllegalArgumentException("unknown permissions passed to mask");
        }
        this.f33379b = i11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ProviderConfigurationPermission) {
            ProviderConfigurationPermission providerConfigurationPermission = (ProviderConfigurationPermission) obj;
            if (this.f33379b == providerConfigurationPermission.f33379b && getName().equals(providerConfigurationPermission.getName())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.BasicPermission, java.security.Permission
    public final String getActions() {
        return this.f33378a;
    }

    public final int hashCode() {
        return getName().hashCode() + this.f33379b;
    }

    @Override // java.security.BasicPermission, java.security.Permission
    public final boolean implies(Permission permission) {
        if (!(permission instanceof ProviderConfigurationPermission) || !getName().equals(permission.getName())) {
            return false;
        }
        int i11 = ((ProviderConfigurationPermission) permission).f33379b;
        return (this.f33379b & i11) == i11;
    }
}
