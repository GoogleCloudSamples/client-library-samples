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

// [START translate_v3_translationservice_glossaryentry_update]

const {TranslationServiceClient} = require('@google-cloud/translate');
const {status} = require('@grpc/grpc-js');

const client = new TranslationServiceClient();

/**
 * Use the updateGlossaryEntry method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region.
 * @param {string} glossaryId - The ID of the glossary containing the entry.
 * @param {string} glossaryEntryId - The identifier of the glossary entry to update.
 */
async function updateGlossaryEntry(projectId, locationId, glossaryId, glossaryEntryId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/glossaries/${glossaryId}/glossaryEntries/${glossaryEntryId}`;
    const [glossaryEntry] = await client.getGlossaryEntry({name});

    // UpdateGlossaryEntry replaces the entire resource, so preserve existing terms
    glossaryEntry.description = 'Updated glossary entry description';

    const [response] = await client.updateGlossaryEntry({glossaryEntry});
    console.log(`Updated glossary entry: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateGlossaryEntry failed for entry ${glossaryEntryId} in glossary ${glossaryId}, project ${projectId}, location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END translate_v3_translationservice_glossaryentry_update]

module.exports = { updateGlossaryEntry };