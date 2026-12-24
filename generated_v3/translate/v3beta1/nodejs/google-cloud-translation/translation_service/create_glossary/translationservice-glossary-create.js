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

// [START translate_v3beta1_translationservice_glossary_create]

const {TranslationServiceClient} = require('@google-cloud/translate');
const {status} = require('@grpc/grpc-js');

const client = new TranslationServiceClient();

/**
 * Use the createGlossary method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the glossary will be created, such as 'us-central1'. Glossaries require a regional location.
 * @param {string} glossaryId - The caller-chosen unique identifier for the glossary to create.
 * @param {string} gcsInputUri - The Cloud Storage URI of the input data file defining the glossary terms.
 */
async function createGlossary(projectId, locationId, glossaryId, gcsInputUri) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const glossary = {
      name: `projects/${projectId}/locations/${locationId}/glossaries/${glossaryId}`,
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

    const request = {
      parent,
      glossary,
    };

    // CreateGlossary is a long-running operation; wait for it to complete.
    const [operation] = await client.createGlossary(request);
    const [response] = await operation.promise();

    console.log(`Created glossary: ${response.name}`);
    console.log(`Entry count: ${response.entryCount}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the glossary identifier is unique or delete the existing resource before retrying: ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the parent project, location, and Cloud Storage URI exist and are accessible: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateGlossary failed for glossary ${glossaryId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END translate_v3beta1_translationservice_glossary_create]

module.exports = { createGlossary };