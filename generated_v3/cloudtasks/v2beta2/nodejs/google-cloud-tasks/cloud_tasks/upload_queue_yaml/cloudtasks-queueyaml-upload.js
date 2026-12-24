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

// [START cloudtasks_v2beta2_cloudtasks_upload_queue_yaml]

const {CloudTasksClient} = require('@google-cloud/tasks').v2beta2;
const {status} = require('@grpc/grpc-js');

const client = new CloudTasksClient();

/**
 * Uploads a queue configuration YAML file to Google Cloud Tasks.
 *
 * @param {string} projectId - The Google Cloud project ID against which to make the request.
 */
async function uploadQueueYaml(projectId) {
  try {
    const httpBody = {
      contentType: 'text/yaml',
      data: Buffer.from('queue:\n- name: example-queue\n  rate: 5/s'),
    };

    const request = {
      appId: projectId,
      httpBody,
    };

    await client.uploadQueueYaml(request);
    console.log(`Successfully uploaded queue configuration for project ${projectId}.`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the App Engine application exists and the project ID is correct: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Check that the queue YAML format and settings are valid: ${err.message}`
      );
    } else {
      console.error(
        `Error: UploadQueueYaml request failed for project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END cloudtasks_v2beta2_cloudtasks_upload_queue_yaml]

module.exports = { uploadQueueYaml };