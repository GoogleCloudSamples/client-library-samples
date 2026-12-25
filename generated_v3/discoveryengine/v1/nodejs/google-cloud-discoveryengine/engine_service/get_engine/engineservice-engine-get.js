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

// [START discoveryengine_v1_engineservice_engine_get]
'use strict';

const {EngineServiceClient} = require('@google-cloud/discoveryengine');
const {status} = require('@grpc/grpc-js');

const client = new EngineServiceClient();

/**
 * Retrieves an engine resource.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'global')
 * @param {string} collectionId - ID of the Collection (for example, 'default_collection')
 * @param {string} engineId - ID of the Engine to retrieve
 */
async function getEngine(projectId, locationId, collectionId, engineId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/collections/${collectionId}/engines/${engineId}`;

    const request = {
      name,
    };

    const [engine] = await client.getEngine(request);

    console.log(`Engine Name: ${engine.name}`);
    console.log(`Display Name: ${engine.displayName}`);
    console.log(`Solution Type: ${engine.solutionType}`);

    return engine;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Engine not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument: ${err.message}`);
    } else {
      console.error(`API operation failed: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getEngine };
// [END discoveryengine_v1_engineservice_engine_get]