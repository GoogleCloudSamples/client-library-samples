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

// [START discoveryengine_v1beta_engineservice_engine_create]
'use strict';

const {EngineServiceClient} = require('@google-cloud/discoveryengine').v1beta;
const {status} = require('@grpc/grpc-js');

/**
 * Creates a Discovery Engine search engine in the specified collection.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location ID (for example, 'global', 'us', or 'eu').
 * @param {string} collectionId - The ID of the collection (for example, 'default_collection').
 * @param {string} engineId - The caller-chosen engine ID (1-63 characters, lowercase letters, digits, and hyphens).
 */
async function createEngine(projectId, locationId, collectionId, engineId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-discoveryengine.googleapis.com`}
      : {};
  const client = new EngineServiceClient(clientOptions);

  try {
    const parent = `projects/${projectId}/locations/${locationId}/collections/${collectionId}`;
    const engine = {
      displayName: 'Example Search Engine',
      solutionType: 'SOLUTION_TYPE_SEARCH',
      searchEngineConfig: {
        searchTier: 'SEARCH_TIER_STANDARD',
      },
      dataStoreIds: ['default_data_store'],
    };

    const request = {
      parent,
      engine,
      engineId,
    };

    const [operation] = await client.createEngine(request);
    const [response] = await operation.promise();

    console.log(`Created Engine: ${response.name}`);
    console.log(`Display Name: ${response.displayName}`);
    if (response.createTime) {
      console.log(`Create Time: ${response.createTime.seconds}`);
    }
    console.log(`Data Store IDs: ${(response.dataStoreIds || []).join(', ')}`);
    console.log(`Solution Type: ${response.solutionType}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `error: engine already exists (projectId=${projectId}, locationId=${locationId}, collectionId=${collectionId}, engineId=${engineId}): ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `error: invalid argument (projectId=${projectId}, locationId=${locationId}, collectionId=${collectionId}, engineId=${engineId}): ${err.message}`
      );
    } else {
      console.error(
        `error: failed to create engine with status code ${err.code} (projectId=${projectId}, locationId=${locationId}, collectionId=${collectionId}, engineId=${engineId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { createEngine };
// [END discoveryengine_v1beta_engineservice_engine_create]