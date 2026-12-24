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

// [START monitoring_v3_notificationchannelservice_notificationchannel_update]
'use strict';

const {NotificationChannelServiceClient} = require('@google-cloud/monitoring');
const {status} = require('@grpc/grpc-js');

const client = new NotificationChannelServiceClient();

/**
 * Updates the display name of an existing Cloud Monitoring notification channel.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} notificationChannelId - The server-assigned ID of the notification channel to update.
 */
async function updateNotificationChannel(projectId, notificationChannelId) {
  try {
    const notificationChannel = {
      name: `projects/${projectId}/notificationChannels/${notificationChannelId}`,
      displayName: 'Updated Notification Channel',
    };
    const updateMask = {
      paths: ['display_name'],
    };

    const request = {
      notificationChannel,
      updateMask,
    };

    const [response] = await client.updateNotificationChannel(request);

    console.log(`Updated notification channel: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: notification channel ${notificationChannelId} in project ${projectId} was not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied while updating channel ${notificationChannelId} in project ${projectId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument supplied for channel ${notificationChannelId} in project ${projectId}: ${err.message}`);
    } else {
      console.error(`error: failed to update notification channel ${notificationChannelId} in project ${projectId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateNotificationChannel };
// [END monitoring_v3_notificationchannelservice_notificationchannel_update]