package com.aether.contactsaver;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0014J\b\u0010\u0019\u001a\u00020\u0016H\u0014J\b\u0010\u001a\u001a\u00020\u0016H\u0002J\b\u0010\u001b\u001a\u00020\u0016H\u0002J\b\u0010\u001c\u001a\u00020\u0016H\u0002J\b\u0010\u001d\u001a\u00020\u0016H\u0002J\b\u0010\u001e\u001a\u00020\u0016H\u0002J \u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u0005H\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/aether/contactsaver/MainActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "adapter", "Landroid/widget/ArrayAdapter;", "", "baseInput", "Landroid/widget/EditText;", "btnActive", "Landroid/widget/Button;", "btnGrab", "btnWaBusiness", "btnWhatsApp", "listView", "Landroid/widget/ListView;", "namingGroup", "Landroid/widget/RadioGroup;", "statusTv", "Landroid/widget/TextView;", "isCaptureActive", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "refreshActiveState", "refreshGrabLabel", "refreshList", "refreshPermButtons", "refreshSourceButtons", "setPermButton", "b", "granted", "label", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MainActivity extends AppCompatActivity {
    private ArrayAdapter<String> adapter;
    private EditText baseInput;
    private Button btnActive;
    private Button btnGrab;
    private Button btnWaBusiness;
    private Button btnWhatsApp;
    private ListView listView;
    private RadioGroup namingGroup;
    private TextView statusTv;

    private final boolean isCaptureActive() {
        String string = Settings.Secure.getString(getContentResolver(), "enabled_accessibility_services");
        if (string == null) {
            return false;
        }
        String str = getPackageName() + "/" + getPackageName() + ".CaptureService";
        List listSplit$default = StringsKt.split$default((CharSequence) string, new char[]{':'}, false, 0, 6, (Object) null);
        if ((listSplit$default instanceof Collection) && listSplit$default.isEmpty()) {
            return false;
        }
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual((String) it.next(), str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(MainActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(MainActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        boolean z = ContextCompat.checkSelfPermission(this$0, "android.permission.READ_CONTACTS") != 0;
        boolean z2 = ContextCompat.checkSelfPermission(this$0, "android.permission.WRITE_CONTACTS") != 0;
        if (z || z2) {
            ActivityCompat.requestPermissions(this$0, new String[]{"android.permission.READ_CONTACTS", "android.permission.WRITE_CONTACTS"}, 100);
        } else {
            Toast.makeText(this$0, "Contacts permission granted ✓", 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$10(MainActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        EditText editText = this$0.baseInput;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("baseInput");
            editText = null;
        }
        editText.setText("WA Biz");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$15(MainActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        List<String> listNumbers = ContactStore.INSTANCE.numbers(this$0);
        int i = 0;
        if (listNumbers.isEmpty()) {
            Toast.makeText(this$0, "Nothing to export — capture some numbers first", 0).show();
            return;
        }
        EditText editText = this$0.baseInput;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("baseInput");
            editText = null;
        }
        String string = StringsKt.trim((CharSequence) editText.getText().toString()).toString();
        if (string.length() == 0) {
            string = "Contact";
        }
        String str = string;
        RadioGroup radioGroup = this$0.namingGroup;
        if (radioGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("namingGroup");
            radioGroup = null;
        }
        int checkedRadioButtonId = radioGroup.getCheckedRadioButtonId();
        if (checkedRadioButtonId == R.id.radio_prefix) {
            i = 1;
        } else if (checkedRadioButtonId == R.id.radio_plain) {
            i = 2;
        }
        String strBuildVcf = ContactsSaver.INSTANCE.buildVcf(str, i, listNumbers, ContactStore.INSTANCE.seriesCurrent(this$0));
        try {
            File externalFilesDir = this$0.getExternalFilesDir(null);
            if (externalFilesDir == null) {
                externalFilesDir = this$0.getCacheDir();
            }
            File file = new File(externalFilesDir, "contacts_export.vcf");
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bytes = strBuildVcf.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                fileOutputStream.write(bytes);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileOutputStream, null);
                Uri uriForFile = FileProvider.getUriForFile(this$0, "com.aether.contactsaver.fileprovider", file);
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/x-vcard");
                intent.putExtra("android.intent.extra.STREAM", uriForFile);
                intent.addFlags(1);
                this$0.startActivity(Intent.createChooser(intent, "Export " + listNumbers.size() + " contacts (VCF)"));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            Toast.makeText(this$0, "Export failed: " + e.getMessage(), 1).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$18(final MainActivity this$0, View view) {
        final int i;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        final List<String> listNumbers = ContactStore.INSTANCE.numbers(this$0);
        if (listNumbers.isEmpty()) {
            Toast.makeText(this$0, "No numbers captured yet", 0).show();
            return;
        }
        EditText editText = this$0.baseInput;
        RadioGroup radioGroup = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("baseInput");
            editText = null;
        }
        final String string = StringsKt.trim((CharSequence) editText.getText().toString()).toString();
        RadioGroup radioGroup2 = this$0.namingGroup;
        if (radioGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("namingGroup");
        } else {
            radioGroup = radioGroup2;
        }
        int checkedRadioButtonId = radioGroup.getCheckedRadioButtonId();
        if (checkedRadioButtonId == R.id.radio_prefix) {
            i = 1;
        } else {
            i = checkedRadioButtonId == R.id.radio_plain ? 2 : 0;
        }
        final Button button = (Button) this$0.findViewById(R.id.btn_save);
        final Button button2 = (Button) this$0.findViewById(R.id.btn_clear);
        final ProgressBar progressBar = (ProgressBar) this$0.findViewById(R.id.progress_bar);
        final TextView textView = (TextView) this$0.findViewById(R.id.progress_tv);
        button.setEnabled(false);
        button2.setEnabled(false);
        progressBar.setMax(listNumbers.size());
        progressBar.setProgress(0);
        progressBar.setVisibility(0);
        textView.setVisibility(0);
        textView.setText("Saving… 0/" + listNumbers.size());
        new Thread(new Runnable() { // from class: com.aether.contactsaver.MainActivity$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                MainActivity.onCreate$lambda$18$lambda$17(this.f$0, string, i, listNumbers, progressBar, textView, button, button2);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$18$lambda$17(final MainActivity this$0, String base, final int i, List nums, final ProgressBar progressBar, final TextView textView, final Button button, final Button button2) throws IOException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(base, "$base");
        Intrinsics.checkNotNullParameter(nums, "$nums");
        Pair<Integer, Integer> pairSaveAll = ContactsSaver.INSTANCE.saveAll(this$0, base, i, nums, new MainActivity$onCreate$13$1$1(this$0, progressBar, textView));
        final int iIntValue = pairSaveAll.component1().intValue();
        final int iIntValue2 = pairSaveAll.component2().intValue();
        this$0.runOnUiThread(new Runnable() { // from class: com.aether.contactsaver.MainActivity$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.onCreate$lambda$18$lambda$17$lambda$16(progressBar, textView, button, button2, iIntValue, i, this$0, iIntValue2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$18$lambda$17$lambda$16(ProgressBar progressBar, TextView textView, Button button, Button button2, int i, int i2, MainActivity this$0, int i3) {
        String str;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        progressBar.setVisibility(8);
        textView.setVisibility(8);
        button.setEnabled(true);
        button2.setEnabled(true);
        if (i <= 0) {
            Toast.makeText(this$0, "0 saved — numbers already in phonebook or save failed", 1).show();
            return;
        }
        if (i2 == 0) {
            str = " — next series: " + (ContactStore.INSTANCE.seriesCurrent(this$0) + 1);
        } else {
            str = "";
        }
        Toast.makeText(this$0, "Saved " + i + " contacts" + (i3 > 0 ? " (" + i3 + " skipped)" : "") + str, 1).show();
        ContactStore.INSTANCE.clear(this$0);
        this$0.refreshList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$19(MainActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ContactStore.INSTANCE.clear(this$0);
        this$0.refreshList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2(MainActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$3(MainActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (Settings.canDrawOverlays(this$0)) {
            Toast.makeText(this$0, "Overlay permission already granted ✅", 0).show();
        } else {
            this$0.startActivity(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + this$0.getPackageName())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$4(MainActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ContactStore.INSTANCE.setSource(this$0, CaptureService.PKG_WHATSAPP);
        this$0.refreshSourceButtons();
        this$0.refreshGrabLabel();
        Toast.makeText(this$0, "Source: WhatsApp", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$5(MainActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ContactStore.INSTANCE.setSource(this$0, CaptureService.PKG_WA_BUSINESS);
        this$0.refreshSourceButtons();
        this$0.refreshGrabLabel();
        Toast.makeText(this$0, "Source: WhatsApp Business", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$6(MainActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intent launchIntentForPackage = this$0.getPackageManager().getLaunchIntentForPackage(ContactStore.INSTANCE.source(this$0));
        if (launchIntentForPackage != null) {
            this$0.startActivity(launchIntentForPackage);
        } else {
            Toast.makeText(this$0, "Source app not installed — pick another", 1).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$7(MainActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!Settings.canDrawOverlays(this$0)) {
            this$0.startActivity(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + this$0.getPackageName())));
            Toast.makeText(this$0, "Grant 'Display over other apps' for the overlay", 1).show();
            return;
        }
        CaptureService companion = CaptureService.INSTANCE.getInstance();
        if (companion == null) {
            Toast.makeText(this$0, "Enable the accessibility service first", 1).show();
            return;
        }
        companion.startAutoScroll();
        Intent launchIntentForPackage = this$0.getPackageManager().getLaunchIntentForPackage(ContactStore.INSTANCE.source(this$0));
        if (launchIntentForPackage != null) {
            this$0.startActivity(launchIntentForPackage);
        } else {
            Toast.makeText(this$0, "Source app not installed — pick another", 1).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$8(MainActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        EditText editText = this$0.baseInput;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("baseInput");
            editText = null;
        }
        editText.setText("ToolsXPedia");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$9(MainActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        EditText editText = this$0.baseInput;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("baseInput");
            editText = null;
        }
        editText.setText("WhatsApp");
    }

    private final void refreshActiveState() {
        Button button = null;
        if (isCaptureActive()) {
            Button button2 = this.btnActive;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnActive");
                button2 = null;
            }
            button2.setBackgroundResource(R.drawable.brut_btn_green);
            Button button3 = this.btnActive;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnActive");
                button3 = null;
            }
            button3.setTextColor(-15658735);
            Button button4 = this.btnActive;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnActive");
            } else {
                button = button4;
            }
            button.setText("ACTIVE ✓ — TAP TO OPEN A11Y SETTINGS");
            return;
        }
        Button button5 = this.btnActive;
        if (button5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnActive");
            button5 = null;
        }
        button5.setBackgroundResource(R.drawable.brut_btn_black);
        Button button6 = this.btnActive;
        if (button6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnActive");
            button6 = null;
        }
        button6.setTextColor(-1);
        Button button7 = this.btnActive;
        if (button7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnActive");
        } else {
            button = button7;
        }
        button.setText("INACTIVE — ENABLE CAPTURE");
    }

    private final void refreshGrabLabel() {
        String str = Intrinsics.areEqual(ContactStore.INSTANCE.source(this), CaptureService.PKG_WHATSAPP) ? "WHATSAPP" : "WA BIZ";
        Button button = this.btnGrab;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnGrab");
            button = null;
        }
        button.setText("GRAB → OPEN " + str);
    }

    private final void refreshList() {
        List<String> listNumbers = ContactStore.INSTANCE.numbers(this);
        ArrayAdapter<String> arrayAdapter = this.adapter;
        TextView textView = null;
        if (arrayAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            arrayAdapter = null;
        }
        arrayAdapter.clear();
        ArrayAdapter<String> arrayAdapter2 = this.adapter;
        if (arrayAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            arrayAdapter2 = null;
        }
        arrayAdapter2.addAll(listNumbers);
        ArrayAdapter<String> arrayAdapter3 = this.adapter;
        if (arrayAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            arrayAdapter3 = null;
        }
        arrayAdapter3.notifyDataSetChanged();
        String str = Intrinsics.areEqual(ContactStore.INSTANCE.source(this), CaptureService.PKG_WHATSAPP) ? "WhatsApp" : "WhatsApp Business";
        TextView textView2 = this.statusTv;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusTv");
        } else {
            textView = textView2;
        }
        textView.setText(listNumbers.size() + " captured — open " + str + ", scroll the chat list, then come back. Series next: " + (ContactStore.INSTANCE.seriesCurrent(this) + 1));
    }

    private final void refreshPermButtons() {
        boolean z = ContextCompat.checkSelfPermission(this, "android.permission.READ_CONTACTS") == 0;
        boolean zIsCaptureActive = isCaptureActive();
        boolean zCanDrawOverlays = Settings.canDrawOverlays(this);
        View viewFindViewById = findViewById(R.id.btn_perm);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        setPermButton((Button) viewFindViewById, z, "CONTACTS");
        View viewFindViewById2 = findViewById(R.id.btn_a11y);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        setPermButton((Button) viewFindViewById2, zIsCaptureActive, "CAPTURE");
        View viewFindViewById3 = findViewById(R.id.btn_overlay);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        setPermButton((Button) viewFindViewById3, zCanDrawOverlays, "OVERLAY");
        refreshActiveState();
    }

    private final void refreshSourceButtons() {
        String strSource = ContactStore.INSTANCE.source(this);
        Button button = this.btnWhatsApp;
        Button button2 = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnWhatsApp");
            button = null;
        }
        button.setBackgroundResource(Intrinsics.areEqual(strSource, CaptureService.PKG_WHATSAPP) ? R.drawable.brut_btn_green : R.drawable.brut_btn_white);
        Button button3 = this.btnWaBusiness;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnWaBusiness");
            button3 = null;
        }
        button3.setBackgroundResource(Intrinsics.areEqual(strSource, CaptureService.PKG_WA_BUSINESS) ? R.drawable.brut_btn_green : R.drawable.brut_btn_white);
        Button button4 = this.btnWhatsApp;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnWhatsApp");
            button4 = null;
        }
        button4.setTextColor(-15658735);
        Button button5 = this.btnWaBusiness;
        if (button5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnWaBusiness");
        } else {
            button2 = button5;
        }
        button2.setTextColor(-15658735);
    }

    private final void setPermButton(Button b, boolean granted, String label) {
        if (granted) {
            b.setText("✅ " + label);
            b.setEnabled(false);
            b.setAlpha(0.45f);
        } else {
            b.setText(label + " — GRANT");
            b.setEnabled(true);
            b.setAlpha(1.0f);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        View viewFindViewById = findViewById(R.id.status);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.statusTv = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.list);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.listView = (ListView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.prefix);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.baseInput = (EditText) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.btn_active);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.btnActive = (Button) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.btn_whatsapp);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.btnWhatsApp = (Button) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.btn_wabusiness);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.btnWaBusiness = (Button) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.btn_grab);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.btnGrab = (Button) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.naming_group);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.namingGroup = (RadioGroup) viewFindViewById8;
        this.adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, new ArrayList());
        ListView listView = this.listView;
        Button button = null;
        if (listView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listView");
            listView = null;
        }
        ArrayAdapter<String> arrayAdapter = this.adapter;
        if (arrayAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            arrayAdapter = null;
        }
        listView.setAdapter((ListAdapter) arrayAdapter);
        Button button2 = this.btnActive;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnActive");
            button2 = null;
        }
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.aether.contactsaver.MainActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$0(this.f$0, view);
            }
        });
        ((Button) findViewById(R.id.btn_perm)).setOnClickListener(new View.OnClickListener() { // from class: com.aether.contactsaver.MainActivity$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$1(this.f$0, view);
            }
        });
        ((Button) findViewById(R.id.btn_a11y)).setOnClickListener(new View.OnClickListener() { // from class: com.aether.contactsaver.MainActivity$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$2(this.f$0, view);
            }
        });
        ((Button) findViewById(R.id.btn_overlay)).setOnClickListener(new View.OnClickListener() { // from class: com.aether.contactsaver.MainActivity$$ExternalSyntheticLambda13
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$3(this.f$0, view);
            }
        });
        Button button3 = this.btnWhatsApp;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnWhatsApp");
            button3 = null;
        }
        button3.setOnClickListener(new View.OnClickListener() { // from class: com.aether.contactsaver.MainActivity$$ExternalSyntheticLambda14
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$4(this.f$0, view);
            }
        });
        Button button4 = this.btnWaBusiness;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnWaBusiness");
            button4 = null;
        }
        button4.setOnClickListener(new View.OnClickListener() { // from class: com.aether.contactsaver.MainActivity$$ExternalSyntheticLambda15
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$5(this.f$0, view);
            }
        });
        Button button5 = this.btnGrab;
        if (button5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnGrab");
        } else {
            button = button5;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.aether.contactsaver.MainActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$6(this.f$0, view);
            }
        });
        ((Button) findViewById(R.id.btn_auto)).setOnClickListener(new View.OnClickListener() { // from class: com.aether.contactsaver.MainActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$7(this.f$0, view);
            }
        });
        ((Button) findViewById(R.id.preset_txp)).setOnClickListener(new View.OnClickListener() { // from class: com.aether.contactsaver.MainActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$8(this.f$0, view);
            }
        });
        ((Button) findViewById(R.id.preset_wa)).setOnClickListener(new View.OnClickListener() { // from class: com.aether.contactsaver.MainActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$9(this.f$0, view);
            }
        });
        ((Button) findViewById(R.id.preset_wab)).setOnClickListener(new View.OnClickListener() { // from class: com.aether.contactsaver.MainActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$10(this.f$0, view);
            }
        });
        ((Button) findViewById(R.id.btn_export)).setOnClickListener(new View.OnClickListener() { // from class: com.aether.contactsaver.MainActivity$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$15(this.f$0, view);
            }
        });
        ((Button) findViewById(R.id.btn_save)).setOnClickListener(new View.OnClickListener() { // from class: com.aether.contactsaver.MainActivity$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$18(this.f$0, view);
            }
        });
        ((Button) findViewById(R.id.btn_clear)).setOnClickListener(new View.OnClickListener() { // from class: com.aether.contactsaver.MainActivity$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$19(this.f$0, view);
            }
        });
        refreshList();
        refreshSourceButtons();
        refreshGrabLabel();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        refreshList();
        refreshPermButtons();
    }
}
