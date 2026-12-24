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

// [START translate_v3beta1_translationservice_supportedlanguages_get]

const {TranslationServiceClient} = require('@google-cloud/translate');
const {status} = require('@grpc/grpc-js');

const client = new TranslationServiceClient();

/**
 * Use the getSupportedLanguages method
 *
 * @param {string} projectId - Google Cloud project ID.
 * @param {string} locationId - Google Cloud location ID (for example, 'global' or 'us-central1').
 */
async function getSupportedLanguages(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
      displayLanguageCode: 'en',
    };

    const [response] = await client.getSupportedLanguages(request);

    console.log(`Retrieved ${response.languages.length} supported languages:`);
    for (const language of response.languages) {
      console.log(
        `Language: ${language.languageCode} (${language.displayName}), Support Source: ${language.supportSource}, Support Target: ${language.supportTarget}`
      );
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the specified project and location exist: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: getSupportedLanguages request failed for location ${locationId} in project ${projectId}: ${err.message}`
    );
  }
}

// [END translate_v3beta1_translationservice_supportedlanguages_get]

module.exports = { getSupportedLanguages };