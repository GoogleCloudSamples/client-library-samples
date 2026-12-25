// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.cloud.monitoring.v3;

// [START monitoring_v3_notificationchannelservice_notificationchannel_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.monitoring.v3.NotificationChannelServiceClient;
import com.google.monitoring.v3.NotificationChannel;
import com.google.monitoring.v3.NotificationChannelName;
import java.io.IOException;

public class GetNotificationChannel {

  public static void main(String[] args) throws Exception {
    String notificationChannelId = "example-notification-channel-id";
    String projectId = "example-project-id";
    getNotificationChannel(notificationChannelId, projectId);
  }

  public static void getNotificationChannel(String notificationChannelId, String projectId)
      throws Exception {
    // Initialize the client using Application Default Credentials
    try (NotificationChannelServiceClient client = NotificationChannelServiceClient.create()) {
      String name = NotificationChannelName.of(projectId, notificationChannelId).toString();

      NotificationChannel channel = client.getNotificationChannel(name);

      System.out.println("Retrieved notification channel: " + channel.getName());
      System.out.println("Display name: " + channel.getDisplayName());
      System.out.println("Channel type: " + channel.getType());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetNotificationChannel request failed for notification channel "
              + notificationChannelId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to initialize NotificationChannelServiceClient: " + e.getMessage());
    }
  }
}
// [END monitoring_v3_notificationchannelservice_notificationchannel_get]