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

// [START clouddeploy_v1_clouddeploy_customtargettype_get]

const {CloudDeployClient} = require('@google-cloud/deploy');
const {status} = require('@grpc/grpc-js');

const client = new CloudDeployClient();

/**
 * Use the getCustomTargetType method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} customTargetTypeId - The ID of the custom target type to retrieve.
 * @param {string} locationId - The Google Cloud region where the custom target type is defined.
 */
async function getCustomTargetType(projectId, customTargetTypeId, locationId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/customTargetTypes/${customTargetTypeId}`;
    const request = {
      name,
    };

    const [customTargetType] = await client.getCustomTargetType(request);

    console.log(`Custom target type retrieved: ${customTargetType.name}`);
    return customTargetType;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the custom target type exists and the identifier is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetCustomTargetType request failed for custom target type ${customTargetTypeId} in location ${locationId} for project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END clouddeploy_v1_clouddeploy_customtargettype_get]

module.exports = { getCustomTargetType };