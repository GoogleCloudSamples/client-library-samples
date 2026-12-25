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

// [START securesourcemanager_v1_securesourcemanager_hook_create]
'use strict';

const {SecureSourceManagerClient} = require('@google-cloud/securesourcemanager');
const {status} = require('@grpc/grpc-js');

/**
 * Creates a repository hook using the createHook method.
 *
 * @param {string} locationId - The Google Cloud region where the Secure Source Manager repository is located (for example, 'us-central1').
 * @param {string} repositoryId - The ID of the existing repository where the hook is created.
 * @param {string} hookId - The caller-chosen ID to use for the hook (for example, 'example-hook').
 * @param {string} projectId - The Google Cloud project ID hosting the repository.
 */
async function createHook(locationId, repositoryId, hookId, projectId) {
  const client = new SecureSourceManagerClient({
    apiEndpoint: `securesourcemanager.${locationId}.rep.googleapis.com`,
  });

  try {
    const parent = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}`;
    const hook = {
      targetUri: 'https://example.com/webhook',
      events: ['PUSH'],
    };

    const [operation] = await client.createHook({
      parent,
      hookId,
      hook,
    });

    const [response] = await operation.promise();
    console.log(`Hook created: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `error: Hook '${hookId}' already exists in repository '${repositoryId}' (project='${projectId}', location='${locationId}'): ${err.message}`
      );
    } else {
      console.error(
        `error: Failed to create hook '${hookId}' in repository '${repositoryId}' (project='${projectId}', location='${locationId}'): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { createHook };
// [END securesourcemanager_v1_securesourcemanager_hook_create]