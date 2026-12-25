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

// [START speech_v1p1beta1_adaptation_phraseset_delete]
'use strict';

const {AdaptationClient} = require('@google-cloud/speech').v1p1beta1;
const {status} = require('@grpc/grpc-js');

const client = new AdaptationClient();

/**
 * Use the deletePhraseSet method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location where the phrase set is located (supported values: 'global', 'us', 'eu'). Defaults to 'global'.
 * @param {string} phraseSetId - The ID of the phrase set to delete. Must be 4-63 characters, starting with a letter and ending with an alphanumeric character, containing only letters, numbers, and hyphens.
 */
async function deletePhraseSet(projectId, locationId, phraseSetId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/phraseSets/${phraseSetId}`;
    const request = {
      name,
    };

    await client.deletePhraseSet(request);
    console.log(`Deleted phrase set: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Phrase set not found: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument: ${err.message}`);
    } else {
      console.error(`Failed to delete phrase set: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deletePhraseSet };
// [END speech_v1p1beta1_adaptation_phraseset_delete]