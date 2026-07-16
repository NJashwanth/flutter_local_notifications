package com.dexterous.flutterlocalnotifications;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.robolectric.Shadows.shadowOf;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;

import androidx.test.core.app.ApplicationProvider;

import com.dexterous.flutterlocalnotifications.models.NotificationDetails;
import com.dexterous.flutterlocalnotifications.models.NotificationStyle;
import com.dexterous.flutterlocalnotifications.models.styles.DefaultStyleInformation;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;

@RunWith(RobolectricTestRunner.class)
public class FlutterLocalNotificationsPluginTest {

  private Context context;

  @Before
  public void setUp() {
    context = ApplicationProvider.getApplicationContext();

    // Register a launcher activity so that getLaunchIntentForPackage returns a
    // non-null intent when the notification's content intent is built.
    Intent launchIntent = new Intent(Intent.ACTION_MAIN, null);
    launchIntent.addCategory(Intent.CATEGORY_LAUNCHER);
    launchIntent.setPackage(context.getPackageName());
    ResolveInfo resolveInfo = new ResolveInfo();
    resolveInfo.activityInfo = new ActivityInfo();
    resolveInfo.activityInfo.packageName = context.getPackageName();
    resolveInfo.activityInfo.name = "MainActivity";
    shadowOf(context.getPackageManager()).addResolveInfoForIntent(launchIntent, resolveInfo);
  }

  private NotificationDetails createNotificationDetails(Boolean receiveDismissEvents) {
    NotificationDetails details = new NotificationDetails();
    details.id = 1;
    details.channelId = "channelId";
    details.channelName = "channelName";
    details.importance = 3;
    details.channelShowBadge = true;
    details.priority = 0;
    details.playSound = false;
    details.enableVibration = false;
    details.enableLights = false;
    details.style = NotificationStyle.Default;
    details.styleInformation = new DefaultStyleInformation(false, false);
    details.iconResourceId = android.R.drawable.ic_dialog_info;
    details.receiveDismissEvents = receiveDismissEvents;
    return details;
  }

  @Test
  public void createNotification_setsDeleteIntent_whenReceiveDismissEventsIsTrue() {
    NotificationDetails details = createNotificationDetails(true);

    Notification notification =
        FlutterLocalNotificationsPlugin.createNotification(context, details);

    assertNotNull(notification.deleteIntent);
  }

  @Test
  public void createNotification_hasNoDeleteIntent_whenReceiveDismissEventsIsFalse() {
    NotificationDetails details = createNotificationDetails(false);

    Notification notification =
        FlutterLocalNotificationsPlugin.createNotification(context, details);

    assertNull(notification.deleteIntent);
  }

  @Test
  public void createNotification_hasNoDeleteIntent_whenReceiveDismissEventsIsNull() {
    NotificationDetails details = createNotificationDetails(null);

    Notification notification =
        FlutterLocalNotificationsPlugin.createNotification(context, details);

    assertNull(notification.deleteIntent);
  }
}
