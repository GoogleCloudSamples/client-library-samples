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

// [START dataplex_v1_catalogservice_aspecttype_update]
'use strict';

const {CatalogServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new CatalogServiceClient();

/**
 * Updates the description of a Dataplex AspectType.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location for the AspectType (for example, 'us-central1' or 'global').
 * @param {string} aspectTypeId - The identifier of the existing AspectType to update. This is a caller-specified identifier created during aspect type creation.
 */
async function updateAspectType(projectId, locationId, aspectTypeId) {
  try {
    const aspectType = {
      name: `projects/${projectId}/locations/${locationId}/aspectTypes/${aspectTypeId}`,
      description: 'Updated description for the aspect type.',
    };
    const updateMask = {
      paths: ['description'],
    };

    const [operation] = await client.updateAspectType({
      aspectType,
      updateMask,
    });
    const [response] = await operation.promise();

    console.log(`Updated aspect type: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Aspect type not found (projectId=${projectId}, locationId=${locationId}, aspectTypeId=${aspectTypeId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (projectId=${projectId}, locationId=${locationId}, aspectTypeId=${aspectTypeId}): ${err.message}`);
    } else if (err.code) {
      console.error(`error: Google API error code ${err.code} (projectId=${projectId}, locationId=${locationId}, aspectTypeId=${aspectTypeId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateAspectType };
// [END dataplex_v1_catalogservice_aspecttype_update]