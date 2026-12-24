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

// [START speech_v1_adaptation_phraseset_update]
'use strict';

const {AdaptationClient} = require('@google-cloud/speech');
const {status} = require('@grpc/grpc-js');

const client = new AdaptationClient();

/**
 * Use the updatePhraseSet method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location (supported values: 'global', 'us', 'eu').
 * @param {string} phraseSetId - The resource ID of the existing PhraseSet to update.
 */
async function updatePhraseSet(projectId, locationId, phraseSetId) {
  try {
    const phraseSet = {
      name: `projects/${projectId}/locations/${locationId}/phraseSets/${phraseSetId}`,
      boost: 10.0,
    };
    const updateMask = {
      paths: ['boost'],
    };

    const [response] = await client.updatePhraseSet({
      phraseSet,
      updateMask,
    });

    console.log(`Updated PhraseSet: ${response.name}`);
    console.log(`New boost value: ${response.boost}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`PhraseSet not found: ${err.details || err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument: ${err.details || err.message}`);
    } else {
      console.error(`Request failed with status code ${err.code}: ${err.details || err.message}`);
    }
    throw err;
  }
}

module.exports = { updatePhraseSet };
// [END speech_v1_adaptation_phraseset_update]