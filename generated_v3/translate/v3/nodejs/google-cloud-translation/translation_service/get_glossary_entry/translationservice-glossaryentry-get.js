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

// [START translate_v3_translationservice_glossaryentry_get]
'use strict';

const {TranslationServiceClient} = require('@google-cloud/translate');
const {status} = require('@grpc/grpc-js');

const client = new TranslationServiceClient();

/**
 * Retrieve a glossary entry by its resource name.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the glossary resides (for example, 'us-central1').
 * @param {string} glossaryId - The identifier of the parent glossary.
 * @param {string} glossaryEntryId - The identifier of the glossary entry to retrieve.
 */
async function getGlossaryEntry(projectId, locationId, glossaryId, glossaryEntryId) {
  const name = `projects/${projectId}/locations/${locationId}/glossaries/${glossaryId}/glossaryEntries/${glossaryEntryId}`;

  try {
    const request = {
      name,
    };

    const [response] = await client.getGlossaryEntry(request);

    console.log(`Glossary entry retrieved: ${response.name}`);
    if (response.description) {
      console.log(`Description: ${response.description}`);
    }
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Glossary entry not found: ${name}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied accessing glossary entry: ${name}`);
    } else {
      console.error(`Failed to retrieve glossary entry: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getGlossaryEntry };
// [END translate_v3_translationservice_glossaryentry_get]