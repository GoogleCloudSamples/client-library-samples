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

// [START dataform_v1beta1_dataform_sync_workspace_refs]
'use strict';

const {DataformClient} = require('@google-cloud/dataform');

const client = new DataformClient();

/**
 * Synchronizes Git branches and tags with the remote repository for a workspace.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region (for example, 'us-central1').
 * @param {string} repositoryId - The Dataform repository ID.
 * @param {string} workspaceId - The Dataform workspace ID.
 */
async function syncWorkspaceRefs(projectId, locationId, repositoryId, workspaceId) {
  const name = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/workspaces/${workspaceId}`;

  try {
    const request = {
      name,
    };

    await client.syncWorkspaceRefs(request);
    console.log(`Synchronized Git refs for workspace: ${name}`);
  } catch (err) {
    console.error(
      `error: Failed to sync workspace refs for project=${projectId}, location=${locationId}, repository=${repositoryId}, workspace=${workspaceId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = {syncWorkspaceRefs};
// [END dataform_v1beta1_dataform_sync_workspace_refs]