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

// [START speech_v1p1beta1_adaptation_customclass_get]

const {AdaptationClient} = require('@google-cloud/speech');
const {status} = require('@grpc/grpc-js');

const client = new AdaptationClient();

/**
 * Use the getCustomClass method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location for the custom class (e.g., 'global', 'us', or 'eu').
 * @param {string} customClassId - The resource ID of the custom class to retrieve.
 */
async function getCustomClass(projectId, locationId, customClassId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/customClasses/${customClassId}`;

    const [response] = await client.getCustomClass({name});

    console.log(`Custom class: ${response.name}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetCustomClass request failed for custom class ${customClassId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END speech_v1p1beta1_adaptation_customclass_get]

module.exports = { getCustomClass };