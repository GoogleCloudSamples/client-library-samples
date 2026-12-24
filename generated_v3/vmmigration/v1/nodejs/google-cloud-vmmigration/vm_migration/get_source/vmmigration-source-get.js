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

// [START vmmigration_v1_vmmigration_source_get]

const {VmMigrationClient} = require('@google-cloud/vmmigration');
const {status} = require('@grpc/grpc-js');

const client = new VmMigrationClient();

/**
 * Use the getSource method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the source is located.
 * @param {string} sourceId - The ID of the Source resource. This is user-defined upon creation.
 */
async function getSource(projectId, locationId, sourceId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/sources/${sourceId}`;
    const [source] = await client.getSource({name});

    console.log(`Source name: ${source.name}`);
    console.log(`Source description: ${source.description || 'No description provided'}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetSource request failed for source ${sourceId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END vmmigration_v1_vmmigration_source_get]

module.exports = { getSource };