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

// [START discoveryengine_v1beta_engineservice_engine_update]
'use strict';

const {EngineServiceClient} = require('@google-cloud/discoveryengine').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new EngineServiceClient();

/**
 * Updates an engine resource.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location of the engine (for example, 'global', 'us', 'eu').
 * @param {string} collectionId - The ID of the collection containing the engine (typically 'default_collection').
 * @param {string} engineId - The ID of the engine to update.
 */
async function updateEngine(projectId, locationId, collectionId, engineId) {
  try {
    const engine = {
      name: `projects/${projectId}/locations/${locationId}/collections/${collectionId}/engines/${engineId}`,
      displayName: 'Updated Example Engine',
    };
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
      console.error(`error: Engine not found (projectId=${projectId}, locationId=${locationId}, collectionId=${collectionId}, engineId=${engineId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (projectId=${projectId}, locationId=${locationId}, collectionId=${collectionId}, engineId=${engineId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, locationId=${locationId}, collectionId=${collectionId}, engineId=${engineId}): ${err.message}`);
    } else {
      console.error(`error: UpdateEngine failed with status ${err.code} (projectId=${projectId}, locationId=${locationId}, collectionId=${collectionId}, engineId=${engineId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateEngine };
// [END discoveryengine_v1beta_engineservice_engine_update]