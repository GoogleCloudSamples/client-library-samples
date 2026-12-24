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

// [START vmmigration_v1_vmmigration_source_update]

const {VmMigrationClient} = require('@google-cloud/vmmigration');
const {status} = require('@grpc/grpc-js');

const client = new VmMigrationClient();

/**
 * Use the updateSource method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region for the migration source.
 * @param {string} sourceId - The identifier of the migration source to update.
 */
async function updateSource(projectId, locationId, sourceId) {
  try {
    const source = {
      name: `projects/${projectId}/locations/${locationId}/sources/${sourceId}`,
      description: 'Updated migration source description',
    };
    const updateMask = {
      paths: ['description'],
    };

    const [operation] = await client.updateSource({
      source,
      updateMask,
    });
    const [response] = await operation.promise();

    console.log(`Updated source: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateSource request failed for source ${sourceId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END vmmigration_v1_vmmigration_source_update]

module.exports = { updateSource };