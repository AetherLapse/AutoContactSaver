package com.aether.contactsaver;

import android.widget.ProgressBar;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "done", "", "total", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
final class MainActivity$onCreate$13$1$1 extends Lambda implements Function2<Integer, Integer, Unit> {
    final /* synthetic */ ProgressBar $progressBar;
    final /* synthetic */ TextView $progressTv;
    final /* synthetic */ MainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivity$onCreate$13$1$1(MainActivity mainActivity, ProgressBar progressBar, TextView textView) {
        super(2);
        this.this$0 = mainActivity;
        this.$progressBar = progressBar;
        this.$progressTv = textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(ProgressBar progressBar, int i, TextView textView, int i2) {
        progressBar.setProgress(i);
        textView.setText("Saving… " + i + "/" + i2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
        invoke(num.intValue(), num2.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(final int i, final int i2) {
        MainActivity mainActivity = this.this$0;
        final ProgressBar progressBar = this.$progressBar;
        final TextView textView = this.$progressTv;
        mainActivity.runOnUiThread(new Runnable() { // from class: com.aether.contactsaver.MainActivity$onCreate$13$1$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity$onCreate$13$1$1.invoke$lambda$0(progressBar, i, textView, i2);
            }
        });
    }
}
