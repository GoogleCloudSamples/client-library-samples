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

// [START discoveryengine_v1beta_engineservice_engine_delete]
'use strict';

const {EngineServiceClient} = require('@google-cloud/discoveryengine').v1beta;

/**
 * Deletes an Engine in Google Cloud Discovery Engine.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud location where the Engine is located (for example, 'global')
 * @param {string} collectionId - The ID of the Collection (for example, 'default_collection')
 * @param {string} engineId - The ID of the Engine to delete (for example, 'example-engine-id')
 */
async function deleteEngine(projectId, locationId, collectionId, engineId) {
  const options = {};
  if (locationId && locationId !== 'global') {
    options.apiEndpoint = `${locationId}-discoveryengine.googleapis.com`;
  }
  const client = new EngineServiceClient(options);

  const name = `projects/${projectId}/locations/${locationId}/collections/${collectionId}/engines/${engineId}`;

  try {
    const [operation] = await client.deleteEngine({name});
    await operation.promise();

    console.log(`Deleted Engine: ${name}`);
  } catch (err) {
    console.error(
      `error: failed to delete engine ${engineId} in project ${projectId}, location ${locationId}, collection ${collectionId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = {deleteEngine};
// [END discoveryengine_v1beta_engineservice_engine_delete]