
package io.ionic.starter;

import android.content.Intent;
import android.os.Bundle;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
	}

	// This method can be called from JS via a Capacitor plugin or JS bridge
	public void launchFlutter() {
		Intent intent = new Intent(this, getFlutterActivityClass());
		startActivity(intent);
	}

	private Class<?> getFlutterActivityClass() {
		try {
			return Class.forName("io.flutter.embedding.android.FlutterActivity");
		} catch (ClassNotFoundException e) {
			throw new RuntimeException("FlutterActivity class not found. Did you build the Flutter module?", e);
		}
	}
}
