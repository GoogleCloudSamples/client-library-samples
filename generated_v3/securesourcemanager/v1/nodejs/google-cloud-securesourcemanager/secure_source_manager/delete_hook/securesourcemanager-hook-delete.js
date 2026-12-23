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

// [START securesourcemanager_v1_securesourcemanager_hook_delete]
'use strict';

const {SecureSourceManagerClient} = require('@google-cloud/securesourcemanager');

/**
 * Deletes a repository hook in Secure Source Manager.
 *
 * @param {string} locationId - The Google Cloud region where the repository is located.
 * @param {string} repositoryId - The caller-chosen ID of the repository containing the hook.
 * @param {string} hookId - The caller-chosen ID of the hook to delete.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function deleteHook(locationId, repositoryId, hookId, projectId) {
  const client = new SecureSourceManagerClient({
    apiEndpoint: `securesourcemanager.${locationId}.rep.googleapis.com`,
  });

  try {
    const name = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/hooks/${hookId}`;

    const [operation] = await client.deleteHook({name});
    await operation.promise();

    console.log(`Deleted hook: ${name}`);
  } catch (err) {
    console.error(
      `error: failed to delete hook (project_id=${projectId}, location_id=${locationId}, repository_id=${repositoryId}, hook_id=${hookId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { deleteHook };
// [END securesourcemanager_v1_securesourcemanager_hook_delete]