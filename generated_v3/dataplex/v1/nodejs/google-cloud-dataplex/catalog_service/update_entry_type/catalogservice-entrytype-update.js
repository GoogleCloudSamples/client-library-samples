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

// [START dataplex_v1_catalogservice_entrytype_update]

const {CatalogServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new CatalogServiceClient();

/**
 * Use the updateEntryType method
 *
 * @param {string} projectId - The Google Cloud project ID containing the entry type.
 * @param {string} locationId - The Google Cloud region or 'global' location where the entry type is located.
 * @param {string} entryTypeId - The caller-chosen or existing identifier of the entry type to update.
 */
async function updateEntryType(projectId, locationId, entryTypeId) {
  try {
    const entryType = {
      name: `projects/${projectId}/locations/${locationId}/entryTypes/${entryTypeId}`,
      description: 'Updated entry type description',
    };
    const updateMask = {
      paths: ['description'],
    };

    const [operation] = await client.updateEntryType({
      entryType,
      updateMask,
    });
    const [response] = await operation.promise();

    console.log(`Updated entry type: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateEntryType request failed for entry type ${entryTypeId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dataplex_v1_catalogservice_entrytype_update]

module.exports = { updateEntryType };