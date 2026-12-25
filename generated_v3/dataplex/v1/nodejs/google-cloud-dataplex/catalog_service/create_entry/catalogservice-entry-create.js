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

// [START dataplex_v1_catalogservice_entry_create]

const {CatalogServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new CatalogServiceClient();

/**
 * Use the createEntry method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the resources are located.
 * @param {string} entryGroupId - The identifier of the existing entry group that will contain the entry.
 * @param {string} entryId - The caller-chosen identifier of the entry to create. Must be unique within the entry group.
 * @param {string} entryTypeId - The identifier of the existing entry type used to define this entry.
 */
async function createEntry(projectId, locationId, entryGroupId, entryId, entryTypeId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/entryGroups/${entryGroupId}`;
    const entry = {
      entryType: `projects/${projectId}/locations/${locationId}/entryTypes/${entryTypeId}`,
      entrySource: {
        displayName: 'Example Entry',
        description: 'Metadata entry created with Dataplex CatalogService',
      },
    };

    const request = {
      parent,
      entryId,
      entry,
    };

    const [createdEntry] = await client.createEntry(request);
    console.log(`Created entry: ${createdEntry.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the entry ID does not already exist in the entry group: ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parent entry group and entry type exist: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateEntry request failed for entry ${entryId} in entry group ${entryGroupId} in location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dataplex_v1_catalogservice_entry_create]

module.exports = { createEntry };