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

// [START speech_v1_adaptation_customclass_delete]
'use strict';

const {AdaptationClient} = require('@google-cloud/speech');
const {status} = require('@grpc/grpc-js');

const client = new AdaptationClient();

/**
 * Use the deleteCustomClass method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Speech-to-Text location (for example, 'global', 'us', 'eu').
 * @param {string} customClassId - The identifier of the custom class to delete (for example, 'example-custom-class-id').
 */
async function deleteCustomClass(projectId, locationId, customClassId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/customClasses/${customClassId}`;

    const request = {
      name,
    };

    await client.deleteCustomClass(request);
    console.log(`Deleted custom class: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: custom class not found (projectId=${projectId}, locationId=${locationId}, customClassId=${customClassId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied deleting custom class (projectId=${projectId}, locationId=${locationId}, customClassId=${customClassId}): ${err.message}`);
    } else {
      console.error(`error: failed to delete custom class (projectId=${projectId}, locationId=${locationId}, customClassId=${customClassId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteCustomClass };
// [END speech_v1_adaptation_customclass_delete]