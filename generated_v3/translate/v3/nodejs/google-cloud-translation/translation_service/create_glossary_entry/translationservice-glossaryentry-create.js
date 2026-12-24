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

// [START translate_v3_translationservice_glossaryentry_create]
'use strict';

const {TranslationServiceClient} = require('@google-cloud/translate');
const {status} = require('@grpc/grpc-js');

const client = new TranslationServiceClient();

/**
 * Use the createGlossaryEntry method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the glossary resides (for example, 'us-central1').
 * @param {string} glossaryId - The caller-chosen or existing ID of the glossary under which to create the entry.
 */
async function createGlossaryEntry(projectId, locationId, glossaryId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/glossaries/${glossaryId}`;
    const glossaryEntry = {
      termsPair: {
        sourceTerm: {
          languageCode: 'en',
          text: 'account',
        },
        targetTerm: {
          languageCode: 'es',
          text: 'cuenta',
        },
      },
      description: 'Standard banking translation for account',
    };

    const request = {
      parent,
      glossaryEntry,
    };

    const [response] = await client.createGlossaryEntry(request);
    console.log(`Created glossary entry: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `error: Glossary entry already exists (projectId=${projectId}, locationId=${locationId}, glossaryId=${glossaryId}): ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Glossary not found (projectId=${projectId}, locationId=${locationId}, glossaryId=${glossaryId}): ${err.message}`
      );
    } else {
      console.error(
        `error: Failed to create glossary entry (projectId=${projectId}, locationId=${locationId}, glossaryId=${glossaryId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { createGlossaryEntry };
// [END translate_v3_translationservice_glossaryentry_create]