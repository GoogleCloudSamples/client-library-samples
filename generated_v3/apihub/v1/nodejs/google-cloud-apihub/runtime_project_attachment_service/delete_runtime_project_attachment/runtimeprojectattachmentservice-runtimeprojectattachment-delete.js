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

// [START apihub_v1_runtimeprojectattachmentservice_runtimeprojectattachment_delete]

const {RuntimeProjectAttachmentServiceClient} = require('@google-cloud/apihub');
const {status} = require('@grpc/grpc-js');

const client = new RuntimeProjectAttachmentServiceClient();

/**
 * Use the deleteRuntimeProjectAttachment method
 *
 * @param {string} projectId - The Google Cloud host project ID.
 * @param {string} locationId - The Google Cloud location of the API Hub host project.
 * @param {string} runtimeProjectAttachmentId - The identifier of the runtime project attachment to delete.
 */
async function deleteRuntimeProjectAttachment(projectId, locationId, runtimeProjectAttachmentId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/runtimeProjectAttachments/${runtimeProjectAttachmentId}`;
    const request = {
      name,
    };

    await client.deleteRuntimeProjectAttachment(request);
    console.log(`Deleted runtime project attachment: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Error: Check that the resource exists and the ID is correct: ${err.message}`);
    } else {
      console.error(
        `Error: DeleteRuntimeProjectAttachment request failed for runtime project attachment ${runtimeProjectAttachmentId} in location ${locationId} of project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END apihub_v1_runtimeprojectattachmentservice_runtimeprojectattachment_delete]

module.exports = { deleteRuntimeProjectAttachment };