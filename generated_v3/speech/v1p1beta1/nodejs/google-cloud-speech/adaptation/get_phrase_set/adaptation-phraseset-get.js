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

// [START speech_v1p1beta1_adaptation_phraseset_get]
'use strict';

const {AdaptationClient} = require('@google-cloud/speech');
const {status} = require('@grpc/grpc-js');

const client = new AdaptationClient();

/**
 * Use the getPhraseSet method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Speech-to-Text location identifier. Supported locations are 'global', 'us', or 'eu'.
 * @param {string} phraseSetId - The client-assigned ID of the existing phrase set to retrieve. Must be 4-63 characters (letters, numbers, hyphens), starting with a letter and ending with a letter or number.
 */
async function getPhraseSet(projectId, locationId, phraseSetId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/phraseSets/${phraseSetId}`;
    const [phraseSet] = await client.getPhraseSet({name});

    console.log(`Retrieved phrase set: ${phraseSet.name}`);
    if (phraseSet.phrases && phraseSet.phrases.length > 0) {
      console.log(`Phrase count: ${phraseSet.phrases.length}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Phrase set not found (projectId=${projectId}, locationId=${locationId}, phraseSetId=${phraseSetId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, locationId=${locationId}, phraseSetId=${phraseSetId}): ${err.message}`);
    } else {
      console.error(`error: Failed to get phrase set (projectId=${projectId}, locationId=${locationId}, phraseSetId=${phraseSetId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getPhraseSet };
// [END speech_v1p1beta1_adaptation_phraseset_get]