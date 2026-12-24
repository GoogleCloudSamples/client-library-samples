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

// [START speech_v1_adaptation_customclass_get]
'use strict';

const {AdaptationClient} = require('@google-cloud/speech');
const {status} = require('@grpc/grpc-js');

const client = new AdaptationClient();

/**
 * Use the getCustomClass method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud location ID (for example, 'global', 'us', or 'eu'). Defaults to 'global'.
 * @param {string} customClassId - The caller-specified ID of the target CustomClass to retrieve (4-63 characters, alphanumeric and hyphens, starting with a letter).
 */
async function getCustomClass(projectId, locationId, customClassId) {
  const name = `projects/${projectId}/locations/${locationId}/customClasses/${customClassId}`;

  try {
    const request = {
      name,
    };

    const [customClass] = await client.getCustomClass(request);

    console.log(`CustomClass retrieved: ${customClass.name}`);
    console.log(`Item count: ${customClass.items ? customClass.items.length : 0}`);

    return customClass;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Resource not found at ${name}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied accessing ${name}: ${err.message}`);
    } else {
      console.error(`Failed to retrieve CustomClass: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getCustomClass };
// [END speech_v1_adaptation_customclass_get]