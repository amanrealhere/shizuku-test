package p610zc;

import bd.AbstractC1112h;
import bd.C1114j;
import com.google.gson.JsonElement;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: renamed from: zc.s */
/* JADX INFO: loaded from: classes.dex */
public final class C13115s extends JsonElement {

    /* JADX INFO: renamed from: a */
    public final Serializable f48319a;

    public C13115s(Boolean bool) {
        Objects.requireNonNull(bool);
        this.f48319a = bool;
    }

    /* JADX INFO: renamed from: x */
    public static boolean m22595x(C13115s c13115s) {
        Serializable serializable = c13115s.f48319a;
        if (!(serializable instanceof Number)) {
            return false;
        }
        Number number = (Number) serializable;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    @Override // com.google.gson.JsonElement
    /* JADX INFO: renamed from: e */
    public final JsonElement mo3818e() {
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C13115s.class != obj.getClass()) {
            return false;
        }
        C13115s c13115s = (C13115s) obj;
        Serializable serializable = c13115s.f48319a;
        Serializable serializable2 = this.f48319a;
        if (serializable2 == null) {
            return serializable == null;
        }
        if (m22595x(this) && m22595x(c13115s)) {
            if ((serializable2 instanceof BigInteger) || (serializable instanceof BigInteger)) {
                return m22596v().equals(c13115s.m22596v());
            }
            return m22597w().longValue() == c13115s.m22597w().longValue();
        }
        if (!(serializable2 instanceof Number) || !(serializable instanceof Number)) {
            return serializable2.equals(serializable);
        }
        if ((serializable2 instanceof BigDecimal) && (serializable instanceof BigDecimal)) {
            return mo3819f().compareTo(c13115s.mo3819f()) == 0;
        }
        double dMo3821j = mo3821j();
        double dMo3821j2 = c13115s.mo3821j();
        if (dMo3821j != dMo3821j2) {
            return Double.isNaN(dMo3821j) && Double.isNaN(dMo3821j2);
        }
        return true;
    }

    @Override // com.google.gson.JsonElement
    /* JADX INFO: renamed from: f */
    public final BigDecimal mo3819f() {
        Serializable serializable = this.f48319a;
        return serializable instanceof BigDecimal ? (BigDecimal) serializable : AbstractC1112h.m2784j(mo3828t());
    }

    @Override // com.google.gson.JsonElement
    /* JADX INFO: renamed from: h */
    public final boolean mo3820h() {
        Serializable serializable = this.f48319a;
        return serializable instanceof Boolean ? ((Boolean) serializable).booleanValue() : Boolean.parseBoolean(mo3828t());
    }

    public final int hashCode() {
        long jDoubleToLongBits;
        Serializable serializable = this.f48319a;
        if (serializable == null) {
            return 31;
        }
        if (m22595x(this)) {
            jDoubleToLongBits = m22597w().longValue();
        } else {
            if (!(serializable instanceof Number)) {
                return serializable.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(m22597w().doubleValue());
        }
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }

    @Override // com.google.gson.JsonElement
    /* JADX INFO: renamed from: j */
    public final double mo3821j() {
        return this.f48319a instanceof Number ? m22597w().doubleValue() : Double.parseDouble(mo3828t());
    }

    @Override // com.google.gson.JsonElement
    /* JADX INFO: renamed from: k */
    public final float mo3822k() {
        return this.f48319a instanceof Number ? m22597w().floatValue() : Float.parseFloat(mo3828t());
    }

    @Override // com.google.gson.JsonElement
    /* JADX INFO: renamed from: l */
    public final int mo3823l() {
        return this.f48319a instanceof Number ? m22597w().intValue() : Integer.parseInt(mo3828t());
    }

    @Override // com.google.gson.JsonElement
    /* JADX INFO: renamed from: s */
    public final long mo3827s() {
        return this.f48319a instanceof Number ? m22597w().longValue() : Long.parseLong(mo3828t());
    }

    @Override // com.google.gson.JsonElement
    /* JADX INFO: renamed from: t */
    public final String mo3828t() {
        Serializable serializable = this.f48319a;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        if (serializable instanceof Number) {
            return m22597w().toString();
        }
        if (serializable instanceof Boolean) {
            return ((Boolean) serializable).toString();
        }
        throw new AssertionError("Unexpected value type: " + serializable.getClass());
    }

    /* JADX INFO: renamed from: v */
    public final BigInteger m22596v() {
        Serializable serializable = this.f48319a;
        if (serializable instanceof BigInteger) {
            return (BigInteger) serializable;
        }
        if (m22595x(this)) {
            return BigInteger.valueOf(m22597w().longValue());
        }
        String strMo3828t = mo3828t();
        AbstractC1112h.m2777c(strMo3828t);
        return new BigInteger(strMo3828t);
    }

    /* JADX INFO: renamed from: w */
    public final Number m22597w() {
        Serializable serializable = this.f48319a;
        if (serializable instanceof Number) {
            return (Number) serializable;
        }
        if (serializable instanceof String) {
            return new C1114j((String) serializable);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    public C13115s(Number number) {
        Objects.requireNonNull(number);
        this.f48319a = number;
    }

    public C13115s(String str) {
        Objects.requireNonNull(str);
        this.f48319a = str;
    }
}
