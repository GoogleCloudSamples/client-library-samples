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

// [START memorystore_v1beta_memorystore_backup_instance]
'use strict';

const {MemorystoreClient} = require('@google-cloud/memorystore').v1beta;

const client = new MemorystoreClient();

/**
 * Back up a Memorystore instance.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} instanceId - The ID of the Memorystore instance to back up (for example, 'example-instance').
 */
async function backupInstance(projectId, locationId, instanceId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/instances/${instanceId}`;

    const request = {
      name,
    };

    const [operation] = await client.backupInstance(request);
    console.log(`Backup operation initiated for ${name}. Waiting for operation to complete...`);

    const [response] = await operation.promise();
    console.log(`Backup completed successfully: ${response.name}`);
  } catch (err) {
    console.error(
      `error: failed to back up instance ${instanceId} in projects/${projectId}/locations/${locationId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { backupInstance };
// [END memorystore_v1beta_memorystore_backup_instance]