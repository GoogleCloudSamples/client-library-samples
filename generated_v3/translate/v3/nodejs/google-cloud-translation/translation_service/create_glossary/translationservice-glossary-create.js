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

// [START translate_v3_translationservice_glossary_create]

const {TranslationServiceClient} = require('@google-cloud/translate');
const {status} = require('@grpc/grpc-js');

const client = new TranslationServiceClient();

/**
 * Creates a glossary for language translation.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region ID (for example, us-central1). Glossaries require a regional location.
 * @param {string} glossaryId - The identifier for the glossary to create. Caller-chosen.
 * @param {string} gcsInputUri - The Google Cloud Storage URI of the input glossary file.
 */
async function createGlossary(projectId, locationId, glossaryId, gcsInputUri) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const glossary = {
      name: `${parent}/glossaries/${glossaryId}`,
      displayName: 'example-glossary',
      languagePair: {
        sourceLanguageCode: 'en',
        targetLanguageCode: 'es',
      },
      inputConfig: {
        gcsSource: {
          inputUri: gcsInputUri,
        },
      },
    };

    // CreateGlossary is a long-running operation; initiate the request and await completion
    const [operation] = await client.createGlossary({
      parent,
      glossary,
    });

    const [response] = await operation.promise();
    console.log(`Created glossary: ${response.name}`);
    console.log(`Total entry count: ${response.entryCount}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Choose a unique glossary identifier: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Verify that the source file format and language codes are valid: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateGlossary request failed for glossary ${glossaryId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END translate_v3_translationservice_glossary_create]

module.exports = { createGlossary };