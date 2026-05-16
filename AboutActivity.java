package com.galxycardbby;
import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;
import android.view.Gravity;

public class AboutActivity extends Activity {
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		TextView tv = new TextView(this);
		tv.setText("BOBOIBOY GALAXY CARD\n\nDeveloper: Moh. Bima Riski R.\nPartner: Iccha\n\nVersi Native v1.0");
		tv.setTextColor(0xFFFFFFFF);
		tv.setGravity(Gravity.CENTER);
		tv.setBackgroundColor(0xFF111111);
		setContentView(tv);
	}
}