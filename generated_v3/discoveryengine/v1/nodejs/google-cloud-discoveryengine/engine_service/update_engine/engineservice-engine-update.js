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

// [START discoveryengine_v1_engineservice_engine_update]
'use strict';

const {EngineServiceClient} = require('@google-cloud/discoveryengine');
const {status} = require('@grpc/grpc-js');

const client = new EngineServiceClient();

/**
 * Updates the display name of an existing Discovery Engine.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location ID, such as 'global', 'us', or 'eu'.
 * @param {string} collectionId - The collection ID, typically 'default_collection'.
 * @param {string} engineId - The ID of the Engine to update.
 */
async function updateEngine(projectId, locationId, collectionId, engineId) {
  try {
    // Construct the Engine resource with updated attributes
    const engine = {
      name: `projects/${projectId}/locations/${locationId}/collections/${collectionId}/engines/${engineId}`,
      displayName: 'Updated Search Engine',
    };

    // Specify the fields to update to avoid overwriting unspecified fields
    const updateMask = {
      paths: ['display_name'],
    };

    const request = {
      engine,
      updateMask,
    };

    const [response] = await client.updateEngine(request);

    console.log(`Updated engine: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Engine ${engineId} not found in project ${projectId}, location ${locationId}, collection ${collectionId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument for engine ${engineId} in project ${projectId}, location ${locationId}, collection ${collectionId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for engine ${engineId} in project ${projectId}, location ${locationId}, collection ${collectionId}: ${err.message}`);
    } else {
      console.error(`error: Failed to update engine ${engineId} in project ${projectId}, location ${locationId}, collection ${collectionId} (code ${err.code}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateEngine };
// [END discoveryengine_v1_engineservice_engine_update]