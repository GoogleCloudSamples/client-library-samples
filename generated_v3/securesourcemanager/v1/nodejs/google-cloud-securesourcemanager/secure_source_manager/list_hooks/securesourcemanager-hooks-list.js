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

// [START securesourcemanager_v1_securesourcemanager_hooks_list]
'use strict';

const {SecureSourceManagerClient} = require('@google-cloud/securesourcemanager');
const {status} = require('@grpc/grpc-js');

/**
 * Lists hooks for a Secure Source Manager repository.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the repository is hosted.
 * @param {string} repositoryId - The ID of the Secure Source Manager repository whose hooks are listed.
 */
async function listHooks(projectId, locationId, repositoryId) {
  const client = new SecureSourceManagerClient({fallback: true});
  const parent = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}`;

  try {
    const [hooks] = await client.listHooks({
      parent,
    });

    console.log(`Retrieved ${hooks.length} hooks for ${parent}:`);
    for (const hook of hooks) {
      console.log(`- Name: ${hook.name}`);
      console.log(`  Target URI: ${hook.targetUri}`);
      console.log(`  Events: ${hook.events?.join(', ')}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: repository or resource not found for ${parent}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied for ${parent}: ${err.message}`);
    } else {
      console.error(`error: failed to list hooks for ${parent}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listHooks };
// [END securesourcemanager_v1_securesourcemanager_hooks_list]