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

// [START memorystore_v1beta_memorystore_start_migration]
'use strict';

const {MemorystoreClient} = require('@google-cloud/memorystore').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new MemorystoreClient();

/**
 * Start migrating a self-managed source instance to a target Memorystore instance.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} instanceId - ID of the target Memorystore instance (for example, 'example-instance-id'). Sourced from an existing instance.
 * @param {string} networkAttachmentId - ID of the Private Service Connect Network Attachment (for example, 'example-network-attachment'). Sourced from an existing Network Attachment in the same project and region.
 */
async function startMigration(projectId, locationId, instanceId, networkAttachmentId) {
  try {
    const selfManagedSource = {
      ipAddress: '10.10.0.2',
      port: 6379,
      networkAttachment: `projects/${projectId}/regions/${locationId}/networkAttachments/${networkAttachmentId}`,
    };
    const name = `projects/${projectId}/locations/${locationId}/instances/${instanceId}`;

    const request = {
      name,
      selfManagedSource,
    };

    console.log(`Starting migration for instance: ${name}`);
    const [operation] = await client.startMigration(request);
    console.log(`Operation initiated: ${operation.name}. Waiting for completion...`);

    const [response] = await operation.promise();
    console.log(`Migration completed for instance: ${response.name || name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Resource not found (projectId=${projectId}, locationId=${locationId}, instanceId=${instanceId}, networkAttachmentId=${networkAttachmentId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Precondition failed (projectId=${projectId}, locationId=${locationId}, instanceId=${instanceId}, networkAttachmentId=${networkAttachmentId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument (projectId=${projectId}, locationId=${locationId}, instanceId=${instanceId}, networkAttachmentId=${networkAttachmentId}): ${err.message}`);
    } else {
      console.error(`error: Failed to start migration (projectId=${projectId}, locationId=${locationId}, instanceId=${instanceId}, networkAttachmentId=${networkAttachmentId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { startMigration };
// [END memorystore_v1beta_memorystore_start_migration]