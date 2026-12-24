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

// [START dataform_v1_dataform_workflowconfigs_list]
'use strict';

const {DataformClient} = require('@google-cloud/dataform');
const {status} = require('@grpc/grpc-js');

const client = new DataformClient();

/**
 * Use the listWorkflowConfigs method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the Dataform repository is located (for example, 'us-central1').
 * @param {string} repositoryId - The ID of the Dataform repository (for example, 'example-repository'). This is a caller-specified identifier or obtained from an existing repository.
 */
async function listWorkflowConfigs(projectId, locationId, repositoryId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}`;
    const [workflowConfigs] = await client.listWorkflowConfigs({
      parent,
    });

    for (const config of workflowConfigs) {
      console.log(`Workflow configuration name: ${config.name}`);
      console.log(`Release configuration: ${config.releaseConfig}`);
      console.log(`Cron schedule: ${config.cronSchedule}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Repository not found (projectId=${projectId}, locationId=${locationId}, repositoryId=${repositoryId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, locationId=${locationId}, repositoryId=${repositoryId}): ${err.message}`);
    } else if (err.code) {
      console.error(`error: API error code ${err.code} (projectId=${projectId}, locationId=${locationId}, repositoryId=${repositoryId}): ${err.message}`);
    } else {
      console.error(`error: Unexpected error (projectId=${projectId}, locationId=${locationId}, repositoryId=${repositoryId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listWorkflowConfigs };
// [END dataform_v1_dataform_workflowconfigs_list]