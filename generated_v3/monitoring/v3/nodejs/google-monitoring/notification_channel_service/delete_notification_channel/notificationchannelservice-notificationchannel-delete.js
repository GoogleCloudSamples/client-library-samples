/**
 * Copyright 2026 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

'use strict';

// [START monitoring_v3_notificationchannelservice_notificationchannel_delete]

const {NotificationChannelServiceClient} = require('@google-cloud/monitoring');
const {status} = require('@grpc/grpc-js');

const client = new NotificationChannelServiceClient();

/**
 * Use the deleteNotificationChannel method
 *
 * @param {string} notificationChannelId - The server-generated ID of the notification channel to delete.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function deleteNotificationChannel(notificationChannelId, projectId) {
  try {
    const name = `projects/${projectId}/notificationChannels/${notificationChannelId}`;
    const request = {
      name,
    };

    await client.deleteNotificationChannel(request);
    console.log(`Deleted notification channel: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the notification channel exists and the notification channel ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: DeleteNotificationChannel request failed for notification channel ${notificationChannelId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END monitoring_v3_notificationchannelservice_notificationchannel_delete]

module.exports = { deleteNotificationChannel };