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

// [START monitoring_v3_notificationchannelservice_notificationchannel_get]
'use strict';

const {NotificationChannelServiceClient} = require('@google-cloud/monitoring');
const {status} = require('@grpc/grpc-js');

const client = new NotificationChannelServiceClient();

/**
 * Retrieves a notification channel by its resource name.
 *
 * @param {string} notificationChannelId - The server-generated ID of the notification channel.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function getNotificationChannel(notificationChannelId, projectId) {
  try {
    const name = `projects/${projectId}/notificationChannels/${notificationChannelId}`;
    const request = {
      name,
    };

    const [notificationChannel] = await client.getNotificationChannel(request);

    console.log(`Retrieved notification channel: ${notificationChannel.name}`);
    console.log(`Display name: ${notificationChannel.displayName}`);
    console.log(`Type: ${notificationChannel.type}`);

    return notificationChannel;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Notification channel not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied while accessing notification channel: ${err.message}`);
    } else {
      console.error(`Failed to retrieve notification channel: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getNotificationChannel };
// [END monitoring_v3_notificationchannelservice_notificationchannel_get]