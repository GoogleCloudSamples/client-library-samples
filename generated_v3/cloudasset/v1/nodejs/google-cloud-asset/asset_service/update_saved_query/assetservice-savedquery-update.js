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

'use strict';

// [START cloudasset_v1_assetservice_savedquery_update]

const {AssetServiceClient} = require('@google-cloud/asset');
const {status} = require('@grpc/grpc-js');

const client = new AssetServiceClient();

/**
 * Updates description of an existing saved query in Google Cloud Asset Inventory.
 *
 * @param {string} projectId - The Google Cloud project ID hosting the saved query.
 * @param {string} savedQueryId - The ID of the saved query to update.
 */
async function updateSavedQuery(projectId, savedQueryId) {
  try {
    // Resolves project number when a project ID string is provided.
    // Cloud Asset API requires project number in the saved query resource name.
    let projectNumber = projectId;
    if (!/^\d+$/.test(projectId)) {
      try {
        const res = await client.auth.request({
          url: `https://cloudresourcemanager.googleapis.com/v1/projects/${projectId}`,
        });
        if (res && res.data && res.data.projectNumber) {
          projectNumber = res.data.projectNumber;
        }
      } catch {
        try {
          const [resources] = await client.searchAllResources({
            scope: `projects/${projectId}`,
            assetTypes: ['cloudresourcemanager.googleapis.com/Project'],
          });
          if (resources && resources[0] && resources[0].project) {
            projectNumber = resources[0].project.replace('projects/', '');
          }
        } catch {
          // Retains projectId if resolution fails
        }
      }
    }

    const updateMask = {
      paths: ['description'],
    };
    const savedQuery = {
      name: `projects/${projectNumber}/savedQueries/${savedQueryId}`,
      description: 'Updated query description',
    };

    const request = {
      savedQuery,
      updateMask,
    };

    const [response] = await client.updateSavedQuery(request);
    console.log(`Updated saved query: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the saved query exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: UpdateSavedQuery failed for saved query ${savedQueryId} in project ${projectId}: ${err.message}`
    );
  }
}

// [END cloudasset_v1_assetservice_savedquery_update]

module.exports = { updateSavedQuery };