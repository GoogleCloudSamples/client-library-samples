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

// [START memorystore_v1_memorystore_finish_migration]
'use strict';

const {MemorystoreClient} = require('@google-cloud/memorystore');

const client = new MemorystoreClient({fallback: true});

/**
 * Finalizes the migration of a Memorystore instance so it stops replicating
 * from the source instance and allows both reads and writes.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the Memorystore instance is located (for example, 'us-central1').
 * @param {string} instanceId - The ID of the Memorystore instance (for example, 'example-instance'). Must be 4 to 63 characters, start with a lowercase letter or digit, and contain only lowercase letters, digits, and hyphens.
 */
async function finishMigration(projectId, locationId, instanceId) {
  const name = `projects/${projectId}/locations/${locationId}/instances/${instanceId}`;
  try {
    const request = {
      name,
    };

    const [operation] = await client.finishMigration(request);
    console.log(`Waiting for operation ${operation.name} to complete...`);

    const [response] = await operation.promise();
    console.log(`Resource ID: ${response.name || name}`);
    if (response.createTime && response.createTime.seconds) {
      const createDate = new Date(Number(response.createTime.seconds) * 1000).toISOString();
      console.log(`Creation Date: ${createDate}`);
    }
    if (response.engineVersion !== undefined) {
      console.log(`Engine Version: ${response.engineVersion}`);
    }
    if (response.state !== undefined) {
      console.log(`State: ${response.state}`);
    }
    if (response.uid !== undefined) {
      console.log(`UID: ${response.uid}`);
    }
  } catch (err) {
    console.error(
      `error: finishMigration failed for project=${projectId} location=${locationId} instance=${instanceId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { finishMigration };
// [END memorystore_v1_memorystore_finish_migration]