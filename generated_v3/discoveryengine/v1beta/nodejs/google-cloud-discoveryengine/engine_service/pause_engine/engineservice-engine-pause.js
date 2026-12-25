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

// [START discoveryengine_v1beta_engineservice_pause_engine]
'use strict';

const {EngineServiceClient} = require('@google-cloud/discoveryengine').v1beta;
const {status} = require('@grpc/grpc-js');

/**
 * Pauses an active recommendation engine in Discovery Engine.
 *
 * @param {string} projectId - Google Cloud project ID.
 * @param {string} locationId - Google Cloud location of the engine, such as 'global'.
 * @param {string} collectionId - ID of the collection, typically 'default_collection'.
 * @param {string} engineId - ID of the engine.
 */
async function pauseEngine(projectId, locationId, collectionId, engineId) {
  const client = new EngineServiceClient(
    locationId === 'global'
      ? undefined
      : {apiEndpoint: `${locationId}-discoveryengine.googleapis.com`}
  );

  try {
    // Construct the fully qualified resource name for the target engine
    const name = `projects/${projectId}/locations/${locationId}/collections/${collectionId}/engines/${engineId}`;

    const request = {
      name,
    };

    const [response] = await client.pauseEngine(request);
    console.log(`Engine paused: ${response.name}`);
    if (response.displayName) {
      console.log(`Display Name: ${response.displayName}`);
    }
    if (response.solutionType) {
      console.log(`Solution Type: ${response.solutionType}`);
    }
    if (response.mediaRecommendationEngineConfig?.trainingState) {
      console.log(
        `Training State: ${response.mediaRecommendationEngineConfig.trainingState}`
      );
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Engine not found (project=${projectId}, location=${locationId}, collection=${collectionId}, engine=${engineId}): ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `error: Engine cannot be paused due to invalid state (project=${projectId}, location=${locationId}, collection=${collectionId}, engine=${engineId}): ${err.message}`
      );
    } else {
      console.error(
        `error: Failed to pause engine (project=${projectId}, location=${locationId}, collection=${collectionId}, engine=${engineId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { pauseEngine };
// [END discoveryengine_v1beta_engineservice_pause_engine]