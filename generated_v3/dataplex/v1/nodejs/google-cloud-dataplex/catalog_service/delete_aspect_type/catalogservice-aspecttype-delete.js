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

// [START dataplex_v1_catalogservice_aspecttype_delete]

const {CatalogServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new CatalogServiceClient();

/**
 * Use the deleteAspectType method
 *
 * @param {string} locationId - The Google Cloud region or 'global' where the aspect type is located (for example, 'us-central1').
 * @param {string} aspectTypeId - The caller-chosen identifier of the aspect type to delete (for example, 'custom_aspect_type').
 * @param {string} projectId - The Google Cloud project ID containing the aspect type to delete.
 */
async function deleteAspectType(locationId, aspectTypeId, projectId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/aspectTypes/${aspectTypeId}`;

    const [operation] = await client.deleteAspectType({name});
    await operation.promise();

    console.log(`Deleted aspect type: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the aspect type exists and the identifier is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: DeleteAspectType failed for aspect type ${aspectTypeId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dataplex_v1_catalogservice_aspecttype_delete]

module.exports = { deleteAspectType };