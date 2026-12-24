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

// [START dataform_v1_dataform_workflowconfig_update]

const {DataformClient} = require('@google-cloud/dataform');
const {status} = require('@grpc/grpc-js');

const client = new DataformClient();

/**
 * Updates a Dataform workflow configuration to disable scheduled executions.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region ID (for example, 'us-central1').
 * @param {string} repositoryId - The ID of the Dataform repository.
 * @param {string} workflowConfigId - The ID of the workflow configuration to update.
 */
async function updateWorkflowConfig(projectId, locationId, repositoryId, workflowConfigId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/workflowConfigs/${workflowConfigId}`;

    // Retrieve the existing configuration to populate required fields such as releaseConfig.
    const [existingConfig] = await client.getWorkflowConfig({name});

    const workflowConfig = {
      name,
      releaseConfig: existingConfig.releaseConfig,
      disabled: true,
    };
    const updateMask = {
      paths: ['disabled'],
    };

    const [response] = await client.updateWorkflowConfig({
      workflowConfig,
      updateMask,
    });

    console.log(`Updated workflow configuration: ${response.name}`);
    console.log(`Disabled status: ${response.disabled}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateWorkflowConfig request failed for workflow configuration ${workflowConfigId} in repository ${repositoryId} (project ${projectId}, location ${locationId}): ${err.message}`
      );
    }
  }
}

// [END dataform_v1_dataform_workflowconfig_update]

module.exports = { updateWorkflowConfig };