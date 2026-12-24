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

// [START discoveryengine_v1alpha_engineservice_engine_create]
'use strict';

const {EngineServiceClient} = require('@google-cloud/discoveryengine');
const {status} = require('@grpc/grpc-js');

const client = new EngineServiceClient();

/**
 * Creates an engine in Google Cloud Discovery Engine.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region or multi-region where the service is located (for example, 'global', 'us', or 'eu').
 * @param {string} collectionId - ID of the Collection (for example, 'default_collection').
 * @param {string} engineId - Caller-specified ID for the Engine (for example, 'example-engine-id'). Must conform to RFC-1034 with a length limit of 63 characters.
 * @param {string} dataStoreId - ID of the pre-existing DataStore in the same collection (for example, 'example-data-store-id').
 */
async function createEngine(projectId, locationId, collectionId, engineId, dataStoreId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/collections/${collectionId}`;
    const engine = {
      displayName: 'Sample Search Engine',
      solutionType: 'SOLUTION_TYPE_SEARCH',
      dataStoreIds: [dataStoreId],
    };

    const request = {
      parent,
      engine,
      engineId,
    };

    // CreateEngine is a long-running operation; await completion before returning
    const [operation] = await client.createEngine(request);
    const [response] = await operation.promise();

    console.log(`Created engine: ${response.name}`);
    return response;
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`Engine already exists: ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`Target resource not found: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument provided: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`Precondition failed: ${err.message}`);
    } else {
      console.error(`Failed to create engine: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createEngine };
// [END discoveryengine_v1alpha_engineservice_engine_create]