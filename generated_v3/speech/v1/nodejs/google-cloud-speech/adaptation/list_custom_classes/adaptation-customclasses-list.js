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

// [START speech_v1_adaptation_customclasses_list]

const {AdaptationClient} = require('@google-cloud/speech');
const {status} = require('@grpc/grpc-js');

const client = new AdaptationClient();

/**
 * Use the listCustomClasses method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'global').
 */
async function listCustomClasses(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const [customClasses] = await client.listCustomClasses(request);

    for (const customClass of customClasses) {
      console.log(`Custom Class: ${customClass.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parent location exists and the project ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListCustomClasses request failed for location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END speech_v1_adaptation_customclasses_list]

module.exports = { listCustomClasses };