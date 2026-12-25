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

// [START discoveryengine_v1beta_engineservice_engine_get]
'use strict';

const {EngineServiceClient} = require('@google-cloud/discoveryengine').v1beta;

const client = new EngineServiceClient();

/**
 * Retrieves a Discovery Engine resource by name.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location (for example, 'global', 'us', or 'eu').
 * @param {string} collectionId - The ID of the Collection (typically 'default_collection').
 * @param {string} engineId - The ID of the Engine.
 */
async function getEngine(projectId, locationId, collectionId, engineId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/collections/${collectionId}/engines/${engineId}`;

    const request = {
      name,
    };

    const [engine] = await client.getEngine(request);

    console.log(`Engine name: ${engine.name}`);
    console.log(`Engine display name: ${engine.displayName}`);
    console.log(`Solution type: ${engine.solutionType}`);
  } catch (err) {
    console.error(
      `error: failed to retrieve engine (projectId=${projectId}, locationId=${locationId}, collectionId=${collectionId}, engineId=${engineId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { getEngine };
// [END discoveryengine_v1beta_engineservice_engine_get]