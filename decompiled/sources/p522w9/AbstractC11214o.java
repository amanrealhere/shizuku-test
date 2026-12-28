package p522w9;

import java.util.Map;
import p474u9.AbstractC10177l0;
import p578y9.AbstractC12364de;
import p578y9.AbstractC12558ob;

/* JADX INFO: renamed from: w9.o */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11214o implements Map.Entry {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f44063a;

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        switch (this.f44063a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return AbstractC12558ob.m22080a(getKey(), entry.getKey()) && AbstractC12558ob.m22080a(getValue(), entry.getValue());
            default:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry2 = (Map.Entry) obj;
                return AbstractC12364de.m21889a(getKey(), entry2.getKey()) && AbstractC12364de.m21889a(getValue(), entry2.getValue());
        }
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        switch (this.f44063a) {
            case 0:
                Object key = getKey();
                Object value = getValue();
                return (key == null ? 0 : key.hashCode()) ^ (value != null ? value.hashCode() : 0);
            default:
                Object key2 = getKey();
                Object value2 = getValue();
                return (key2 == null ? 0 : key2.hashCode()) ^ (value2 != null ? value2.hashCode() : 0);
        }
    }

    public final String toString() {
        switch (this.f44063a) {
            case 0:
                break;
        }
        return AbstractC10177l0.m19442h(String.valueOf(getKey()), "=", String.valueOf(getValue()));
    }
}
