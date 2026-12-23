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

// [START dataplex_v1_catalogservice_entrygroup_update]

const {CatalogServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new CatalogServiceClient();

/**
 * Use the updateEntryGroup method
 *
 * @param {string} projectId - The Google Cloud project ID containing the entry group.
 * @param {string} locationId - The Google Cloud region or location ID where the entry group is located.
 * @param {string} entryGroupId - The identifier of the entry group to update.
 */
async function updateEntryGroup(projectId, locationId, entryGroupId) {
  try {
    const updateMask = {
      paths: ['description'],
    };
    const entryGroup = {
      name: client.entryGroupPath(projectId, locationId, entryGroupId),
      description: 'Updated description for the entry group',
    };

    const request = {
      entryGroup,
      updateMask,
    };

    const [operation] = await client.updateEntryGroup(request);
    const [response] = await operation.promise();

    console.log(`Updated entry group: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: UpdateEntryGroup request failed for entry group ${entryGroupId} in location ${locationId} and project ${projectId}: ${err.message}`
    );
  }
}

// [END dataplex_v1_catalogservice_entrygroup_update]

module.exports = { updateEntryGroup };