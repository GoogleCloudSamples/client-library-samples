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

// [START apihub_v1_runtimeprojectattachmentservice_runtimeprojectattachment_get]
'use strict';

const {RuntimeProjectAttachmentServiceClient} = require('@google-cloud/apihub');
const {status} = require('@grpc/grpc-js');

const client = new RuntimeProjectAttachmentServiceClient();

/**
 * Retrieves a runtime project attachment from API Hub.
 *
 * @param {string} projectId - The Google Cloud project ID of the API Hub host project.
 * @param {string} locationId - The Google Cloud location ID where API Hub is deployed.
 * @param {string} runtimeProjectAttachmentId - The ID of the runtime project attachment to retrieve.
 */
async function getRuntimeProjectAttachment(projectId, locationId, runtimeProjectAttachmentId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/runtimeProjectAttachments/${runtimeProjectAttachmentId}`;
    const request = {
      name,
    };

    const [response] = await client.getRuntimeProjectAttachment(request);
    if (response.createTime) {
      console.log(`Create Time: ${response.createTime.seconds}`);
    }
    console.log(`Name: ${response.name}`);
    console.log(`Runtime Project: ${response.runtimeProject}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: runtime project attachment not found (projectId=${projectId}, locationId=${locationId}, runtimeProjectAttachmentId=${runtimeProjectAttachmentId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (projectId=${projectId}, locationId=${locationId}, runtimeProjectAttachmentId=${runtimeProjectAttachmentId}): ${err.message}`);
    } else {
      console.error(`error: getRuntimeProjectAttachment failed (projectId=${projectId}, locationId=${locationId}, runtimeProjectAttachmentId=${runtimeProjectAttachmentId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getRuntimeProjectAttachment };
// [END apihub_v1_runtimeprojectattachmentservice_runtimeprojectattachment_get]