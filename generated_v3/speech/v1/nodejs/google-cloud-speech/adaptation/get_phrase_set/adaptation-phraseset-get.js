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

// [START speech_v1_adaptation_phraseset_get]
'use strict';

const {AdaptationClient} = require('@google-cloud/speech');
const {status} = require('@grpc/grpc-js');

const client = new AdaptationClient();

/**
 * Use the getPhraseSet method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud location for the phrase set (for example, 'global', 'us', or 'eu').
 * @param {string} phraseSetId - The ID of the PhraseSet to retrieve (for example, 'example-phraseset-id').
 */
async function getPhraseSet(projectId, locationId, phraseSetId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/phraseSets/${phraseSetId}`;

    const [phraseSet] = await client.getPhraseSet({name});

    console.log(`PhraseSet name: ${phraseSet.name}`);
    if (phraseSet.phrases && phraseSet.phrases.length > 0) {
      console.log(`Phrases count: ${phraseSet.phrases.length}`);
    }
    console.log(`Boost value: ${phraseSet.boost}`);

    return phraseSet;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`PhraseSet resource not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied accessing PhraseSet: ${err.message}`);
    } else {
      console.error(`API error retrieving PhraseSet: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getPhraseSet };
// [END speech_v1_adaptation_phraseset_get]