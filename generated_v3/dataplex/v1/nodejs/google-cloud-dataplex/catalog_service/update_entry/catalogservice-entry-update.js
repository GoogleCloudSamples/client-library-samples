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

// [START dataplex_v1_catalogservice_entry_update]
'use strict';

const {CatalogServiceClient} = require('@google-cloud/dataplex');

const client = new CatalogServiceClient();

/**
 * Updates an existing entry in Dataplex Catalog.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'us-central1' or 'global').
 * @param {string} entryGroupId - The ID of the EntryGroup containing the entry.
 * @param {string} entryId - The ID of the Entry to update.
 */
async function updateEntry(projectId, locationId, entryGroupId, entryId) {
  try {
    const entry = {
      name: `projects/${projectId}/locations/${locationId}/entryGroups/${entryGroupId}/entries/${entryId}`,
      entrySource: {
        description: 'Updated description for the catalog entry',
      },
    };

    const updateMask = {
      paths: ['entry_source.description'],
    };

    const request = {
      entry,
      updateMask,
    };

    const [response] = await client.updateEntry(request);
    console.log(`Updated entry: ${response.name}`);
  } catch (err) {
    console.error(
      `error: failed to update entry ${entryId} in entryGroup ${entryGroupId} (project=${projectId}, location=${locationId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { updateEntry };
// [END dataplex_v1_catalogservice_entry_update]