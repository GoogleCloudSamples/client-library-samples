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

// [START speech_v1p1beta1_adaptation_phraseset_update]
'use strict';

const {AdaptationClient} = require('@google-cloud/speech');
const {status} = require('@grpc/grpc-js');

const client = new AdaptationClient();

/**
 * Updates an existing PhraseSet resource with a new boost value.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Speech-to-Text location identifier (for example, 'global', 'us', or 'eu')
 * @param {string} phraseSetId - The ID of the existing PhraseSet to update (for example, 'example-phrase-set')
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

    const request = {
      phraseSet,
      updateMask,
    };

    const [response] = await client.updatePhraseSet(request);
    console.log(`Updated PhraseSet: ${response.name}`);
    console.log(`Boost value: ${response.boost}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: PhraseSet resource not found (projectId=${projectId}, locationId=${locationId}, phraseSetId=${phraseSetId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (projectId=${projectId}, locationId=${locationId}, phraseSetId=${phraseSetId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, locationId=${locationId}, phraseSetId=${phraseSetId}): ${err.message}`);
    } else if (err.code) {
      console.error(`error: Google API error (${err.code}) (projectId=${projectId}, locationId=${locationId}, phraseSetId=${phraseSetId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updatePhraseSet };
// [END speech_v1p1beta1_adaptation_phraseset_update]