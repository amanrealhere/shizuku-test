package sv;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import mu.AbstractC7313b0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p083d4.C3905q0;
import p462tu.C9887a;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v6 sv.o[], still in use, count: 1, list:
  (r0v6 sv.o[]) from 0x02b7: INVOKE (r0v7 tu.a) = (r0v6 sv.o[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m)]
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: sv.o */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC9549o {
    CLASS("class", true),
    ANNOTATION_CLASS("annotation class", true),
    TYPE_PARAMETER("type parameter", false),
    PROPERTY("property", true),
    FIELD("field", true),
    LOCAL_VARIABLE("local variable", true),
    VALUE_PARAMETER("value parameter", true),
    CONSTRUCTOR("constructor", true),
    FUNCTION("function", true),
    PROPERTY_GETTER("getter", true),
    PROPERTY_SETTER("setter", true),
    TYPE("type usage", false),
    EXPRESSION("expression", false),
    FILE("file", false),
    TYPEALIAS("typealias", false),
    TYPE_PROJECTION("type projection", false),
    STAR_PROJECTION("star projection", false),
    PROPERTY_PARAMETER("property constructor parameter", false),
    CLASS_ONLY("class", false),
    OBJECT("object", false),
    STANDALONE_OBJECT("standalone object", false),
    COMPANION_OBJECT("companion object", false),
    INTERFACE("interface", false),
    ENUM_CLASS("enum class", false),
    ENUM_ENTRY("enum entry", false),
    LOCAL_CLASS("local class", false),
    LOCAL_FUNCTION("local function", false),
    MEMBER_FUNCTION("member function", false),
    TOP_LEVEL_FUNCTION("top level function", false),
    MEMBER_PROPERTY("member property", false),
    MEMBER_PROPERTY_WITH_BACKING_FIELD("member property with backing field", false),
    MEMBER_PROPERTY_WITH_DELEGATE("member property with delegate", false),
    MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE("member property without backing field or delegate", false),
    TOP_LEVEL_PROPERTY("top level property", false),
    TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD("top level property with backing field", false),
    TOP_LEVEL_PROPERTY_WITH_DELEGATE("top level property with delegate", false),
    TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE("top level property without backing field or delegate", false),
    BACKING_FIELD("backing field", true),
    INITIALIZER("initializer", false),
    DESTRUCTURING_DECLARATION("destructuring declaration", false),
    LAMBDA_EXPRESSION("lambda expression", false),
    ANONYMOUS_FUNCTION("anonymous function", false),
    OBJECT_LITERAL("object literal", false);

    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final Set<EnumC9549o> ALL_TARGET_SET;
    private static final List<EnumC9549o> ANNOTATION_CLASS_LIST;
    private static final List<EnumC9549o> CLASS_LIST;
    private static final List<EnumC9549o> COMPANION_OBJECT_LIST;
    public static final C9548n Companion;
    private static final Set<EnumC9549o> DEFAULT_TARGET_SET;
    private static final List<EnumC9549o> ENUM_ENTRY_LIST;
    private static final List<EnumC9549o> ENUM_LIST;
    private static final List<EnumC9549o> FILE_LIST;
    private static final List<EnumC9549o> FUNCTION_LIST;
    private static final List<EnumC9549o> INTERFACE_LIST;
    private static final List<EnumC9549o> LOCAL_CLASS_LIST;
    private static final List<EnumC9549o> OBJECT_LIST;
    private static final List<EnumC9549o> PROPERTY_GETTER_LIST;
    private static final List<EnumC9549o> PROPERTY_SETTER_LIST;
    private static final Map<EnumC9538d, EnumC9549o> USE_SITE_MAPPING;
    private static final HashMap<String, EnumC9549o> map;
    private final String description;
    private final boolean isDefault;

    static {
        C9887a c9887aM20951a = AbstractC11664aa.m20951a(enumC9549oArr);
        $ENTRIES = c9887aM20951a;
        Companion = new C9548n();
        map = new HashMap<>();
        C3905q0 c3905q0 = new C3905q0(6, c9887aM20951a);
        while (c3905q0.hasNext()) {
            EnumC9549o enumC9549o = (EnumC9549o) c3905q0.next();
            map.put(enumC9549o.name(), enumC9549o);
        }
        EnumEntries enumEntries = $ENTRIES;
        ArrayList arrayList = new ArrayList();
        for (Object obj : enumEntries) {
            if (((EnumC9549o) obj).isDefault) {
                arrayList.add(obj);
            }
        }
        DEFAULT_TARGET_SET = AbstractC7332o.m15711A0(arrayList);
        ALL_TARGET_SET = AbstractC7332o.m15711A0($ENTRIES);
        EnumC9549o enumC9549o2 = ANNOTATION_CLASS;
        EnumC9549o enumC9549o3 = CLASS;
        ANNOTATION_CLASS_LIST = AbstractC7333p.m15780j(enumC9549o2, enumC9549o3);
        LOCAL_CLASS_LIST = AbstractC7333p.m15780j(LOCAL_CLASS, enumC9549o3);
        CLASS_LIST = AbstractC7333p.m15780j(CLASS_ONLY, enumC9549o3);
        EnumC9549o enumC9549o4 = COMPANION_OBJECT;
        EnumC9549o enumC9549o5 = OBJECT;
        COMPANION_OBJECT_LIST = AbstractC7333p.m15780j(enumC9549o4, enumC9549o5, enumC9549o3);
        OBJECT_LIST = AbstractC7333p.m15780j(STANDALONE_OBJECT, enumC9549o5, enumC9549o3);
        INTERFACE_LIST = AbstractC7333p.m15780j(INTERFACE, enumC9549o3);
        ENUM_LIST = AbstractC7333p.m15780j(ENUM_CLASS, enumC9549o3);
        EnumC9549o enumC9549o6 = ENUM_ENTRY;
        EnumC9549o enumC9549o7 = PROPERTY;
        EnumC9549o enumC9549o8 = FIELD;
        ENUM_ENTRY_LIST = AbstractC7333p.m15780j(enumC9549o6, enumC9549o7, enumC9549o8);
        EnumC9549o enumC9549o9 = PROPERTY_SETTER;
        PROPERTY_SETTER_LIST = AbstractC7333p.m15779i(enumC9549o9);
        EnumC9549o enumC9549o10 = PROPERTY_GETTER;
        PROPERTY_GETTER_LIST = AbstractC7333p.m15779i(enumC9549o10);
        FUNCTION_LIST = AbstractC7333p.m15779i(FUNCTION);
        EnumC9549o enumC9549o11 = FILE;
        FILE_LIST = AbstractC7333p.m15779i(enumC9549o11);
        EnumC9538d enumC9538d = EnumC9538d.CONSTRUCTOR_PARAMETER;
        EnumC9549o enumC9549o12 = VALUE_PARAMETER;
        USE_SITE_MAPPING = AbstractC7313b0.m15640g(new Pair(enumC9538d, enumC9549o12), new Pair(EnumC9538d.FIELD, enumC9549o8), new Pair(EnumC9538d.PROPERTY, enumC9549o7), new Pair(EnumC9538d.FILE, enumC9549o11), new Pair(EnumC9538d.PROPERTY_GETTER, enumC9549o10), new Pair(EnumC9538d.PROPERTY_SETTER, enumC9549o9), new Pair(EnumC9538d.RECEIVER, enumC9549o12), new Pair(EnumC9538d.SETTER_PARAMETER, enumC9549o12), new Pair(EnumC9538d.PROPERTY_DELEGATE_FIELD, enumC9549o8));
    }

    public EnumC9549o(String str, boolean z9) {
        super(str, i);
        this.description = str;
        this.isDefault = z9;
    }

    public static EnumC9549o valueOf(String str) {
        return (EnumC9549o) Enum.valueOf(EnumC9549o.class, str);
    }

    public static EnumC9549o[] values() {
        return (EnumC9549o[]) $VALUES.clone();
    }
}
