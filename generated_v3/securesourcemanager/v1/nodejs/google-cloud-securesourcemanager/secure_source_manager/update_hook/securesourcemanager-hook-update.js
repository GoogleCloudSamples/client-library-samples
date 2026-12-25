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

// [START securesourcemanager_v1_securesourcemanager_hook_update]
'use strict';

const {SecureSourceManagerClient} = require('@google-cloud/securesourcemanager');

/**
 * Updates a Secure Source Manager hook to disable it.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the repository is located.
 * @param {string} repositoryId - The ID of the repository containing the hook.
 * @param {string} hookId - The ID of the hook to update.
 */
async function updateHook(projectId, locationId, repositoryId, hookId) {
  const client = new SecureSourceManagerClient({
    apiEndpoint: `securesourcemanager.${locationId}.rep.googleapis.com`,
  });

  try {
    const hook = {
      name: `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/hooks/${hookId}`,
      disabled: true,
    };
    const updateMask = {
      paths: ['disabled'],
    };

    const [operation] = await client.updateHook({
      hook,
      updateMask,
    });

    const [response] = await operation.promise();
    console.log(`Updated hook: ${response.name}`);
    console.log(`Disabled: ${response.disabled}`);
    console.log(`Target URI: ${response.targetUri}`);
  } catch (err) {
    console.error(
      `error: failed to update hook ${hookId} in repository ${repositoryId} (project=${projectId}, location=${locationId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { updateHook };
// [END securesourcemanager_v1_securesourcemanager_hook_update]