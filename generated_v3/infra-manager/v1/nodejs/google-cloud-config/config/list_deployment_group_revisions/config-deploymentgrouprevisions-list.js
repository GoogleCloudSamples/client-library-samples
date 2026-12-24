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

// [START infra-manager_v1_config_deploymentgrouprevisions_list]

const {ConfigClient} = require('@google-cloud/config');
const {status} = require('@grpc/grpc-js');

const client = new ConfigClient();

/**
 * Use the listDeploymentGroupRevisions method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the deployment group is located.
 * @param {string} deploymentGroupId - The ID of the deployment group whose revisions are to be listed.
 */
async function listDeploymentGroupRevisions(projectId, locationId, deploymentGroupId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/deploymentGroups/${deploymentGroupId}`;
    const [revisions] = await client.listDeploymentGroupRevisions({
      parent,
    });

    console.log(`Found ${revisions.length} deployment group revision(s):`);
    for (const revision of revisions) {
      console.log(`- ${revision.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListDeploymentGroupRevisions failed for deployment group ${deploymentGroupId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END infra-manager_v1_config_deploymentgrouprevisions_list]

module.exports = { listDeploymentGroupRevisions };