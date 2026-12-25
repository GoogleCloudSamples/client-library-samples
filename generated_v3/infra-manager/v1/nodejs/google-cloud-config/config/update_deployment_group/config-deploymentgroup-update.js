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

// [START infra-manager_v1_config_deploymentgroup_update]

const {ConfigClient} = require('@google-cloud/config');
const {status} = require('@grpc/grpc-js');

const client = new ConfigClient();

/**
 * Use the updateDeploymentGroup method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the deployment group is located.
 * @param {string} deploymentGroupId - The ID of the deployment group to update.
 */
async function updateDeploymentGroup(projectId, locationId, deploymentGroupId) {
  try {
    const deploymentGroup = {
      name: `projects/${projectId}/locations/${locationId}/deploymentGroups/${deploymentGroupId}`,
      labels: {
        status: 'updated',
      },
    };
    const updateMask = {
      paths: ['labels'],
    };

    const [operation] = await client.updateDeploymentGroup({
      deploymentGroup,
      updateMask,
    });
    const [response] = await operation.promise();

    console.log(`Updated deployment group: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the deployment group exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateDeploymentGroup request failed for deployment group ${deploymentGroupId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END infra-manager_v1_config_deploymentgroup_update]

module.exports = { updateDeploymentGroup };