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

// [START translate_v3_translationservice_glossaryentries_list]

const {TranslationServiceClient} = require('@google-cloud/translate');
const {status} = require('@grpc/grpc-js');

const client = new TranslationServiceClient();

/**
 * Use the listGlossaryEntries method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the glossary is located (e.g., 'us-central1').
 * @param {string} glossaryId - The identifier of the glossary whose entries to list.
 */
async function listGlossaryEntries(projectId, locationId, glossaryId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/glossaries/${glossaryId}`;
    const request = {
      parent,
    };

    const [entries] = await client.listGlossaryEntries(request);

    for (const entry of entries) {
      console.log(`Glossary entry: ${entry.name}`);
      if (entry.termsPair) {
        console.log(`  Source term: ${entry.termsPair.sourceTerm.text}`);
        console.log(`  Target term: ${entry.termsPair.targetTerm.text}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListGlossaryEntries request failed for glossary ${glossaryId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END translate_v3_translationservice_glossaryentries_list]

module.exports = { listGlossaryEntries };