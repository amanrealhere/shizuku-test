package p386q4;

import android.os.Bundle;
import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.EditText;
import aq.C0726b0;
import java.nio.ByteBuffer;
import p143f9.C4675h;
import p191hb.C5374f;
import p336o4.C7801h;
import p366p4.C8120b;

/* JADX INFO: renamed from: q4.b */
/* JADX INFO: loaded from: classes.dex */
public final class C8507b extends InputConnectionWrapper {

    /* JADX INFO: renamed from: a */
    public final EditText f36072a;

    /* JADX INFO: renamed from: b */
    public final C5374f f36073b;

    public C8507b(EditText editText, InputConnection inputConnection, EditorInfo editorInfo) {
        C5374f c5374f = new C5374f(16);
        super(inputConnection, false);
        this.f36072a = editText;
        this.f36073b = c5374f;
        if (C7801h.m16534c()) {
            C7801h c7801hM16533a = C7801h.m16533a();
            if (c7801hM16533a.m16535b() != 1 || editorInfo == null) {
                return;
            }
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            C4675h c4675h = c7801hM16533a.f32598e;
            c4675h.getClass();
            Bundle bundle = editorInfo.extras;
            C8120b c8120b = (C8120b) ((C0726b0) c4675h.f22890c).f3519b;
            int iM11258a = c8120b.m11258a(4);
            bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iM11258a != 0 ? ((ByteBuffer) c8120b.f20443d).getInt(iM11258a + c8120b.f20440a) : 0);
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i11, int i12) {
        Editable editableText = this.f36072a.getEditableText();
        this.f36073b.getClass();
        return C5374f.m12871d(this, editableText, i11, i12, false) || super.deleteSurroundingText(i11, i12);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i11, int i12) {
        Editable editableText = this.f36072a.getEditableText();
        this.f36073b.getClass();
        return C5374f.m12871d(this, editableText, i11, i12, true) || super.deleteSurroundingTextInCodePoints(i11, i12);
    }
}
