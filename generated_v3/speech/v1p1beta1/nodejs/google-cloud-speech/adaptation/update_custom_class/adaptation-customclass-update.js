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

// [START speech_v1p1beta1_adaptation_customclass_update]

const {AdaptationClient} = require('@google-cloud/speech');
const {status} = require('@grpc/grpc-js');

const client = new AdaptationClient();

/**
 * Use the updateCustomClass method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location for the custom class.
 * @param {string} customClassId - The resource ID of the custom class to update.
 */
async function updateCustomClass(projectId, locationId, customClassId) {
  try {
    const customClass = {
      name: `projects/${projectId}/locations/${locationId}/customClasses/${customClassId}`,
      items: [{value: 'FLAC'}, {value: 'WAV'}],
    };
    const updateMask = {
      paths: ['items'],
    };

    const [response] = await client.updateCustomClass({
      customClass,
      updateMask,
    });
    console.log(`Updated custom class: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateCustomClass request failed for custom class ${customClassId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END speech_v1p1beta1_adaptation_customclass_update]

module.exports = { updateCustomClass };