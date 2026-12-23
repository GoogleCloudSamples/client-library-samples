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

// [START securesourcemanager_v1_securesourcemanager_hook_get]
'use strict';

const {SecureSourceManagerClient} = require('@google-cloud/securesourcemanager');

const client = new SecureSourceManagerClient({fallback: 'rest'});

/**
 * Get metadata of a hook in a Secure Source Manager repository.
 *
 * @param {string} locationId - The Google Cloud region where the repository is located (for example, 'us-central1').
 * @param {string} repositoryId - The ID of the Secure Source Manager repository.
 * @param {string} hookId - The ID of the hook to retrieve.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function getHook(locationId, repositoryId, hookId, projectId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/hooks/${hookId}`;
    const [hook] = await client.getHook({name});

    console.log(`Hook name: ${hook.name}`);
    console.log(`Target URI: ${hook.targetUri}`);
  } catch (err) {
    console.error(
      `error: failed to get hook ${hookId} in repository ${repositoryId} (project=${projectId}, location=${locationId}): ${err.message}`,
    );
    throw err;
  }
}

module.exports = { getHook };
// [END securesourcemanager_v1_securesourcemanager_hook_get]