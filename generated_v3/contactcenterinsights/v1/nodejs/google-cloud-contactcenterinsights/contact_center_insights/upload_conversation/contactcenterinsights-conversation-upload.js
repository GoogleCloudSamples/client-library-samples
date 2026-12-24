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

// [START contactcenterinsights_v1_contactcenterinsights_upload_conversation]

const {ContactCenterInsightsClient} = require('@google-cloud/contact-center-insights');
const {status} = require('@grpc/grpc-js');

const client = new ContactCenterInsightsClient();

/**
 * Use the uploadConversation method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'us-central1').
 * @param {string} conversationId - Optional caller-chosen ID for the new conversation (4-64 characters matching '^[a-z0-9-]{4,64}$'). If omitted, the service generates an ID.
 * @param {string} audioUri - The Cloud Storage URI of the conversation audio file (for example, 'gs://bucket_name/audio.wav').
 */
async function uploadConversation(projectId, locationId, conversationId, audioUri) {
  try {
    const conversation = {
      medium: 'PHONE_CALL',
      dataSource: {
        gcsSource: {
          audioUri,
        },
      },
    };
    const parent = `projects/${projectId}/locations/${locationId}`;

    const request = {
      parent,
      conversation,
    };

    if (conversationId) {
      request.conversationId = conversationId;
    }

    const [operation] = await client.uploadConversation(request);
    const [response] = await operation.promise();

    console.log(`Uploaded conversation: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`Error: Verify that the conversation ID is unique: ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`Error: Verify that the Cloud Storage audio file exists and is accessible: ${err.message}`);
    } else {
      console.error(`Error: UploadConversation request failed for conversation ${conversationId} in project ${projectId} and location ${locationId}: ${err.message}`);
    }
  }
}

// [END contactcenterinsights_v1_contactcenterinsights_upload_conversation]

module.exports = { uploadConversation };