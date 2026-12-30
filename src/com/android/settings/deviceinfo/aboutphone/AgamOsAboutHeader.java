/*
 * SPDX-License-Identifier: Apache-2.0
 */

package com.android.settings.deviceinfo.aboutphone;

import android.content.Context;
import android.os.Build;
import android.os.SystemProperties;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.android.settings.R;

/** Displays the device identity and AgamOS release in the About Phone header. */
public class AgamOsAboutHeader extends LinearLayout {

    public AgamOsAboutHeader(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override
    protected void onFinishInflate() {
        super.onFinishInflate();
        String deviceName = Settings.Global.getString(getContext().getContentResolver(),
                Settings.Global.DEVICE_NAME);
        TextView name = requireViewById(R.id.agamos_device_name);
        name.setText(TextUtils.isEmpty(deviceName) ? Build.MODEL : deviceName);
        TextView model = requireViewById(R.id.agamos_model);
        model.setText(Build.MODEL);
        TextView release = requireViewById(R.id.agamos_release);
        String version = SystemProperties.get("ro.lineage.build.version");
        release.setText(version.isEmpty() ? getContext().getString(R.string.unknown)
                : getContext().getString(R.string.agamos_version_summary, version));
    }
}
