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

// [START dataform_v1_dataform_workflowconfig_create]
'use strict';

const {DataformClient} = require('@google-cloud/dataform');
const {status} = require('@grpc/grpc-js');

const client = new DataformClient();

/**
 * Creates a workflow config in a Dataform repository.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} repositoryId - ID of the Repository (for example, 'example-repository-id')
 * @param {string} workflowConfigId - The caller-chosen ID to use for the workflow config (for example, 'example-workflow-config').
 * @param {string} releaseConfigId - The ID of the existing ReleaseConfig to execute (for example, 'example-release-config').
 */
async function createWorkflowConfig(projectId, locationId, repositoryId, workflowConfigId, releaseConfigId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}`;

    const [repository] = await client.getRepository({name: parent});

    const workflowConfig = {
      releaseConfig: `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/releaseConfigs/${releaseConfigId}`,
      cronSchedule: '0 0 * * *',
      timeZone: 'UTC',
    };

    if (repository.serviceAccount) {
      workflowConfig.invocationConfig = {
        serviceAccount: repository.serviceAccount,
      };
    }

    const request = {
      parent,
      workflowConfigId,
      workflowConfig,
    };

    const [response] = await client.createWorkflowConfig(request);
    console.log(`Created workflow config: ${response.name}`);
    return response;
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: Workflow config already exists (project=${projectId}, location=${locationId}, repository=${repositoryId}, workflowConfig=${workflowConfigId}): ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: Repository or release config not found (project=${projectId}, location=${locationId}, repository=${repositoryId}, releaseConfig=${releaseConfigId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (project=${projectId}, location=${locationId}, repository=${repositoryId}, workflowConfig=${workflowConfigId}): ${err.message}`);
    } else {
      console.error(`error: Failed to create workflow config (project=${projectId}, location=${locationId}, repository=${repositoryId}, workflowConfig=${workflowConfigId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createWorkflowConfig };
// [END dataform_v1_dataform_workflowconfig_create]